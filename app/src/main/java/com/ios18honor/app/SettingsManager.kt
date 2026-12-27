package com.ios18honor.app

import android.content.Context
import android.content.SharedPreferences

object SettingsManager {
    private const val PREFS_NAME = "ios18_honor_settings"
    private const val KEY_ENABLED = "enabled"
    private const val KEY_BLUR_INTENSITY = "blur_intensity"
    private const val KEY_CORNER_RADIUS = "corner_radius"
    private const val KEY_INCLUDE_CC = "include_control_center"

    private var prefs: SharedPreferences? = null

    fun init(context: Context) {
        prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    }

    fun isEnabled(context: Context): Boolean {
        return getPrefs(context).getBoolean(KEY_ENABLED, true)
    }

    fun setEnabled(context: Context, value: Boolean) {
        getPrefs(context).edit().putBoolean(KEY_ENABLED, value).apply()
    }

    fun getBlurIntensity(context: Context): Float {
        return getPrefs(context).getFloat(KEY_BLUR_INTENSITY, 0.6f)
    }

    fun setBlurIntensity(context: Context, value: Float) {
        getPrefs(context).edit().putFloat(KEY_BLUR_INTENSITY, value).apply()
    }

    fun getCornerRadius(context: Context): Float {
        return getPrefs(context).getFloat(KEY_CORNER_RADIUS, 24f)
    }

    fun setCornerRadius(context: Context, value: Float) {
        getPrefs(context).edit().putFloat(KEY_CORNER_RADIUS, value).apply()
    }

    fun isIncludeControlCenter(context: Context): Boolean {
        return getPrefs(context).getBoolean(KEY_INCLUDE_CC, true)
    }

    fun setIncludeControlCenter(context: Context, value: Boolean) {
        getPrefs(context).edit().putBoolean(KEY_INCLUDE_CC, value).apply()
    }

    private fun getPrefs(context: Context): SharedPreferences {
        if (prefs == null) {
            prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        }
        return prefs!!
    }
}
