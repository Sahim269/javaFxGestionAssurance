package com.groupeshm.gestion_assurance_fx.dao;

import com.groupeshm.gestion_assurance_fx.entity.TypeAssurance;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.lang.reflect.Type;
import java.util.List;

public class TypeAssuranceDao {
    private static EntityManagerFactory emf = null;

    public TypeAssuranceDao() {
        if(emf == null) {
            emf = Persistence.createEntityManagerFactory("PERSISTENCE");
        }
    }

    public ObservableList<String> getAllTypeAssurance() {
        EntityManager em = emf.createEntityManager();
        List<String> typeAssurances = em.createQuery("Select a.libelle from TypeAssurance a", String.class).getResultList();
        return FXCollections.observableArrayList(typeAssurances);
    }

    public TypeAssurance getTypeAssuranceByLibelle(String libelle) {
        EntityManager em = emf.createEntityManager();
        return  em.createQuery("Select a from TypeAssurance a where libelle = :libelle",TypeAssurance.class)
                .setParameter("libelle",libelle)
                .getSingleResult();
    }
}
