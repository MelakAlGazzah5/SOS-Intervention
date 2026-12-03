package com.example.sosintervention;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.DecimalFormat;

// DetailActivity : el fiche d'intervention mte3 expert wa7ed
public class DetailActivity extends AppCompatActivity {

    // les cles mte3 les putExtra
    public static final String MG_EXPERT_NOM = "MG_EXPERT_NOM";
    public static final String MG_EXPERT_SPECIALITE = "MG_EXPERT_SPECIALITE";
    public static final String MG_EXPERT_TARIF = "MG_EXPERT_TARIF";
    public static final String MG_EXPERT_TELEPHONE = "MG_EXPERT_TELEPHONE";
    public static final String MG_EXPERT_EMAIL = "MG_EXPERT_EMAIL";
    public static final String MG_EXPERT_LATITUDE = "MG_EXPERT_LATITUDE";
    public static final String MG_EXPERT_LONGITUDE = "MG_EXPERT_LONGITUDE";
    public static final String MG_EXPERT_DISPONIBLE = "MG_EXPERT_DISPONIBLE";
    public static final String MG_EXPERT_ICONE = "MG_EXPERT_ICONE";
    public static final String MG_EXPERT_POSITION = "MG_EXPERT_POSITION";
    public static final String MG_EXPERT_TOTAL = "MG_EXPERT_TOTAL";

    // el signature : el message mte3 el devis lezem youfa b esmi w la9bi
    private static final String SIGNATURE = "Melak Gazzah";

    // les donnees mte3 el expert : n5abiwhom bech nesta3mlouhom ba3d fel boutons
    private String nom;
    private String specialite;
    private double tarif;
    private String telephone;
    private String email;
    private double latitude;
    private double longitude;
    private boolean disponible;
    private int iconeResId;
    private int position;
    private int total;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detail);
        // code mte3 Android Studio : y5alli espace lel barre el fou9aniya w el louta
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // nrecuperiw les donnees elli b3athha MainActivity
        recupererDonnees();

        // n3abiw el fiche b les donnees
        afficherProfil();

        // nrabtou les boutons b les actions mte3hom
        configurerBoutons();
    }

    // recupererDonnees : na9raw les extras mte3 el Intent b les cles MG_
    private void recupererDonnees() {
        Intent intent = getIntent();

        nom = intent.getStringExtra(MG_EXPERT_NOM);
        specialite = intent.getStringExtra(MG_EXPERT_SPECIALITE);
        tarif = intent.getDoubleExtra(MG_EXPERT_TARIF, 0);
        telephone = intent.getStringExtra(MG_EXPERT_TELEPHONE);
        email = intent.getStringExtra(MG_EXPERT_EMAIL);
        latitude = intent.getDoubleExtra(MG_EXPERT_LATITUDE, 0);
        longitude = intent.getDoubleExtra(MG_EXPERT_LONGITUDE, 0);
        disponible = intent.getBooleanExtra(MG_EXPERT_DISPONIBLE, false);
        iconeResId = intent.getIntExtra(MG_EXPERT_ICONE, 0);
        position = intent.getIntExtra(MG_EXPERT_POSITION, 0);
        total = intent.getIntExtra(MG_EXPERT_TOTAL, 0);
    }

    // afficherProfil : n7ottou les donnees fel vues mte3 el layout
    private void afficherProfil() {
        TextView txtRang = findViewById(R.id.txtRang);
        ImageView imgIcone = findViewById(R.id.imgIcone);
        TextView txtNom = findViewById(R.id.txtNom);
        TextView txtSpecialite = findViewById(R.id.txtSpecialite);
        TextView txtDisponibilite = findViewById(R.id.txtDisponibilite);
        TextView txtTarif = findViewById(R.id.txtTarif);
        TextView txtTelephone = findViewById(R.id.txtTelephone);
        TextView txtEmail = findViewById(R.id.txtEmail);
        TextView txtPosition = findViewById(R.id.txtPosition);

        // el rang : Intervenant n°4 sur 12
        txtRang.setText("Intervenant n°" + position + " sur " + total);

        // el icone (ken famma wa7da)
        if (iconeResId != 0) {
            imgIcone.setImageResource(iconeResId);
        }

        txtNom.setText(nom);
        txtSpecialite.setText(specialite);

        // disponible en vert, indisponible en rouge
        if (disponible) {
            txtDisponibilite.setText("Disponible");
            txtDisponibilite.setTextColor(ContextCompat.getColor(this, R.color.vert_disponible));
        } else {
            txtDisponibilite.setText("Indisponible");
            txtDisponibilite.setTextColor(ContextCompat.getColor(this, R.color.rouge_indisponible));
        }

        // el tarif : 45 -> "45", 45.5 -> "45.5"
        DecimalFormat formatTarif = new DecimalFormat("0.##");
        txtTarif.setText("Tarif horaire : " + formatTarif.format(tarif) + " DT/h");

        txtTelephone.setText("Téléphone : " + telephone);
        txtEmail.setText("Email : " + email);
        txtPosition.setText("Position GPS : " + latitude + ", " + longitude);
    }

    // configurerBoutons : kol bouton w l'action mte3ou
    private void configurerBoutons() {
        // bouton Appeler
        Button btnAppeler = findViewById(R.id.btnAppeler);
        btnAppeler.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                appeler();
            }
        });

        // bouton Localiser
        Button btnLocaliser = findViewById(R.id.btnLocaliser);
        btnLocaliser.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                localiser();
            }
        });

        // bouton Demander un devis
        Button btnDevis = findViewById(R.id.btnDevis);
        btnDevis.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                demanderDevis();
            }
        });
    }

    // appeler : y7el el composeur b noumrou mte3 el expert (ma y3aytch wa7dou)
    private void appeler() {
        Intent intent = new Intent(Intent.ACTION_DIAL);
        intent.setData(Uri.parse("tel:" + telephone));
        lancerIntentImplicite(intent, "Aucune application téléphone disponible pour appeler cet expert.");
    }

    // localiser : y7el el carte 3la el position GPS mte3 el expert
    private void localiser() {
        // geo:lat,lng?q=lat,lng(Esm) : el carte tet7al 3al position w t7ott 3lamet b esm el expert
        String coordonnees = latitude + "," + longitude;
        Uri uri = Uri.parse("geo:" + coordonnees + "?q=" + coordonnees + "(" + Uri.encode(nom) + ")");

        Intent intent = new Intent(Intent.ACTION_VIEW, uri);
        lancerIntentImplicite(intent, "Aucune application de cartographie disponible pour localiser cet expert.");
    }

    // demanderDevis : y7el el email (wala SMS ken ma famech email) b message jehez
    private void demanderDevis() {
        String objet = "Demande de devis - " + specialite + " (" + nom + ")";
        String message = construireMessageDevis();

        // 1) Email : ACTION_SENDTO b mailto (el destinataire, l'objet w el message)
        Intent intentEmail = new Intent(Intent.ACTION_SENDTO);
        intentEmail.setData(Uri.parse("mailto:" + email
                + "?subject=" + Uri.encode(objet)
                + "&body=" + Uri.encode(message)));
        intentEmail.putExtra(Intent.EXTRA_EMAIL, new String[]{email});
        intentEmail.putExtra(Intent.EXTRA_SUBJECT, objet);
        intentEmail.putExtra(Intent.EXTRA_TEXT, message);

        if (intentEmail.resolveActivity(getPackageManager()) != null) {
            startActivity(intentEmail);
            return;
        }

        // 2) ma famech email : n9oulou lel utilisateur w njarbou SMS
        Toast.makeText(this, "Aucune application email : ouverture des SMS.", Toast.LENGTH_SHORT).show();

        Intent intentSms = new Intent(Intent.ACTION_SENDTO, Uri.parse("smsto:" + telephone));
        intentSms.putExtra("sms_body", objet + "\n\n" + message);
        lancerIntentImplicite(intentSms, "Aucune application email ou SMS disponible pour demander un devis.");
    }

    // construireMessageDevis : el message fih esm w specialite mte3 el expert, w youfa b el signature
    private String construireMessageDevis() {
        return "Bonjour " + nom + ",\n\n"
                + "J'ai besoin de vos services de " + specialite
                + " pour une intervention urgente à domicile.\n"
                + "Pourriez-vous m'envoyer un devis (tarif, disponibilité et délai d'intervention) ?\n\n"
                + "Cordialement,\n"
                + SIGNATURE;
    }

    // lancerIntentImplicite : nverifiw famma application 9bal startActivity, sinon Toast
    private void lancerIntentImplicite(Intent intent, String messageErreur) {
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            Toast.makeText(this, messageErreur, Toast.LENGTH_LONG).show();
        }
    }
}