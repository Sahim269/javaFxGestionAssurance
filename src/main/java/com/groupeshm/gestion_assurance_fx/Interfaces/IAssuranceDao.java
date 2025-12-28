package com.groupeshm.gestion_assurance_fx.Interfaces;


import com.groupeshm.gestion_assurance_fx.entity.Assurance;
import javafx.collections.ObservableList;

import java.util.List;

public interface IAssuranceDao {
    public void insert(Assurance assurance);
    public Assurance findById(int id);
    public List<Assurance> findAll();
    public void update(Assurance assurance);
    public void delete(Assurance assurance);
    public ObservableList<Assurance> getAssuranceLike(String chaine);
}
