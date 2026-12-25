package com.app.bhangarwale

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform