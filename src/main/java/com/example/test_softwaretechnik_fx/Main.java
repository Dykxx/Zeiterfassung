package com.example.test_softwaretechnik_fx;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.HashMap;

public class Main extends Application {


    public static HashMap<String, Mitarbeiter> mitarbeiterHashMap = new HashMap<>();



    @Override
    public void start(Stage stage) throws IOException {
        // Mitarbeiter erstellen und zur Hashmap hinzufügen, damit die anderen Klassen das sehen können
        Mitarbeiter m1 = new Mitarbeiter();
        m1.setAll("HR","1");
        m1.setRechte(false,true,false);

        Mitarbeiter m2 = new Mitarbeiter();
        m2.setAll("Ad","1");
        m2.setRechte(false,false,true);

        Mitarbeiter m3 = new Mitarbeiter();
        m3.setAll("Fk","1");
        m3.setRechte(true,false,false);

        Mitarbeiter m4 = new Mitarbeiter();
        m4.setAll("MA","1");
        m4.setRechte(false,false,false);



        // muss immer ganz am schluss sein, damit Liste aktuell istXXXXX musste sie vor den Loader packen da sonst keine mitarbeiter in die hashmap geladen werden
        mitarbeiterHashMap.put(m1.getName(), m1);
        mitarbeiterHashMap.put(m2.getName(), m2);
        mitarbeiterHashMap.put(m3.getName(), m3);
        mitarbeiterHashMap.put(m4.getName(), m4);

        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("Scene_MA_MitarbeiterAnsicht.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        stage.setTitle("Login");
        stage.setScene(scene);
        stage.show();
    }


    /*
     https://www.figma.com/design/ZF0SHa4EZtoAmRnZZwrnwL/Zeiterfassungssystem?node-id=0-1&p=f&t=5N8vbi8BwFgX7dZn-0
    */


}
