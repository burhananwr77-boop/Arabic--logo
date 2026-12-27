package com.burhan.logodesigner

import android.graphics.Color

class T(val name: String, val bg: Int, val bg2: Int, val fg: Int,
        val ac: Int, val shape: Int, val sym: String, val prem: Boolean)

object Data {
    val fontNames = arrayOf(
        "القاهرة", "تجوال", "المراعي", "أميري", "شهرزاد",
        "هرمطان", "ليمونادا", "المسيري", "مرحي", "رقاص",
        "عارف رقعة", "ريم كوفي", "لطيف", "ميرزا", "گلزار",
        "نسخ", "كوفي", "بلكس", "روبيك", "شانغا"
    )
    val templates: List<T> = build()

    private fun build(): List<T> {
        val list = mutableListOf<T>()
        val syms = arrayOf("\u2605", "\u25C6", "\u25CF", "\u25B2", "\u273F", "\u265C")
        for (i in 0 until 18) {
            val hue = i * 20f
            val bg = Color.HSVToColor(floatArrayOf(hue, 0.75f, 0.65f))
            val bg2 = Color.HSVToColor(floatArrayOf(hue, 0.85f, 0.35f))
            val gold = Color.rgb(255, 213, 79)
            list.add(T("مجاني " + (i + 1), bg, bg2, Color.WHITE, gold, i % 6, syms[i % 6], false))
        }
        val golds = intArrayOf(
            Color.rgb(255, 215, 0), Color.rgb(232, 200, 116),
            Color.rgb(245, 215, 110), Color.rgb(212, 175, 55),
            Color.rgb(255, 193, 7), Color.rgb(192, 192, 192)
        )
        val psyms = arrayOf("\u265B", "\u269C", "\u265C", "\u2726", "\u265E", "\u25C6")
        for (i in 0 until 24) {
            val g = golds[i % 6]
            val bg = Color.rgb(i * 2, i, i * 3)
            list.add(T("فخم " + (i + 1), bg, Color.BLACK, g, g, i % 6, psyms[i % 6], true))
        }
        return list
    }
}
