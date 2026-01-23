package com.groupeshm.gestion_assurance_fx.dao;

import com.groupeshm.gestion_assurance_fx.archives.Interfaces.IAssuranceDao;
import com.groupeshm.gestion_assurance_fx.entity.Assurance;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class AssuranceDao implements IAssuranceDao {

    private static EntityManagerFactory emf = null;

    public AssuranceDao() {
        if(emf == null) {
            emf = Persistence.createEntityManagerFactory("PERSISTENCE");
        }
    }

    @Override
    public void insert(Assurance assurance) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(assurance);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public Assurance findById(int id) {
        EntityManager em = emf.createEntityManager();
        Assurance a = em.find(Assurance.class,id);
        em.close();
        return a;
    }

    @Override
    public ObservableList<Assurance> findAll() {
        ObservableList<Assurance> assurances = FXCollections.observableArrayList();
        EntityManager em = emf.createEntityManager();
        List<Assurance> assuranceList = em.createQuery("select a from Assurance a", Assurance.class).getResultList();
        em.close();
        assurances.addAll(assuranceList);
        return  assurances;
    }

    @Override
    public void update(Assurance a) {
        EntityManager em = emf.createEntityManager();
        Assurance assurance = em.find(Assurance.class,a.getId());
        assurance = a;
        em.getTransaction().begin();
        em.merge(assurance);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public void delete(int id) {
        EntityManager em = emf.createEntityManager();
        Assurance assurance  = em.find(Assurance.class,id);
        em.getTransaction().begin();
        em.remove(assurance);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public ObservableList<Assurance> getAssuranceLike(String chaine) {
        EntityManager em = emf.createEntityManager();
        List<Assurance> assurancesGet = em.createQuery("""
                        select a from Assurance a
                        where lower(numeroContrat) LIKE :chaine OR
                        lower(nomClient) LIKE :chaine
                        """)
                .setParameter("chaine","%"+chaine.toLowerCase()+"%")
                .getResultList();
        ObservableList<Assurance> assurances = FXCollections.observableArrayList();
        assurances.addAll(assurancesGet);
        return  assurances;
    }


}
