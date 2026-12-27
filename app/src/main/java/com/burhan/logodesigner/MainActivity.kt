package com.burhan.logodesigner

import android.app.Activity
import android.app.AlertDialog
import android.content.ContentValues
import android.content.Intent
import android.graphics.*
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.MediaStore
import android.provider.Settings
import android.text.Editable
import android.text.TextWatcher
import android.view.Gravity
import android.widget.*
import java.io.File
import java.io.FileOutputStream

class MainActivity : Activity() {
    class T(val name: String, val bg: Int, val bg2: Int, val fg: Int, val ac: Int, val shape: Int, val sym: String, val prem: Boolean)
    val templates = ArrayList<T>()
    val fontNames = arrayOf("القاهرة","تجوال","المراعي","أميري","شهرزاد","هرمطان","ليمونادة","المسيري","مرحي","رقاس","عارف رقعة","ريم كوفي","لطيف","ميرزا","گلزار","نسخ","كوفي","بلكس","روبيك","شانجا")
    var selT = 0
    var selF = 0
    var premium = false
    lateinit var nameEt: EditText
    lateinit var sloganEt: EditText
    lateinit var img: ImageView
    lateinit var tRow: LinearLayout
    lateinit var fRow: LinearLayout
    val faces = arrayOfNulls<Typeface>(20)

    fun c(s: String): Int = Color.parseColor(s)
    fun dp(v: Int): Int = (v * resources.displayMetrics.density).toInt()

    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        premium = getSharedPreferences("p", 0).getBoolean("prem", false)
        makeTemplates()
        val root = LinearLayout(this)
        root.orientation = LinearLayout.VERTICAL
        root.setPadding(dp(16), dp(16), dp(16), dp(16))
        root.setBackgroundColor(c("#111111"))
        val title = TextView(this)
        title.text = "مصمم شعارات"
        title.textSize = 30f
        title.setTextColor(c("#FFD700"))
        title.gravity = Gravity.CENTER
        title.setOnLongClickListener { admin(); true }
        root.addView(title)
        val sub = TextView(this)
        sub.text = if (premium) "الاشتراك مفعّل ✓" else "مجاني: 18 شعار و10 خطوط"
        sub.setTextColor(Color.WHITE)
        sub.gravity = Gravity.CENTER
        root.addView(sub)
        nameEt = EditText(this); nameEt.setText("اسم مشروعك"); nameEt.setTextColor(Color.WHITE); nameEt.setHintTextColor(Color.GRAY)
        sloganEt = EditText(this); sloganEt.setText("شعارك هنا"); sloganEt.setTextColor(Color.WHITE); sloganEt.setHintTextColor(Color.GRAY)
        root.addView(nameEt); root.addView(sloganEt)
        img = ImageView(this)
        img.layoutParams = LinearLayout.LayoutParams(-1, dp(340))
        root.addView(img)
        root.addView(label("الشعارات"))
        tRow = LinearLayout(this); tRow.orientation = LinearLayout.HORIZONTAL
        val ts = HorizontalScrollView(this); ts.addView(tRow); root.addView(ts)
        root.addView(label("الخطوط"))
        fRow = LinearLayout(this); fRow.orientation = LinearLayout.HORIZONTAL
        val fs = HorizontalScrollView(this); fs.addView(fRow); root.addView(fs)
        val save = Button(this); save.text = "حفظ الصورة"
        save.setOnClickListener { save
