package com.app.bhangarwale

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ProvidedValue
import androidx.compose.runtime.key

// Same set-up as the customer app: each platform tells Compose Resources
// which language to use. null = the browser's / computer's own language.
expect object LocalAppLocale {
    @Composable infix fun provides(value: String?): ProvidedValue<*>
}

@Composable
fun AppEnvironment(locale: String?, content: @Composable () -> Unit) {
    CompositionLocalProvider(LocalAppLocale provides locale) {
        key(locale) {   // language changes → whole UI is rebuilt with the new strings
            content()
        }
    }
}
