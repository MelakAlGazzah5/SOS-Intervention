package com.example.sosintervention;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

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

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detail);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}