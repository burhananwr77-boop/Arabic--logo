package com.burhan.logodesigner

import android.graphics.Color

class T(val name: String, val bg: Int, val bg2: Int, val fg: Int,
        val ac: Int, val shape: Int, val sym: String, val prem: Boolean)

object Data {
    val fontNames = arrayOf(
        "القاهرة", "تجوال", "المراعي", "أميري", "شهرزاد",
        "هرمطان", "ليمونادا", "المسيري", "مرحي", "رقاص",
        "عارف رقعة 🔒", "ريم كوفي 🔒", "لطيف 🔒", "ميرزا 🔒", "گلزار 🔒",
        "نسخ 🔒", "كوفي 🔒", "بلكس 🔒", "روبيك 🔒", "شانغا 🔒"
    )

    val templates: List<T> = build()

    private fun c(s: String) = Color.parseColor(s)

    private fun build(): List<T> {
        val list = mutableListOf<T>()
        val freeBg = arrayOf("#1565C0", "#00897B", "#6A1B9A", "#C62828", "#EF6C00", "#2E7D32",
            "#283593", "#AD1457", "#00695C", "#4527A0", "#D84315", "#0277BD",
            "#558B2F", "#7B1FA2", "#00838F", "#C2185B", "#3949AB", "#006064")
        val freeBg2 = arrayOf("#0D47A1", "#004D40", "#4A148C", "#7F0000", "#E65100", "#1B5E20",
            "#1A237E", "#880E4F", "#004D40", "#311B92", "#BF360C", "#01579B",
            "#33691E", "#4A148C", "#006064", "#880E4F", "#1A237E", "#003
