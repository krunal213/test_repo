package com.app.bhangarwale

import adminpanel.shared.generated.resources.Res
import adminpanel.shared.generated.resources.ic_bhangarwale
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import org.jetbrains.compose.resources.painterResource

/**
 * Splash: the Bhangarwale logo centred on the page colour.
 * Same as the customer app's splash (start destination of the NavHost).
 */
@Composable
fun Splash(
    modifier: Modifier = Modifier,
    onFinished: () -> Unit = {}
) {
    // Runs once when the splash appears.
    // Later: replace the delay with real work (check login), then call onFinished().
    LaunchedEffect(Unit) {
        delay(800)
        onFinished()
    }

    BhangarwaleTheme {
        Box(
            contentAlignment = Alignment.Center,
            modifier = modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
        ) {
            Image(
                painter = painterResource(Res.drawable.ic_bhangarwale),
                contentDescription = "The Bhangarwale",
                modifier = Modifier.size(180.dp)
            )
        }
    }
}
