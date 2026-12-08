package com.example.seminar8;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class ImaginiActivity extends AppCompatActivity {

    private List<ImaginiDomeniu> lista;
    private List<Bitmap> imagini;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_imagini);

        ListView lv = findViewById(R.id.imagini);
        imagini = new ArrayList<>();

        List<String> linkuriImagini = new ArrayList<>();
        linkuriImagini.add("https://upload.wikimedia.org/wikipedia/commons/thumb/3/3a/Cat03.jpg/320px-Cat03.jpg");
        linkuriImagini.add("https://upload.wikimedia.org/wikipedia/commons/thumb/2/26/YellowLabradorLooking_new.jpg/320px-YellowLabradorLooking_new.jpg");
        linkuriImagini.add("https://upload.wikimedia.org/wikipedia/commons/thumb/4/4d/Cat_November_2010-1a.jpg/320px-Cat_November_2010-1a.jpg");
        linkuriImagini.add("https://upload.wikimedia.org/wikipedia/commons/thumb/b/b6/Felis_catus-cat_on_snow.jpg/320px-Felis_catus-cat_on_snow.jpg");
        linkuriImagini.add("https://upload.wikimedia.org/wikipedia/commons/thumb/1/18/Dog_Breeds.jpg/320px-Dog_Breeds.jpg");

        Executor executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());

        executor.execute(() -> {
            for (String link : linkuriImagini) {
                HttpURLConnection con = null;
                try {
                    URL url = new URL(link);
                    con = (HttpURLConnection) url.openConnection();
                    con.setRequestProperty("User-Agent", "Mozilla/5.0");
                    InputStream is = con.getInputStream();
                    imagini.add(BitmapFactory.decodeStream(is));
                    is.close();
                } catch (Exception e) {
                    imagini.add(null);
                } finally {
                    if (con != null) {
                        con.disconnect();
                    }
                }
            }

            handler.post(() -> {
                lista = new ArrayList<>();
                lista.add(new ImaginiDomeniu("Pisica portocalie", imagini.get(0), "https://ro.wikipedia.org/wiki/Pisic%C4%83_de_cas%C4%83"));
                lista.add(new ImaginiDomeniu("Labrador Retriever", imagini.get(1), "https://ro.wikipedia.org/wiki/Labrador_Retriever"));
                lista.add(new ImaginiDomeniu("Pisica europeana", imagini.get(2), "https://ro.wikipedia.org/wiki/Pisic%C4%83_european%C4%83"));
                lista.add(new ImaginiDomeniu("Pisica salbatica", imagini.get(3), "https://ro.wikipedia.org/wiki/Pisic%C4%83_s%C4%83lbatic%C4%83"));
                lista.add(new ImaginiDomeniu("Rase de caini", imagini.get(4), "https://ro.wikipedia.org/wiki/C%C3%A2ine"));

                ImagineAdapter adapter = new ImagineAdapter(getApplicationContext(), R.layout.imagine_layout, lista);
                lv.setAdapter(adapter);
            });
        });

        lv.setOnItemClickListener((adapterView, view, i, l) -> {
            Intent it = new Intent(getApplicationContext(), WebViewActivity.class);
            it.putExtra("link", lista.get(i).getLink());
            startActivity(it);
        });
    }
}