package com.example.seminar6;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.List;

public class MasinaCurseAdapter extends BaseAdapter {

    private List<MasinaCurse> masini;
    private Context ctx;
    private int resursaLayout;

    public MasinaCurseAdapter(List<MasinaCurse> masini, Context ctx, int resursaLayout) {
        this.masini = masini;
        this.ctx = ctx;
        this.resursaLayout = resursaLayout;
    }

    @Override
    public int getCount() {
        return masini.size();
    }

    @Override
    public Object getItem(int i) {
        return masini.get(i);
    }

    @Override
    public long getItemId(int i) {
        return i;
    }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            LayoutInflater inflater = LayoutInflater.from(ctx);
            view = inflater.inflate(resursaLayout, viewGroup, false);
        }

        TextView tvModel = view.findViewById(R.id.tvModel);
        TextView tvDetalii = view.findViewById(R.id.tvDetalii);
        TextView tvStatus = view.findViewById(R.id.tvStatus);

        MasinaCurse masina = (MasinaCurse) getItem(i);
        tvModel.setText(masina.getModel() + " (" + masina.getCategorie() + ")");
        tvDetalii.setText("Tractiune: " + masina.getTractiune() + " | Rating: " + masina.getRating() + " stele");
        tvStatus.setText("Electrica: " + (masina.isEsteElectrica() ? "Da" : "Nu") + " | Disponibila: " + (masina.isDisponibila() ? "Da" : "Nu"));

        return view;
    }
}