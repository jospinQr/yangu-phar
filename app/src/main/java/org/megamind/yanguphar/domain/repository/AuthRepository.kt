package org.megamind.yanguphar.domain.repository

import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthInvalidUserException
import kotlinx.coroutines.flow.Flow
import org.megamind.yanguphar.data.service.AuthService
import org.megamind.yanguphar.domain.model.User
import org.megamind.yanguphar.utils.Result

interface AuthRepository {

    suspend fun signIn(email: String, password: String): Flow<Result<User>>

    suspend fun signUp(email: String, password: String): Flow<Result<User>>

    suspend fun signInWithGoogle(): Flow<Result<User>>

    suspend fun loggOut(): Flow<Result<Unit>>

    val getCurrentUser: Flow<Result<User?>>

    suspend fun sendPasswordResetEmail(email: String): Flow<Result<Unit>>

    suspend fun checkIfEmailExists(email: String): Flow<Result<Boolean>>


}


