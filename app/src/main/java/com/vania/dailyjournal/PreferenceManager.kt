package com.vania.dailyjournal

import android.content.Context
import android.content.SharedPreferences

class PreferenceManager(context: Context) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences(Contants.PrefsKeys.PREF_NAME, Context.MODE_PRIVATE)

    var isSetupDone: Boolean
        get() = prefs.getBoolean(Contants.PrefsKeys.KEY_IS_SETUP, false)
        set(value) = prefs.edit().putBoolean(Contants.PrefsKeys.KEY_IS_SETUP, value).apply()

    var userName: String?
        get() = prefs.getString(Contants.PrefsKeys.KEY_USER_NAME, "")
        set(value) = prefs.edit().putString(Contants.PrefsKeys.KEY_USER_NAME, value).apply()

    var isDarkMode: Boolean
        get() = prefs.getBoolean(Contants.PrefsKeys.KEY_DARK_MODE, false)
        set(value) = prefs.edit().putBoolean(Contants.PrefsKeys.KEY_DARK_MODE, value).apply()
}
