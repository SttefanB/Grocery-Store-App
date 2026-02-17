package controller;

import application.usersession;
import dao.clientidao;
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
import model.clienti;

public class gestiuneclienticontroller {

    @FXML private TableView<clienti> table;
    @FXML private TableColumn<clienti, String> colNume;
    @FXML private TableColumn<clienti, String> colPrenume;
    @FXML private TableColumn<clienti, String> colAdresa;

    @FXML private TextField txtNume;
    @FXML private TextField txtPrenume;
    @FXML private TextField txtAdresa;

    @FXML private Button btnModifica;
    @FXML private Button btnSterge;

    private final clientidao dao = new clientidao();

    @FXML
    public void initialize() {

        //  
        colNume.setCellValueFactory(new PropertyValueFactory<>("nume"));
        colPrenume.setCellValueFactory(new PropertyValueFactory<>("prenume"));
        colAdresa.setCellValueFactory(new PropertyValueFactory<>("adresa"));

        refreshTable();

        // Ascundere buton Ștergere dacă nu este admin
        if (usersession.getinstance() != null && !usersession.getinstance().isadmin()) {
            btnSterge.setVisible(false);
            btnSterge.setManaged(false);
        }

        // la început butonul modifică este dezactivat
        btnModifica.setDisable(true);

        // Când selectăm din tabel, completăm câmpurile
        table.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
            if (newSel != null) {
                txtNume.setText(newSel.getNume());
                txtPrenume.setText(newSel.getPrenume());
                txtAdresa.setText(newSel.getAdresa());
                btnModifica.setDisable(false);
            } else {
                clearFields();
                btnModifica.setDisable(true);
            }
        });
    }

    private void refreshTable() {
        ObservableList<clienti> list = FXCollections.observableArrayList(dao.readClienti());
        table.setItems(list);
    }

    @FXML
    private void add() {
        if (txtNume.getText().isEmpty() || txtPrenume.getText().isEmpty() || txtAdresa.getText().isEmpty()) {
            showAlert("Eroare!", "Completează toate câmpurile!", Alert.AlertType.WARNING);
            return;
        }

        clienti c = new clienti(0, txtNume.getText(), txtPrenume.getText(), txtAdresa.getText());
        dao.insertClient(c);
        refreshTable();
        clearFields();
    }

    @FXML
    private void update() {
        clienti selected = table.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Atenție!", "Selectează un client!", Alert.AlertType.WARNING);
            return;
        }

        selected.setNume(txtNume.getText());
        selected.setPrenume(txtPrenume.getText());
        selected.setAdresa(txtAdresa.getText());

        dao.updateClient(selected);
        refreshTable();
        clearFields();
        btnModifica.setDisable(true);
        table.getSelectionModel().clearSelection();
    }

    @FXML
    private void delete() {
        if (!usersession.getinstance().isadmin()) {
            showAlert("Interzis!", "Doar adminul poate șterge!", Alert.AlertType.ERROR);
            return;
        }

        clienti selected = table.getSelectionModel().getSelectedItem();
        if (selected != null) {
            dao.deleteClient(selected.getClientid());
            refreshTable();
            clearFields();
        }
    }

    private void clearFields() {
        txtNume.clear();
        txtPrenume.clear();
        txtAdresa.clear();
    }

    @FXML
    private void inapoiLaMeniu(ActionEvent event) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/view/menu.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.setMaximized(true);
    }

    private void showAlert(String title, String message, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setHeaderText(null);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
