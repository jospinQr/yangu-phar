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

    suspend fun signInWithGoogle(): User {
        val firebaseUser = authManager.getCurrentUser()
            ?: throw Exception("Utilisateur non connecté")
        
        return User(
            id = firebaseUser.uid,
            email = firebaseUser.email,
            name = firebaseUser.displayName
        )
    }

    suspend fun logOut() {
        authManager.signOut()
    }

    suspend fun getCurrentUser(): User? {

        val currentUser = firebaseAuth.currentUser ?: return null
        return User(
            id = currentUser.uid,
            email = currentUser.email,
            name = currentUser.displayName
        )
    }


}