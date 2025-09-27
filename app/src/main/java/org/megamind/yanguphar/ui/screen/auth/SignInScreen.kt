package org.megamind.yanguphar.ui.screen.auth

import android.content.Context
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.window.core.layout.WindowSizeClass
import androidx.window.core.layout.WindowWidthSizeClass
import org.koin.androidx.compose.koinViewModel
import org.megamind.yanguphar.ui.theme.YanguPharTheme
import org.megamind.yanguphar.ui.component.AuthTextField
import org.megamind.yanguphar.ui.component.CustomerButton
import org.megamind.yanguphar.ui.component.CustomerTextButton
import org.megamind.yanguphar.ui.component.PharmacyLogo
import org.megamind.yanguphar.ui.screen.splash.AnimatedTextByLetter
import org.megamind.yanguphar.R
import org.megamind.yanguphar.ui.component.LoadinDialog
import org.megamind.yanguphar.ui.component.QuestionDialog

/**
 * Fonction composable pour l'écran de connexion.
 *
 * Cette fonction affiche l'interface utilisateur pour l'authentification de l'utilisateur,
 * permettant aux utilisateurs de se connecter avec leur email et mot de passe ou via Google Sign-In.
 * Elle gère les mises à jour de l'état de l'interface utilisateur, les interactions de l'utilisateur
 * et la navigation en fonction des résultats de l'authentification.
 *
 * @param modifier [Modifier] optionnel pour le thème et la mise en page.
 * @param viewModel Le [SignInViewModel] responsable de la gestion de l'état et de la logique de l'écran.
 *                  Par défaut, une instance injectée par Koin.
 * @param navigateToHome Une fonction lambda à appeler lorsque l'utilisateur se connecte avec succès,
 *                       déclenchant la navigation vers l'écran d'accueil.
 * @param windowSizeClass Fournit des informations sur la taille de la fenêtre, utilisées pour les mises en page adaptatives.
 */
@Composable
fun SignInScreen(
    modifier: Modifier = Modifier,
    viewModel: SignInViewModel = koinViewModel(),
    navigateToHome: () -> Unit,
    windowSizeClass: WindowSizeClass,

    ) {

    val uiState by viewModel.uiState.collectAsState()
    val context = LocalContext.current


    SignInEventHandler(
        viewModel = viewModel,
        context = context,
        navigateToHome = navigateToHome
    )


    SignInScreenContent(
        uiState = uiState,
        onEmailChange = { viewModel.onEmailChange(it) },
        onPasswordChange = { viewModel.onPasswordChange(it) },
        onSignIn = { viewModel.signIn() },
        onSignInWithGoogle = {
            val activity = context as? ComponentActivity
            if (activity != null) {
                viewModel.signInWithGoogle(activity)
            }
        },
        onPasswordVisibilityChange = { viewModel.onPasswordVisibilityChange() },
        windowSizeClass = windowSizeClass,
        sendPasswordResetMail = { viewModel.sendPasswordResetEmail() },
        onSendingPasswordResetClick = { viewModel.showPasswordResetDialog() },
        onSendingPasswordResetDismiss = { viewModel.dismissPasswordResetDialog() }
    )

}

@Composable
fun SignInScreenContent(
    uiState: SignInUiState,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onSignIn: () -> Unit,
    onSignInWithGoogle: () -> Unit,
    onPasswordVisibilityChange: () -> Unit,
    windowSizeClass: WindowSizeClass,
    sendPasswordResetMail: () -> Unit,
    onSendingPasswordResetClick: () -> Unit,
    onSendingPasswordResetDismiss: () -> Unit
) {
    val isCompact = windowSizeClass.windowWidthSizeClass == WindowWidthSizeClass.COMPACT

    Scaffold { innerPadding ->
        AdaptiveSignInLayout(
            modifier = Modifier.padding(innerPadding),
            isCompact = isCompact,
            uiState = uiState,
            onEmailChange = onEmailChange,
            onPasswordChange = onPasswordChange,
            onSignIn = onSignIn,
            onSignInWithGoogle = onSignInWithGoogle,
            onPasswordVisibilityChange = onPasswordVisibilityChange,
            sendPasswordResetMail = sendPasswordResetMail,
            onSendingPasswordResetClick = onSendingPasswordResetClick,
            onSendingPasswordResetDismiss = onSendingPasswordResetDismiss


        )
    }


    if (uiState.isSendingPasswordResetDialogShown) {
        QuestionDialog(
            title = "Confirmatio",
            message = "Voulez vous envoyer un email de réinitialisation de mot de passe à ${uiState.email}?",
            onDismiss = { onSendingPasswordResetDismiss() },
            onConfirm = {
                onSendingPasswordResetDismiss()
                sendPasswordResetMail()
            },
            confirmText = "Oui",
            dismissText = "Non",
            dismissOnClickOutside = false
        )
    }
}

@Composable
private fun AdaptiveSignInLayout(
    modifier: Modifier = Modifier,
    isCompact: Boolean,
    uiState: SignInUiState,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onSignIn: () -> Unit,
    onSignInWithGoogle: () -> Unit,
    onPasswordVisibilityChange: () -> Unit,
    sendPasswordResetMail: () -> Unit,
    onSendingPasswordResetClick: () -> Unit,
    onSendingPasswordResetDismiss: () -> Unit
) {
    if (isCompact) {
        Column(
            modifier = modifier

                .fillMaxSize()
                .padding(horizontal = 16.dp)
                .imePadding()
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,

            ) {
            SignInContent(
                uiState = uiState,
                onEmailChange = onEmailChange,
                onPasswordChange = onPasswordChange,
                onSignIn = onSignIn,
                onSignInWithGoogle = onSignInWithGoogle,
                onPasswordVisibilityChange = onPasswordVisibilityChange,
                showLogoAbove = true,
                onSendingPasswordResetClick = onSendingPasswordResetClick,

                )
        }
    } else {
        Row(
            modifier = modifier
                .fillMaxSize()
                .padding(horizontal = 32.dp)
                .imePadding(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            LogoSection(modifier = Modifier.weight(1f))

            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
            ) {
                SignInContent(
                    uiState = uiState,
                    onEmailChange = onEmailChange,
                    onPasswordChange = onPasswordChange,
                    onSignIn = onSignIn,
                    onSignInWithGoogle = onSignInWithGoogle,
                    onPasswordVisibilityChange = onPasswordVisibilityChange,
                    showLogoAbove = false,

                    onSendingPasswordResetClick = onSendingPasswordResetClick,

                    )
            }
        }
    }
}

@Composable
private fun SignInContent(
    uiState: SignInUiState,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onSignIn: () -> Unit,
    onSignInWithGoogle: () -> Unit,
    onPasswordVisibilityChange: () -> Unit,
    showLogoAbove: Boolean,
    onSendingPasswordResetClick: () -> Unit,

    ) {
    if (showLogoAbove) {
        LogoSection()
    }

    AuthTextField(
        value = uiState.email,
        onValueChange = onEmailChange,
        label = stringResource(R.string.email),
        modifier = Modifier.fillMaxWidth(),
        isError = uiState.isEmailError,
        supportText = stringResource(R.string.invalid_email)
    )

    Spacer(modifier = Modifier.height(4.dp))

    AuthTextField(
        value = uiState.password,

        onValueChange = onPasswordChange,
        label = stringResource(R.string.password),
        modifier = Modifier.fillMaxWidth(),
        visualTransformation = if (uiState.isPasswordShown) VisualTransformation.None else PasswordVisualTransformation(),
        trailingIcon = {
            PasswordVisibilityIcon(
                isPasswordShown = uiState.isPasswordShown,
                onPasswordVisibilityChange = onPasswordVisibilityChange
            )
        },
        isError = uiState.isPasswordError,
        supportText = stringResource(R.string.invalid_password)
    )

    ForgotPasswordSection(
        askForSendPasswordResetMail = onSendingPasswordResetClick
    )

    SignInButtonsSection(
        uiState = uiState,
        onSignIn = onSignIn,
        onSignInWithGoogle = onSignInWithGoogle
    )

    if (uiState.isSendingPasswordResetEmail) {
        LoadinDialog(text = stringResource(R.string.sending_password_reset_email))
    }
}

@Composable
private fun PasswordVisibilityIcon(
    isPasswordShown: Boolean,
    onPasswordVisibilityChange: () -> Unit
) {
    AnimatedContent(targetState = isPasswordShown) { passwordShown ->
        Icon(
            imageVector = if (passwordShown) Icons.Default.VisibilityOff else Icons.Default.Visibility,
            contentDescription = "Password visibility",
            tint = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier
                .clip(RoundedCornerShape(100))
                .clickable { onPasswordVisibilityChange() }
        )
    }
}

@Composable
private fun ForgotPasswordSection(askForSendPasswordResetMail: () -> Unit) {
    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.CenterEnd) {
        CustomerTextButton(
            onClick = {
                askForSendPasswordResetMail()
            },
            containerColor = MaterialTheme.colorScheme.background
        ) {
            Text(
                text = stringResource(R.string.forgot_password),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.primary,
            )
        }
    }
}

@Composable
private fun SignInButtonsSection(
    uiState: SignInUiState,
    onSignIn: () -> Unit,
    onSignInWithGoogle: () -> Unit
) {
    CustomerButton(
        modifier = Modifier.fillMaxWidth(),
        onClick = onSignIn,
        contentColor = MaterialTheme.colorScheme.background
    ) {
        SignInButtonContent(
            isLoading = uiState.isSigningIn,
            loadingText = stringResource(R.string.connecting),
            normalText = stringResource(R.string.login),
            showProgressAtEnd = uiState.isSigningIn
        )
    }

    Spacer(modifier = Modifier.height(16.dp))

    CustomerButton(
        modifier = Modifier.fillMaxWidth(),
        onClick = onSignInWithGoogle,
        contenairColor = MaterialTheme.colorScheme.background,
        contentColor = MaterialTheme.colorScheme.primary
    ) {
        SignInButtonContent(
            isLoading = uiState.isSigningInWithGoole,
            loadingText = stringResource(R.string.connecting),
            normalText = stringResource(R.string.login_with_google),
            showProgressAtEnd = uiState.isSigningInWithGoole,
            painter = painterResource(R.drawable.googleicon)
        )
    }
}


@Composable
fun LogoSection(modifier: Modifier = Modifier) {
    Column(modifier = modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        PharmacyLogo()
        Spacer(modifier = Modifier.height(16.dp))
        AnimatedTextByLetter(
            text = stringResource(R.string.app_name),
            startAnimation = true
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            stringResource(R.string.auth_label),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.outline
        )
    }

}

@Composable
private fun SignInButtonContent(
    isLoading: Boolean,
    loadingText: String,
    normalText: String,
    showProgressAtEnd: Boolean = false,
    painter: Painter? = null

) {
    if (isLoading) {
        Row(verticalAlignment = Alignment.CenterVertically) {

            Text(text = loadingText)
            Spacer(Modifier.width(16.dp))
            if (showProgressAtEnd) {
                Spacer(modifier = Modifier.width(8.dp))
                CircularProgressIndicator(
                    color = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier.size(16.dp)
                )
            }


        }
    } else {
        Text(text = normalText)
        Spacer(Modifier.width(12.dp))

        if (painter != null) {
            Image(
                modifier = Modifier.size(26.dp),
                painter = painter,
                contentScale = ContentScale.Crop,
                contentDescription = null,
            )
        }
    }
}


// Composable séparé pour gérer les événements - Plus stable avec Live Edit
@Composable
private fun SignInEventHandler(
    viewModel: SignInViewModel,
    context: Context,
    navigateToHome: () -> Unit
) {
    LaunchedEffect(Unit) {
        viewModel.uiEvent.collect { event ->
            when (event) {
                is SignInEvent.showSuccesBar -> {
                    Toast.makeText(context, event.message, Toast.LENGTH_SHORT).show()
                }

                is SignInEvent.showErrorBar -> {
                    Toast.makeText(context, event.message, Toast.LENGTH_SHORT).show()
                }

                is SignInEvent.navigateToHome -> {
                    navigateToHome()
                }

                is SignInEvent.navigateToSignUp -> {
                    // Handle navigation to sign up
                }

                else -> {
                    // Handle other events
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LoginScreePreview() {


    YanguPharTheme {

        SignInScreen(
            navigateToHome = {},
            windowSizeClass = currentWindowAdaptiveInfo().windowSizeClass
        )

    }
}