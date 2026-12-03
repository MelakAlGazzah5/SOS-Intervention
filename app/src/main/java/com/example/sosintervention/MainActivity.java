package com.example.sosintervention;

import android.os.Bundle;
import android.widget.CompoundButton;
import android.widget.ListView;
import android.widget.TextView;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

// MainActivity : l'ecran el principal (l'annuaire mte3 les experts)
public class MainActivity extends AppCompatActivity {

    // el liste el kamla mte3 les experts (12) : ma tetbadelch
    private ArrayList<Expert> listeComplete;
    // el adapter : nasn3ouh mara bark
    private ExpertAdapter adapter;

    private ListView listeExperts;
    private SwitchCompat switchDisponibles;
    private TextView txtCompteur;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        // code mte3 Android Studio : y5alli espace lel barre el fou9aniya w el louta
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // norbtou les vues mte3 el layout
        listeExperts = findViewById(R.id.listeExperts);
        switchDisponibles = findViewById(R.id.switchDisponibles);
        txtCompteur = findViewById(R.id.txtCompteur);

        // nchargiw les 12 experts fel memoire wa9t el demarrage
        listeComplete = DonneesExperts.getListeExperts();

        // nasn3ou el adapter b copie mte3 el liste (mouch el liste el asliya)
        adapter = new ExpertAdapter(this, new ArrayList<>(listeComplete));
        listeExperts.setAdapter(adapter);

        // naffichiw 9addech men expert
        mettreAJourCompteur();

        // le filtre : kol ma l'utilisateur ycochi wala ydecochi el Switch
        switchDisponibles.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton bouton, boolean estCoche) {
                appliquerFiltre(estCoche);
            }
        });
        // clic 3la ligne :el fiche expert
        listeExperts.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                ouvrirDetail(position);
            }
        });
    }
    // ouvrirDetail : Intent explicite de DetailActivity m3a les infos mte3  de l expert
    private void ouvrirDetail(int position) {
        // nakhdhou el expert men el adapter (el liste el affichee, ba3d el filtre)
        Expert expert = adapter.getItem(position);
        if (expert == null) {
            return;
        }

        // Intent explicite : nesamiw l classe cible bedhabt
        Intent intent = new Intent(this, DetailActivity.class);

        // nb3athou kol les attributs mte3 el expert
        intent.putExtra(DetailActivity.MG_EXPERT_NOM, expert.getNom());
        intent.putExtra(DetailActivity.MG_EXPERT_SPECIALITE, expert.getSpecialite());
        intent.putExtra(DetailActivity.MG_EXPERT_TARIF, expert.getTarifHoraire());
        intent.putExtra(DetailActivity.MG_EXPERT_TELEPHONE, expert.getTelephone());
        intent.putExtra(DetailActivity.MG_EXPERT_EMAIL, expert.getEmail());
        intent.putExtra(DetailActivity.MG_EXPERT_LATITUDE, expert.getLatitude());
        intent.putExtra(DetailActivity.MG_EXPERT_LONGITUDE, expert.getLongitude());
        intent.putExtra(DetailActivity.MG_EXPERT_DISPONIBLE, expert.isEstDisponible());
        intent.putExtra(DetailActivity.MG_EXPERT_ICONE, expert.getIconeResId());

        // rang fel liste el affichee (position tebda men 0, donc +1) w el total
        intent.putExtra(DetailActivity.MG_EXPERT_POSITION, position + 1);
        intent.putExtra(DetailActivity.MG_EXPERT_TOTAL, adapter.getCount());

        startActivity(intent);
    }

    // appliquerFiltre : t7adher el liste el jdida w tbadelha fi nafs el adapter
    private void appliquerFiltre(boolean disponiblesSeulement) {
        ArrayList<Expert> listeFiltree = new ArrayList<>();

        // nfarzou men el liste el kamla
        for (Expert expert : listeComplete) {
            if (!disponiblesSeulement || expert.isEstDisponible()) {
                listeFiltree.add(expert);
            }
        }

        // nbadlou el contenu mte3 nafs el adapter (ma8ir new ExpertAdapter)
        adapter.mettreAJour(listeFiltree);
        mettreAJourCompteur();
    }

    // compteur : yaffichi 9addech men expert fel liste taw
    private void mettreAJourCompteur() {
        txtCompteur.setText(adapter.getCount() + " experts affichés");
    }
}