package com.example.tugas2_123140040

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform