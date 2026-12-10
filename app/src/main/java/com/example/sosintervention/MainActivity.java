package com.example.sosintervention;

import android.content.Intent;
import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    // 1 - el liste el kamla mta3 kol el experts (ma tet8ayyarsh abadan)
    private ArrayList<Expert> tousLesExperts;
    // 2 - el liste elli dhahra tawa fi el ListView (tet8ayyar 7asb el filtre)
    private ArrayList<Expert> listeAffichee;

    private CheckBox cbDisponibles;
    private ListView listViewExperts;
    // 3 - el adapter na3mlouh mara w7da bark w ma na3awdouch nesna3ou men jdid
    private ExpertAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 4 - nraba6ou el 3anasser mta3 el ecran (el ids lazem yeb9aw nafs el ids elli fi activity_main.xml)
        cbDisponibles = findViewById(R.id.cbDisponibles);
        listViewExperts = findViewById(R.id.listViewExperts);

        // 5 - nchargiw 12 expert 3al a9al fel memoire waktli tab da el application
        chargerExperts();

        // 6 - fel bidaya net7ou el liste el kamla
        listeAffichee = new ArrayList<>(tousLesExperts);

        // 7 - na3mlou el adapter mara w7da w nrabtouh bel ListView
        adapter = new ExpertAdapter(this, listeAffichee);
        listViewExperts.setAdapter(adapter);

        // 8 - waktli net7ou wala nna7iw el coche, nbadlou el adapter el mawjoud bidou ma na3mlou wa7ed jdid
        cbDisponibles.setOnCheckedChangeListener((buttonView, isChecked) -> appliquerFiltre(isChecked));

        // 9 - waktli nenzlou 3la ligne, nel7ou DetailActivity b Intent explicite
        listViewExperts.setOnItemClickListener((parent, view, position, id) -> {
            // 10 - na5dhou el expert men el adapter (el liste elli dhahra) mouch men el liste el kamla
            Expert e = adapter.getItem(position);
            if (e == null) return;

            Intent intent = new Intent(MainActivity.this, DetailActivity.class);
            intent.putExtra(Constants.AS_EXPERT_NOM, e.getNom());
            intent.putExtra(Constants.AS_EXPERT_SPECIALITE, e.getSpecialite());
            intent.putExtra(Constants.AS_EXPERT_TARIF, e.getTarifHoraire());
            intent.putExtra(Constants.AS_EXPERT_TELEPHONE, e.getTelephone());
            intent.putExtra(Constants.AS_EXPERT_EMAIL, e.getEmail());
            intent.putExtra(Constants.AS_EXPERT_LATITUDE, e.getLatitude());
            intent.putExtra(Constants.AS_EXPERT_LONGITUDE, e.getLongitude());
            intent.putExtra(Constants.AS_EXPERT_DISPONIBLE, e.isEstDisponible());
            intent.putExtra(Constants.AS_EXPERT_ICONE, e.getIconeResId());
            // 11 - el tartib yebda men 1 w el total houwa 3adad el 3anasser elli dhahrin tawa
            intent.putExtra(Constants.AS_EXPERT_POSITION, position + 1);
            intent.putExtra(Constants.AS_EXPERT_TOTAL, adapter.getCount());
            startActivity(intent);
        });
    }

    // 12 - net7asslou 3al filtre 3la nafs el adapter: clear, ba3dha addAll, ba3dha notifyDataSetChanged
    private void appliquerFiltre(boolean seulementDisponibles) {
        ArrayList<Expert> resultat = new ArrayList<>();
        for (Expert e : tousLesExperts) {
            if (!seulementDisponibles || e.isEstDisponible()) {
                resultat.add(e);
            }
        }
        adapter.clear();
        adapter.addAll(resultat);
        adapter.notifyDataSetChanged();
    }

    // 13 - na3mlou liste mta3 el experts (asemi w arkam wahmiyin, w ihdathiyat 7a9i9iyin mta3 mdon tounsiya)
    // 14 - el icones lazem ykounou mawjoudin fi dossier drawable (el 12 elli 3malnehom)
    private void chargerExperts() {
        tousLesExperts = new ArrayList<>();

        tousLesExperts.add(new Expert("Mohamed Trabelsi", "Plombier", 45,
                "+21620111001", "m.trabelsi@sos.tn", 36.8065, 10.1815, true, R.drawable.ic_plombier));
        // 15 - mouch mawjoud w soumou akbar men 50 (yetbaa9 3lih el style el khass)
        tousLesExperts.add(new Expert("Sami Ben Ali", "Serrurier", 60,
                "+21620111002", "s.benali@sos.tn", 34.7406, 10.7603, false, R.drawable.ic_serrurier));
        tousLesExperts.add(new Expert("Karim Jebali", "Réparateur de machine à café", 35,
                "+21620111003", "k.jebali@sos.tn", 35.8256, 10.6084, true, R.drawable.ic_cafe));
        tousLesExperts.add(new Expert("Anis Gharbi", "Réparateur Telecom", 55,
                "+21620111004", "a.gharbi@sos.tn", 36.8665, 10.1647, true, R.drawable.ic_telecom));
        // 16 - mouch mawjoud w soumou 50 bidhabt (ma yetbaa9ch 3lih el chart 5ater lazem akbar be tari9a sarema)
        tousLesExperts.add(new Expert("Hichem Mansour", "Électricien", 50,
                "+21620111005", "h.mansour@sos.tn", 36.7533, 10.2189, false, R.drawable.ic_electricien));
        tousLesExperts.add(new Expert("Walid Saidi", "Climaticien", 70,
                "+21620111006", "w.saidi@sos.tn", 37.2744, 9.8739, false, R.drawable.ic_climatisation));
        tousLesExperts.add(new Expert("Nizar Khemiri", "Vitrier", 40,
                "+21620111007", "n.khemiri@sos.tn", 36.4513, 10.7357, true, R.drawable.ic_vitrier));
        tousLesExperts.add(new Expert("Fares Dridi", "Chauffagiste", 65,
                "+21620111008", "f.dridi@sos.tn", 35.7643, 10.8113, true, R.drawable.ic_chauffagiste));
        tousLesExperts.add(new Expert("Slim Hamdi", "Menuisier", 48,
                "+21620111009", "s.hamdi@sos.tn", 33.8815, 10.0982, false, R.drawable.ic_menuisier));
        tousLesExperts.add(new Expert("Rami Chaouch", "Antenniste", 30,
                "+21620111010", "r.chaouch@sos.tn", 35.6781, 10.0963, true, R.drawable.ic_antenniste));
        tousLesExperts.add(new Expert("Mehdi Zouari", "Réparateur d'électroménager", 58,
                "+21620111011", "m.zouari@sos.tn", 36.8782, 10.3247, false, R.drawable.ic_electromenager));
        tousLesExperts.add(new Expert("Bilel Karray", "Peintre", 42,
                "+21620111012", "b.karray@sos.tn", 36.8101, 10.0863, true, R.drawable.ic_peintre));
    }
}