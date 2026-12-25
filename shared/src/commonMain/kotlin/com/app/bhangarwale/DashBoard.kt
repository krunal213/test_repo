package com.app.bhangarwale

import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfoV2
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.window.core.layout.WindowSizeClass

@Preview
@Composable
fun DashBoard(){
    val windowSizeClass = currentWindowAdaptiveInfoV2().windowSizeClass
    Text("Expanded: ${windowSizeClass.isWidthAtLeastBreakpoint(WindowSizeClass.WIDTH_DP_EXPANDED_LOWER_BOUND)}")

}