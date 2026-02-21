package org.example;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main extends Application {
    public void start (Stage escenario) throws Exception {
    Parent root = FXMLLoader.load(getClass().getResource("/calcu.fxml"));
    Scene escena = new Scene(root);
    escenario.setScene(escena);
    escenario.show();
    }
    public static void main(String[]args){
        launch(args);
    }
}
