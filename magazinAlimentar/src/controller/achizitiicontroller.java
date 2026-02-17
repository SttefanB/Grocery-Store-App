package controller;

import dao.achizitiidao;
import dao.clientidao;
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
import model.achizitiiview;
import model.achizitii;
import model.clienti;
import model.produsalimentar;
import application.usersession;

import java.sql.Date;
import java.time.LocalDate;

public class achizitiicontroller {

    private achizitiidao dao = new achizitiidao();
    private clientidao clientiDao = new clientidao();
    private produsalimentardao produseDao = new produsalimentardao();

    @FXML private TableView<achizitiiview> tabelAchizitii;
    @FXML private TableColumn<achizitiiview, String> colClient;
    @FXML private TableColumn<achizitiiview, String> colProdus;
    @FXML private TableColumn<achizitiiview, Date> colData;
    @FXML private TableColumn<achizitiiview, Integer> colCantitate;

    @FXML private ComboBox<clienti> comboClient;
    @FXML private ComboBox<produsalimentar> comboProdus;
    @FXML private DatePicker datePicker;
    @FXML private TextField txtCantitate;
    @FXML private Button btnSterge;

    @FXML
    public void initialize() {

        colClient.setCellValueFactory(new PropertyValueFactory<>("client"));
        colProdus.setCellValueFactory(new PropertyValueFactory<>("produs"));
        colData.setCellValueFactory(new PropertyValueFactory<>("data"));
        colCantitate.setCellValueFactory(new PropertyValueFactory<>("cantitate"));

        refreshTable();
        //Umplem tabelele cu clienti
        comboClient.setItems(FXCollections.observableArrayList(clientiDao.readClienti()));
        comboClient.setCellFactory(cb -> new ListCell<>() { //Ce se afiseaza cand se selecteaza combobox-ul
            @Override
            protected void updateItem(clienti c, boolean empty) {
                super.updateItem(c, empty);
                setText(empty || c == null ? null : c.getNume() + " " + c.getPrenume());
            }
        });
  
        
        comboClient.setButtonCell(new ListCell<>() {
            @Override
            protected void updateItem(clienti c, boolean empty) {
                super.updateItem(c, empty);
                if (empty || c == null) setText("Selectează client");//Textul cand nu e selectat ComboBox-ul
                else setText(c.getNume() + " " + c.getPrenume());
            }
        });
        
        comboProdus.setItems(FXCollections.observableArrayList(produseDao.readProduse()));//Se umple lista cu produse. Fara, lista e goala
        comboProdus.setCellFactory(cb -> new ListCell<>() {
            @Override
            protected void updateItem(produsalimentar p, boolean empty) {
                super.updateItem(p, empty);
                setText(empty || p == null ? null : p.getDenumire());
            }
        });

        comboProdus.setButtonCell(new ListCell<>() {
            @Override
            protected void updateItem(produsalimentar p, boolean empty) {
                super.updateItem(p, empty);
                if (empty || p == null) setText("Selectează produs");
                else setText(p.getDenumire());
            }
        });
        
        // Dacă nu e admin, se ascunde butonul Șterge
        if (!usersession.getinstance().isadmin()) {
            btnSterge.setVisible(false);
            btnSterge.setManaged(false);
        }

        // Când selectezi un rând din tabel, formularul se umple automat cu datele din randul selectat
        tabelAchizitii.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {

                comboClient.getItems().stream()
                        .filter(c -> (c.getNume() + " " + c.getPrenume()).equals(newVal.getClient()))
                        .findFirst()
                        .ifPresent(comboClient::setValue);

                comboProdus.getItems().stream()
                        .filter(p -> p.getDenumire().equals(newVal.getProdus()))
                        .findFirst()
                        .ifPresent(comboProdus::setValue);

                datePicker.setValue(newVal.getData().toLocalDate());
                txtCantitate.setText(String.valueOf(newVal.getCantitate()));
            }
        });
    }

    @FXML
    private void adaugaAchizitie() {
        clienti c = comboClient.getValue();
        produsalimentar p = comboProdus.getValue();
        LocalDate data = datePicker.getValue();

        if (c == null || p == null || data == null || txtCantitate.getText().isEmpty()) {
        	Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Atenție");
            alert.setHeaderText("Date incomplete");
            alert.setContentText("Te rog să completezi toate câmpurile (Client, Produs, Data, Cantitate)!");
            alert.showAndWait();
            return;
        }

        int cantitate = Integer.parseInt(txtCantitate.getText());

        achizitii a = new achizitii(
                0,
                c.getClientid(),
                p.getProdusid(),
                Date.valueOf(data),
                cantitate
        );

        dao.insertAchizitii(a);
        refreshTable();
        resetFormular();
    }

    @FXML
    private void modificaAchizitie() {

        achizitiiview selected = tabelAchizitii.getSelectionModel().getSelectedItem();
        if (selected == null) {
            System.out.println("Selectează o achiziție pentru modificare!");
            return;
        }

        clienti c = comboClient.getValue();
        produsalimentar p = comboProdus.getValue();
        LocalDate data = datePicker.getValue();
        int cantitateNoua = Integer.parseInt(txtCantitate.getText());

        achizitii a = new achizitii(
                selected.getId(),
                c.getClientid(),
                p.getProdusid(),
                Date.valueOf(data),
                cantitateNoua
        );

        dao.updateAchizitii(a);
        refreshTable();
        resetFormular();
    }

    @FXML
    private void stergeAchizitie() {
        if (!usersession.getinstance().isadmin()) return;

        achizitiiview selected = tabelAchizitii.getSelectionModel().getSelectedItem();
        if (selected == null) return;

        dao.deleteAchizitii(selected.getId());
        refreshTable();
        resetFormular();
    }

    @FXML
    private void inapoiLaMeniu(ActionEvent event) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/view/menu.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.setMaximized(true);
    }

    /*Se reseteaza formular-ul*/
    private void resetFormular() {
        comboClient.getSelectionModel().clearSelection();
        comboClient.setPromptText("Selectează client");

        comboProdus.getSelectionModel().clearSelection();
        comboProdus.setPromptText("Selectează produs");

        datePicker.setValue(null);
        datePicker.setPromptText("Selectează data");

        txtCantitate.clear();
        txtCantitate.setPromptText("Cantitate");
    }

    /* Functia de baza pentru operatia Read */
    private void refreshTable() {
        ObservableList<achizitiiview> lista = FXCollections.observableArrayList(dao.readAchizitiiView());
        tabelAchizitii.setItems(lista);
    }
    
}
