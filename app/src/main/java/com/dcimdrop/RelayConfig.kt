package com.dcimdrop

/**
 * The relay server that lets the two phones find each other from anywhere (games only).
 * Leave URL empty to keep the old hotspot-only behaviour.
 *
 * URL  = your relay, e.g. "wss://cardfight-relay.onrender.com"
 * ROOM = a long secret shared by both phones and the laptop. Treat it like a password
 *        and keep the GitHub repo private, because it is stored in the app.
 *        Use the same URL and ROOM on both phones. An existing CardFight relay works as is.
 */
object RelayConfig {
    const val URL = ""
    const val ROOM = ""

    val enabled: Boolean get() = URL.isNotBlank() && ROOM.length >= 12
}
