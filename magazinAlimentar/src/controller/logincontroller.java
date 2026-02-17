package controller;

import application.usersession;
import dao.utilizatoridao;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import model.utilizatori;

import java.security.MessageDigest;

public class logincontroller {

    @FXML private TextField emailField;
    @FXML private PasswordField parolaField;
    @FXML private Label mesajLabel;
    @FXML private Label lblSignup;

    private final utilizatoridao dao = new utilizatoridao();

    // Adaugam efecte vizuale la nivelul butoanelor
    @FXML
    private void hoverIn() {
        lblSignup.setStyle("-fx-text-fill: #1abc9c; -fx-underline: true; -fx-cursor: hand;");
    }

    @FXML
    private void hoverOut() {
        lblSignup.setStyle("-fx-text-fill: #2980b9; -fx-underline: true; -fx-cursor: hand;");
    }

    // Logica de login
    @FXML
    private void handleLogin(ActionEvent event) {
        String email = emailField.getText().trim();
        String parola = parolaField.getText().trim();

        if (email.isEmpty() || parola.isEmpty()) {
            mesajLabel.setText("⚠ Completează toate câmpurile!");
            return;
        }

        try {
            String parolaHash = hashPassword(parola);
            utilizatori user = dao.login(email, parolaHash);

            if (user != null) {
                System.out.println("Login reușit! User: " + user.getemail());
                mesajLabel.setText("✔ Autentificare reușită!");
                usersession.setinstance(user);
                deschideMeniu(event);
            } else {
                System.out.println("Login eșuat pentru: " + email);
                mesajLabel.setText("❌ Email sau parolă incorectă!");
            }

        } catch (Exception e) {
            e.printStackTrace();
            mesajLabel.setText("Eroare critică la autentificare!");
        }
    }

    // Se deschide meniul
    private void deschideMeniu(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/menu.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            applyFullScreenLogic(stage, root);

        } catch (Exception e) {
            e.printStackTrace();
            mesajLabel.setText("Eroare la încărcarea meniului!");
        }
    }

    // Navigare catre sign-up
    @FXML
    private void deschideSignup() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/signup.fxml"));
            Parent root = loader.load();
            
            // Luăm stage-ul de la un element existent (ex: emailField)
            Stage stage = (Stage) emailField.getScene().getWindow();
            applyFullScreenLogic(stage, root);
            
        } catch (Exception e) {
            e.printStackTrace();
            mesajLabel.setText("Eroare la deschiderea Signup!");
        }
    }


    private void applyFullScreenLogic(Stage stage, Parent root) {
        stage.setScene(new Scene(root));

        // Deblocăm redimensionarea
        stage.setResizable(true);

        //  Forțăm dimensiunile vizuale la maximul ecranului
        stage.setWidth(javafx.stage.Screen.getPrimary().getVisualBounds().getWidth());
        stage.setHeight(javafx.stage.Screen.getPrimary().getVisualBounds().getHeight());

        //  Comanda finală
        stage.setMaximized(true);
        
        stage.show();
    }

    // Functia de hash a parolei
    private String hashPassword(String password) throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] hash = md.digest(password.getBytes());
        StringBuilder sb = new StringBuilder();
        for (byte b : hash) sb.append(String.format("%02x", b));
        return sb.toString();
    }
    
    // Functia de exit
    @FXML
    private void onExitClick() {
        System.exit(0);
    }
}