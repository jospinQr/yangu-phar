package org.megamind.yanguphar.ui.screen.auth

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun SignUpScreen (){

    SignUpScreenContent()
}

@Composable
fun SignUpScreenContent() {


    Scaffold { innerPadding ->

        Box(Modifier.padding(innerPadding)) {

            Text("SignUp")




        }

    }
}
