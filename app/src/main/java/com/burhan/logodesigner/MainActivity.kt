package com.burhan.logodesigner

import android.app.Activity
import android.content.Intent
import android.graphics.Typeface
import android.net.Uri
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.Gravity
import android.view.View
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
    lateinit var subBox: LinearLayout
    lateinit var subHead: TextView
    val fonts = arrayOfNulls<Typeface>(20)

    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        premium = getSharedPreferences("app", 0)
            .getBoolean("premium", false)
        for (i in 0 until 20) {
            try {
                fonts[i] = Typeface.createFromAsset(
                    assets, "fonts/f" + (i + 1) + ".ttf")
            } catch (e: Exception) {
                fonts[i] = Typeface.DEFAULT_BOLD
            }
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
        root.addView(label("١  •  اكتب اسم مشروعك"))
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
        root.addView(label("٢  •  معاينة الشعار"))
        img = ImageView(this)
        img.layoutParams = LinearLayout.LayoutParams(-1, 920)
        img.background = Ui.round(Ui.CARD, 50f, Ui.GOLD)
        img.setPadding(14, 14, 14, 14)
        img.scaleType = ImageView.ScaleType.FIT_CENTER
        root.addView(img)        root.addView(label("٣  •  اختر القالب"))
        tRow = LinearLayout(this)
        root.addView(hScroll(tRow))
        root.addView(label("٤  •  اختر الخط"))
        fRow = LinearLayout(this)
        root.addView(hScroll(fRow))
        root.addView(space())
        val saveBtn = Button(this)
        saveBtn.text = "\u2B07  حفظ الشعار بالمعرض"
        styleBtn(saveBtn, true)
        saveBtn.setOnClickListener { save() }
        root.addView(saveBtn)
        root.addView(space())
        subHead = TextView(this)
        subHead.text = "\u265B  الاشتراك المميز  \u25BC"
        subHead.textSize = 20f
        subHead.gravity = Gravity.CENTER
        subHead.setTextColor(Ui.GOLD)
        subHead.setTypeface(Typeface.DEFAULT_BOLD)
        subHead.background = Ui.round(Ui.CARD, 40f, Ui.GOLD)
        subHead.setPadding(0, 35, 0, 35)
        subHead.setOnClickListener {
            if (subBox.visibility == View.VISIBLE) {
                subBox.visibility = View.GONE
                subHead.text = "\u265B  الاشتراك المميز  \u25BC"
            } else {
                subBox.visibility = View.VISIBLE
                subHead.text = "\u265B  الاشتراك المميز  \u25B2"
            }
        }
        root.addView(subHead)
        subBox = LinearLayout(this)
        subBox.orientation = LinearLayout.VERTICAL
        subBox.visibility = View.GONE
        subBox.setPadding(0, 25, 0, 0)
        val info = TextView(this)
        info.text = "كل القوالب الملكية + بدون علامة مائية\n" +
            "السعر: ٢ دولار فقط، دفعة واحدة"
        info.gravity = Gravity.CENTER
        info.setTextColor(Ui.GRAY)
        info.textSize = 16f
        subBox.addView(info)
        subBox.addView(space())
        val buy = Button(this)
        buy.text = "شراء الاشتراك عبر واتساب"
        styleBtn(buy, true)
        buy.setOnClickListener { whats() }
        subBox.addView(buy)
        subBox.addView(space())
        val act = Button(this)
        act.text = "عندي كود تفعيل"
        styleBtn(act, false)
        act.setOnClickListener { codeDialog() }
        subBox.addView(act)
        root.addView(subBox)
        val watch = object : TextWatcher {
            override fun afterTextChanged(s: Editable?) { refresh() }
            override fun beforeTextChanged(s: CharSequence?,
                a: Int, b: Int, c: Int) {}
            override fun onTextChanged(s: CharSequence?,
                a: Int, b: Int, c: Int) {}
        }
        nameEt.addTextChangedListener(watch)
        sloganEt.addTextChangedListener(watch)
        refresh()
    }
    fun styleBtn(btn: Button, gold: Boolean) {
        btn.isAllCaps = false
        btn.textSize = 17f
        btn.setTypeface(Typeface.DEFAULT_BOLD)
        btn.setPadding(45, 28, 45, 28)
        if (gold) {
            btn.background = Ui.round(Ui.GOLD, 40f, Ui.GOLD)
            btn.setTextColor(0xFF14100A.toInt())
        } else {
            btn.background = Ui.round(Ui.CARD, 40f, Ui.GOLD)
            btn.setTextColor(Ui.GOLD2)
        }
    }
    fun hScroll(row: LinearLayout): HorizontalScrollView {
        val hs = HorizontalScrollView(this)
        hs.isHorizontalScrollBarEnabled = false
        hs.addView(row)
        return hs
    }
    fun label(t: String): TextView {
        val v = TextView(this)
        v.text = t; v.textSize = 19f
        v.setTextColor(Ui.GOLD2)
        v.setTypeface(Typeface.DEFAULT_BOLD)
        v.setPadding(0, 45, 0, 20)
        return v
    }
    fun space(): View {
        val v = View(this)
        v.layoutParams = LinearLayout.LayoutParams(-1, 28)
        return v
    }
    fun chip(text: String, sel: Boolean): Button {
        val btn = Button(this)
        btn.text = text
        styleBtn(btn, sel)
        val lp = LinearLayout.LayoutParams(-2, -2)
        lp.setMargins(0, 0, 18, 0)
        btn.layoutParams = lp
        return btn
    }
    fun buildRows() {
        tRow.removeAllViews()
        for (i in Data.templates.indices) {
            val t = Data.templates[i]
            val lock = if (t.prem && !premium) " \uD83D\uDD12" else ""
            val btn = chip(t.name + lock, i == selT)
            btn.setOnClickListener { selT = i; refresh() }
            tRow.addView(btn)
        }
        fRow.removeAllViews()
        for (i in 0 until 20) {
            val btn = chip(Data.fontNames[i], i == selF)
            btn.typeface = fonts[i]
            btn.setOnClickListener { selF = i; refresh() }
            fRow.addView(btn)
        }
    }
    fun refresh() {
        status.text = if (premium)
            "\u265B اشتراكك المميز مفعّل" else "النسخة المجانية"
        val bmp = Draw.render(nameEt.text.toString(),
            sloganEt.text.toString(),
            Data.templates[selT], fonts[selF], premium)
        img.setImageBitmap(bmp)            tRow.addView(btn)
        }
        fRow.removeAllViews()
        for (i in 0 until 20) {
            val btn = chip(Data.fontNames[i], i == selF)
            btn.typeface = fonts[i]
            btn.setOnClickListener { selF = i; refresh() }
            fRow.addView(btn)
        }
    }
    fun refresh() {
        status.text = if (premium)
            "\u265B اشتراكك المميز مفعّل" else "النسخة المجانية"
        val bmp = Draw.render(nameEt.text.toString(),
            sloganEt.text.toString(),
            Data.templates[selT], fonts[selF], premium)
        img.setImageBitmap(bmp)
        buildRows()
    }
    fun save() {
        val t = Data.templates[selT]
        if (t.prem && !premium) {
            Toast.makeText(this,
                "هذا قالب ملكي، فعّل الاشتراك أولاً",
                Toast.LENGTH_LONG).show()
            subBox.visibility = View.VISIBLE
            return
        }
        val bmp = Draw.render(nameEt.text.toString(),
            sloganEt.text.toString(), t, fonts[selF], premium)
        saveImage(bmp)
    }
    fun whats() {
        val msg = Uri.encode("مرحباً، أريد شراء الاشتراك المميز")
        val i = Intent(Intent.ACTION_VIEW,
            Uri.parse("https://wa.me/967771234567?text=" + msg))
        startActivity(i)
    }
    fun validCode(c: String): Boolean {
        val codes = arrayOf("LOGO-2026-001", "LOGO-2026-002",
            "LOGO-2026-003", "LOGO-2026-004", "LOGO-2026-005")
        return codes.contains(c.trim().uppercase())
    }
    fun codeDialog() {
        val et = EditText(this)
        et.hint = "أدخل كود التفعيل"
        android.app.AlertDialog.Builder(this)
            .setTitle("تفعيل الاشتراك")
            .setView(et)
            .setPositiveButton("تفعيل") { _, _ ->
                if (validCode(et.text.toString())) {
                    premium = true
                    getSharedPreferences("app", 0).edit()
                        .putBoolean("premium", true).apply()
                    Toast.makeText(this, "تم التفعيل 👑",
                        Toast.LENGTH_LONG).show()
                    refresh()
                } else {
                    Toast.makeText(this, "الكود غير صحيح",
                        Toast.LENGTH_LONG).show()
                }
            }
            .setNegativeButton("إلغاء", null)
            .show()
    }
    fun adminDialog() {
        val et = EditText(this)
        et.hint = "كلمة سر المالك"
        android.app.AlertDialog.Builder(this)
            .setTitle("لوحة المالك")
            .setView(et)
            .setPositiveButton("دخول") { _, _ ->
                if (et.text.toString() == "burhan2026") {
                    premium = true
                    getSharedPreferences("app", 0).edit()
                        .putBoolean("premium", true).apply()
                    Toast.makeText(this, "أهلاً بالمالك 👑",
                        Toast.LENGTH_LONG).show()
                    refresh()
                }
            }
            .setNegativeButton("إلغاء", null)
            .show()
    }
}
