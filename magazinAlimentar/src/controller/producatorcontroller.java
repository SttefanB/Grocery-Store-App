package controller;

import application.usersession;
import dao.producatoridao;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
// ↓ IMPORTUL NECESAR ↓
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import model.producatori;

public class producatorcontroller {

    @FXML private TableView<producatori> table;
    @FXML private TableColumn<producatori, String> colDenumire;
    @FXML private TableColumn<producatori, String> colTara;
    @FXML private TableColumn<producatori, String> colAdresa;

    @FXML private TextField txtDenumire;
    @FXML private TextField txtTara;
    @FXML private TextField txtAdresa;

    @FXML private Button btnModifica;
    @FXML private Button btnSterge;

    private final producatoridao dao = new producatoridao();

    @FXML
    public void initialize() {
        //  Configurare coloane cu datele din get
        colDenumire.setCellValueFactory(new PropertyValueFactory<>("denumire"));
        colTara.setCellValueFactory(new PropertyValueFactory<>("tara_origine"));
        colAdresa.setCellValueFactory(new PropertyValueFactory<>("adresa"));

        refreshTable();

        // Ascundem butonul sterge daca nu e admin
        if (usersession.getinstance() != null && !usersession.getinstance().isadmin()) {
            if (btnSterge != null) {
                btnSterge.setVisible(false);
                btnSterge.setManaged(false);
            }
        }

        // Logica de modificare
        if (btnModifica != null) btnModifica.setDisable(true);

        table.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
            if (newSel != null) {
                // Când dam click, datele se copiază în căsuțe
                txtDenumire.setText(newSel.getDenumire());
                txtTara.setText(newSel.getTara_origine());
                txtAdresa.setText(newSel.getAdresa());
                
                // Activăm butonul Modifică
                if (btnModifica != null) btnModifica.setDisable(false);
            } else {
                clearFields();
                if (btnModifica != null) btnModifica.setDisable(true);
            }
        });
    }

    private void refreshTable() {
        ObservableList<producatori> list = FXCollections.observableArrayList(dao.readProducatori());
        table.setItems(list);
    }

    @FXML
    private void add() {
        String denumire = txtDenumire.getText();
        String tara = txtTara.getText();
        String adresa = txtAdresa.getText();

        if (denumire.isEmpty() || tara.isEmpty() || adresa.isEmpty()) {
            showAlert("Eroare", "Date incomplete", "Completează toate câmpurile!", Alert.AlertType.ERROR);
            return;
        }

        producatori p = new producatori(0, denumire, tara, adresa);
        dao.insertProducatori(p);
        refreshTable();
        clearFields();
    }

    @FXML
    private void update() {
        producatori selected = table.getSelectionModel().getSelectedItem();
        
        if (selected == null) {
            showAlert("Atenție", "Selecție lipsă", "Selectează un producător din tabel!", Alert.AlertType.WARNING);
            return;
        }

        selected.setDenumire(txtDenumire.getText());
        selected.setTara_origine(txtTara.getText());
        selected.setAdresa(txtAdresa.getText());
            
        dao.updateProducatori(selected);
        refreshTable();
        clearFields();
            
        // Dezactivăm butonul după modificare
        if (btnModifica != null) btnModifica.setDisable(true);
        table.getSelectionModel().clearSelection();
    }

    @FXML
    private void delete() {
        if (usersession.getinstance() != null && !usersession.getinstance().isadmin()) {
            showAlert("Acces Interzis", "Doar adminul poate șterge!", "Nu ai permisiuni.", Alert.AlertType.ERROR);
            return;
        }
        
        producatori selected = table.getSelectionModel().getSelectedItem();
        if (selected != null) {
            dao.deleteProducatori(selected.getProducatorid());
            refreshTable();
            clearFields();
        } else {
            showAlert("Atenție", "Selecție lipsă", "Selectează un rând pentru ștergere.", Alert.AlertType.WARNING);
        }
    }

    private void clearFields() {
        txtDenumire.clear(); txtTara.clear(); txtAdresa.clear();
    }

    @FXML
    private void inapoiLaMeniu(ActionEvent event) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/view/menu.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.setMaximized(true);
    }

    private void showAlert(String title, String header, String content, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(header);
        alert.setContentText(content);
        alert.showAndWait();
    }
}