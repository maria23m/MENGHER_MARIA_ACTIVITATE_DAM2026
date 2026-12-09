package com.example.seminar10;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class FileActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_file);

        TextView tvCale = findViewById(R.id.tvCale);
        TextView tvContinut = findViewById(R.id.tvContinut);

        tvCale.setText("Fisier: " + getFilesDir().getAbsolutePath() + "/" + FileHelper.FILE_NAME);
        String continut = FileHelper.read(this);
        tvContinut.setText(continut.isEmpty() ? "Fisierul nu exista sau este gol." : continut);
    }

    @Override
    protected void onResume() {
        super.onResume();
        SettingsHelper.apply(this, findViewById(android.R.id.content));
    }
}