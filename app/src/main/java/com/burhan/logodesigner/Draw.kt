package com.burhan.logodesigner

import android.graphics.*

object Draw {
    fun render(name: String, slogan: String, t: T, font: Typeface?, premium: Boolean): Bitmap {
        val s = 1000
        val bmp = Bitmap.createBitmap(s, s, Bitmap.Config.ARGB_8888)
        val cv = Canvas(bmp)
        val p = Paint(Paint.ANTI_ALIAS_FLAG)
        p.shader = LinearGradient(0f, 0f, 0f, s.toFloat(), t.bg, t.bg2, Shader.TileMode.CLAMP)
        cv.drawRect(0f, 0f, s.toFloat(), s.toFloat(), p)
        p.shader = null
        shape(cv, p, t)
        p.color = t.ac
        p.textAlign = Paint.Align.CENTER
        p.typeface = Typeface.DEFAULT_BOLD
        p.textSize = 150f
        cv.drawText(t.sym, 500f, 400f, p)
        p.color = t.fg
        p.typeface = font ?: Typeface.DEFAULT_BOLD
        var size = 120f
        p.textSize = size
        while (p.measureText(name) > 820f && size > 42f) {
            size -= 6f
            p.textSize = size
        }
        cv.drawText(name, 500f, 580f, p)
        p.textSize = 54f
        cv.drawText(slogan, 500f, 680f, p)
        p.color = t.ac
        cv.drawRect(350f, 720f, 650f, 728f, p)
        if (!premium) {
            p.color = Color.argb(140, 255, 255, 255)
            p.textSize = 44f
            p.typeface = Typeface.DEFAULT_BOLD
            cv.drawText("مصمم شعارات", 500f, 950f, p)
        }
        return bmp
    }

    private fun shape(cv: Canvas, p: Paint, t: T) {
        p.color = t.ac
        p.style = Paint.Style.STROKE
        p.strokeWidth = 10f
        when (t.shape) {
            0 -> cv.drawCircle(500f, 500f, 430f, p)
            1 -> cv.drawRoundRect(RectF(80f, 80f, 920f, 920f), 90f, 90f, p)
            2 -> {
                val path = Path()
                path.moveTo(500f, 60f)
                path.lineTo(940f, 500f)
                path.lineTo(500f, 940f)
                path.lineTo(60f, 500f)
                path.close()
                cv.drawPath(path, p)
            }
            3 -> {
                cv.drawCircle(500f, 500f, 430f, p)
                cv.drawCircle(500f, 500f, 395f, p)
            }
            4 -> cv.drawRect(RectF(80f, 80f, 920f, 920f), p)
            else -> cv.drawRoundRect(RectF(110f, 110f, 890f, 890f), 220f, 220f, p)
        }
        p.style = Paint.Style.FILL
    }
}
