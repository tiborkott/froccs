package hu.bme.aut.froccs

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
