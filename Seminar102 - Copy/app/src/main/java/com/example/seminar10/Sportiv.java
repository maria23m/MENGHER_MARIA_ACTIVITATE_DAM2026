package com.example.seminar10;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "sportivi")
public class Sportiv {

    @PrimaryKey(autoGenerate = true)
    private int id;
    private String nume;
    private String centura;
    private int varsta;

    public Sportiv(String nume, String centura, int varsta) {
        this.nume = nume;
        this.centura = centura;
        this.varsta = varsta;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNume() { return nume; }
    public void setNume(String nume) { this.nume = nume; }
    public String getCentura() { return centura; }
    public void setCentura(String centura) { this.centura = centura; }
    public int getVarsta() { return varsta; }
    public void setVarsta(int varsta) { this.varsta = varsta; }

    @Override
    public String toString() {
        return nume + " | centura " + centura + " | " + varsta + " ani";
    }
}