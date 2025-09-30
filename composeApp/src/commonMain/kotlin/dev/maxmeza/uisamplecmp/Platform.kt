package dev.maxmeza.uisamplecmp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform