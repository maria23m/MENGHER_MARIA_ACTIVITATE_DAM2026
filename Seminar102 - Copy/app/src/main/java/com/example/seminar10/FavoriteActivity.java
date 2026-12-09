package com.example.seminar10;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class FavoriteActivity extends AppCompatActivity {

    private final List<Sportiv> favorite = new ArrayList<>();
    private ArrayAdapter<Sportiv> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favorite);

        ListView listView = findViewById(R.id.listViewFav);
        adapter = new ArrayAdapter<Sportiv>(this, android.R.layout.simple_list_item_1, favorite) {
            @Override
            public View getView(int position, View convertView, ViewGroup parent) {
                View v = super.getView(position, convertView, parent);
                SettingsHelper.apply(getContext(), v);
                return v;
            }
        };
        listView.setAdapter(adapter);

        // long click -> scoate din favorite
        listView.setOnItemLongClickListener((parent, view, position, id) -> {
            Sportiv s = favorite.get(position);
            FavoriteStore.remove(this, s.getId());
            Toast.makeText(this, s.getNume() + " scos din favorite", Toast.LENGTH_SHORT).show();
            incarca();
            return true;
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        SettingsHelper.apply(this, findViewById(android.R.id.content));
        incarca();
    }

    private void incarca() {
        favorite.clear();
        favorite.addAll(FavoriteStore.getAll(this));
        adapter.notifyDataSetChanged();
    }
}