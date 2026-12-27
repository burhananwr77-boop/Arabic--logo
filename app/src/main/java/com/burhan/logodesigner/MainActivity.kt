package com.burhan.logodesigner

import android.app.Activity
import android.app.AlertDialog
import android.content.ContentValues
import android.content.Context
import android.content.Intent
import android.graphics.*
import android.graphics.drawable.GradientDrawable
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.os.Environment
import android.provider.MediaStore
import android.provider.Settings
import android.view.Gravity
import android.view.View
import android.widget.*
import java.io.File
import java.io.FileOutputStream
import java.net.URLEncoder
import java.security.MessageDigest

data class Tpl(val name:String,val bg:Int,val bg2:Int,val fg:Int,val ac:Int,val shape:Int,val sym:String,val prem:Boolean)

class MainActivity:Activity(){
    val fontNames=listOf("القاهرة","تجوال","المراعي","أميري","شهرزاد","حرمتان","ليمونادا","المسيري","مرحي","رقعة",
        "كوفي","لطيف","ميرزا","گلزار","نسخ","كوفي حديث","آي بي إم","روبيك","تشانغا","ديواني")
    val templates=mutableListOf<Tpl>()
    var selTpl=0; var selFont=0; var premium=false
    lateinit var nameEt:EditText; lateinit var sloganEt:EditText; lateinit var preview:Preview
    lateinit var tplRow:LinearLayout; lateinit var fontRow:LinearLayout; lateinit var status:TextView

    fun c(s:String)=Color.parseColor(s)
    fun buildTemplates(){
        val freeBg=listOf("#1565C0" to "#42A5F5","#2E7D32" to "#66BB6A","#6A1B9A" to "#AB47BC","#C62828" to "#EF5350",
            "#EF6C00" to "#FFA726","#00838F" to "#26C6DA","#283593" to "#5C6BC0","#4E342E" to "#8D6E63",
            "#37474F
