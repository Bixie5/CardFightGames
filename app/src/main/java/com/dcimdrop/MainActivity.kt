package com.dcimdrop

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.text.SpannableString
import android.text.Spanned
import android.text.style.ForegroundColorSpan
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

/** First screen: a crayon title and a single PLAY button. */
class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val d = resources.displayMetrics.density

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            background = PaperDrawable(d)
        }

        val title = TextView(this).apply {
            text = rainbow("CardFight")
            textSize = 56f
            typeface = Crayon.font
            gravity = Gravity.CENTER
            rotation = -4f
        }
        root.addView(title, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT
        ).apply { bottomMargin = (48 * d).toInt() })

        val play = Button(this).apply {
            text = "PLAY!"
            textSize = 38f
            typeface = Crayon.font
            isAllCaps = false
            setTextColor(Crayon.INK)
            stateListAnimator = null
            background = CrayonDrawable(d, Crayon.GREEN, seed = 3L, thickDp = 4f, radiusDp = 22f)
            rotation = 2f
            setOnClickListener { startActivity(Intent(this@MainActivity, MenuActivity::class.java)) }
        }
        root.addView(play, LinearLayout.LayoutParams((250 * d).toInt(), (116 * d).toInt()))
        setContentView(root)
    }

    private fun rainbow(s: String): SpannableString {
        val colors = intArrayOf(Crayon.RED, Crayon.ORANGE, Crayon.BLUE, Crayon.GREEN, Crayon.PURPLE)
        val sp = SpannableString(s)
        for (i in s.indices) {
            sp.setSpan(
                ForegroundColorSpan(Crayon.shade(colors[i % colors.size], 0.9f)),
                i, i + 1, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
            )
        }
        return sp
    }
}
