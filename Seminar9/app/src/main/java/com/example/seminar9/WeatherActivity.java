package com.example.seminar9;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import org.json.JSONArray;
import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class WeatherActivity extends AppCompatActivity {

    private static final String API_KEY = "zpka_9c70d01fef6f4c10b8707239f4edd9bd_02e9fc61";
    private EditText etCity;
    private Spinner spDays;
    private TextView tvResult;
    private ExecutorService executor;
    private Handler handler;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_weather);

        etCity = findViewById(R.id.etCity);
        spDays = findViewById(R.id.spDays);
        Button btnSearch = findViewById(R.id.btnSearch);
        tvResult = findViewById(R.id.tvResult);

        String[] options = {"1 zi", "5 zile"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, options);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spDays.setAdapter(adapter);

        executor = Executors.newSingleThreadExecutor();
        handler = new Handler(Looper.getMainLooper());

        btnSearch.setOnClickListener(v -> {
            String city = etCity.getText().toString().trim();
            if (!city.isEmpty()) {
                String daysEndpoint = spDays.getSelectedItemPosition() == 0 ? "1day" : "5day";
                fetchWeather(city, daysEndpoint);
            }
        });
    }

    private void fetchWeather(String city, String daysEndpoint) {
        executor.execute(() -> {
            try {
                String cityUrl = "https://dataservice.accuweather.com/locations/v1/cities/search?q="
                        + URLEncoder.encode(city, "UTF-8");
                String cityResponse = readUrl(cityUrl);

                JSONArray cityArray = new JSONArray(cityResponse);
                JSONObject cityObject = cityArray.getJSONObject(0);
                String cityKey = cityObject.getString("Key");

                String forecastUrl = "https://dataservice.accuweather.com/forecasts/v1/daily/"
                        + daysEndpoint + "/" + cityKey + "?metric=true";
                String forecastResponse = readUrl(forecastUrl);

                JSONObject forecastObject = new JSONObject(forecastResponse);
                JSONArray dailyForecasts = forecastObject.getJSONArray("DailyForecasts");

                StringBuilder resultBuilder = new StringBuilder();
                for (int i = 0; i < dailyForecasts.length(); i++) {
                    JSONObject day = dailyForecasts.getJSONObject(i);
                    String date = day.getString("Date").substring(0, 10);
                    JSONObject temp = day.getJSONObject("Temperature");
                    JSONObject min = temp.getJSONObject("Minimum");
                    JSONObject max = temp.getJSONObject("Maximum");

                    resultBuilder.append(date)
                            .append(": Min ")
                            .append(min.getDouble("Value"))
                            .append(" ")
                            .append(min.getString("Unit"))
                            .append(" / Max ")
                            .append(max.getDouble("Value"))
                            .append(" ")
                            .append(max.getString("Unit"))
                            .append("\n");
                }

                String finalResult = resultBuilder.toString();
                handler.post(() -> tvResult.setText(finalResult));
            } catch (Exception e) {
                handler.post(() -> tvResult.setText("Eroare: " + e.getMessage()));
            }
        });
    }

    private String readUrl(String link) throws Exception {
        URL url = new URL(link);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestProperty("Authorization", "Bearer " + API_KEY);
        BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        StringBuilder builder = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            builder.append(line);
        }
        reader.close();
        conn.disconnect();
        return builder.toString();
    }
}