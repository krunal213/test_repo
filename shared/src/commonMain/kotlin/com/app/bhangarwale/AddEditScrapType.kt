package com.app.bhangarwale

import adminpanel.shared.generated.resources.Res
import adminpanel.shared.generated.resources.action_submit
import adminpanel.shared.generated.resources.add_scrap_title
import adminpanel.shared.generated.resources.label_price
import adminpanel.shared.generated.resources.label_type
import adminpanel.shared.generated.resources.type_example
import adminpanel.shared.generated.resources.unit_one_kg
import org.jetbrains.compose.resources.stringResource
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.InputTransformation
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.maxLength
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.text.input.then
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight.Companion.W600
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension

@Composable
@Preview
fun AddEditScrapType() {
    MaterialTheme {
        ConstraintLayout(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .imePadding()
                .verticalScroll(rememberScrollState())
        ) {
            val (
                textTitle,
                outLineTextFieldType,
                outLineTextFieldPrice,
                buttonSubmit
            ) = createRefs()
            Text(
                stringResource(Res.string.add_scrap_title),
                style = TextStyle(fontSize = 36.sp, fontWeight = W600),
                modifier = Modifier.constrainAs(textTitle) {
                    top.linkTo(parent.top, margin = 36.dp)
                    centerHorizontallyTo(parent)
                })
            OutlinedTextField(
                state = rememberTextFieldState(),
                label = { Text(stringResource(Res.string.label_type)) },
                supportingText = { Text(stringResource(Res.string.type_example)) },
                lineLimits = TextFieldLineLimits.SingleLine,
                modifier = Modifier.constrainAs(outLineTextFieldType) {
                    top.linkTo(textTitle.bottom, margin = 16.dp)
                    centerHorizontallyTo(parent)
                },
                inputTransformation = InputTransformation.maxLength(24)
            )
            OutlinedTextField(
                state = rememberTextFieldState(),
                label = { Text(stringResource(Res.string.label_price)) },
                suffix = { Text(stringResource(Res.string.unit_one_kg)) },
                lineLimits = TextFieldLineLimits.SingleLine,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number
                ),
                inputTransformation = InputTransformation.maxLength(3).then {
                    if (!asCharSequence().all { it in '0'..'9' }) {
                        revertAllChanges()
                    }
                },
                modifier = Modifier.constrainAs(outLineTextFieldPrice) {
                    top.linkTo(outLineTextFieldType.bottom, margin = 16.dp)
                    centerHorizontallyTo(parent)
                }
            )
            Button(
                onClick = { },
                shape = RoundedCornerShape(4.dp),
                modifier = Modifier.padding(bottom = 36.dp).constrainAs(buttonSubmit) {
                    top.linkTo(outLineTextFieldPrice.bottom, margin = 28.dp)
                    start.linkTo(outLineTextFieldPrice.start)
                    end.linkTo(outLineTextFieldPrice.end)
                    width = Dimension.fillToConstraints
                }
            ) {
                Text(stringResource(Res.string.action_submit))
            }
        }
    }
}