package com.groupeshm.gestion_assurance_fx.archives.Interfaces;


import com.groupeshm.gestion_assurance_fx.entity.Assurance;
import javafx.collections.ObservableList;

import java.util.List;

public interface IAssuranceDao {
    public void insert(Assurance assurance);
    public Assurance findById(int id);
    public List<Assurance> findAll();
    public void update(Assurance a);
    public void delete(int id);
    public ObservableList<Assurance> getAssuranceLike(String chaine);
}
