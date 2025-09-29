package org.softbutter.away

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform