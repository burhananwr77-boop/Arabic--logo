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
import android.view.ViewGroup
import android.widget.*
import java.io.File
import java.io.FileOutputStream
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.sin

class MainActivity : Activity() {
    class T(val name: String, val bg: Int, val bg2: Int, val fg: Int, val ac: Int, val shape: Int, val sym: String, val prem: Boolean)

    val
