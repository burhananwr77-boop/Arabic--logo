package com.burhan.logodesigner

import android.graphics.*
import kotlin.math.*

object Draw {
    fun render(name: String, slogan: String, t: T,
               font: Typeface?, premium: Boolean): Bitmap {
        val s = 1000
        val bmp = Bitmap.createBitmap(s, s, Bitmap.Config.ARGB_8888)
        val cv = Canvas(bmp)
        val p = Paint(Paint.ANTI_ALIAS_FLAG)
        p.shader = LinearGradient(0f, 0f, 1000f, 1000f,
            t.bg, t.bg2, Shader.TileMode.CLAMP)
        cv.drawRect(0f, 0f, 1000f, 1000f, p)
        p.shader = RadialGradient(500f, 330f, 520f,
            intArrayOf(0x55FFFFFF, 0x00000000),
            floatArrayOf(0f, 1f), Shader.TileMode.CLAMP)
        cv.drawRect(0f, 0f, 1000f, 1000f, p)
        p.shader = null
        p.color = t.ac; p.alpha = 28; p.style = Paint.Style.STROKE
        p.strokeWidth = 2f
        for (i in -10..20) {
            cv.drawLine(i * 100f, 0f, i * 100f + 1000f, 1000f, p)
            cv.drawLine(i * 100f, 0f, i * 100f - 1000f, 1000f, p)
        }
        p.alpha = 255
        frame(cv, p, t, 36f, 5f)
        frame(cv, p, t, 56f, 2f)
        corner(cv, p, t, 36f, 36f, 1f, 1f)
        corner(cv, p, t, 964f, 36f, -1f, 1f)
        corner(cv, p, t, 36f, 964f, 1f, -1f)
        corner(cv, p, t, 964f, 964f, -1f, -1f)
        if (t.prem) txt(cv, "\u265B", 500f, 158f, 64f, t.ac, font)
        emblem(cv, p, t, 178f, 6f)
        emblem(cv, p, t, 158f, 2f)
        txt(cv, t.sym, 500f, 392f, 165f, t.ac, font)
        dot(cv, p, t, 500f, 128f); dot(cv, p, t, 500f, 532f)
        dot(cv, p, t, 298f, 330f); dot(cv, p, t, 702f, 330f)        if (t.prem && name.isNotBlank()) {
            p.style = Paint.Style.FILL; p.color = t.ac
            cv.drawCircle(500f, 532f, 48f, p)
            p.style = Paint.Style.STROKE; p.strokeWidth = 3f
            p.color = t.bg; cv.drawCircle(500f, 532f, 40f, p)
            txt(cv, name.trim().first().toString(),
                500f, 552f, 58f, t.bg, font)
        }
        val nm = if (name.isBlank()) "اسم مشروعك" else name
        txt(cv, nm, 500f, 685f, fit(nm, font, 115f, 830f), t.fg, font)
        p.style = Paint.Style.STROKE; p.color = t.ac
        p.strokeWidth = 3f
        cv.drawLine(250f, 730f, 460f, 730f, p)
        cv.drawLine(540f, 730f, 750f, 730f, p)
        dot(cv, p, t, 500f, 730f)
        if (slogan.isNotBlank())
            txt(cv, slogan, 500f, 805f,
                fit(slogan, font, 46f, 760f), t.ac, font)
        txt(cv, "\u2726  \u2726  \u2726", 500f, 890f, 34f, t.ac, font)
        if (!premium) {
            cv.save(); cv.rotate(-24f, 500f, 500f)
            val w = Paint(Paint.ANTI_ALIAS_FLAG)
            w.textAlign = Paint.Align.CENTER; w.textSize = 54f
            w.color = 0x66FFFFFF; w.typeface = Typeface.DEFAULT_BOLD
            cv.drawText("نسخة مجانية", 500f, 520f, w)
            cv.restore()
        }
        return bmp
    }
    fun txt(cv: Canvas, s: String, x: Float, y: Float,
            size: Float, color: Int, font: Typeface?) {
        val p = Paint(Paint.ANTI_ALIAS_FLAG)
        p.textAlign = Paint.Align.CENTER; p.textSize = size
        p.color = color; p.typeface = font ?: Typeface.DEFAULT_BOLD
        p.setShadowLayer(6f, 0f, 3f, 0x88000000.toInt())
        cv.drawText(s, x, y, p)
    }
    fun fit(s: String, font: Typeface?, size: Float, max: Float): Float {
        val p = Paint(); p.typeface = font ?: Typeface.DEFAULT_BOLD
        var z = size; p.textSize = z
        while (p.measureText(s) > max && z > 24f) { z -= 4f; p.textSize = z }
        return z
    }
    fun frame(cv: Canvas, p: Paint, t: T, m: Float, w: Float) {
        p.style = Paint.Style.STROKE; p.color = t.ac; p.strokeWidth = w
        cv.drawRect(m, m, 1000f - m, 1000f - m, p)
    }
    fun corner(cv: Canvas, p: Paint, t: T,
               x: Float, y: Float        x: Float, y: Float, dx: Float, dy: Float) {
        p.color = t.ac; p.style = Paint.Style.STROKE; p.strokeWidth = 7f
        cv.drawLine(x, y, x + 90f * dx, y, p)
        cv.drawLine(x, y, x, y + 90f * dy, p)
    }
    fun dot(cv: Canvas, p: Paint, t: T, x: Float, y: Float) {
        p.color = t.ac; p.style = Paint.Style.FILL
        val path = Path()
        path.moveTo(x, y - 16f); path.lineTo(x + 16f, y)
        path.lineTo(x, y + 16f); path.lineTo(x - 16f, y)
        path.close(); cv.drawPath(path, p)
    }
    fun emblem(cv: Canvas, p: Paint, t: T, r: Float, w: Float) {
        p.color = t.ac; p.style = Paint.Style.STROKE; p.strokeWidth = w
        val cx = 500f; val cy = 330f
        if (t.shape == 0) { cv.drawCircle(cx, cy, r, p); return }
        val path = Path()
        val n = if (t.shape == 1) 4 else if (t.shape == 2) 6 else 8
        for (i in 0 until n) {
            val a = Math.PI * 2 * i / n - Math.PI / 2
            val x = cx + (r * cos(a)).toFloat()
            val y = cy + (r * sin(a)).toFloat()
            if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
        }
        path.close(); cv.drawPath(path, p)
    }
}
