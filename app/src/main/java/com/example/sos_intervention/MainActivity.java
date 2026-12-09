package com.example.sos_intervention;

import android.content.Intent;
import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    // Liste complète des experts
    private ArrayList<Expert> tousLesExperts;

    // Liste utilisée pour afficher les experts dans l'écran principal
    private ArrayList<Expert> expertsAffiches = new ArrayList<>();

    // Adaptateur qui relie les données à la ListView
    private ExpertAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        CheckBox checkDisponibles = findViewById(R.id.checkDisponibles);
        ListView listViewExperts = findViewById(R.id.listViewExperts);
        tousLesExperts = ExpertData.chargerExperts();

        expertsAffiches.addAll(tousLesExperts);
        adapter = new ExpertAdapter(this, expertsAffiches);
        listViewExperts.setAdapter(adapter);

        checkDisponibles.setOnCheckedChangeListener((buttonView, isChecked) -> {

            adapter.clear();

            for (Expert expert : tousLesExperts) {

                if (!isChecked || expert.isEstDisponible()) {
                    adapter.add(expert);
                }
            }
            adapter.notifyDataSetChanged();
        });
        listViewExperts.setOnItemClickListener((parent, view, position, id) -> {

            Expert expert = adapter.getItem(position);

            if (expert == null) {
                return;
            }

            Intent intent = new Intent(MainActivity.this, DetailActivity.class);

            intent.putExtra("TM_EXPERT_NOM", expert.getNom());
            intent.putExtra("TM_EXPERT_SPECIALITE", expert.getSpecialite());
            intent.putExtra("TM_EXPERT_TARIF", expert.getTarifHoraire());
            intent.putExtra("TM_EXPERT_TEL", expert.getTelephone());
            intent.putExtra("TM_EXPERT_EMAIL", expert.getEmail());
            intent.putExtra("TM_EXPERT_LAT", expert.getLatitude());
            intent.putExtra("TM_EXPERT_LNG", expert.getLongitude());
            intent.putExtra("TM_EXPERT_DISPO", expert.isEstDisponible());
            intent.putExtra("TM_EXPERT_ICONE", expert.getIconeResId());

            intent.putExtra("TM_EXPERT_POSITION", position + 1);
            intent.putExtra("TM_EXPERT_TOTAL", adapter.getCount());

            startActivity(intent);
        });
    }
}