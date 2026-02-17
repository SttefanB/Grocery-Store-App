package application;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/login.fxml"));
        Scene scene = new Scene(loader.load(), 400, 300);

        stage.setTitle("Login - Magazin Alimentar");
        stage.setScene(scene);
        stage.show();
        //stage.setResizable(true);
        stage.setMaximized(true);
    }
    
    

    public static void main(String[] args) {
        launch(args);				
    }
}