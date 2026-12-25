package com.app.bhangarwale

import adminpanel.shared.generated.resources.action_sign_in
import adminpanel.shared.generated.resources.cd_hide_password
import adminpanel.shared.generated.resources.cd_show_password
import adminpanel.shared.generated.resources.label_email
import adminpanel.shared.generated.resources.label_password
import adminpanel.shared.generated.resources.login_subtitle
import adminpanel.shared.generated.resources.login_title
import org.jetbrains.compose.resources.stringResource
import adminpanel.shared.generated.resources.Res
import adminpanel.shared.generated.resources.ic_bhangarwale
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Mail
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfoV2
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.font.FontWeight.Companion.W800
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.window.core.layout.WindowSizeClass
import org.jetbrains.compose.resources.painterResource
import org.koin.compose.viewmodel.koinViewModel

@Preview
@Composable
fun Login(
    onLoginSuccess: () -> Unit,
    onLanguageChange: (String) -> Unit = {},
) {
    val loginViewModel : LoginViewModel = koinViewModel<LoginViewModel>()
    val loginUiState by loginViewModel.uiState.collectAsState()
    val windowSizeClass = currentWindowAdaptiveInfoV2().windowSizeClass
    val isCompact = !windowSizeClass.isWidthAtLeastBreakpoint(
        WindowSizeClass.WIDTH_DP_MEDIUM_LOWER_BOUND
    )
    val currentOnLoginSuccess by rememberUpdatedState(onLoginSuccess)
    LaunchedEffect(loginUiState.isLoginSuccessful) {
        if(loginUiState.isLoginSuccessful){
            currentOnLoginSuccess()
        }
    }
    BhangarwaleTheme {
        if (isCompact) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.surface)
                    .imePadding()
                    .padding(horizontal = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(Modifier.height(16.dp))
                LanguageMenuButton(onLanguageChange, Modifier.align(Alignment.End))
                Spacer(Modifier.height(24.dp))
                LoginHeader(isCompact = true)
                // 24dp + the field's own 8dp label space = 32dp visible
                Spacer(Modifier.height(24.dp))
                LoginFields(fieldGap = 16.dp,loginViewModel)
                Spacer(Modifier.weight(1f))
                LoginButton(loginViewModel)
                Spacer(Modifier.height(12.dp))
            }
        } else {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background),
                contentAlignment = Alignment.Center
            ) {
                LanguageMenuButton(
                    onLanguageChange,
                    Modifier
                        .align(Alignment.TopEnd)
                        .padding(16.dp)
                )
                Column(
                    modifier = Modifier
                        .widthIn(max = 350.dp + 40.dp * 2)
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(MaterialTheme.colorScheme.surface)
                        .padding(40.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    LoginHeader(isCompact = false)
                    Spacer(Modifier.height(32.dp))
                    LoginFields(fieldGap = 16.dp,loginViewModel)
                    Spacer(Modifier.height(16.dp))
                    LoginButton(loginViewModel)
                }
            }
        }
    }
}

@Composable
private fun LoginHeader(isCompact: Boolean) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Image(
            painter = painterResource(Res.drawable.ic_bhangarwale),
            contentDescription = "The Bhangarwale",
            modifier = Modifier.size(100.dp)
        )
        if (isCompact) {
            Spacer(Modifier.height(24.dp))
            // Same text styles as the customer app's "Verify your number"
            Text(
                stringResource(Res.string.login_title),
                style = MaterialTheme.typography.headlineMedium,  // 28sp
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(32.dp))
            Text(
                stringResource(Res.string.login_subtitle),
                style = MaterialTheme.typography.bodyLarge,       // 16sp
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
        } else {
            Spacer(Modifier.height(24.dp))
            Text(
                stringResource(Res.string.login_title),
                fontSize = 21.sp,
                lineHeight = 22.sp,
                fontWeight = W800,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(Modifier.height(8.dp))
            Text(
                stringResource(Res.string.login_subtitle),
                fontSize = 12.sp,
                lineHeight = 13.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun LoginFields(fieldGap: Dp,loginViewModel: LoginViewModel) {
    var showPassword by remember { mutableStateOf(false) }
    val loginUiState = loginViewModel.uiState.collectAsState()
    Column(Modifier.fillMaxWidth()) {
        OutlinedTextField(
            value = loginUiState.value.email,
            onValueChange = { loginViewModel.onEmailChange(it) },
            label = { Text(stringResource(Res.string.label_email)) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            isError = loginUiState.value.errorMessageForEmail != null,
            supportingText = loginUiState.value.errorMessageForEmail?.let { message ->
                { Text(stringResource(message)) }
            },
        )
        Spacer(Modifier.height(fieldGap))
        OutlinedTextField(
            value = loginUiState.value.password,
            onValueChange = { loginViewModel.onPasswordChange(it) },
            label = { Text(stringResource(Res.string.label_password)) },
            singleLine = true,
            visualTransformation = if (showPassword) VisualTransformation.None else PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            modifier = Modifier.fillMaxWidth(),
            trailingIcon = {
                IconButton(onClick = { showPassword = !showPassword }) {
                    Icon(
                        if (showPassword) Icons.Outlined.Visibility else Icons.Outlined.VisibilityOff,
                        contentDescription = if (showPassword) stringResource(Res.string.cd_show_password) else stringResource(
                            Res.string.cd_hide_password
                        )
                    )
                }
            },
            isError = loginUiState.value.errorMessageForPassword != null,
            supportingText = loginUiState.value.errorMessageForPassword?.let { message ->
                { Text(stringResource(message)) }
            },
        )
    }
}

@Composable
private fun LoginButton(loginViewModel: LoginViewModel) {
    Button(
        onClick = { loginViewModel.validateUserCredentials() },
        modifier = Modifier.fillMaxWidth(),
        content = { Text(stringResource(Res.string.action_sign_in)) }
    )
}