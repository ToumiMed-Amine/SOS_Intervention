package com.example.sos_intervention;

import java.util.ArrayList;

// صنف يحمّل قائمة الخبراء في الذاكرة عند تشغيل التطبيق
public class ExpertData {

    public static ArrayList<Expert> chargerExperts() {

        ArrayList<Expert> liste = new ArrayList<>();
        int icone = R.drawable.ic_expert;

        liste.add(new Expert("Ahmed Ben Salah", "Plombier", 35.0,
                "+21620111222", "ahmed.plombier@mail.tn", 36.8065, 10.1815, true, icone));
        liste.add(new Expert("Sami Trabelsi", "Serrurier", 60.0,
                "+21621222333", "sami.serrurier@mail.tn", 36.8190, 10.1658, false, icone));
        liste.add(new Expert("Mohamed Gharbi", "Electricien", 45.0,
                "+21622333444", "mohamed.elec@mail.tn", 36.8625, 10.1956, true, icone));
        liste.add(new Expert("Karim Jlassi", "Reparateur Telecom", 55.0,
                "+21623444555", "karim.telecom@mail.tn", 36.7948, 10.1432, false, icone));
        liste.add(new Expert("Walid Mansouri", "Reparateur machine a cafe", 40.0,
                "+21624555666", "walid.cafe@mail.tn", 36.8442, 10.2113, true, icone));
        liste.add(new Expert("Nabil Hammami", "Climatisation", 70.0,
                "+21625666777", "nabil.clim@mail.tn", 36.8001, 10.1871, false, icone));
        liste.add(new Expert("Fares Bouzid", "Plombier", 50.0,
                "+21626777888", "fares.plombier@mail.tn", 36.8330, 10.2300, true, icone));
        liste.add(new Expert("Slim Chaabane", "Serrurier", 30.0,
                "+21627888999", "slim.serrurier@mail.tn", 36.8512, 10.1704, false, icone));
        liste.add(new Expert("Houssem Ayari", "Electromenager", 65.0,
                "+21628999000", "houssem.electro@mail.tn", 36.8077, 10.1250, false, icone));
        liste.add(new Expert("Anis Dridi", "Vitrier", 42.0,
                "+21629000111", "anis.vitrier@mail.tn", 36.8729, 10.2236, true, icone));
        liste.add(new Expert("Rami Khemiri", "Peintre", 38.0,
                "+21620123456", "rami.peintre@mail.tn", 36.7890, 10.1990, true, icone));
        liste.add(new Expert("Yassine Mejri", "Reparateur Telecom", 80.0,
                "+21621234567", "yassine.telecom@mail.tn", 36.8200, 10.1500, false, icone));

        return liste;
    }
}
