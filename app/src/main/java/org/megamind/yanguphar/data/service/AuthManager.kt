package org.megamind.yanguphar.data.service

import android.content.Context
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.IntentSenderRequest
import androidx.activity.result.contract.ActivityResultContracts
import com.google.android.gms.auth.api.identity.BeginSignInRequest
import com.google.android.gms.auth.api.identity.Identity
import com.google.android.gms.auth.api.identity.SignInClient
import com.google.android.gms.common.api.ApiException
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.GoogleAuthProvider
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.megamind.yanguphar.R
import org.megamind.yanguphar.utils.Result

class AuthManager(
    private val context: Context,
    private val firebaseAuth: FirebaseAuth
) {
    companion object {
        private const val TAG = "AuthManager"
    }

    private val oneTapClient: SignInClient = Identity.getSignInClient(context)
    private var oneTapResultLauncher: ActivityResultLauncher<IntentSenderRequest>? = null
    private var onSuccessCallback: ((FirebaseUser) -> Unit)? = null
    private var onErrorCallback: ((String) -> Unit)? = null
    private var isInitialized = false

    private val signInRequest by lazy {
        BeginSignInRequest.builder()
            .setGoogleIdTokenRequestOptions(
                BeginSignInRequest.GoogleIdTokenRequestOptions.builder()
                    .setSupported(true)
                    .setFilterByAuthorizedAccounts(false)
                    .setServerClientId(getWebClientId())
                    .build()
            )
            .setAutoSelectEnabled(true)
            .build()
    }

    fun initializeOneTapLauncher(
        activity: ComponentActivity,
        onSuccess: (FirebaseUser) -> Unit,
        onError: (String) -> Unit
    ): Boolean {
        return try {
            Log.d(TAG, "Initialisation du launcher Google Sign-In")

            // Vérifier que le Web Client ID est configuré
            val webClientId = getWebClientId()
//            if (webClientId.contains("AIzaSyB8x2nBLKpQnHqz3GMasYHYKcQyZh_0Dg4") || webClientId.isBlank()) {
//                onError("Web Client ID non configuré - Veuillez configurer votre Web Client ID dans AuthManager.kt")
//                return false
//            }

            // Stocker les callbacks
            onSuccessCallback = onSuccess
            onErrorCallback = onError

            // Créer le launcher
            oneTapResultLauncher = activity.registerForActivityResult(
                ActivityResultContracts.StartIntentSenderForResult()
            ) { result ->
                try {
                    Log.d(TAG, "Résultat reçu: ${result.resultCode}")
                    val credential = oneTapClient.getSignInCredentialFromIntent(result.data)
                    val idToken = credential.googleIdToken

                    when {
                        idToken != null -> {
                            Log.d(TAG, "Token Google ID reçu")
                            val firebaseCredential = GoogleAuthProvider.getCredential(idToken, null)
                            CoroutineScope(Dispatchers.Main).launch {
                                signInWithFirebase(firebaseCredential, onSuccess, onError)
                            }
                        }

                        else -> {
                            Log.e(TAG, "Aucun token Google ID trouvé")
                            onError("Aucun token Google ID trouvé")
                        }
                    }
                } catch (e: ApiException) {
                    Log.e(TAG, "Erreur ApiException: ${e.statusCode}", e)
                    onError("Erreur lors de la connexion: ${e.statusCode}")
                } catch (e: Exception) {
                    Log.e(TAG, "Erreur lors du traitement du résultat", e)
                    onError("Erreur inattendue: ${e.message}")
                }
            }
            
            isInitialized = true
            Log.d(TAG, "Launcher Google Sign-In initialisé avec succès")
            true
        } catch (e: Exception) {
            Log.e(TAG, "Erreur d'initialisation du launcher", e)
            onError("Erreur d'initialisation du launcher: ${e.message}")
            false
        }
    }

    fun signInWithGoogle(
        activity: ComponentActivity,
        onSuccess: (FirebaseUser) -> Unit,
        onError: (String) -> Unit
    ) {
        try {
            Log.d(TAG, "Début de la connexion Google - Initialisé: $isInitialized")

            // Si pas encore initialisé, initialiser maintenant
            if (!isInitialized) {
                Log.d(TAG, "Initialisation différée du launcher")
                val success = initializeOneTapLauncher(activity, onSuccess, onError)
                if (!success) {
                    return
                }
            }

            val launcher = oneTapResultLauncher
            if (launcher == null) {
                Log.e(TAG, "Launcher est toujours null après initialisation")
                onError("Impossible d'initialiser Google Sign-In")
                return
            }

            // Lancer la connexion de manière asynchrone
            CoroutineScope(Dispatchers.Main).launch {
                try {
                    val result = oneTapClient.beginSignIn(signInRequest).await()
                    Log.d(TAG, "Lancement de l'intent de connexion")

                    launcher.launch(
                        IntentSenderRequest.Builder(result.pendingIntent.intentSender).build()
                    )
                } catch (e: ApiException) {
                    Log.e(TAG, "Erreur ApiException: ${e.statusCode}", e)
                    when (e.statusCode) {
                        10 -> onError("Aucun compte Google trouvé sur cet appareil")
                        7 -> onError("Erreur réseau - Vérifiez votre connexion")
                        16 -> onError("Connexion Google annulée")
                        else -> onError("Erreur Google Sign-In: ${e.statusCode} - ${e.message}")
                    }
                } catch (e: Exception) {
                    Log.e(TAG, "Erreur inattendue", e)
                    onError("Erreur inattendue: ${e.message}")
                }
            }

        } catch (e: Exception) {
            Log.e(TAG, "Erreur lors de la connexion Google", e)
            onError("Erreur lors de la connexion: ${e.message}")
        }
    }

    private suspend fun signInWithFirebase(
        credential: com.google.firebase.auth.AuthCredential,
        onSuccess: (FirebaseUser) -> Unit,
        onError: (String) -> Unit
    ) {
        try {
            Log.d(TAG, "Connexion à Firebase en cours")
            val result = firebaseAuth.signInWithCredential(credential).await()
            result.user?.let { user ->
                Log.d(TAG, "Connexion Firebase réussie pour: ${user.email}")
                onSuccess(user)
            } ?: run {
                Log.e(TAG, "Utilisateur Firebase null après connexion")
                onError("Erreur lors de l'authentification Firebase")
            }
        } catch (e: Exception) {
            Log.e(TAG, "Erreur Firebase", e)
            onError("Erreur Firebase: ${e.message}")
        }
    }

    fun signOut() {
        try {
            Log.d(TAG, "Déconnexion en cours")
            firebaseAuth.signOut()
            oneTapClient.signOut()
        } catch (e: Exception) {
            Log.e(TAG, "Erreur lors de la déconnexion", e)
        }
    }

    fun getCurrentUser(): FirebaseUser? = firebaseAuth.currentUser

    fun isSignedIn(): Boolean = firebaseAuth.currentUser != null

    private fun getWebClientId(): String {
        return try {
            // Remplacez ceci par votre Web Client ID depuis Firebase Console
            // Allez dans Firebase Console > Project Settings > Your apps > Web app
            // Copiez le "Web client ID" (pas le client ID Android)
            "AIzaSyB8x2nBLKpQnHqz3GMasYHYKcQyZh_0Dg4"
        } catch (e: Exception) {
            Log.e(TAG, "Impossible de récupérer le Web Client ID", e)
            "AIzaSyB8x2nBLKpQnHqz3GMasYHYKcQyZh_0Dg4"
        }
    }
}