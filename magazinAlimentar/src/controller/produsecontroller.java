package controller;

import application.usersession;
import dao.produsalimentardao;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import model.produsalimentar;

import java.sql.Date;


public class produsecontroller {

    @FXML private TableView<produsalimentar> table;
    @FXML private TableColumn<produsalimentar, String> colDenumire;
    @FXML private TableColumn<produsalimentar, Date> colDataProd;
    @FXML private TableColumn<produsalimentar, Date> colDataExp;

    @FXML private TextField txtDenumire;
    @FXML private DatePicker dpProd;
    @FXML private DatePicker dpExp;

    @FXML private Button btnModifica;
    @FXML private Button btnSterge;

    private final produsalimentardao dao = new produsalimentardao();

    @FXML
    public void initialize() {

        // Legăm coloanele de getter-ele din model
        colDenumire.setCellValueFactory(new PropertyValueFactory<>("denumire"));
        colDataProd.setCellValueFactory(new PropertyValueFactory<>("data_producere"));
        colDataExp.setCellValueFactory(new PropertyValueFactory<>("data_expirare"));

        refreshTable();

        // Ascundere buton Șterge dacă nu e admin
        if (usersession.getinstance() != null && !usersession.getinstance().isadmin()) {
            btnSterge.setVisible(false);
            btnSterge.setManaged(false);
        }

        btnModifica.setDisable(true);

        // Selectarea unui produs completează câmpurile
        table.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
            if (newSel != null) {
                txtDenumire.setText(newSel.getDenumire());
                dpProd.setValue(newSel.getData_producere().toLocalDate());
                dpExp.setValue(newSel.getData_expirare().toLocalDate());
                btnModifica.setDisable(false);
            } else {
                clearFields();
                btnModifica.setDisable(true);
            }
        });
    }

    private void refreshTable() {
        ObservableList<produsalimentar> lista = FXCollections.observableArrayList(dao.readProduse());
        table.setItems(lista);
    }

    @FXML
    private void add() {
        if (txtDenumire.getText().isEmpty() || dpProd.getValue() == null || dpExp.getValue() == null) {
            showError("Completează toate câmpurile!");
            return;
        }

        produsalimentar p = new produsalimentar(
                0,
                txtDenumire.getText(),
                Date.valueOf(dpProd.getValue()),
                Date.valueOf(dpExp.getValue())
        );

        dao.insertProdus(p);
        refreshTable();
        clearFields();
    }

    @FXML
    private void update() {
        produsalimentar selected = table.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showError("Selectează un produs!");
            return;
        }

        selected.setDenumire(txtDenumire.getText());
        selected.setData_producere(Date.valueOf(dpProd.getValue()));
        selected.setData_expirare(Date.valueOf(dpExp.getValue()));

        dao.updateProdus(selected);
        refreshTable();
        clearFields();
        btnModifica.setDisable(true);
    }

    @FXML
    private void delete() {
        if (!usersession.getinstance().isadmin()) return;

        produsalimentar selected = table.getSelectionModel().getSelectedItem();
        if (selected != null) {
            dao.deleteProdus(selected.getProdusid());
            refreshTable();
        }
    }

    private void clearFields() {
        txtDenumire.clear();
        dpProd.setValue(null);
        dpExp.setValue(null);
    }

    private void showError(String msg) {
        new Alert(Alert.AlertType.ERROR, msg, ButtonType.OK).showAndWait();
    }

    @FXML
    private void inapoiLaMeniu(ActionEvent event) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/view/menu.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.setMaximized(true);
        stage.show();
    }
}
