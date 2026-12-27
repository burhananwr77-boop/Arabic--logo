package com.burhan.logodesigner

import android.app.Activity
import android.graphics.Typeface
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {
    var selT = 0
    var selF = 0
    var premium = false
    lateinit var nameEt: EditText
    lateinit var sloganEt: EditText
    lateinit var img: ImageView
    lateinit var tRow: LinearLayout
    lateinit var fRow: LinearLayout
    lateinit var status: TextView
    val fonts = arrayOfNulls<Typeface>(20)

    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        premium = getSharedPreferences("app", 0).getBoolean("premium", false)
        for (i in 0 until 20) {
            try { fonts[i] = Typeface.createFromAsset(assets, "fonts/f" + (i + 1) + ".ttf") }
            catch (e: Exception) { fonts[i] = Typeface.DEFAULT_BOLD }
        }
        val root = LinearLayout(this)
        root.orientation = LinearLayout.VERTICAL
        root.setPadding(40, 50, 40, 60)
        root.background = Ui.bg()
        val scroll = ScrollView(this)
        scroll.background = Ui.bg()
        scroll.addView(root)
        setContentView(scroll)
        val crown = TextView(this)
        crown.text = "\u265B"
        crown.textSize = 54f
        crown.gravity = Gravity.CENTER
        crown.setTextColor(Ui.GOLD)
        root.addView(crown)
        val title = TextView(this)
        title.text = "مصمم شعارات"
        title.textSize = 38f
        title.gravity = Gravity.CENTER
        title.setTextColor(Ui.GOLD2)
        title.setTypeface(Typeface.DEFAULT_BOLD)
        title.setOnLongClickListener { adminDialog(); true }
        root.addView(title)
        val sub = TextView(this)
        sub.text = "شعار فخم لمشروعك بدقيقة"
        sub.textSize = 16f
        sub.gravity = Gravity.CENTER
        sub.setTextColor(Ui.GRAY)
        root.addView(sub)
        status = TextView(this)
        status.gravity = Gravity.CENTER
        status.setTextColor(Ui.GOLD)
        status.setPadding(0, 20, 0, 30)
        root.addView(status)
        nameEt = EditText(this)
        nameEt.setText("اسم مشروعك")
        nameEt.hint = "اسم المشروع"
        Ui.styleInput(nameEt)
        root.addView(nameEt)
        root.addView(space())
        sloganEt = EditText(this)
        sloganEt.setText("شعارك هنا")
        sloganEt.hint = "عبارة تحت الاسم"
        Ui.styleInput(sloganEt)
        root.addView(sloganEt)
        root.addView(space())
        img = ImageView(this)
        img.layoutParams = LinearLayout.LayoutParams(-1, 920)
        img.background = Ui.round(Ui.CARD, 50f, Ui.GOLD)
        img.setPadding(14, 14, 14, 14)
        img.scaleType = ImageView.ScaleType.FIT_CENTER
        root.addView(img)
