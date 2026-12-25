package com.app.bhangarwale

import org.jetbrains.compose.resources.StringResource

class InvalidPasswordException(val errorMessage: StringResource) : Exception()