package com.example.seminar6;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ArrayList<MasinaCurse> listaMasini = new ArrayList<>();
    private static final int REQ_ADAUGA = 100;
    private static final int REQ_LISTA = 101;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnAdauga = findViewById(R.id.btnAdauga);
        Button btnLista = findViewById(R.id.btnLista);

        btnAdauga.setOnClickListener(v -> {
            Intent it = new Intent(MainActivity.this, AdaugareActivity.class);
            startActivityForResult(it, REQ_ADAUGA);
        });

        btnLista.setOnClickListener(v -> {
            Intent it = new Intent(MainActivity.this, ListaActivity.class);
            it.putParcelableArrayListExtra("lista", listaMasini);
            startActivityForResult(it, REQ_LISTA);
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK && data != null) {
            if (requestCode == REQ_ADAUGA) {
                MasinaCurse masina = data.getParcelableExtra("masina");
                if (masina != null) {
                    listaMasini.add(masina);
                    Toast.makeText(this, "Adaugat: " + masina.toString(), Toast.LENGTH_SHORT).show();
                }
            } else if (requestCode == REQ_LISTA) {
                ArrayList<MasinaCurse> listaActualizata = data.getParcelableArrayListExtra("lista");
                if (listaActualizata != null) {
                    listaMasini = listaActualizata;
                }
            }
        }
    }
}