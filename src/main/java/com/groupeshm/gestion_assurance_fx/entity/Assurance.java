package com.groupeshm.gestion_assurance_fx.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "assurances")
public class Assurance {

    protected String nomClient;
    @Column(name = "number")
    protected String numeroContrat;
    protected double montantCotisation;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    protected int id;

    @ManyToOne
    @JoinColumn(name = "type_assurance_id")
    private TypeAssurance typeAssurance;

    protected static int compteurContracts;

    public TypeAssurance getTypeAssurance() {
        return typeAssurance;
    }

    public void setTypeAssurance(TypeAssurance typeAssurance) {
        this.typeAssurance = typeAssurance;
    }

    public Assurance(String nomClient, String numeroContrat, double montantCotisation, int id) {
        this.nomClient = nomClient;
        this.numeroContrat = numeroContrat;
        this.montantCotisation = montantCotisation;
        this.id = id;
    }

    public Assurance() {}

    public Assurance(String nomClient, double montantCotisation,TypeAssurance type) {
        compteurContracts++;

        this.nomClient = nomClient;
        this.montantCotisation = montantCotisation;
        this.typeAssurance = type;
        //GENRER LE NUMERO DE CONTRACT
        this.numeroContrat = generateNumContract();
    }

    private String generateNumContract(){
        return String.format("ASS%04d", compteurContracts);
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }
/*public double calculerCoutTotal(int nbAnnee){
        return calculerPrime() * nbAnnee;
    }*/

    //METHODE STATIC
    public static int getNombreContracts(){
        return compteurContracts;
    }

    // METHODE ABSTRACT
    //public abstract double calculerPrime();
    //public abstract String getTypeAssurance();

    //GETTERS ET SETTERS
    public String getNomClient() {
        return nomClient;
    }

    public void setNomClient(String nomClient) {
        this.nomClient = nomClient;
    }

    public String getNumeroContrat() {
        return numeroContrat;
    }

    public double getMontantCotisation() {
        return montantCotisation;
    }

    public void setMontantCotisation(double montantCotisation) {
        this.montantCotisation = montantCotisation;
    }

    public static void setCompteurContracts(int compteurContracts) {
        Assurance.compteurContracts = compteurContracts;
    }

    //REDEFINITION
    @Override
    public String toString() {
        return "Nom Client : "+nomClient+"\n"+
                "ID : "+id+"\n"+
                "Numero Contract : "+numeroContrat+"\n"+
                "Montant Cotisation : "+montantCotisation;
    }

    public void setNumeroContrat(String numeroContrat) {
        this.numeroContrat = numeroContrat;
    }

    public static int getCompteurContracts() {
        return compteurContracts;
    }
}
