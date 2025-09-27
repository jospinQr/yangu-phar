package org.megamind.yanguphar.ui.screen.splash

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import org.megamind.yanguphar.ui.component.PharmacyLogo
import org.megamind.yanguphar.R

@Composable
fun SplashScreen(modifier: Modifier, navigaToLogin: () -> Unit = {}) {

    LaunchedEffect(key1 = Unit) {
        delay(3000)
        navigaToLogin()
    }

    SplashScreenContent()


}

@Composable
fun SplashScreenContent() {


    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {

        PharmacyLogo()
        AnimatedTextByLetter(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 26.dp),
            text = stringResource(R.string.app_name),
            startAnimation = true
        )


    }

}


@Preview(showBackground = true)
@Composable
fun SplashScreenPreview() {


    MaterialTheme {
        SplashScreen(modifier = Modifier)
    }

}
