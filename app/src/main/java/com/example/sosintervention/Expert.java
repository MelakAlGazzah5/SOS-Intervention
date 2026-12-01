package com.example.sosintervention;

// el classe Expert : tmathel kol ouvrier wala expert fel l annuaire
public class Expert {

    // 1 les attributs : 9 attributs kima l enonce
    private String nom;
    private String specialite;
    private double tarifHoraire;
    private String telephone;
    private String email;
    private double latitude;
    private double longitude;
    private boolean estDisponible;
    private int iconeResId;        // el id mte3 el image fel drawable

    // 2 constructeur: yasna3 expert jdid b les 9 attributs mte3ou
    public Expert(String nom, String specialite, double tarifHoraire,
                  String telephone, String email,
                  double latitude, double longitude,
                  boolean estDisponible, int iconeResId) {
        this.nom = nom;
        this.specialite = specialite;
        this.tarifHoraire = tarifHoraire;
        this.telephone = telephone;
        this.email = email;
        this.latitude = latitude;
        this.longitude = longitude;
        this.estDisponible = estDisponible;
        this.iconeResId = iconeResId;
    }

    // 3 getters
    public String getNom() { return nom; }
    public String getSpecialite() { return specialite; }
    public double getTarifHoraire() { return tarifHoraire; }
    public String getTelephone() { return telephone; }
    public String getEmail() { return email; }
    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }
    public boolean isEstDisponible() { return estDisponible; }
    public int getIconeResId() { return iconeResId; }

    // ******
    public void setEstDisponible(boolean estDisponible) {
        this.estDisponible = estDisponible;
    }
}