package com.dcimdrop

import android.app.Activity
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout

/** Thin wrapper every screen sits in. Call start() in onResume and stop() in onPause. */
class Chrome(act: Activity, content: View) {

    val root = FrameLayout(act)

    init {
        val match = ViewGroup.LayoutParams.MATCH_PARENT
        root.addView(content, FrameLayout.LayoutParams(match, match))
    }

    fun start() {}

    fun stop() {}
}
