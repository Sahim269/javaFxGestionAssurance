package com.groupeshm.gestion_assurance_fx;

import com.groupeshm.gestion_assurance_fx.dao.AssuranceDao;
import com.groupeshm.gestion_assurance_fx.entity.Assurance;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;

import java.net.URL;
import java.util.ResourceBundle;

public class HelloController implements Initializable {

    private AssuranceDao assuranceDao;

    @FXML
    private Button btn_add;

    @FXML
    private Button btn_clear;

    @FXML
    private Button btn_delete;

    @FXML
    private Button btn_update;

    @FXML
    private TextField txt_montant;

    @FXML
    private TextField txt_nom;

    @FXML
    private TextField txt_search;

    @FXML
    private TableColumn<?, ?> col_id;

    @FXML
    private TableColumn<?, ?> col_montant;

    @FXML
    private TableColumn<?, ?> col_numero;

    @FXML
    private TableColumn<?, ?> col_nom;

    @FXML
    private TableView<Assurance> tab_assurance;

    public HelloController() {
        this.assuranceDao = new AssuranceDao();
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        ObservableList<Assurance> assurances = assuranceDao.findAll();
        initialiseTable(assurances);
    }

    @FXML
    void addAssurance(ActionEvent event) {
        Assurance a = new Assurance(txt_nom.getText(),Double.parseDouble(txt_montant.getText()));
        assuranceDao.insert(a);
        ObservableList<Assurance> assurances = assuranceDao.findAll();
        initialiseTable(assurances);
        clear(event);
    }

    @FXML
    void clear(ActionEvent event) {
        txt_montant.clear();
        txt_nom.clear();
        tab_assurance.getSelectionModel().clearSelection();
    }

    @FXML
    void deleteAssurance(ActionEvent event) {
        int id = tab_assurance.getSelectionModel().getSelectedItem().getId();
        assuranceDao.delete(assuranceDao.findById(id));
        ObservableList<Assurance> assurances = assuranceDao.findAll();
        initialiseTable(assurances);
        clear(event);
    }

    @FXML
    void updateAssurance(ActionEvent event) {
        int id = tab_assurance.getSelectionModel().getSelectedItem().getId();
        Assurance a = assuranceDao.findById(id);
        a.setNomClient(txt_nom.getText());
        a.setMontantCotisation(Double.parseDouble(txt_nom.getText()));
        ObservableList<Assurance> assurances = assuranceDao.findAll();
        initialiseTable(assurances);
        clear(event);
    }

    @FXML
    void searchInput(KeyEvent event) {
        if(txt_search.getText().isBlank()){
            ObservableList<Assurance> assurances = assuranceDao.findAll();
            initialiseTable(assurances);
        }else{
            ObservableList<Assurance> assurances = assuranceDao.getAssuranceLike(txt_search.getText());
            initialiseTable(assurances);
        }
    }

    @FXML
    void rowSelected(MouseEvent event) {
        if(tab_assurance.getSelectionModel().getSelectedItem() != null){
            int id = tab_assurance.getSelectionModel().getSelectedItem().getId();
            Assurance a = assuranceDao.findById(id);
            txt_nom.setText(a.getNomClient());
            txt_montant.setText(Double.toString(a.getMontantCotisation()));
        }
    }

    void initialiseTable(ObservableList assurances){
        col_id.setCellValueFactory(new PropertyValueFactory<>("id"));
        col_numero.setCellValueFactory(new PropertyValueFactory<>("numeroContrat"));
        col_nom.setCellValueFactory(new PropertyValueFactory<>("nomClient"));
        col_montant.setCellValueFactory(new PropertyValueFactory<>("montantCotisation"));
        tab_assurance.setItems(assurances);
    }
}
