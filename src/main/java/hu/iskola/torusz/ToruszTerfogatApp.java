package hu.iskola.torusz;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.text.NumberFormat;
import java.util.Locale;

/**
 * Tórusz térfogatának kiszámítása JavaFX grafikus felületen.
 * Készítette: B.Nagy Krisztián Károly
 * Csoport: Szoft E/II
 * Készítés dátuma: 2026.12.13.
 */
public class ToruszTerfogatApp extends Application {

    private final TextField rMezo = new TextField();
    private final TextField RMezo = new TextField();
    private final Label eredmenyLabel = new Label("A térfogat itt fog megjelenni.");

    @Override
    public void start(Stage primaryStage) {
        Label cim = new Label("Tórusz térfogatának kiszámítása");
        cim.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        rMezo.setPromptText("Például: 2");
        RMezo.setPromptText("Például: 5");

        GridPane beviteliRacs = new GridPane();
        beviteliRacs.setHgap(12);
        beviteliRacs.setVgap(12);
        beviteliRacs.add(new Label("Generáló kör sugara (r):"), 0, 0);
        beviteliRacs.add(rMezo, 1, 0);
        beviteliRacs.add(new Label("Középpont távolsága (R):"), 0, 1);
        beviteliRacs.add(RMezo, 1, 1);

        Button szamitasGomb = new Button("Számítás");
        Button nevjegyGomb = new Button("Névjegy");
        Button kilepesGomb = new Button("Kilépés");

        szamitasGomb.setOnAction(event -> szamitas());
        nevjegyGomb.setOnAction(event -> nevjegyMegjelenitese());
        kilepesGomb.setOnAction(event -> primaryStage.close());

        HBox gombSor = new HBox(10, szamitasGomb, nevjegyGomb, kilepesGomb);
        gombSor.setAlignment(Pos.CENTER);

        eredmenyLabel.setWrapText(true);
        eredmenyLabel.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");

        VBox gyoker = new VBox(18, cim, beviteliRacs, gombSor, eredmenyLabel);
        gyoker.setPadding(new Insets(24));
        gyoker.setAlignment(Pos.CENTER);

        Scene scene = new Scene(gyoker, 520, 300);
        primaryStage.setTitle("Tórusz térfogata");
        primaryStage.setScene(scene);
        primaryStage.setMinWidth(480);
        primaryStage.show();
    }

    private void szamitas() {
        try {
            double r = Double.parseDouble(rMezo.getText().trim().replace(',', '.'));
            double R = Double.parseDouble(RMezo.getText().trim().replace(',', '.'));

            if (!Double.isFinite(r) || !Double.isFinite(R) || r <= 0 || R <= 0) {
                hibaUzenet("Mindkét sugárnak pozitív, véges számnak kell lennie!");
                return;
            }
            // Tórusz térfogata: V = 2 * pi^2 * R * r^2
            double terfogat = 2 * Math.PI * Math.PI * R * r * r;

            NumberFormat formatum = NumberFormat.getNumberInstance(Locale.forLanguageTag("hu-HU"));
            formatum.setMaximumFractionDigits(2);
            eredmenyLabel.setText("A tórusz térfogata: " + formatum.format(terfogat) + " köbegység");
        } catch (NumberFormatException e) {
            hibaUzenet("Kérlek, mindkét mezőbe érvényes számot írj!");
        }
    }

    private void nevjegyMegjelenitese() {
        Alert nevjegy = new Alert(Alert.AlertType.INFORMATION);
        nevjegy.setTitle("Névjegy");
        nevjegy.setHeaderText("Tórusz térfogatának kiszámítása");
        nevjegy.setContentText(
                "Készítette: B.Nagy Krisztián Károly\n" +
                "Csoport: Szoft E/II\n" +
                "Készítés dátuma: 2026.12.13."
        );
        nevjegy.showAndWait();
    }

    private void hibaUzenet(String uzenet) {
        Alert hiba = new Alert(Alert.AlertType.ERROR);
        hiba.setTitle("Hibás adat");
        hiba.setHeaderText("Nem sikerült a számítás");
        hiba.setContentText(uzenet);
        hiba.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
