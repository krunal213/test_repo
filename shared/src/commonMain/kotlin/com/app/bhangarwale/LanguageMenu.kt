package com.app.bhangarwale

import adminpanel.shared.generated.resources.Res
import adminpanel.shared.generated.resources.cd_change_language
import adminpanel.shared.generated.resources.language_name
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.outlined.Translate
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import org.jetbrains.compose.resources.stringResource

/**
 * Language switch, same as the customer app: small text button
 * (current language) with a dropdown menu right below it.
 * onLanguageChange gets "en", "hi" or "mr".
 */
@Composable
fun LanguageMenuButton(
    onLanguageChange: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    var isExpand by remember { mutableStateOf(false) }
    // Box = anchor, so the DropdownMenu opens right below the button
    Box(modifier) {
        TextButton(
            onClick = { isExpand = !isExpand },
            contentPadding = ButtonDefaults.TextButtonWithIconContentPadding
        ) {
            Icon(
                imageVector = Icons.Outlined.Translate,
                contentDescription = null,
                modifier = Modifier.size(ButtonDefaults.IconSize)
            )
            Spacer(Modifier.width(ButtonDefaults.IconSpacing))
            Text(stringResource(Res.string.language_name))
            Icon(
                imageVector = Icons.Filled.ArrowDropDown,
                contentDescription = stringResource(Res.string.cd_change_language)
            )
        }

        // Each language in its own script, so they never get translated
        DropdownMenu(
            expanded = isExpand,
            onDismissRequest = { isExpand = false }
        ) {
            DropdownMenuItem(text = { Text("English") }, onClick = {
                onLanguageChange("en")
                isExpand = false
            })
            DropdownMenuItem(text = { Text("हिंदी") }, onClick = {
                onLanguageChange("hi")
                isExpand = false
            })
            DropdownMenuItem(text = { Text("मराठी") }, onClick = {
                onLanguageChange("mr")
                isExpand = false
            })
        }
    }
}
