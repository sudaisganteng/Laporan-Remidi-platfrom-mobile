package com.sudais.notesapp.utils;

import android.content.Context;
import android.content.SharedPreferences;

public class ThemePreference {

    private static final String PREF = "theme_setting";
    private static final String KEY = "dark_mode";

    public static void setDarkMode(Context context, boolean dark) {
        SharedPreferences prefs = context.getSharedPreferences(PREF, Context.MODE_PRIVATE);
        prefs.edit().putBoolean(KEY, dark).apply();
    }

    public static boolean isDarkMode(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREF, Context.MODE_PRIVATE);
        return prefs.getBoolean(KEY, false);
    }
}