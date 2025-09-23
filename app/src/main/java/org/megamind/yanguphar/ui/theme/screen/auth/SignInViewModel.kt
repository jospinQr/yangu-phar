package org.megamind.yanguphar.ui.theme.screen.auth

import androidx.activity.ComponentActivity
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.IntentSenderRequest
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseUser
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.megamind.yanguphar.data.service.AuthManager
import org.megamind.yanguphar.domain.model.User
import org.megamind.yanguphar.domain.repository.AuthRepository
import org.megamind.yanguphar.utils.Result

class SignInViewModel(
    private val authRepository: AuthRepository,
    private val authManager: AuthManager
) : ViewModel() {


    val currentUser: StateFlow<Result<User?>> = authRepository
        .getCurrentUser
        .stateIn(
            started = SharingStarted.WhileSubscribed(5000),
            scope = viewModelScope,
            initialValue = Result.Success(null),
        )

    private val _uiState = MutableStateFlow(SignInUiState())
    val uiState: StateFlow<SignInUiState> = _uiState.asStateFlow()

    private val _uiEvent = MutableSharedFlow<SignInEvent>()
    val uiEvent: MutableSharedFlow<SignInEvent> = _uiEvent
    
    init {
        // Vérifier que l'AuthManager est bien injecté
        if (authManager == null) {
            viewModelScope.launch {
                _uiEvent.emit(SignInEvent.showErrorBar("AuthManager non initialisé"))
            }
        }
    }

    fun onEmailChange(email: String) {
        _uiState.update {
            it.copy(email = email)
        }
    }

    fun onPasswordChange(password: String) {
        _uiState.update {
            it.copy(password = password)
        }
    }

    fun signIn() {
        val email = uiState.value.email
        val password = uiState.value.password


        viewModelScope.launch {
            authRepository.signIn(email, password).collect { result ->

                when (result) {


                    is Result.Loading -> {
                        _uiState.update {
                            it.copy(isLoading = true)
                        }
                    }

                    is Result.Success -> {
                        _uiEvent.emit(SignInEvent.navigateToHome)
                    }

                    is Result.Error -> {
                        _uiEvent.emit(SignInEvent.showErrorBar(result.e?.message!!))
                    }


                }
            }
        }


    }


    fun signInWithGoogle(activity: ComponentActivity) {
        _uiState.update {
            it.copy(isLoading = true)
        }
        
        authManager.signInWithGoogle(
            activity = activity,
            onSuccess = { firebaseUser ->
                viewModelScope.launch {
                    _uiState.update {
                        it.copy(isLoading = false)
                    }
                    _uiEvent.emit(SignInEvent.navigateToHome)
                }
            },
            onError = { error ->
                viewModelScope.launch {
                    _uiState.update {
                        it.copy(isLoading = false)
                    }
                    _uiEvent.emit(SignInEvent.showErrorBar(error))
                }
            }
        )
    }


}


data class SignInUiState(
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val error: String? = null,
)

sealed class SignInEvent {

    object showSuccesBar : SignInEvent()
    data class showErrorBar(val message: String) : SignInEvent()
    object navigateToHome : SignInEvent()
    object navigateToSignUp : SignInEvent()
    object navigateToForgotPassword : SignInEvent()

}

