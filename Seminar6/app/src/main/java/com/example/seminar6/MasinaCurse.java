package com.example.seminar6;

import android.os.Parcel;
import android.os.Parcelable;

public class MasinaCurse implements Parcelable {
    private String model;
    private String categorie;
    private String tractiune;
    private boolean esteElectrica;
    private float rating;
    private boolean disponibila;

    public MasinaCurse(String model, String categorie, String tractiune, boolean esteElectrica, float rating, boolean disponibila) {
        this.model = model;
        this.categorie = categorie;
        this.tractiune = tractiune;
        this.esteElectrica = esteElectrica;
        this.rating = rating;
        this.disponibila = disponibila;
    }

    protected MasinaCurse(Parcel in) {
        model = in.readString();
        categorie = in.readString();
        tractiune = in.readString();
        esteElectrica = in.readByte() != 0;
        rating = in.readFloat();
        disponibila = in.readByte() != 0;
    }

    public static final Creator<MasinaCurse> CREATOR = new Creator<MasinaCurse>() {
        @Override
        public MasinaCurse createFromParcel(Parcel in) {
            return new MasinaCurse(in);
        }

        @Override
        public MasinaCurse[] newArray(int size) {
            return new MasinaCurse[size];
        }
    };

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(model);
        dest.writeString(categorie);
        dest.writeString(tractiune);
        dest.writeByte((byte) (esteElectrica ? 1 : 0));
        dest.writeFloat(rating);
        dest.writeByte((byte) (disponibila ? 1 : 0));
    }

    public String getModel() { return model; }
    public String getCategorie() { return categorie; }
    public String getTractiune() { return tractiune; }
    public boolean isEsteElectrica() { return esteElectrica; }
    public float getRating() { return rating; }
    public boolean isDisponibila() { return disponibila; }

    @Override
    public String toString() {
        return model + " (" + categorie + ") - Tractiune: " + tractiune +
                ", Rating: " + rating + ", Electrica: " + (esteElectrica ? "Da" : "Nu") +
                ", Disponibila: " + (disponibila ? "Da" : "Nu");
    }
}