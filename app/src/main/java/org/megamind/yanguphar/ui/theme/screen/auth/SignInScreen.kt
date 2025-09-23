package org.megamind.yanguphar.ui.theme.screen.auth

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.androidx.compose.koinViewModel
import org.megamind.yanguphar.ui.theme.component.AuthTextField
import androidx.activity.ComponentActivity


@Composable
fun SignInScreen(
    modifier: Modifier = Modifier,
    viewModel: SignInViewModel = koinViewModel(),
    navigateToHome: () -> Unit
) {

    val uiState = viewModel.uiState.collectAsStateWithLifecycle()

    val context = LocalContext.current



    //collecte des evenements
    LaunchedEffect(key1 = viewModel) {

        viewModel.uiEvent.collect { event ->
            when (event) {
                is SignInEvent.showSuccesBar -> {}
                is SignInEvent.showErrorBar -> {

                    Toast.makeText(context, event.message, Toast.LENGTH_SHORT).show()
                }

                is SignInEvent.navigateToHome -> {
                    navigateToHome()
                }

                is SignInEvent.navigateToSignUp -> {}
                is SignInEvent.navigateToForgotPassword -> {}
            }

        }
    }


    SignInScreenContent(
        uiState = uiState.value,
        onEmailChange = { viewModel.onEmailChange(it) },
        onPasswordChange = { viewModel.onPasswordChange(it) },
        onSignIn = { viewModel.signIn() },
        onSignInWithGoogle = { 
            val activity = context as? ComponentActivity
            if (activity != null) {
                viewModel.signInWithGoogle(activity)
            }
        }
    )

}

@Composable
fun SignInScreenContent(
    uiState: SignInUiState,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onSignIn: () -> Unit,
    onSignInWithGoogle: () -> Unit
) {


    Scaffold() { innerPadding ->

        Column(
            Modifier
                .fillMaxSize()
                .padding(innerPadding),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {


            AuthTextField(
                value = uiState.email,
                onValueChange = onEmailChange,
                label = "Email",

                )
            Spacer(modifier = Modifier.height(16.dp))
            AuthTextField(
                value = uiState.password,
                onValueChange = onPasswordChange,
                label = "Password",

                )
            Spacer(modifier = Modifier.height(16.dp))
            
            Button(
                onClick = onSignIn,
                enabled = !uiState.isLoading
            ) {
                if (uiState.isLoading) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        CircularProgressIndicator(
                            modifier = Modifier
                                .width(16.dp)
                                .height(16.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = "Connexion...")
                    }
                } else {
                    Text(text = "Se connecter")
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Button(
                onClick = onSignInWithGoogle,
                enabled = !uiState.isLoading
            ) {
                if (uiState.isLoading) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        CircularProgressIndicator(
                            modifier = Modifier
                                .width(16.dp)
                                .height(16.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = "Connexion...")
                    }
                } else {
                    Text(text = "Se connecter avec Google")
                }
            }


        }

    }


}