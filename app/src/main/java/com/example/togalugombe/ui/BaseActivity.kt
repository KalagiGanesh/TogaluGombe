package com.example.togalugombe.ui

import android.content.Context
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.togalugombe.util.LanguageManager

open class BaseActivity : AppCompatActivity() {

    lateinit var languageManager: LanguageManager

    override fun attachBaseContext(newBase: Context) {
        languageManager = LanguageManager(newBase)
        super.attachBaseContext(languageManager.updateResource(newBase))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    fun toggleLanguage() {
        val currentLang = languageManager.getLanguage()
        val newLang = if (currentLang == "en") "kn" else "en"
        languageManager.setLanguage(newLang)
        recreate()
    }
}
