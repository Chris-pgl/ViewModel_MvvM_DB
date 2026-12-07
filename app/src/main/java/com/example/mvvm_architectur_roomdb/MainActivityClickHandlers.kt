package com.example.mvvm_architectur_roomdb

import android.content.Context
import android.content.Intent
import android.view.View
import kotlin.jvm.java

class MainActivityClickHandlers(private val context: Context) {


    fun onFABClick(view: View) {
        val intent = Intent(context, AddNewContactActivity::class.java)
        context.startActivity(intent)
    }

}

