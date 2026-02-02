package com.groupeshm.gestion_assurance_fx.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class TypeAssurance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(unique = true,nullable = false)
    private String libelle;

    @OneToMany(mappedBy = "typeAssurance",fetch = FetchType.EAGER)
    private List<Assurance> assurances;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public List<Assurance> getAssurances() {
        return assurances;
    }

    public void setAssurances(List<Assurance> assurances) {
        this.assurances = assurances;
    }

    @Override
    public String toString() {
        return this.libelle;
    }
}