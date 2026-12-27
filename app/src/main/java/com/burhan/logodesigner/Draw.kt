package com.burhan.logodesigner

import android.graphics.*
import kotlin.math.*

object Draw {
    fun render(name: String, slogan: String, t: T, font: Typeface?, premium: Boolean): Bitmap {
        val s = 900
        val bmp = Bitmap.createBitmap(s, s, Bitmap.Config.ARGB_8888)
        val cv = Canvas(bmp)
        val p = Paint(Paint.ANTI_ALIAS_FLAG)

        p.shader = LinearGradient(0f, 0f, s.toFloat(), s.toFloat(),
            t.bg, t.bg2, Shader.TileMode.CLAMP)
        cv.drawRect(0f, 0f, s.toFloat(), s.toFloat(), p)
        p.shader = null

        val cx = s / 2f
        val cy = 330f
        val r = 190f
        p.color = t.ac
        p.style = Paint.Style.STROKE
        p.strokeWidth = 10f
        shape(cv, p, t.shape, cx, cy, r)
        p.strokeWidth = 4f
        shape(cv, p, t.shape, cx, cy, r - 24f)
        p.style = Paint.Style.FILL

        p.color = t.fg
        p.textAlign = Paint.Align.CENTER
        p.typeface = font ?: Typeface.DEFAULT_BOLD
        p.textSize = 150f
        cv.drawText(t.sym, cx, cy + 55f, p)

        val display = if (name.isBlank()) "اسم مشروعك" else name
        p.textSize = 110f
        while (p.measureText(display) > s * 0.82f && p.textSize > 30f) {
            p.textSize -= 6f
        }
        cv.drawText(display, cx, 640f, p)

        p.color = t.ac
        cv.drawRect(cx - 130f, 672f, cx + 130f, 680f, p)

        p.color = t.fg
        p.alpha = 220
        p.textSize = 48f
        val sub = if (slogan.isBlank()) "" else slogan
        while (p.measure
