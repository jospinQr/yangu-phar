package org.megamind.yanguphar.data.repositoryImpl

import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthInvalidUserException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import org.megamind.yanguphar.data.service.AuthService
import org.megamind.yanguphar.domain.model.User
import org.megamind.yanguphar.domain.repository.AuthRepository
import org.megamind.yanguphar.utils.Result


class AuthRepositoryImp(private val authService: AuthService) : AuthRepository {


    override val getCurrentUser: Flow<Result<User?>>
        get() = flow {

            emit(Result.Loading)
            try {
                val user = authService.getCurrentUser()
                emit(Result.Success(user))
            } catch (e: Exception) {
                emit(Result.Error(e))
            }
        }

    override suspend fun signIn(
        email: String,
        password: String
    ): Flow<Result<User>> = flow {

        emit(Result.Loading)
        try {
            val user = authService.signIn(email, password)
            emit(Result.Success(user))
        } catch (e: FirebaseAuthInvalidUserException) {
            emit(Result.Error(Exception("Utilisateur introuvable")))
        } catch (e: FirebaseAuthInvalidCredentialsException) {
            emit(Result.Error(Exception("Email ou mot de passe invalide")))
        } catch (e: Exception) {
            emit(Result.Error(e))
        }


    }

    override suspend fun signUp(
        email: String,
        password: String
    ): Flow<Result<User>> = flow {

        emit(Result.Loading)
        try {
            val user = authService.signUp(email, password)
            emit(Result.Success(user))
        } catch (e: FirebaseAuthInvalidUserException) {
            emit(Result.Error(Exception("Utilisateur introuvable")))
        } catch (e: FirebaseAuthInvalidCredentialsException) {
            emit(Result.Error(Exception("Email ou mot de passe invalide")))
        } catch (e: Exception) {
            emit(Result.Error(e))
        }

    }

    override suspend fun signInWithGoogle(): Flow<Result<User>> = flow {
        emit(Result.Loading)
        try {
            val user = authService.signInWithGoogle()
            emit(Result.Success(user))
        } catch (e: Exception) {
            emit(Result.Error(e))
        }
    }

    override suspend fun loggOut(): Flow<Result<Unit>> = flow {
        emit(Result.Loading)
        try {
            authService.logOut()
            emit(Result.Success(Unit))
        } catch (e: Exception) {
            emit(Result.Error(e))
        }
    }

    override suspend fun sendPasswordResetEmail(email: String): Flow<Result<Unit>> = flow {
        emit(Result.Loading)
        try {
            authService.sendPasswordResetEmail(email)
            emit(Result.Success(Unit))
        } catch (e: Exception) {
            emit(Result.Error(e))
        }

    }

    override suspend fun checkIfEmailExists(email: String): Flow<Result<Boolean>> = flow {

        emit(Result.Loading)
        try {
            val exists = authService.checkIfEmailExists(email)
            emit(Result.Success(exists))
        } catch (e: Exception) {
            emit(Result.Error(e))
        }


    }


}