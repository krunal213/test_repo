package com.app.bhangarwale

import adminpanel.shared.generated.resources.Res
import adminpanel.shared.generated.resources.error_email_invalid
import adminpanel.shared.generated.resources.error_password_invalid
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.StringResource
import org.koin.core.annotation.KoinViewModel

@KoinViewModel
class LoginViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()
    private val emailRegex = Regex("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")

    fun onEmailChange(email: String) {
        _uiState.value = _uiState.value.copy(email = email, errorMessageForEmail = null)
    }

    fun onPasswordChange(password: String) {
        _uiState.value = _uiState.value.copy(password = password, errorMessageForPassword = null)
    }

    fun validateUserCredentials() {
        viewModelScope.launch {
            try {
                _uiState.value = _uiState.value.copy(isLoading = true)
                val email = _uiState.value.email.trim()
                val password = _uiState.value.password.trim()
                if (email.isEmpty()) {
                    throw InvalidEmailException(Res.string.error_email_invalid)
                }
                if (!emailRegex.matches(email)) {
                    throw InvalidEmailException(Res.string.error_email_invalid)
                }
                if (password.isEmpty()) {
                    throw InvalidPasswordException(Res.string.error_password_invalid)
                }
                _uiState.value = _uiState.value.copy(isLoading = false, isLoginSuccessful = true)
            } catch (e: InvalidEmailException) {
                _uiState.value =
                    _uiState.value.copy(errorMessageForEmail = e.errorMessage, isLoading = false)
            } catch (e: InvalidPasswordException) {
                _uiState.value =
                    _uiState.value.copy(errorMessageForPassword = e.errorMessage, isLoading = false)
            }
        }
    }

}


data class LoginUiState(
    val email: String = "",
    val password: String = "",
    val errorMessageForEmail: StringResource? = null,
    val errorMessageForPassword: StringResource? = null,
    val isLoading: Boolean = false,
    val isLoginSuccessful: Boolean = false
)
