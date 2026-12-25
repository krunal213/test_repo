package com.app.bhangarwale

import org.jetbrains.compose.resources.StringResource

class InvalidEmailException(val errorMessage: StringResource) : Exception()