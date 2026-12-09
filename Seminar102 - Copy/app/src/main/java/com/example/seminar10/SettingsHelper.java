package com.example.seminar10;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.TextView;

public class SettingsHelper {

    public static final String PREFS = "setari";
    public static final String KEY_SIZE = "dimensiune";
    public static final String KEY_COLOR = "culoare";
    public static final float DEFAULT_SIZE = 16f;

    public static SharedPreferences prefs(Context c) {
        return c.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }

    // aplica dimensiunea si culoarea pe toate TextView-urile (inclusiv Button/EditText) din view
    public static void apply(Context context, View root) {
        if (root == null) return;
        SharedPreferences sp = prefs(context);
        float size = sp.getFloat(KEY_SIZE, DEFAULT_SIZE);
        boolean areCuloare = sp.contains(KEY_COLOR);
        int culoare = sp.getInt(KEY_COLOR, 0);
        applyRec(root, size, areCuloare, culoare);
    }

    private static void applyRec(View v, float size, boolean areCuloare, int culoare) {
        if (v instanceof TextView) {
            TextView t = (TextView) v;
            t.setTextSize(size);
            if (areCuloare) t.setTextColor(culoare);
        }
        // ListView/Spinner se trateaza separat (in getView-ul adapterului)
        if (v instanceof ViewGroup && !(v instanceof AdapterView)) {
            ViewGroup g = (ViewGroup) v;
            for (int i = 0; i < g.getChildCount(); i++) {
                applyRec(g.getChildAt(i), size, areCuloare, culoare);
            }
        }
    }
}