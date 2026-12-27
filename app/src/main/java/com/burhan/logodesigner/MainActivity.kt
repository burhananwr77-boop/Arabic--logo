package com.burhan.logodesigner

import android.app.Activity
import android.app.AlertDialog
import android.content.ContentValues
import android.content.Intent
import android.graphics.Typeface
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.MediaStore
import android.provider.Settings
import android.text.Editable
import android.text.TextWatcher
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {
    private var selT = 0
    private var selF = 0
    private var premium = false
    private lateinit var nameEt: EditText
    private lateinit var sloganEt: EditText
    private lateinit var img: ImageView
    private lateinit var tRow: LinearLayout
    private lateinit var fRow: LinearLayout
    private lateinit var status: TextView
    private val fonts = arrayOfNulls<Typeface>(20)

    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        premium = getSharedPreferences("app", 0).getBoolean("premium", false)
        for (i in 0 until 20) {
            try { fonts[i] = Typeface.createFromAsset(assets, "fonts/f" + (i + 1) + ".ttf") }
            catch (e: Exception) { fonts[i] = Typeface.DEFAULT_BOLD }
        }
        val root = LinearLayout(this)
        root.orientation = LinearLayout.VERTICAL
        root.setPadding(28, 28, 28, 28)
        val scroll = ScrollView(this)
        scroll.addView(root)
        setContentView(scroll)

        val title = TextView(this)
        title.text = "مصمم شعارات"
        title.textSize = 30f
        title.gravity = Gravity.CENTER
        title.setTypeface(Typeface.DEFAULT_BOLD)
        title.setOnLongClickListener { adminDialog(); true }
        root.addView(title)

        status = TextView(this)
        status.gravity = Gravity.CENTER
        root.addView(status)

        nameEt = EditText(this)
        nameEt.setText("اسم مشروعك")
        nameEt.hint = "اسم المشروع"
        root.addView(nameEt)
        sloganEt = EditText(this)
        sloganEt.setText("شعارك هنا")
        sloganEt.hint = "عبارة تحت الاسم"
        root.addView(sloganEt)

        img = ImageView(this)
        img.layoutParams = LinearLayout.LayoutParams(-1, 900)
        root.addView(img)

        root.addView(label("الشعارات: 18 مجاني والباقي فخم باشتراك"))
        tRow = LinearLayout(this)
        root.addView(hScroll(tRow))
        root.addView(label("الخطوط: 10 مجاني و10 فخمة باشتراك"))
        fRow = LinearLayout(this)
        root.addView(hScroll(fRow))

        val save = Button(this)
        save.text = "حفظ الصورة"
        save.setOnClickListener { saveImage() }
        root.addView(save)

        val sub = Button(this)
        sub.text = "اشترك: 2000 صنعاء / 4000 عدن"
        sub.setOnClickListener { whatsapp() }
        root.addView(sub)

        val act = Button(this)
        act.text = "إدخال كود التفعيل"
        act.setOnClickListener { activateDialog() }
        root.addView(act)

        val watcher = object : TextWatcher {
            override fun afterTextChanged(s: Editable?) { render() }
            override fun beforeTextChanged(s: CharSequence?, a: Int, c: Int, d: Int) {}
            override fun onTextChanged(s: CharSequence?, a: Int, c: Int, d: Int) {}
        }
        nameEt.addTextChangedListener(watcher)
        sloganEt.addTextChangedListener(watcher)
        refresh()
    }

    private fun label(t: String): TextView {
        val v = TextView(this); v.text = t; v.textSize = 17f; return v
    }
    private fun hScroll(inner: LinearLayout): HorizontalScrollView {
        val h = HorizontalScrollView(this); h.addView(inner); return h
    }
    private fun locked(i: Int, prem: Boolean) = prem && !premium

    private fun refresh() {
        status.text = if (premium) "الاشتراك مفعّل: بدون علامة مائية" else "النسخة المجانية: عليها علامة مائية"
        tRow.removeAllViews()
        for ((i, t) in Data.templates.withIndex()) {
            val btn = Button(this)
            btn.text = (if (i == selT) "✓ " else "") + t.name + if (locked(i, t.prem)) " 🔒" else ""
            btn.setOnClickListener {
                if (locked(i, t.prem)) toast("هذا الشعار الفخم باشتراك") else { selT = i; refresh() }
            }
            tRow.addView(btn)
        }
        fRow.removeAllViews()
        for (i in 0 until 20) {
            val btn = Button(this)
            val prem = i >= 10
            btn.text = (if (i == selF) "✓ " else "") + Data.fontNames[i] + if (prem && !premium) " 🔒" else ""
            btn.setOnClickListener {
                if (prem && !premium) toast("هذا الخط الفخم باشتراك") else { selF = i; refresh() }
            }
            fRow.addView(btn)
        }
        render()
    }

    private fun render() {
        if (!::img.isInitialized) return
        img.setImageBitmap(Draw.render(nameEt.text.toString(), sloganEt.text.toString(),
            Data.templates[selT], fonts[selF], premium))
    }

    private fun saveImage() {
        val bmp = Draw.render(nameEt.text.toString(), sloganEt.text.toString(),
            Data.templates[selT], fonts[selF], premium)
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                val v = ContentValues()
                v.put(MediaStore.Images.Media.DISPLAY_NAME, "logo_" + System.currentTimeMillis() + ".png")
                v.put(MediaStore.Images.Media.MIME_TYPE, "image/png")
                v.put(MediaStore.Images.Media.RELATIVE_PATH, "Pictures/LogoDesigner")
                val uri = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, v)
                val out = contentResolver.openOutputStream(uri!!)
                bmp.compress(android.graphics.Bitmap.CompressFormat.PNG, 100, out!!)
                out.close()
            } else {
                val f = java.io.File(getExternalFilesDir(null), "logo.png")
                val out = java.io.FileOutputStream(f)
                bmp.compress(android.graphics.Bitmap.CompressFormat.PNG, 100, out)
                out.close()
            }
            toast("انحفظت الصورة بالمعرض")
        } catch (e: Exception) { toast("ما انحفظت، حاول مرة ثانية") }
    }

    private fun deviceCode(): String {
        val id = Settings.Secure.getString(contentResolver, Settings.Secure.ANDROID_ID) ?: "000000"
        return id.take(6).uppercase()
    }
    private fun codeFor(device: String): String {
        val h = Math.abs((device.uppercase() + "BURHAN-LOGO-735").hashCode())
        return String.format("%08d", h % 100000000)
    }
    private fun whatsapp() {
        val msg = "أشتي اشترك بمصمم شعارات. رمز جهازي: " + deviceCode()
        val uri = Uri.parse("https://wa.me/967735634174?text=" + Uri.encode(msg))
        startActivity(Intent(Intent.ACTION_VIEW, uri))
    }
    private fun activateDialog() {
        val et = EditText(this)
        et.hint = "كود التفعيل"
        AlertDialog.Builder(this).setTitle("رمز جهازك: " + deviceCode())
            .setView(et)
            .setPositiveButton("تفعيل") { _, _ ->
                if (et.text.toString().trim() == codeFor(deviceCode())) {
                    premium = true
                    getSharedPreferences("app", 0).edit().putBoolean("premium", true).apply()
                    toast("تفعل الاشتراك")
                    refresh()
                } else toast("الكود غلط")
            }
            .setNegativeButton("إلغاء", null).show()
    }
    private fun adminDialog() {
        val et = EditText(this)
        et.hint = "رمز جهاز الزبون"
        AlertDialog.Builder(this).setTitle("إنشاء كود")
            .setView(et)
            .setPositiveButton("إنشاء") { _, _ -> toast("الكود: " + codeFor(et.text.toString().trim())) }
            .setNegativeButton("إلغاء", null).show()
    }
    private fun toast(t: String) = Toast.makeText(this, t, Toast.LENGTH_LONG).show()
}
