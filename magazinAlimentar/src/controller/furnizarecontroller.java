package controller;

import dao.furnizaredao;
import dao.produsalimentardao;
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
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import model.furnizare;
import model.furnizareview;
import model.produsalimentar;
import model.producatori;
import application.usersession;

import java.sql.Date;


public class furnizarecontroller {

    private furnizaredao dao = new furnizaredao();
    private producatoridao producatoriDao = new producatoridao();
    private produsalimentardao produseDao = new produsalimentardao();

    @FXML private TableView<furnizareview> tabelFurnizare;
    @FXML private TableColumn<furnizareview, String> colProducator;
    @FXML private TableColumn<furnizareview, String> colProdus;
    @FXML private TableColumn<furnizareview, Float> colPret;
    @FXML private TableColumn<furnizareview, Date> colData;

    @FXML private ComboBox<producatori> comboProducator;
    @FXML private ComboBox<produsalimentar> comboProdus;
    @FXML private DatePicker datePicker;
    @FXML private TextField txtPret;
    @FXML private Button btnSterge;

    @FXML
    public void initialize() {

        colProducator.setCellValueFactory(new PropertyValueFactory<>("producator"));
        colProdus.setCellValueFactory(new PropertyValueFactory<>("produs"));
        colPret.setCellValueFactory(new PropertyValueFactory<>("pret"));
        colData.setCellValueFactory(new PropertyValueFactory<>("data_livrare"));

        refreshTable();

        comboProducator.setItems(FXCollections.observableArrayList(producatoriDao.readProducatori()));
        comboProducator.setCellFactory(cb -> new ListCell<>() {
            @Override protected void updateItem(producatori p, boolean empty){
                super.updateItem(p, empty);
                setText(empty || p == null ? null : p.getDenumire());
            }
        });
        comboProducator.setButtonCell(new ListCell<>() {
            @Override protected void updateItem(producatori p, boolean empty){
                super.updateItem(p, empty);
                setText(empty || p == null ? "Selectează producător" : p.getDenumire());
            }
        });

        comboProdus.setItems(FXCollections.observableArrayList(produseDao.readProduse()));
        comboProdus.setCellFactory(cb -> new ListCell<>() {
            @Override protected void updateItem(produsalimentar p, boolean empty){
                super.updateItem(p, empty);
                setText(empty || p == null ? null : p.getDenumire());
            }
        });
        comboProdus.setButtonCell(new ListCell<>() {
            @Override protected void updateItem(produsalimentar p, boolean empty){
                super.updateItem(p, empty);
                setText(empty || p == null ? "Selectează produs" : p.getDenumire());
            }
        });

        if (!usersession.getinstance().isadmin()) {
            btnSterge.setManaged(false);
            btnSterge.setVisible(false);
        }

        tabelFurnizare.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {

                comboProducator.getItems().stream()
                        .filter(pr -> pr.getDenumire().equals(newVal.getProducator()))
                        .findFirst().ifPresent(comboProducator::setValue);

                comboProdus.getItems().stream()
                        .filter(p -> p.getDenumire().equals(newVal.getProdus()))
                        .findFirst().ifPresent(comboProdus::setValue);

                txtPret.setText(String.valueOf(newVal.getPret()));
                datePicker.setValue(newVal.getData_livrare().toLocalDate());
            }
        });
    }

    @FXML
    private void adaugaFurnizare() {
        if (comboProducator.getValue() == null || comboProdus.getValue() == null ||
            datePicker.getValue() == null || txtPret.getText().isEmpty()) {
        	Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Atenție");
            alert.setHeaderText("Date incomplete");
            alert.setContentText("Te rog să selectezi Producătorul, Produsul, Data și să introduci Prețul!");
            alert.showAndWait();
            return; // Oprim funcția aici
        }

        furnizare f = new furnizare(
                0,
                comboProducator.getValue().getProducatorid(),
                comboProdus.getValue().getProdusid(),
                Float.parseFloat(txtPret.getText()),
                Date.valueOf(datePicker.getValue())
        );

        dao.insertFurnizare(f);
        refreshTable();
        resetFormular();
    }

    @FXML
    private void modificaFurnizare() {

        furnizareview selected = tabelFurnizare.getSelectionModel().getSelectedItem();
        if (selected == null) return;

        furnizare f = new furnizare(
                selected.getId(),
                comboProducator.getValue().getProducatorid(),
                comboProdus.getValue().getProdusid(),
                Float.parseFloat(txtPret.getText()),
                Date.valueOf(datePicker.getValue())
        );

        dao.updateFurnizare(f);
        refreshTable();
        resetFormular();
    }

    @FXML
    private void stergeFurnizare() {
        if (!usersession.getinstance().isadmin()) return;

        furnizareview selected = tabelFurnizare.getSelectionModel().getSelectedItem();
        if (selected == null) return;

        dao.deleteFurnizare(selected.getId());
        refreshTable();
        resetFormular();
    }

    @FXML
    private void inapoiLaMeniu(ActionEvent event) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/view/menu.fxml"));
        Stage stage = (Stage) ((Node)event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.setMaximized(true);
    }

    private void resetFormular(){
        comboProducator.getSelectionModel().clearSelection();
        comboProducator.setPromptText("Selectează producător");

        comboProdus.getSelectionModel().clearSelection();
        comboProdus.setPromptText("Selectează produs");

        txtPret.clear();
        txtPret.setPromptText("Preț");

        datePicker.setValue(null);
        datePicker.setPromptText("Selectează data");
    }

    private void refreshTable(){
        ObservableList<furnizareview> lista =
                FXCollections.observableArrayList(dao.readFurnizareView());
        tabelFurnizare.setItems(lista);
    }
}
