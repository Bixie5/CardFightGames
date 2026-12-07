package com.dcimdrop

import android.content.Context

/**
 * Which phone is this? The host (phone A) picks the game; the other phone is the guest.
 * Everyone starts as a guest. On the host phone, long-press the title on the menu screen
 * once to switch. Only matters when playing through a relay (see RelayConfig).
 */
object Role {
    fun isReceiver(ctx: Context): Boolean =
        ctx.getSharedPreferences("cardfight", Context.MODE_PRIVATE).getBoolean("receiver", false)

    fun setReceiver(ctx: Context, value: Boolean) {
        ctx.getSharedPreferences("cardfight", Context.MODE_PRIVATE)
            .edit().putBoolean("receiver", value).apply()
    }
}
