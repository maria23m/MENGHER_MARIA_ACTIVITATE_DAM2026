package com.example.seminar10;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.io.IOException;

public class AddActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add);

        EditText etNume = findViewById(R.id.etNume);
        EditText etCentura = findViewById(R.id.etCentura);
        EditText etVarsta = findViewById(R.id.etVarsta);
        Button btnSalveaza = findViewById(R.id.btnSalveaza);

        SportivDao dao = AppDatabase.getInstance(this).sportivDao();
        int id = getIntent().getIntExtra("id", -1);

        // mod editare: precompletam campurile
        if (id != -1) {
            btnSalveaza.setText("Modifica");
            AppDatabase.executor.execute(() -> {
                Sportiv s = dao.getById(id);
                runOnUiThread(() -> {
                    etNume.setText(s.getNume());
                    etCentura.setText(s.getCentura());
                    etVarsta.setText(String.valueOf(s.getVarsta()));
                });
            });
        }

        btnSalveaza.setOnClickListener(v -> {
            String nume = etNume.getText().toString().trim();
            String centura = etCentura.getText().toString().trim();
            String varstaText = etVarsta.getText().toString().trim();

            // maxim 3 cifre, ca parseInt sa nu depaseasca int
            if (nume.isEmpty() || centura.isEmpty() || !varstaText.matches("\\d{1,3}")) {
                Toast.makeText(this, "Completeaza corect toate campurile", Toast.LENGTH_SHORT).show();
                return;
            }

            Sportiv s = new Sportiv(nume, centura, Integer.parseInt(varstaText));
            btnSalveaza.setEnabled(false);
            AppDatabase.executor.execute(() -> {
                if (id == -1) {
                    dao.insert(s);
                    // NOU: obiectul nou este adaugat si in fisier
                    try {
                        FileHelper.append(this, s);
                    } catch (IOException e) {
                        runOnUiThread(() -> Toast.makeText(this,
                                "Eroare la salvarea in fisier", Toast.LENGTH_SHORT).show());
                    }
                } else {
                    s.setId(id);
                    dao.update(s);
                }
                runOnUiThread(this::finish);
            });
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        SettingsHelper.apply(this, findViewById(android.R.id.content));
    }
}