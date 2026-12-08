package com.example.seminar6;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Switch;
import androidx.appcompat.app.AppCompatActivity;

public class AdaugareActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_adaugare);

        EditText etModel = findViewById(R.id.etModel);
        Spinner spCategorie = findViewById(R.id.spCategorie);
        RadioGroup rgTractiune = findViewById(R.id.rgTractiune);
        RadioButton rbFata = findViewById(R.id.rbFata);
        RadioButton rbSpate = findViewById(R.id.rbSpate);
        RadioButton rbIntegrala = findViewById(R.id.rbIntegrala);
        CheckBox cbElectrica = findViewById(R.id.cbElectrica);
        RatingBar rbRating = findViewById(R.id.rbRating);
        Switch swDisponibila = findViewById(R.id.swDisponibila);
        Button btnSalveaza = findViewById(R.id.btnSalveaza);

        String[] categorii = {"Formula 1", "Raliu", "Drift", "GT3"};
        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, categorii);
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spCategorie.setAdapter(spinnerAdapter);

        Intent it = getIntent();
        if (it.hasExtra("masina")) {
            MasinaCurse masina = it.getParcelableExtra("masina");
            if (masina != null) {
                etModel.setText(masina.getModel());
                for (int i = 0; i < categorii.length; i++) {
                    if (categorii[i].equals(masina.getCategorie())) {
                        spCategorie.setSelection(i);
                        break;
                    }
                }
                if ("Fata".equals(masina.getTractiune())) rbFata.setChecked(true);
                else if ("Spate".equals(masina.getTractiune())) rbSpate.setChecked(true);
                else rbIntegrala.setChecked(true);

                cbElectrica.setChecked(masina.isEsteElectrica());
                rbRating.setRating(masina.getRating());
                swDisponibila.setChecked(masina.isDisponibila());
            }
        }

        btnSalveaza.setOnClickListener(v -> {
            String model = etModel.getText().toString().trim();
            String categorie = spCategorie.getSelectedItem().toString();
            int selectedId = rgTractiune.getCheckedRadioButtonId();
            RadioButton rbSelectat = findViewById(selectedId);
            String tractiune = rbSelectat != null ? rbSelectat.getText().toString() : "Fata";
            boolean esteElectrica = cbElectrica.isChecked();
            float rating = rbRating.getRating();
            boolean disponibila = swDisponibila.isChecked();

            MasinaCurse masinaNoua = new MasinaCurse(model, categorie, tractiune, esteElectrica, rating, disponibila);
            Intent resultIntent = new Intent();
            resultIntent.putExtra("masina", masinaNoua);
            setResult(RESULT_OK, resultIntent);
            finish();
        });
    }
}