package com.app.bhangarwale

import adminpanel.shared.generated.resources.Res
import adminpanel.shared.generated.resources.please_wait
import org.jetbrains.compose.resources.stringResource
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.constraintlayout.compose.ConstraintLayout

@Preview
@Composable
fun showProgressBarDialog(onDismissRequest: () -> Unit) {
    Dialog(
        onDismissRequest,
        DialogProperties(dismissOnBackPress = false, dismissOnClickOutside = false)
    ) {
        ConstraintLayout(
            modifier = Modifier
                .clip(RoundedCornerShape(16.dp))
                .background(MaterialTheme.colorScheme.background)
                .padding(24.dp)
        ) {
            val (pleaseWaitText, progressBar) = createRefs()
            CircularProgressIndicator(modifier = Modifier.constrainAs(progressBar) {
                top.linkTo(parent.top)
                start.linkTo(parent.start)
                end.linkTo(progressBar.start)
            })
            Text(stringResource(Res.string.please_wait), modifier = Modifier.constrainAs(pleaseWaitText) {
                top.linkTo(progressBar.top)
                start.linkTo(progressBar.end, margin = 12.dp)
                end.linkTo(parent.end)
                bottom.linkTo(progressBar.bottom)
            })
        }
    }
}