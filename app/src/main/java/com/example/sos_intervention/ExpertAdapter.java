package com.example.sos_intervention;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;
public class ExpertAdapter extends ArrayAdapter<Expert> {
    public ExpertAdapter(Context context, List<Expert> experts) {
        super(context, 0, experts);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_expert, parent, false);
        }
        Expert e = getItem(position);
        ImageView img = convertView.findViewById(R.id.imgIcone);
        TextView nom = convertView.findViewById(R.id.txtNom);
        TextView spec = convertView.findViewById(R.id.txtSpecialite);
        TextView tarif = convertView.findViewById(R.id.txtTarif);
        View pastille = convertView.findViewById(R.id.viewDispo);

        // ملء البيانات
        img.setImageResource(e.getIconeResId());
        nom.setText(e.getNom());
        spec.setText(e.getSpecialite());
        tarif.setText(e.getTarifHoraire() + " DT/h");

        if (e.isEstDisponible()) {
            pastille.setBackgroundResource(R.drawable.pastille_verte);
        } else {
            pastille.setBackgroundResource(R.drawable.pastille_rouge);
        }

        if (!e.isEstDisponible() && e.getTarifHoraire() > 50) {
            convertView.setBackgroundColor(Color.LTGRAY);
            tarif.setTextColor(Color.RED);
            tarif.setPaintFlags(tarif.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        } else {
            convertView.setBackgroundColor(Color.TRANSPARENT);
            tarif.setTextColor(Color.BLACK);
            tarif.setPaintFlags(tarif.getPaintFlags() & ~Paint.STRIKE_THRU_TEXT_FLAG);
        }

        return convertView;
    }
}