package com.mycompany.bioskop;

import com.mycompany.bioskop.controller.DashboardController;
import com.mycompany.bioskop.model.Bioskop;
import com.mycompany.bioskop.model.Film2D;
import com.mycompany.bioskop.model.Film3D;
import com.mycompany.bioskop.model.FilmPremium;
import com.mycompany.bioskop.model.Pelanggan;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.geometry.Pos;
import javafx.geometry.Insets;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

/**
 * Kelas utama aplikasi Bioskop.
 * Mengatur halaman login dan menghubungkan Model dengan Controller.
 */
public class MainEvent extends Application {

    private static final String USERNAME = "admin";
    private static final String PASSWORD = "12345";
    private static final String PATH_DASHBOARD_FXML =
            "/com/mycompany/bioskop/view/DashboardView.fxml";

    private Bioskop bioskop;

    @Override
    public void start(Stage stage) throws Exception {

        bioskop = new Bioskop();

        // Memuat data yang sudah tersimpan
        if (!bioskop.muatDataDariFile()) {

            bioskop.tambahFilm(
                    new Film2D("Avengers", 1, "10:00", 1));

            bioskop.tambahFilm(
                    new Film3D("Avatar", 2, "13:00", 2));

            bioskop.tambahFilm(
                    new FilmPremium("Interstellar", 3, "16:00", 1));

            bioskop.tambahPelanggan(
                    new Pelanggan("P001", "Budi"));

            bioskop.tambahPelanggan(
                    new Pelanggan("P002", "Siti"));

            bioskop.tambahPelanggan(
                    new Pelanggan("P003", "Andi"));

            bioskop.simpanDataKeFile();
        }

        Label judul = new Label("BIOSKOP");
        judul.setStyle("-fx-font-size: 28px; -fx-font-weight: bold;");

        Label keterangan = new Label("Login Petugas");

        TextField username = new TextField();
        username.setPromptText("Masukkan username");

        PasswordField password = new PasswordField();
        password.setPromptText("Masukkan password");

        Button tombolLogin = new Button("MASUK");
        Label pesan = new Label();

        GridPane formLogin = new GridPane();
        formLogin.setHgap(10);
        formLogin.setVgap(15);

        formLogin.add(new Label("Username"), 0, 0);
        formLogin.add(username, 1, 0);
        formLogin.add(new Label("Password"), 0, 1);
        formLogin.add(password, 1, 1);

        VBox halamanLogin = new VBox(
                20, judul, keterangan, formLogin, tombolLogin, pesan
        );

        halamanLogin.setAlignment(Pos.CENTER);
        halamanLogin.setPadding(new Insets(30));

        Scene sceneLogin = new Scene(halamanLogin, 600, 400);

        tombolLogin.setOnAction(event -> {

            if (username.getText().equals(USERNAME)
                    && password.getText().equals(PASSWORD)) {

                try {
                    URL lokasiFXML = getClass().getResource(
                            PATH_DASHBOARD_FXML
                    );

                    if (lokasiFXML == null) {
                        throw new IOException(
                                "DashboardView.fxml tidak ditemukan!"
                        );
                    }

                    FXMLLoader loader = new FXMLLoader(lokasiFXML);
                    Parent halamanForm = loader.load();

                    DashboardController controller =
                            loader.getController();

                    // Dependency Injection
                    controller.setBioskop(bioskop);
                    controller.setSceneLogin(sceneLogin);
                    controller.setLoginFields(
                            username, password, pesan
                    );

                    Scene sceneForm = new Scene(halamanForm);
                    sceneForm.getAccelerators().put(
                            new KeyCodeCombination(
                                    KeyCode.S,
                                    KeyCombination.CONTROL_DOWN
                            ),
                            controller::simpanData
                    );

                    stage.setScene(sceneForm);
                    stage.setTitle("Dashboard Bioskop");
                    stage.centerOnScreen();

                } catch (IOException e) {
                    String msg = "Gagal membuka dashboard: " + e.getMessage();
                    pesan.setText(msg);

                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Kesalahan Memuat View");
                    alert.setHeaderText(null);
                    alert.setContentText(msg);
                    alert.showAndWait();
                }

            } else {
                pesan.setText("Username atau password salah!");
            }
        });

        tombolLogin.setOnMouseEntered(event -> {
            tombolLogin.setStyle(
                    "-fx-background-color: #315C81;"
                    + "-fx-text-fill: white;"
            );
        });

        tombolLogin.setOnMouseExited(event -> {
            tombolLogin.setStyle("");
        });

        stage.setTitle("Login Bioskop");
        stage.setMinWidth(600);
        stage.setMinHeight(400);
        stage.setScene(sceneLogin);
        stage.centerOnScreen();
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}