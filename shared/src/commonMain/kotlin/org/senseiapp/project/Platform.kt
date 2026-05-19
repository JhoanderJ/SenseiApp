package org.senseiapp.project

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform