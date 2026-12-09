package com.example.seminar10;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

// Pastreaza MAI MULTE obiecte favorite intr-un singur fisier SharedPreferences,
// sub forma unui JSON array (un element = un sportiv).
public class FavoriteStore {

    private static final String PREFS = "favorite";
    private static final String KEY = "lista";

    public static List<Sportiv> getAll(Context context) {
        List<Sportiv> rezultat = new ArrayList<>();
        SharedPreferences sp = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        try {
            JSONArray arr = new JSONArray(sp.getString(KEY, "[]"));
            for (int i = 0; i < arr.length(); i++) {
                JSONObject o = arr.getJSONObject(i);
                Sportiv s = new Sportiv(o.getString("nume"), o.getString("centura"), o.getInt("varsta"));
                s.setId(o.getInt("id"));
                rezultat.add(s);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return rezultat;
    }

    // returneaza false daca sportivul era deja la favorite
    public static boolean add(Context context, Sportiv s) {
        List<Sportiv> lista = getAll(context);
        for (Sportiv x : lista) {
            if (x.getId() == s.getId()) return false;
        }
        lista.add(s);
        save(context, lista);
        return true;
    }

    public static void remove(Context context, int id) {
        List<Sportiv> lista = getAll(context);
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getId() == id) {
                lista.remove(i);
                break;
            }
        }
        save(context, lista);
    }

    private static void save(Context context, List<Sportiv> lista) {
        JSONArray arr = new JSONArray();
        try {
            for (Sportiv s : lista) {
                JSONObject o = new JSONObject();
                o.put("id", s.getId());
                o.put("nume", s.getNume());
                o.put("centura", s.getCentura());
                o.put("varsta", s.getVarsta());
                arr.put(o);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
                .edit().putString(KEY, arr.toString()).apply();
    }
}    