package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import dao.clientidao;
import dao.produsalimentardao;
import dao.producatoridao;
import javafx.scene.control.Alert;

public class menucontroller {

	clientidao clientiDAO = new clientidao();
	produsalimentardao produseDAO = new produsalimentardao();
	producatoridao producatoriDAO = new producatoridao();
	
    @FXML
    private Button btnClienti;

    @FXML
    private Button btnLogout;
    
    
    
    //  Se apelează când dam click pe Gestiune Clienți
     
    @FXML
    void mergiLaClienti(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/clienti.fxml")); // sau calea ta
            Parent root = loader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            
            stage.setScene(new Scene(root));
            stage.setMaximized(true); //Pagina de achizitii trebuie maximizata
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @FXML
    void mergiLaProduse(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/produse.fxml")); // sau calea ta
            Parent root = loader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            
            stage.setScene(new Scene(root));
            stage.setMaximized(true); 
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @FXML
    void mergiLaAchizitii(ActionEvent event) {

        if(clientiDAO.readClienti().isEmpty() || produseDAO.readProduse().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Acces blocat");
            alert.setHeaderText("Achizițiile nu pot fi deschise!");
            alert.setContentText("⚠ Trebuie să existe cel puțin un CLIENT și un PRODUS în baza de date.");
            alert.showAndWait();
            return; // oprește deschiderea ferestrei
        }

        schimbaScena(event, "/view/achizitii.fxml");
    }

    @FXML
    void mergiLaFurnizare(ActionEvent event) {

        if(producatoriDAO.readProducatori().isEmpty() || produseDAO.readProduse().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Acces blocat");
            alert.setHeaderText("Furnizarea nu poate fi deschisă!");
            alert.setContentText("⚠ Trebuie să existe cel puțin un PRODUCĂTOR și un PRODUS în baza de date.");
            alert.showAndWait();
            return;
        }

        schimbaScena(event, "/view/furnizare.fxml");
    }
    
    @FXML
    private void openProducatori(javafx.event.ActionEvent event) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/view/producatori.fxml"));
        Stage stage = (Stage)((javafx.scene.Node)event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }

    
     //Se apelează când dam click pe deconectare
     
    @FXML
    void deconectare(ActionEvent event) {
        System.out.println("Deconectare...");
        schimbaScena(event, "/view/login.fxml");
    }

    
     // Funcție ce schimba fereastra curenta
     
    private void schimbaScena(ActionEvent event, String caleFisierFXML) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(caleFisierFXML));
            Parent root = loader.load();

            // Obținem fereastra curentă
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

            // Setăm noua scenă
            stage.setScene(new Scene(root));

            // fortam maximizarea ferestrei
            stage.setMaximized(true); 
            
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}