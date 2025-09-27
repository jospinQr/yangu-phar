package org.megamind.yanguphar.ui.screen.auth

import androidx.activity.ComponentActivity
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.megamind.yanguphar.R
import org.megamind.yanguphar.data.service.AuthManager
import org.megamind.yanguphar.domain.model.User
import org.megamind.yanguphar.domain.repository.AuthRepository
import org.megamind.yanguphar.utils.Result
import org.megamind.yanguphar.utils.UtilsFonctions

/**
 * ViewModel pour l'écran de connexion.
 *
 * Ce ViewModel gère l'état et la logique de l'authentification utilisateur, y compris :
 * - La gestion de la saisie de l'email et du mot de passe.
 * - La validation des informations d'identification de l'utilisateur.
 * - L'exécution des opérations de connexion avec email/mot de passe et Google.
 * - La gestion de la fonctionnalité de réinitialisation du mot de passe.
 * - L'exposition de l'état de l'interface utilisateur et des événements à l'écran composable.
 *
 * @property authRepository Le dépôt pour les opérations de données liées à l'authentification.
 * @property authManager Le gestionnaire pour la connexion Google.
 */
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
    val uiEvent: SharedFlow<SignInEvent> = _uiEvent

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
            it.copy(email = email, isEmailError = !UtilsFonctions.isValidEmail(email))
        }
    }

    fun onPasswordChange(password: String) {
        _uiState.update {
            it.copy(password = password, isPasswordError = !password.isNotEmpty())
        }
    }

    fun signIn() {

        val email = uiState.value.email
        val password = uiState.value.password

        if (!UtilsFonctions.isValidEmail(email)) {
            _uiState.update {
                it.copy(isEmailError = true)
            }
            return
        }

        if (password.isEmpty()) {
            _uiState.update {
                it.copy(isPasswordError = true)

            }
            return
        }

        viewModelScope.launch {
            authRepository.signIn(email, password).collect { result ->

                when (result) {


                    is Result.Loading -> {
                        _uiState.update {
                            it.copy(isSigningIn = true)
                        }
                    }

                    is Result.Success -> {
                        _uiState.update {
                            it.copy(isSigningIn = false)
                        }
                        _uiEvent.emit(SignInEvent.navigateToHome)
                    }

                    is Result.Error -> {
                        _uiState.update {
                            it.copy(isSigningIn = false)
                        }
                        _uiEvent.emit(SignInEvent.showErrorBar(result.e?.message ?: "Unknown error"))
                    }


                }
            }
        }


    }

    fun signInWithGoogle(activity: ComponentActivity) {
        _uiState.update {
            it.copy(isSigningIn = true)
        }

        authManager.signInWithGoogle(
            activity = activity,
            onSuccess = { firebaseUser ->
                viewModelScope.launch {
                    _uiState.update {
                        it.copy(isSigningInWithGoole = false)
                    }
                    _uiEvent.emit(SignInEvent.navigateToHome)
                }
            },
            onError = { error ->
                viewModelScope.launch {
                    _uiState.update {
                        it.copy(isSigningInWithGoole = false)
                    }
                    _uiEvent.emit(SignInEvent.showErrorBar(error))
                }
            }
        )
    }


    fun sendPasswordResetEmail() {
        val email = uiState.value.email

        viewModelScope.launch {

            authRepository.sendPasswordResetEmail(email).collect {
                when (it) {
                    is Result.Loading -> {
                        _uiState.update { signInUiState ->
                            signInUiState.copy(isSendingPasswordResetEmail = true)
                        }
                    }

                    is Result.Success -> {
                        _uiState.update { signInUiState ->
                            signInUiState.copy(isSendingPasswordResetEmail = false)
                        }
                        _uiEvent.emit(SignInEvent.showSuccesBar(R.string.email_success_send))
                    }

                    is Result.Error -> {
                        _uiState.update { signInUiState ->
                            signInUiState.copy(isSendingPasswordResetEmail = false)
                        }
                        _uiEvent.emit(SignInEvent.showErrorBar(it.e?.message ?: "Unknown error"))
                    }

                }
            }
        }

    }


    fun showPasswordResetDialog() {
        _uiState.update {
            it.copy(isSendingPasswordResetDialogShown = true)
        }
    }

    fun dismissPasswordResetDialog() {
        _uiState.update {
            it.copy(isSendingPasswordResetDialogShown = false)
        }
    }

    fun onPasswordVisibilityChange() {
        _uiState.update {
            it.copy(isPasswordShown = !it.isPasswordShown)
        }
    }


}


data class SignInUiState(
    val email: String = "",
    val password: String = "",

    val isSigningIn: Boolean = false,
    val isSigningInWithGoole: Boolean = false,
    val isSendingPasswordResetEmail: Boolean = false,
    val isSendingPasswordResetDialogShown: Boolean = false,


    val error: String? = null,
    val isPasswordShown: Boolean = false,

    val isEmailError: Boolean = false,
    val isPasswordError: Boolean = false,

    )

sealed class SignInEvent {

    data class showSuccesBar(val message: Int) : SignInEvent()
    data class showErrorBar(val message: String) : SignInEvent()
    object navigateToHome : SignInEvent()
    object navigateToSignUp : SignInEvent()

}

