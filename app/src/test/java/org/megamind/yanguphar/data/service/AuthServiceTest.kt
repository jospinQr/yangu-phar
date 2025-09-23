package org.megamind.yanguphar.data.service

import com.google.android.gms.tasks.Tasks.await
import com.google.firebase.auth.AuthResult
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import io.mockk.coEvery
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.test.runTest
import org.junit.Test
import kotlin.test.assertEquals

@OptIn(ExperimentalCoroutinesApi::class)
class AuthServiceTest {

    private val firebaseAuth: FirebaseAuth = mockk()
    private val mockResult: AuthResult = mockk()
    private val mockUser: FirebaseUser = mockk()
    private val authService = AuthService(firebaseAuth)

    @Test
    fun `signIn with valid credentials`() = runTest {
        // Arrange
        coEvery { firebaseAuth.signInWithEmailAndPassword("test@mail.com", "123456") } returns mockk {
            coEvery { await() } returns mockResult
        }
        every { mockResult.user } returns mockUser
        every { mockUser.uid } returns "fakeUid123"

        // Act
        val result = authService.signIn("test@mail.com", "123456")

        // Assert
        assertEquals("fakeUid123", result.id)
    }
}
