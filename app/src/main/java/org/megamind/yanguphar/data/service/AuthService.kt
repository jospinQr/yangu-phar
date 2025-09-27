package org.megamind.yanguphar.data.service

import com.google.firebase.FirebaseException
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import kotlinx.coroutines.tasks.await
import org.megamind.yanguphar.domain.model.User


/**
 * Classe de service pour gérer l'authentification des utilisateurs avec Firebase.
 *
 * Cette classe fournit des méthodes pour connecter, inscrire et déconnecter les utilisateurs
 * en utilisant Firebase Authentication.
 *
 * @property firebaseAuth Une instance de [FirebaseAuth] utilisée pour les opérations d'authentification.
 */
class AuthService(
    private val firebaseAuth: FirebaseAuth,
    private val authManager: AuthManager
) {


    suspend fun signIn(email: String, password: String): User {

        val firebaseUser = firebaseAuth
            .signInWithEmailAndPassword(email, password)
            .await()
            .user
            ?: throw Exception()

        return User(
            id = firebaseUser.uid,
            email = firebaseUser.email,
            name = firebaseUser.displayName
        )

    }


    suspend fun signUp(email: String, password: String): User {

        val firebaseUser = firebaseAuth
            .createUserWithEmailAndPassword(email, password)
            .await()
            .user
            ?: throw Exception()

        return User(
            id = firebaseUser.uid,
            email = firebaseUser.email,
            name = firebaseUser.displayName
        )

    }

    fun signInWithGoogle(): User {
        val firebaseUser = authManager.getCurrentUser()
            ?: throw Exception("Utilisateur non connecté")

        return User(
            id = firebaseUser.uid,
            email = firebaseUser.email,
            name = firebaseUser.displayName
        )
    }

    fun logOut() {
        authManager.signOut()
    }

    fun getCurrentUser(): User? {

        val currentUser = firebaseAuth.currentUser ?: return null
        return User(
            id = currentUser.uid,
            email = currentUser.email,
            name = currentUser.displayName
        )
    }

    /**
     * Envoie un email de réinitialisation de mot de passe à l'utilisateur.
     *
     * @param email L'adresse email de l'utilisateur qui souhaite réinitialiser son mot de passe
     * @throws Exception Si l'email n'est pas valide ou si l'envoi échoue
     */
    suspend fun sendPasswordResetEmail(email: String) {
        try {
            firebaseAuth.sendPasswordResetEmail(email).await()
        } catch (e: Exception) {
            throw Exception("Impossible d'envoyer l'email de réinitialisation: ${e.message}")
        }
    }

    /**
     * Vérifie si un email est associé à un compte existant.
     * Utile pour valider avant d'envoyer l'email de réinitialisation.
     *
     * @param email L'adresse email à vérifier
     * @return true si l'email existe, false sinon
     */
    suspend fun checkIfEmailExists(email: String): Boolean {
        return try {
            val methods = firebaseAuth.fetchSignInMethodsForEmail(email).await()
            methods.signInMethods?.isNotEmpty() == true
        } catch (e: Exception) {
            false
        }
    }


}