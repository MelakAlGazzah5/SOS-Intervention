package com.example.sosintervention;

import android.os.Bundle;
import android.widget.ListView;
import android.widget.TextView;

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
    protected void onCreate(Bundle savedInstanceState) {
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
    }

    // compteur : yaffichi 9addech men expert fel liste taw
    private void mettreAJourCompteur() {
        txtCompteur.setText(adapter.getCount() + " experts affichés");
    }
}