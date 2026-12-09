package com.example.seminar10;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private final List<Sportiv> sportivi = new ArrayList<>();
    private ArrayAdapter<Sportiv> adapter;
    private SportivDao dao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dao = AppDatabase.getInstance(this).sportivDao();

        ListView listView = findViewById(R.id.listView);
        // adapter care aplica setarile (dimensiune/culoare) si pe elementele listei
        adapter = new ArrayAdapter<Sportiv>(this, android.R.layout.simple_list_item_1, sportivi) {
            @Override
            public View getView(int position, View convertView, ViewGroup parent) {
                View v = super.getView(position, convertView, parent);
                SettingsHelper.apply(getContext(), v);
                return v;
            }
        };
        listView.setAdapter(adapter);

        findViewById(R.id.btnAdauga).setOnClickListener(v ->
                startActivity(new Intent(this, AddActivity.class)));
        findViewById(R.id.btnCauta).setOnClickListener(v -> cauta());
        findViewById(R.id.btnFiltru).setOnClickListener(v -> filtreazaJuniori());
        findViewById(R.id.btnToti).setOnClickListener(v -> incarcaToti());
        findViewById(R.id.btnStergeTot).setOnClickListener(v -> stergeTot());
        findViewById(R.id.btnFisier).setOnClickListener(v ->
                startActivity(new Intent(this, FileActivity.class)));
        findViewById(R.id.btnFavorite).setOnClickListener(v ->
                startActivity(new Intent(this, FavoriteActivity.class)));
        findViewById(R.id.btnSetari).setOnClickListener(v ->
                startActivity(new Intent(this, SettingsActivity.class)));

        // BONUS: click pe element -> modificare
        listView.setOnItemClickListener((parent, view, position, id) -> {
            Intent intent = new Intent(this, AddActivity.class);
            intent.putExtra("id", sportivi.get(position).getId());
            startActivity(intent);
        });

        // long click -> salveaza in favorite (SharedPreferences)
        listView.setOnItemLongClickListener((parent, view, position, id) -> {
            Sportiv s = sportivi.get(position);
            boolean adaugat = FavoriteStore.add(this, s);
            Toast.makeText(this,
                    adaugat ? s.getNume() + " adaugat la favorite" : s.getNume() + " este deja la favorite",
                    Toast.LENGTH_SHORT).show();
            return true;
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        SettingsHelper.apply(this, findViewById(android.R.id.content));
        incarcaToti();
    }

    private void incarcaToti() {
        AppDatabase.executor.execute(() -> {
            List<Sportiv> rezultat = dao.getAll();
            int total = dao.count();
            runOnUiThread(() -> {
                afiseaza(rezultat);
                TextView tvTotal = findViewById(R.id.tvTotal);
                tvTotal.setText("Total in baza de date: " + total);
            });
        });
    }

    private void afiseaza(List<Sportiv> rezultat) {
        sportivi.clear();
        sportivi.addAll(rezultat);
        adapter.notifyDataSetChanged();
    }

    private void cauta() {
        EditText etCauta = findViewById(R.id.etCauta);
        String nume = etCauta.getText().toString().trim();
        AppDatabase.executor.execute(() -> {
            Sportiv s = dao.getByNume(nume);
            runOnUiThread(() -> Toast.makeText(this,
                    s == null ? "Nu exista" : s.toString(), Toast.LENGTH_LONG).show());
        });
    }

    private void filtreazaJuniori() {
        AppDatabase.executor.execute(() -> {
            List<Sportiv> rezultat = dao.getByVarsta(0, 17);
            runOnUiThread(() -> afiseaza(rezultat));
        });
    }

    private void stergeTot() {
        new AlertDialog.Builder(this)
                .setMessage("Stergi toate inregistrarile?")
                .setPositiveButton("Da", (d, w) -> {
                    AppDatabase.executor.execute(() -> dao.deleteAll());
                    incarcaToti();
                })
                .setNegativeButton("Nu", null)
                .show();
    }
}