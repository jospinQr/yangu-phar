package org.megamind.yanguphar.ui.component


import androidx.compose.animation.*
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp


@Composable
fun CustomTopSnackbar(
    modifier: Modifier,
    isVisible: Boolean,
    message: String,
    icon: ImageVector = Icons.Default.Check,
    iconBackGroundColor: Color = MaterialTheme.colorScheme.tertiary,

    ) {

    // Snackbar personnalisé avec animation
    AnimatedVisibility(
        visible = isVisible,
        enter = slideInHorizontally(animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy)), // Apparaît depuis le haut
        exit = fadeOut(tween(durationMillis = 800)),// Disparaît vers le haut
        modifier = modifier

            .padding(16.dp)
    ) {
        Surface(
            modifier = modifier,
            color = Color.DarkGray,
            shape = MaterialTheme.shapes.medium,
            shadowElevation = 8.dp,

            ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(24.dp)
                        .background(
                            color = iconBackGroundColor,
                            shape = MaterialTheme.shapes.large
                        )


                ) {
                    Icon(

                        imageVector = icon,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.background
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = message,
                    color = Color.LightGray,
                    modifier = Modifier.weight(1f),
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.Bold
                )

            }
        }
    }

}