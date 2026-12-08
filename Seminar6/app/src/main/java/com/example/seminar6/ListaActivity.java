package com.example.seminar6;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class ListaActivity extends AppCompatActivity {

    private ArrayList<MasinaCurse> masini;
    private MasinaCurseAdapter adapter;
    private int idModificat = -1;
    private static final int REQ_MODIFICA = 209;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista);

        masini = getIntent().getParcelableArrayListExtra("lista");
        if (masini == null) {
            masini = new ArrayList<>();
        }

        ListView lv = findViewById(R.id.lvMasini);
        adapter = new MasinaCurseAdapter(masini, getApplicationContext(), R.layout.row_item);
        lv.setAdapter(adapter);

        lv.setOnItemClickListener((adapterView, view, i, l) -> {
            Intent intentModifica = new Intent(getApplicationContext(), AdaugareActivity.class);
            intentModifica.putExtra("masina", masini.get(i));
            idModificat = i;
            startActivityForResult(intentModifica, REQ_MODIFICA);
        });

        lv.setOnItemLongClickListener((adapterView, view, i, l) -> {
            masini.remove(i);
            adapter.notifyDataSetChanged();
            actualizeazaRezultat();
            Toast.makeText(getApplicationContext(), "Masina stearsa!", Toast.LENGTH_SHORT).show();
            return true;
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK && requestCode == REQ_MODIFICA && data != null) {
            MasinaCurse masinaModificata = data.getParcelableExtra("masina");
            if (masinaModificata != null && idModificat != -1) {
                masini.set(idModificat, masinaModificata);
                adapter.notifyDataSetChanged();
                actualizeazaRezultat();
            }
        }
    }

    private void actualizeazaRezultat() {
        Intent resultIntent = new Intent();
        resultIntent.putParcelableArrayListExtra("lista", masini);
        setResult(RESULT_OK, resultIntent);
    }
}