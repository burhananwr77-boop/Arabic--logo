package com.burhan.logodesigner

import android.content.ContentValues
import android.graphics.*
import android.os.Bundle
import android.os.Environment
import android.provider.MediaStore
import android.text.Editable
import android.text.TextWatcher
import android.view.Gravity
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private var selColor = Color.BLACK
    private var selTypeface: Typeface = Typeface.DEFAULT_BOLD
    private lateinit var preview: TextView
    private lateinit var etText: EditText
    private lateinit var tvStatus: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 32, 32, 32)
        }
        etText = EditText(this).apply {
            hint = "اكتب اسم الشعار"
            setText("شعاري")
            textSize = 20f
        }
        preview = TextView(this).apply {
            text = "شعاري"
            textSize = 48f
            gravity = Gravity.CENTER
            setTextColor(selColor)
            typeface = selTypeface
            layoutParams = LinearLayout.LayoutParams(-1, 500)
        }
        tvStatus = TextView(this).apply { text = "اختر خط ولون ثم احفظ" }
        val fontsRow = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        val colorsRow = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        val fontFiles = try { assets.list("fonts")?.toList() ?: emptyList() } catch (e: Exception) { emptyList() }
        if (fontFiles.isEmpty()) {
            fontsRow.addView(Button(this).apply { text = "افتراضي" })
        } else {
            for (file in fontFiles) {
                fontsRow.addView(Button(this).apply {
                    text = file.removeSuffix(".ttf").removeSuffix(".otf")
                    setOnClickListener {
                        try { selTypeface = Typeface.createFromAsset(assets, "fonts/$file") } catch (e: Exception) {}
                        refresh()
                    }
                })
            }
        }
        val colors = listOf(Color.BLACK, Color.RED, Color.BLUE, Color.rgb(0,150,0), Color.rgb(255,140,0), Color.rgb(128,0,128), Color.rgb(212,175,55))
        for (c in colors) {
            colorsRow.addView(Button(this).apply {
                text = "●"
                setTextColor(c)
                textSize = 24f
                setOnClickListener { selColor = c; refresh() }
            })
        }
        val bSave = Button(this).apply {
            text = "حفظ الشعار"
            setOnClickListener { saveImage() }
        }
        etText.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) { refresh() }
            override fun beforeTextChanged(s: CharSequence?, a: Int, b: Int, c: Int) {}
            override fun onTextChanged(s: CharSequence?, a: Int, b: Int, c: Int) {}
        })
        root.addView(etText)
        root.addView(preview)
        root.addView(HorizontalScrollView(this).apply { addView(fontsRow) })
        root.addView(HorizontalScrollView(this).apply { addView(colorsRow) })
        root.addView(bSave)
        root.addView(tvStatus)
        setContentView(ScrollView(this).apply { addView(root) })
        refresh()
    }

    private fun refresh() {
        preview.text = etText.text.toString().ifEmpty { "شعاري" }
        preview.setTextColor(selColor)
        preview.typeface = selTypeface
    }

    private fun saveImage() {
        val bmp = Bitmap.createBitmap(1024, 1024, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bmp)
        canvas.drawColor(Color.WHITE)
        val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = selColor
            textSize = 120f
            typeface = selTypeface
            textAlign = Paint.Align.CENTER
        }
        canvas.drawText(preview.text.toString(), 512f, 512f, paint)
        val name = "logo_${System.currentTimeMillis()}.png"
        val values = ContentValues().apply {
            put(MediaStore.Images.Media.DISPLAY_NAME, name)
            put(MediaStore.Images.Media.MIME_TYPE, "image/png")
            put(MediaStore.Images.Media.RELATIVE_PATH, Environment.DIRECTORY_PICTURES)
        }
        val uri = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values)
        if (uri != null) {
            contentResolver.openOutputStream(uri)?.use { bmp.compress(Bitmap.CompressFormat.PNG, 100, it) }
            tvStatus.text = "تم الحفظ في الصور: $name"
        } else {
            tvStatus.text = "فشل الحفظ"
        }
    }
}
