package com.example.sosintervention;

// 1 - el classe hedhi tmathel el expert (el 3amel / el khabir) w kol el ma3lomet mta3o
public class Expert {

    // 2 - el esm el kamel mta3 el expert
    private String nom;
    // 3 - el ikhtisas (sabbak, haddad, ...)
    private String specialite;
    // 4 - el soum mta3 sa3a bel dinar tounsi (DT)
    private double tarifHoraire;
    // 5 - numro mta3 telifoun
    private String telephone;
    // 6 - el email
    private String email;
    // 7 - el ihdathiyat mta3 el blasa (GPS)
    private double latitude;
    private double longitude;
    // 8 - 7alet el tawafor (true = mawjoud, false = mouch mawjoud)
    private boolean estDisponible;
    // 9 - el id mta3 el icone elli fi dossier drawable
    private int iconeResId;

    // 10 - el constructeur elli ya3mer kol el 5asayes mara w7da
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

    // 11 - les getters: bihom nejmou nakraw el9yem mta3 kol 5asiya
    public String getNom() { return nom; }

    public String getSpecialite() { return specialite; }

    public double getTarifHoraire() { return tarifHoraire; }

    public String getTelephone() { return telephone; }

    public String getEmail() { return email; }

    public double getLatitude() { return latitude; }

    public double getLongitude() { return longitude; }

    public boolean isEstDisponible() { return estDisponible; }

    public int getIconeResId() { return iconeResId; }

    // 12 - toString: bech el liste tdhahher el esm w el ikhtisas bark fi blasset el code el ghrib
    @Override
    public String toString() {
        return nom + " - " + specialite;
    }
}