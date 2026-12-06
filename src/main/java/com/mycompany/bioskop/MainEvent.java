package com.mycompany.bioskop;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import java.io.IOException;
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;

import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextArea;

import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.layout.BorderPane;

import javafx.geometry.Pos;
import javafx.geometry.Insets;

public class MainEvent extends Application {

private Bioskop bioskop;

@Override
public void start(Stage stage) {

    // Menghubungkan GUI dengan class Bioskop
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

    // HALAMAN LOGIN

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

    // MENAMPILKAN DATA FILM

    Label labelFilm = new Label("DAFTAR FILM");
    labelFilm.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

    TextField cariFilm = new TextField();
    cariFilm.setPromptText("Cari judul film...");

    TextArea areaFilm = new TextArea();
    areaFilm.setEditable(false);

    tampilkanDaftarFilm(areaFilm, "");

    cariFilm.setOnKeyReleased(event -> {
        tampilkanDaftarFilm(areaFilm, cariFilm.getText());
    });

    VBox bagianFilm = new VBox(
            10, labelFilm, cariFilm, areaFilm
    );
    bagianFilm.setPrefWidth(350);

    // MENAMPILKAN DATA PELANGGAN
 
    Label labelPelanggan = new Label("DAFTAR PELANGGAN");
    labelPelanggan.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

    TextArea areaPelanggan = new TextArea();
    areaPelanggan.setEditable(false);

    for (Pelanggan pelanggan : bioskop.getDaftarPelanggan().values()) {
        areaPelanggan.appendText(
                "ID: " + pelanggan.getIdPelanggan() + "\n"
                + "Nama: " + pelanggan.getNama() + "\n\n"
        );
    }

    VBox bagianPelanggan = new VBox(10, labelPelanggan, areaPelanggan);

    // HALAMAN DASHBOARD
    
    Label judulDashboard = new Label("DASHBOARD BIOSKOP");
    judulDashboard.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

    Button tombolLogout = new Button("Logout");

    HBox bagianAtas = new HBox(20, judulDashboard, tombolLogout);
    bagianAtas.setAlignment(Pos.CENTER_LEFT);
    bagianAtas.setPadding(new Insets(15));

    HBox isiDashboard = new HBox(20, bagianFilm, bagianPelanggan);
    isiDashboard.setPadding(new Insets(20));

    BorderPane halamanDashboard = new BorderPane();
    halamanDashboard.setTop(bagianAtas);
    halamanDashboard.setCenter(isiDashboard);

    Scene sceneDashboard = new Scene(halamanDashboard, 850, 550);

   // EVENT LOGIN

    tombolLogin.setOnAction(event -> {

        if (username.getText().equals("admin")
                && password.getText().equals("12345")) {

            try {

                java.net.URL lokasiFXML = getClass().getResource(
                        "/fxml/DashboardView.fxml"
                );

                System.out.println("Lokasi FXML: " + lokasiFXML);

                if (lokasiFXML == null) {
                    throw new Exception(
                            "DashboardView.fxml tidak ditemukan!"
                    );
                }

                FXMLLoader loader = new FXMLLoader(lokasiFXML);

                Parent halamanForm = loader.load();

                DashboardController controller =
                        loader.getController();

                controller.setBioskop(bioskop);
                controller.setSceneLogin(sceneLogin);
                controller.setLoginFields(username, password, pesan);
                
                Scene sceneForm = new Scene(halamanForm);

                stage.setScene(sceneForm);
                stage.setTitle("Form Manajemen Film");
                stage.centerOnScreen();

            } catch (Exception e) {

                e.printStackTrace();

            }

        } else {

            pesan.setText("Username atau password salah!");

        }
    });

    // EVENT MOUSE
    tombolLogin.setOnMouseEntered(event -> {
        tombolLogin.setStyle(
                "-fx-background-color: #315C81;"
                + "-fx-text-fill: white;"
        );
    });

    tombolLogin.setOnMouseExited(event -> {
        tombolLogin.setStyle("");
    });
    // EVENT LOGOUT

    tombolLogout.setOnAction(event -> {

        username.clear();
        password.clear();
        pesan.setText("");

        stage.setScene(sceneLogin);
        stage.setTitle("Login Bioskop");
    });

    // PENGATURAN STAGE

    stage.setTitle("Login Bioskop");
    stage.setMinWidth(600);
    stage.setMinHeight(400);
    stage.setScene(sceneLogin);
    stage.centerOnScreen();
    stage.show();
}
// Menampilkan dan mencari film
private void tampilkanDaftarFilm(
        TextArea areaFilm, String kataKunci) {

    areaFilm.clear();

    for (Film film : bioskop.getDaftarFilm()) {

        if (film.getJudul().toLowerCase()
                .contains(kataKunci.toLowerCase())) {

            areaFilm.appendText(
                    "Nomor: " + film.getNomorFilm() + "\n"
                    + "Judul: " + film.getJudul() + "\n"
                    + "Jenis: " + film.getClass().getSimpleName() + "\n"
                    + "Jam: " + film.getJamTayang() + "\n\n"
            );
        }
    }
}
public static void main(String[] args) {
    launch(args);
}

}