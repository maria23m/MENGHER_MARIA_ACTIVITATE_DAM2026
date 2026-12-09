package com.example.seminar10;

import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SettingsActivity extends AppCompatActivity {

    private static final String[] NUME_CULORI = {"Negru", "Rosu", "Albastru", "Verde", "Mov"};
    private static final int[] CULORI = {
            Color.BLACK, Color.RED, Color.BLUE, Color.rgb(0, 128, 0), Color.rgb(128, 0, 128)};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        EditText etDimensiune = findViewById(R.id.etDimensiune);
        Spinner spCuloare = findViewById(R.id.spCuloare);
        Button btnSalveaza = findViewById(R.id.btnSalveazaSetari);

        spCuloare.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, NUME_CULORI));

        // precompletam cu setarile curente
        SharedPreferences sp = SettingsHelper.prefs(this);
        etDimensiune.setText(String.valueOf((int) sp.getFloat(SettingsHelper.KEY_SIZE,
                SettingsHelper.DEFAULT_SIZE)));
        if (sp.contains(SettingsHelper.KEY_COLOR)) {
            int c = sp.getInt(SettingsHelper.KEY_COLOR, 0);
            for (int i = 0; i < CULORI.length; i++) {
                if (CULORI[i] == c) spCuloare.setSelection(i);
            }
        }

        btnSalveaza.setOnClickListener(v -> {
            String text = etDimensiune.getText().toString().trim();
            if (!text.matches("\\d{1,2}")) {
                Toast.makeText(this, "Dimensiune invalida (10-40)", Toast.LENGTH_SHORT).show();
                return;
            }
            int dim = Integer.parseInt(text);
            if (dim < 10 || dim > 40) {
                Toast.makeText(this, "Dimensiunea trebuie sa fie intre 10 si 40", Toast.LENGTH_SHORT).show();
                return;
            }
            SettingsHelper.prefs(this).edit()
                    .putFloat(SettingsHelper.KEY_SIZE, dim)
                    .putInt(SettingsHelper.KEY_COLOR, CULORI[spCuloare.getSelectedItemPosition()])
                    .apply();
            Toast.makeText(this, "Setari salvate", Toast.LENGTH_SHORT).show();
            finish();
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        SettingsHelper.apply(this, findViewById(android.R.id.content));
    }
}