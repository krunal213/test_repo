package com.app.bhangarwale

import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.window.ComposeViewport
import androidx.navigation.ExperimentalBrowserHistoryApi
import androidx.navigation.bindToBrowserNavigation
import kotlinx.browser.document

@OptIn(ExperimentalComposeUiApi::class, ExperimentalBrowserHistoryApi::class)
fun main() {
    document.body?.let {
        ComposeViewport(it) {
            App(onNavHostReady = { it.bindToBrowserNavigation() })
        }
    }
}