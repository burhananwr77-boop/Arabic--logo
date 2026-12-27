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

        root.addView(label("الشعارات  •  18 مجاني والفخم باشتراك"))
        tRow = LinearLayout(this)
        root.addView(hScroll(tRow))
        root.addView(label("الخطوط  •  10 مجاني و10 فخمة باشتراك"))
        fRow = LinearLayout(this)
        root.addView(hScroll(fRow))
        root.addView(space())

        val save = Button(this)
        save.text = "حفظ الصورة بالمعرض"
        Ui.styleGold(save)
        save.setOnClickListener { saveImage() }
        root.addView(save)
        root.addView(space())

        val buy = Button(this)
        buy.text = "اشترك: 2000 صنعاء / 4000 عدن"
        Ui.styleDark(buy)
        buy.setOnClickListener { whatsapp() }
        root.addView(buy)
        root.addView(space())

        val act = Button(this)
        act.text = "إدخال كود التفعيل"
        Ui.styleDark(act)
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

    private fun space(): TextView {
        val v = TextView(this); v.height = 26; return v
    }
    private fun label(t: String): TextView {
        val v = TextView(this); v.text = t; Ui.styleLabel(v); return v
    }
    private fun hScroll(inner: LinearLayout): HorizontalScrollView {
        val h = HorizontalScrollView(this); h.isHorizontalScrollBarEnabled = false
        h.addView(inner); return h
    }

    private fun refresh() {
        status.text = if (premium) "الاشتراك مفعّل  •  بدون علامة مائية"
            else "النسخة المجانية  •  عليها علامة مائية"
        tRow.removeAllViews()
        for ((i, t) in Data.templates.withIndex()) {
            val locked = t.prem && !premium
            val btn = Button(this)
            btn.text = t.sym + " " + t.name + if (locked) " \uD83D\uDD12" else ""
            Ui.styleChip(btn, i == selT, locked)
            btn.setOnClickListener {
                if (locked) toast("هذا الشعار الفخم باشتراك") else { selT = i; refresh() }
            }
            tRow.addView(btn)
        }
        fRow.removeAllViews()
        for (i in 0 until 20) {
            val locked = i >= 10 && !premium
            val btn = Button(this)
            btn.text = Data.fontNames[i] + if (locked) " \uD83D\uDD12" else ""
            Ui.styleChip(btn, i == selF, locked)
            btn.setOnClickListener {
                if (locked) toast("هذا الخط الفخم باشتراك") else { selF = i; refresh() }
            }
            fRow.addView(btn)
        }
        render()
    }

    private fun render() {
        if (!::img.isInitialized) return
        img.setImageBitmap(Draw.render(nameEt.text.toString(), sloganEt.text.toString(),
            Data.
