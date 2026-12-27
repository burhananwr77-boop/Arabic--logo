package com.burhan.logodesigner

import android.app.AlertDialog
import android.content.ContentValues
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.provider.MediaStore
import android.provider.Settings
import android.widget.EditText
import android.widget.Toast

fun MainActivity.toast(t: String) {
    Toast.makeText(this, t, Toast.LENGTH_LONG).show()
}

fun MainActivity.saveImage() {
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

fun MainActivity.deviceCode(): String {
    val id = Settings.Secure.getString(contentResolver, Settings.Secure.ANDROID_ID) ?: "000000"
    return id.take(6).uppercase()
}

fun MainActivity.codeFor(device: String): String {
    val h = Math.abs((device.uppercase() + "BURHAN-LOGO-735").hashCode())
    return String.format("%08d", h % 100000000)
}

fun MainActivity.whatsapp() {
    val msg = "أشتي اشترك بمصمم شعارات. رمز جهازي: " + deviceCode()
    val uri = Uri.parse("https://wa.me/967735634174?text=" + Uri.encode(msg))
    startActivity(Intent(Intent.ACTION_VIEW, uri))
}

fun MainActivity.activateDialog() {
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

fun MainActivity.adminDialog() {
    val et = EditText(this)
    et.hint = "رمز جهاز الزبون"
    AlertDialog.Builder(this).setTitle("إنشاء كود")
        .setView(et)
        .setPositiveButton("إنشاء") { _, _ -> toast("الكود: " + codeFor(et.text.toString().trim())) }
        .setNegativeButton("إلغاء", null).show()
}
