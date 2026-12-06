package com.mycompany.bioskop;

import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.fxml.FXML;
import javafx.event.ActionEvent;

import javafx.scene.control.TextField;
import javafx.scene.control.PasswordField;
import javafx.scene.control.Label;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.DatePicker;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextInputDialog;

import java.util.Optional;

public class DashboardController {

    @FXML
    private TextField fieldJudul;

    @FXML
    private TextField fieldNomor;

    @FXML
    private TextField fieldJam;

    @FXML
    private TextField fieldStudio;

    @FXML
    private ComboBox<String> comboJenis;

    @FXML
    private TextArea fieldSinopsis;

    @FXML
    private DatePicker dateTayang;

    @FXML
    private CheckBox checkSubtitle;

    @FXML
    private TextArea areaDaftarFilm;

    private Bioskop bioskop;
    private Scene sceneLogin;

    private TextField usernameLogin;
    private PasswordField passwordLogin;
    private Label pesanLogin;

    // INISIALISASI FORM
    @FXML
    public void initialize() {

        comboJenis.getItems().addAll(
                "2D",
                "3D",
                "Premium"
        );

        comboJenis.setValue("2D");

        areaDaftarFilm.setText(
                "Form tambah film siap digunakan."
        );
    }

    // MENAMBAHKAN FILM
    @FXML
    public void tambahFilm(ActionEvent event) {

        try {

            String judul = fieldJudul.getText().trim();
            String nomorTeks = fieldNomor.getText().trim();
            String jam = fieldJam.getText().trim();
            String studioTeks = fieldStudio.getText().trim();
            String sinopsis = fieldSinopsis.getText().trim();

            // VALIDASI KOLOM KOSONG
            if (judul.isEmpty()
                    || nomorTeks.isEmpty()
                    || jam.isEmpty()
                    || studioTeks.isEmpty()
                    || sinopsis.isEmpty()
                    || comboJenis.getValue() == null
                    || dateTayang.getValue() == null) {

                tampilkanAlert(
                        Alert.AlertType.WARNING,
                        "Peringatan",
                        "Semua kolom wajib diisi, termasuk sinopsis dan tanggal tayang!"
                );

                return;
            }

            // VALIDASI FORMAT JAM
            if (!jam.matches("([01]\\d|2[0-3]):[0-5]\\d")) {

                tampilkanAlert(
                        Alert.AlertType.WARNING,
                        "Format Salah",
                        "Format jam harus HH:mm, contoh 10:00."
                );

                return;
            }

            int nomor = Integer.parseInt(nomorTeks);
            int studio = Integer.parseInt(studioTeks);

            // VALIDASI RENTANG ANGKA
            if (nomor <= 0 || studio <= 0) {

                tampilkanAlert(
                        Alert.AlertType.WARNING,
                        "Angka Tidak Valid",
                        "Nomor film dan studio harus lebih dari 0."
                );

                return;
            }

            // VALIDASI DUPLIKASI NOMOR FILM
            if (bioskop.getDaftarFilm().stream()
                    .anyMatch(f -> f.getNomorFilm() == nomor)) {

                tampilkanAlert(
                        Alert.AlertType.WARNING,
                        "Duplikasi Data",
                        "Nomor film sudah digunakan!"
                );

                return;
            }

            // KONFIRMASI TAMBAH FILM
            Alert konfirmasi = new Alert(
                    Alert.AlertType.CONFIRMATION
            );

            konfirmasi.setTitle("Konfirmasi");
            konfirmasi.setHeaderText("Tambah Film");
            konfirmasi.setContentText(
                    "Apakah kamu yakin ingin menambahkan film "
                    + judul + "?"
            );

            Optional<ButtonType> hasil =
                    konfirmasi.showAndWait();

            if (hasil.isEmpty()
                    || hasil.get() != ButtonType.OK) {

                return;
            }

            // INPUT NAMA PETUGAS
            TextInputDialog dialog =
                    new TextInputDialog();

            dialog.setTitle("Data Petugas");
            dialog.setHeaderText("Identitas Petugas");
            dialog.setContentText(
                    "Masukkan nama petugas:"
            );

            Optional<String> namaPetugas =
                    dialog.showAndWait();

            if (namaPetugas.isEmpty()
                    || namaPetugas.get().trim().isEmpty()) {

                tampilkanAlert(
                        Alert.AlertType.WARNING,
                        "Peringatan",
                        "Nama petugas wajib diisi."
                );

                return;
            }

            // MEMBUAT OBJEK FILM
            Film film;

            switch (comboJenis.getValue()) {

                case "3D":
                    film = new Film3D(
                            judul, nomor, jam, studio
                    );
                    break;

                case "Premium":
                    film = new FilmPremium(
                            judul, nomor, jam, studio
                    );
                    break;

                default:
                    film = new Film2D(
                            judul, nomor, jam, studio
                    );
                    break;
            }

            // MENYIMPAN DATA TAMBAHAN FILM
            film.setSinopsis(sinopsis);
            film.setTanggalTayang(dateTayang.getValue());
            film.setSubtitle(checkSubtitle.isSelected());

            // MENAMBAHKAN FILM KE BIOSKOP
            bioskop.tambahFilm(film);

            tampilkanFilm(event);

            // ALERT BERHASIL
            tampilkanAlert(
                    Alert.AlertType.INFORMATION,
                    "Berhasil",
                    "Film berhasil ditambahkan oleh "
                    + namaPetugas.get().trim() + "!"
            );

        } catch (NumberFormatException e) {

            tampilkanAlert(
                    Alert.AlertType.ERROR,
                    "Kesalahan Input",
                    "Nomor film dan studio harus berupa angka!"
            );

        } catch (Exception e) {

            tampilkanAlert(
                    Alert.AlertType.ERROR,
                    "Kesalahan",
                    "Terjadi kesalahan: " + e.getMessage()
            );
        }
    }

    // MENAMPILKAN DAFTAR FILM
    @FXML
    public void tampilkanFilm(ActionEvent event) {

        areaDaftarFilm.clear();

        for (Film film : bioskop.getDaftarFilm()) {

            areaDaftarFilm.appendText(
                    "Nomor Film : "
                    + film.getNomorFilm() + "\n"

                    + "Judul : "
                    + film.getJudul() + "\n"

                    + "Jenis : "
                    + film.getClass().getSimpleName() + "\n"

                    + "Jam Tayang : "
                    + film.getJamTayang() + "\n"

                    + "Sinopsis : "
                    + film.getSinopsis() + "\n"

                    + "Tanggal Tayang : "
                    + film.getTanggalTayang() + "\n"

                    + "Subtitle : "
                    + (film.isSubtitle() ? "Tersedia" : "Tidak tersedia")
                    + "\n\n"
            );
        }

        System.out.println(
                "Event berasal dari: " + event.getSource()
        );
    }

    // MEMBERSIHKAN FORM
    @FXML
    public void bersihkanForm(ActionEvent event) {

        fieldJudul.clear();
        fieldNomor.clear();
        fieldJam.clear();
        fieldStudio.clear();
        fieldSinopsis.clear();

        dateTayang.setValue(null);
        checkSubtitle.setSelected(false);

        comboJenis.setValue("2D");

        areaDaftarFilm.clear();

        tampilkanAlert(
                Alert.AlertType.INFORMATION,
                "Informasi",
                "Form berhasil dibersihkan."
        );
    }

    // METHOD ALERT
    private void tampilkanAlert(
            Alert.AlertType jenis,
            String judul,
            String pesan) {

        Alert alert = new Alert(jenis);

        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);

        alert.showAndWait();
    }

    // MENGATUR DATA BIOSKOP
    public void setBioskop(Bioskop bioskop) {
        this.bioskop = bioskop;
    }

    // MENGATUR HALAMAN LOGIN
    public void setSceneLogin(Scene sceneLogin) {
        this.sceneLogin = sceneLogin;
    }

    // MENGATUR KOMPONEN LOGIN
    public void setLoginFields(
            TextField username,
            PasswordField password,
            Label pesan) {

        this.usernameLogin = username;
        this.passwordLogin = password;
        this.pesanLogin = pesan;
    }

    // LOGOUT
    @FXML
    public void logout(ActionEvent event) {

        usernameLogin.clear();
        passwordLogin.clear();
        pesanLogin.setText("");

        Stage stage = (Stage) ((Node) event.getSource())
                .getScene().getWindow();

        stage.setScene(sceneLogin);
        stage.setTitle("Login Bioskop");
        stage.centerOnScreen();
    }
}