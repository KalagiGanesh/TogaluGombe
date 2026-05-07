package com.example.togalugombe.util

import android.content.Context
import android.content.ContextWrapper
import android.content.res.Configuration
import android.os.Build
import androidx.core.content.edit
import java.util.Locale

class LanguageManager(private val context: Context) {

    private val prefs = context.getSharedPreferences("settings", Context.MODE_PRIVATE)

    fun setLanguage(language: String) {
        prefs.edit {
            putString("selected_language", language)
        }
    }

    fun getLanguage(): String {
        return prefs.getString("selected_language", "en") ?: "en"
    }

    fun updateResource(context: Context): ContextWrapper {
        val language = getLanguage()
        val locale = Locale(language)
        Locale.setDefault(locale)
        val config = Configuration(context.resources.configuration)
        
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            config.setLocale(locale)
            return ContextWrapper(context.createConfigurationContext(config))
        } else {
            @Suppress("DEPRECATION")
            config.locale = locale
            @Suppress("DEPRECATION")
            context.resources.updateConfiguration(config, context.resources.displayMetrics)
            return ContextWrapper(context)
        }
    }
}
