package com.example.sosintervention;

import java.util.ArrayList;

// DonneesExperts : fiha el liste mte3 les experts elli bech nchargiwha fel demarrage
public class DonneesExperts {

    // methode static : traja3 ArrayList fiha 12 experts (disponibles w indisponibles)
    public static ArrayList<Expert> getListeExperts() {
        ArrayList<Expert> liste = new ArrayList<>();

        // nzidou les experts wa7ed wa7ed

        liste.add(new Expert("Ahmed Ben Salah", "Plombier", 35,
                "+21622345678", "ahmed.bensalah@sos-intervention.tn",
                36.8625, 10.1956, true, R.drawable.ic_plombier));

        liste.add(new Expert("Sami Trabelsi", "Électricien", 40,
                "+21623456789", "sami.trabelsi@sos-intervention.tn",
                36.8782, 10.3247, true, R.drawable.ic_electricien));

        // indisponible w tarif > 50 : el ligne lezem tkoun grise w el tarif a7mer barre
        liste.add(new Expert("Karim Jaziri", "Serrurier", 60,
                "+21624567890", "karim.jaziri@sos-intervention.tn",
                36.8092, 10.1342, false, R.drawable.ic_serrurier));

        liste.add(new Expert("Mohamed Ayari", "Réparateur machine à café", 30,
                "+21625678901", "mohamed.ayari@sos-intervention.tn",
                36.7531, 10.2189, true, R.drawable.ic_cafe));

        // indisponible ama tarif <= 50 : style normal
        liste.add(new Expert("Yassine Gharbi", "Réparateur Telecom", 45,
                "+21626789012", "yassine.gharbi@sos-intervention.tn",
                36.8101, 10.0956, false, R.drawable.ic_telecom));

        // tarif > 50 ama disponible : style normal
        liste.add(new Expert("Walid Mansouri", "Climatisation", 70,
                "+21627890123", "walid.mansouri@sos-intervention.tn",
                36.8380, 10.2400, true, R.drawable.ic_climatisation));

        liste.add(new Expert("Hichem Chaabane", "Vitrier", 55,
                "+21628901234", "hichem.chaabane@sos-intervention.tn",
                36.8400, 10.1800, false, R.drawable.ic_vitrier));

        liste.add(new Expert("Nabil Hammami", "Réparateur électroménager", 38,
                "+21629012345", "nabil.hammami@sos-intervention.tn",
                36.8528, 10.3233, true, R.drawable.ic_electromenager));

        liste.add(new Expert("Rania Khelifi", "Plombier", 52,
                "+21650123456", "rania.khelifi@sos-intervention.tn",
                36.8065, 10.1815, false, R.drawable.ic_plombier));

        // tarif = 50 bedhabt : mouch "strictement superieur", donc style normal
        liste.add(new Expert("Slim Dridi", "Électricien", 50,
                "+21651234567", "slim.dridi@sos-intervention.tn",
                36.7436, 10.3083, false, R.drawable.ic_electricien));

        liste.add(new Expert("Amina Belhadj", "Serrurier", 45,
                "+21652345678", "amina.belhadj@sos-intervention.tn",
                36.7690, 10.2330, true, R.drawable.ic_serrurier));

        liste.add(new Expert("Fares Mejri", "Climatisation", 65,
                "+21653456789", "fares.mejri@sos-intervention.tn",
                36.7300, 10.2100, true, R.drawable.ic_climatisation));

        // nraj3ou el liste kamla
        return liste;
    }
}