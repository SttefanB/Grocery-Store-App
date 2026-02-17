package controller;

import model.utilizatori;
import dao.utilizatoridao; // trebuie să ai un DAO pentru utilizatori
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import java.security.MessageDigest;


public class signupcontroller {

    @FXML private TextField txtEmail;
    @FXML private PasswordField txtParola;
    @FXML private PasswordField txtConfirmare;
    @FXML private Label lblMesaj;

    private utilizatoridao dao = new utilizatoridao(); 

    @FXML
    private void creareUtilizator() {

        String email = txtEmail.getText();
        String parola = txtParola.getText();
        String confirmare = txtConfirmare.getText();

        if(email.isEmpty() || parola.isEmpty() || confirmare.isEmpty()){
            lblMesaj.setText("Completează toate câmpurile!");
            return;
        }
        
        if(!parola.equals(confirmare)){
            lblMesaj.setStyle("-fx-text-fill: red;");
            lblMesaj.setText("Parolele nu coincid!");
            return;
        }

        // Verificăm dacă emailul există deja
        utilizatori existent = dao.findByEmail(email);
        if(existent != null){
            lblMesaj.setStyle("-fx-text-fill: red;");
            lblMesaj.setText("Email deja folosit!");
            return;
        }

        try {
            //HASH parola înainte de salvat
            String parolaHash = hashPassword(parola);

            utilizatori u = new utilizatori(0, email, parolaHash, utilizatori.rol.client);
            dao.insertUtilizator(u);

            lblMesaj.setStyle("-fx-text-fill: green;");
            lblMesaj.setText("Cont creat cu succes! Te poți autentifica!");

        } catch (Exception e) {
            lblMesaj.setStyle("-fx-text-fill: red;");
            lblMesaj.setText("Eroare la criptarea parolei!");
            e.printStackTrace();
        }
    }
    

    @FXML
    public void inapoiLaLogin() throws Exception {
        Stage stage = (Stage) txtEmail.getScene().getWindow();
        Parent root = FXMLLoader.load(getClass().getResource("/view/login.fxml"));
        stage.setScene(new Scene(root));
        stage.setMaximized(true);
    }
    
   //Functie de hash a parolei
    private String hashPassword(String password) throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] hash = md.digest(password.getBytes());
        StringBuilder sb = new StringBuilder();
        for (byte b : hash) sb.append(String.format("%02x", b));
        return sb.toString();
    }
}