package com.example.seminar10;

import android.content.Context;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public class FileHelper {

    public static final String FILE_NAME = "sportivi.txt";

    // adauga o linie noua la finalul fisierului (MODE_APPEND)
    public static void append(Context context, Sportiv s) throws IOException {
        String linie = s.getNume() + "," + s.getCentura() + "," + s.getVarsta() + "\n";
        try (FileOutputStream fos = context.openFileOutput(FILE_NAME, Context.MODE_APPEND)) {
            fos.write(linie.getBytes(StandardCharsets.UTF_8));
        }
    }

    // citeste tot continutul fisierului ("" daca nu exista)
    public static String read(Context context) {
        StringBuilder sb = new StringBuilder();
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(context.openFileInput(FILE_NAME), StandardCharsets.UTF_8))) {
            String linie;
            while ((linie = br.readLine()) != null) {
                sb.append(linie).append("\n");
            }
        } catch (FileNotFoundException e) {
            return "";
        } catch (IOException e) {
            return "Eroare la citire: " + e.getMessage();
        }
        return sb.toString();
    }
}