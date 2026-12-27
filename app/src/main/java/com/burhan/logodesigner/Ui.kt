package com.burhan.logodesigner

import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.widget.Button
import android.widget.EditText
import android.widget.TextView

object Ui {
    val GOLD = Color.rgb(212, 175, 55)
    val GOLD2 = Color.rgb(245, 215, 110)
    val CARD = Color.rgb(22, 22, 34)
    val WHITE = Color.WHITE
    val GRAY = Color.rgb(170, 170, 185)

    fun bg(): GradientDrawable {
        return GradientDrawable(
            GradientDrawable.Orientation.TL_BR,
            intArrayOf(Color.rgb(5, 5, 12), Color.rgb(18, 16, 38), Color.BLACK)
        )
    }
    fun round(color: Int, radius: Float, stroke: Int): GradientDrawable {
        val d = GradientDrawable()
        d.setColor(color)
        d.cornerRadius = radius
        if (stroke != 0) d.setStroke(3, stroke)
        return d
    }
    fun goldGrad(): GradientDrawable {
        val d = GradientDrawable(
            GradientDrawable.Orientation.LEFT_RIGHT,
            intArrayOf(Color.rgb(160, 120, 20), GOLD, GOLD2)
        )
        d.cornerRadius = 60f
        return d
    }
    fun styleInput(e: EditText) {
        e.background = round(CARD, 40f, GOLD)
        e.setTextColor(WHITE)
        e.setHintTextColor(GRAY)
        e.setPadding(40, 30, 40, 30)
        e.textSize = 18f
    }
    fun styleGold(b: Button) {
        b.background = goldGrad()
        b.setTextColor(Color.BLACK)
        b.textSize = 17f
        b.setPadding(30, 28, 30, 28)
    }
    fun styleDark(b: Button) {
        b.background = round(CARD, 60f, GOLD)
        b.setTextColor(GOLD2)
        b.textSize = 16f
        b.setPadding(30, 28, 30, 28)
    }
    fun styleChip(b: Button, selected: Boolean, locked: Boolean) {
        if (selected) {
            b.background = goldGrad()
            b.setTextColor(Color.BLACK)
        } else {
            b.background = round(CARD, 60f, if (locked) GRAY else GOLD)
            b.setTextColor(if (locked) GRAY else WHITE)
        }
        b.textSize = 15f
        b.setPadding(36, 20, 36, 20)
    }
    fun styleLabel(t: TextView) {
        t.setTextColor(GOLD2)
        t.textSize = 17f
        t.setPadding(0, 36, 0, 14)
    }
}
