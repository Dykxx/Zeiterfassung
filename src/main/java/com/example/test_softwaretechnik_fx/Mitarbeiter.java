package com.example.test_softwaretechnik_fx;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Mitarbeiter {



    public static HashMap<String, Mitarbeiter> mitarbeiterHashMap = Main.mitarbeiterHashMap;

    public List<String> arbeitszeiten = new ArrayList<>();

    // hier brauchen wir getter uns setter Methoden, weils mit Konstruktor nicht geht
    public void setAll(String name, String passwort) {
        this.name = name;
        this.passwort = passwort;
    }

    public String getName() {
        return this.name;
    }


    String name = LoginController.currentMitarbeiter;
    String passwort;
    private int urlaubstageGes = 30;
    private int urlaubstageGen;
    boolean FkRecht = false;
    boolean HrRecht = false;
    boolean AdRecht = false;


    // hier alle getter und setter Methoden, weil es mit Konstruktor nicht geht
    public String getPasswort() {
        return this.passwort;
    }

    public boolean getFkRecht() {
        return this.FkRecht;
    }

    public boolean getHrRecht() {
        return this.HrRecht;
    }

    public boolean getAdRecht() {
        return this.AdRecht;
    }

    public void setRechte(boolean FkRecht, boolean HrRecht, boolean AdRecht) {
        this.FkRecht = FkRecht;
        this.HrRecht = HrRecht;
        this.AdRecht = AdRecht;
    }



    // ab hier Variablen für die Arbeitszeiterfassung
    @FXML
    private DatePicker datePicker;

    @FXML
    private ChoiceBox<String> arbeitszeitChoiceBox;

    @FXML
    private TextArea arbeitsZeitTextArea;

   private Boolean choiceBoxausgefuellt = false;

   // um die Schichten in die ChoiceBox hinzuzufügen, damit der Mitarbeiter sie auswählen kann
    public void fillChoiceBox() {
        if (!choiceBoxausgefuellt) {

            // Jeden String aus Arbeitszeit direkt in die ChoiceBox einfügen
            for (String schicht : Arbeitszeit) {
                arbeitszeitChoiceBox.getItems().add(schicht);
            }
            choiceBoxausgefuellt = true;
        }
    }

    public static List<String> Arbeitszeit = new ArrayList<>();

    static {
        Arbeitszeit.add("Frühschicht (06:00 – 14:00)");
        Arbeitszeit.add("Spätschicht (14:00 – 22:00)");
        Arbeitszeit.add("Nachtschicht (22:00 – 06:00)");
    }

    public List<String> getArbeitszeitenListe() {
        return Arbeitszeit;
    }


    public void zeitHinzufuegen(){
        arbeitsZeitTextArea.appendText(datePicker.getValue().toString() + " " + arbeitszeitChoiceBox.getValue() + "\n");
        arbeitszeiten.add(datePicker.getValue().toString() + " " + arbeitszeitChoiceBox.getValue());
    }


    // hier bis jetzt nur zum testen
    public void anVorgesetztenSenden() {
        //muss eingabe des Nutzers -> an Fk schicken

        System.out.println("Monatsblatt an vorgesetzten senden von Mitarbeiter: " + this.getName());

    }

    public void AbschickenUrlaub() {
        //muss eingabe des Nutzers speichern -> an Urlaub schicken
    }

    public void AbschickenKrankheit() {
        //muss eingabe des Nutzers speichern -> an Krankheit schicken
    }

    //Eigene Statistiken => Linus


    public int getResturlaub() {
        return urlaubstageGes - urlaubstageGen;
    }


    public Urlaub beantrageUrlaub(LocalDate von, LocalDate bis, String grund) {
        Urlaub u = new Urlaub(von, bis, grund, false);

        if (!u.pruefeResturlaub(getResturlaub())) {
            System.out.println("Nicht genügend Resturlaub vorhanden!");
            return null;
        }

        urlaubstageGen += u.getAnzahlTage();
        System.out.println("Urlaub beantragt: " + u);
        System.out.println("Verbleibender Resturlaub: " + getResturlaub());
        return u;
    }

    public boolean loescheUrlaub(Urlaub u) {
        if (u == null) return false;

        int tage = u.getAnzahlTage();
        if (tage > urlaubstageGen) return false;

        urlaubstageGen -= tage;
        System.out.println("Urlaub gelöscht: " + u);
        System.out.println("Neuer Resturlaub: " + getResturlaub());
        return true;
    }





    // methoden zum Fenster wechseln

    public void switchtoLoginScene(ActionEvent event) throws IOException {
        SceneController.switchtoLoginScene(event);
    }

    public void switchtoMitarbeiteransichtScene(ActionEvent event) throws IOException {
        SceneController.switchtoMaAnsichtScene(event);
    }

    public void switchtoUrlaubBeantragenScene(ActionEvent event) throws IOException {
        SceneController.switchtoMaUrlaubBeantragenScene(event);
    }

    public void switchtoKrankheitBeantragenScene(ActionEvent event) throws IOException {
        SceneController.switchtoMaKrankheitBeantragenScene(event);
    }

    public void switchtoStatistikScene(ActionEvent event) throws IOException {
        SceneController.switchtoMaStatistik(event);
    }

}
