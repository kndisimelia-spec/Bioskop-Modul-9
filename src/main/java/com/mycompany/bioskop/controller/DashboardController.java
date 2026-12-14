package com.mycompany.bioskop.controller;

import com.mycompany.bioskop.model.Bioskop;
import com.mycompany.bioskop.model.Film;
import com.mycompany.bioskop.model.Film2D;
import com.mycompany.bioskop.model.Film3D;
import com.mycompany.bioskop.model.FilmPremium;

import java.io.IOException;
import java.util.Optional;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;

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

/**
 * Controller untuk mengelola interaksi pada dashboard bioskop.
 * Menghubungkan tampilan JavaFX dengan Model Bioskop.
 */
public class DashboardController {

    private static final String JENIS_2D = "2D";
    private static final String JENIS_3D = "3D";
    private static final String JENIS_PREMIUM = "Premium";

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

    /**
     * Menginisialisasi pilihan jenis film dan tampilan awal.
     */
    @FXML
    public void initialize() {

        comboJenis.getItems().addAll(
                JENIS_2D,
                JENIS_3D,
                JENIS_PREMIUM
        );

        comboJenis.setValue(JENIS_2D);

        areaDaftarFilm.setText(
                "Form tambah film siap digunakan."
        );
    }

    /**
     * Memproses penambahan film melalui form dashboard.
     *
     * @param event aksi tombol tambah film
     */
    @FXML
    public void tambahFilm(ActionEvent event) {

        try {
            if (!validasiForm()) {
                return;
            }

            if (!konfirmasiTambahFilm()) {
                return;
            }

            Optional<String> namaPetugas =
                    mintaNamaPetugas();

            if (namaPetugas.isEmpty()
                    || namaPetugas.get().trim().isEmpty()) {

                tampilkanAlert(
                        Alert.AlertType.WARNING,
                        "Peringatan",
                        "Nama petugas wajib diisi."
                );

                return;
            }

            Film film = buatObjekFilm();

            bioskop.tambahFilm(film);

            tampilkanFilm(event);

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

        } catch (IllegalArgumentException e) {

            tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Data Tidak Valid",
                    e.getMessage()
            );

        } catch (IOException e) {

            tampilkanAlert(
                    Alert.AlertType.ERROR,
                    "Kesalahan Penyimpanan",
                    "Film gagal disimpan: " + e.getMessage()
            );
        }
    }

    /**
     * Menyimpan data bioskop ke berkas penyimpanan.
     */
    public void simpanData() {
        try {
            bioskop.simpanDataKeFile();
            tampilkanAlert(
                    Alert.AlertType.INFORMATION,
                    "Tersimpan",
                    "Data bioskop berhasil disimpan ke berkas."
            );
        } catch (IOException e) {
            tampilkanAlert(
                    Alert.AlertType.ERROR,
                    "Gagal Menyimpan",
                    "Terjadi kesalahan saat menyimpan data: " + e.getMessage()
            );
        }
    }

    /**
     * Memeriksa kelengkapan dan format input.
     *
     * @return true jika seluruh input valid
     */
    private boolean validasiForm() {

        String judul = fieldJudul.getText().trim();
        String nomor = fieldNomor.getText().trim();
        String jam = fieldJam.getText().trim();
        String studio = fieldStudio.getText().trim();
        String sinopsis = fieldSinopsis.getText().trim();

        if (judul.isEmpty()
                || nomor.isEmpty()
                || jam.isEmpty()
                || studio.isEmpty()
                || sinopsis.isEmpty()
                || comboJenis.getValue() == null
                || dateTayang.getValue() == null) {

            tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Peringatan",
                    "Semua kolom wajib diisi!"
            );

            return false;
        }

        if (!jam.matches(Film.POLA_JAM)) {

            tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Format Salah",
                    "Format jam harus HH:mm, contoh 10:00."
            );

            return false;
        }

        int nomorFilm = Integer.parseInt(nomor);
        int studioFilm = Integer.parseInt(studio);

        if (nomorFilm <= 0 || studioFilm <= 0) {

            tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Angka Tidak Valid",
                    "Nomor film dan studio harus lebih dari 0."
            );

            return false;
        }

        return true;
    }

    /**
     * Meminta konfirmasi sebelum film ditambahkan.
     *
     * @return true jika pengguna menyetujui
     */
    private boolean konfirmasiTambahFilm() {

        Alert konfirmasi = new Alert(
                Alert.AlertType.CONFIRMATION
        );

        konfirmasi.setTitle("Konfirmasi");
        konfirmasi.setHeaderText("Tambah Film");
        konfirmasi.setContentText(
                "Apakah kamu yakin ingin menambahkan film "
                + fieldJudul.getText().trim() + "?"
        );

        Optional<ButtonType> hasil =
                konfirmasi.showAndWait();

        return hasil.isPresent()
                && hasil.get() == ButtonType.OK;
    }

    /**
     * Meminta nama petugas yang menambahkan film.
     *
     * @return nama petugas yang dimasukkan
     */
    private Optional<String> mintaNamaPetugas() {

        TextInputDialog dialog = new TextInputDialog();

        dialog.setTitle("Data Petugas");
        dialog.setHeaderText("Identitas Petugas");
        dialog.setContentText("Masukkan nama petugas:");

        return dialog.showAndWait();
    }

    /**
     * Membuat objek film berdasarkan jenis yang dipilih.
     *
     * @return objek film yang dibuat
     */
    private Film buatObjekFilm() {

        String judul = fieldJudul.getText().trim();
        int nomor = Integer.parseInt(
                fieldNomor.getText().trim()
        );
        String jam = fieldJam.getText().trim();
        int studio = Integer.parseInt(
                fieldStudio.getText().trim()
        );

        Film film;

        switch (comboJenis.getValue()) {

            case JENIS_3D:
                film = new Film3D(
                        judul, nomor, jam, studio
                );
                break;

            case JENIS_PREMIUM:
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

        film.setSinopsis(
                fieldSinopsis.getText().trim()
        );

        film.setTanggalTayang(
                dateTayang.getValue()
        );

        film.setSubtitle(
                checkSubtitle.isSelected()
        );

        return film;
    }

    /**
     * Menampilkan seluruh film pada area daftar film.
     *
     * @param event aksi tombol tampilkan film
     */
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
                    + (film.isSubtitle()
                    ? "Tersedia" : "Tidak tersedia")
                    + "\n\n"
            );
        }
    }

    /**
     * Mengosongkan seluruh input pada form.
     *
     * @param event aksi tombol bersihkan
     */
    @FXML
    public void bersihkanForm(ActionEvent event) {

        fieldJudul.clear();
        fieldNomor.clear();
        fieldJam.clear();
        fieldStudio.clear();
        fieldSinopsis.clear();

        dateTayang.setValue(null);
        checkSubtitle.setSelected(false);

        comboJenis.setValue(JENIS_2D);
        areaDaftarFilm.clear();

        tampilkanAlert(
                Alert.AlertType.INFORMATION,
                "Informasi",
                "Form berhasil dibersihkan."
        );
    }

    /**
     * Menampilkan pesan menggunakan JavaFX Alert.
     *
     * @param jenis tipe alert
     * @param judul judul pesan
     * @param pesan isi pesan
     */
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

    /**
     * Menghubungkan objek Bioskop ke Controller.
     *
     * @param bioskop objek model bioskop
     */
    public void setBioskop(Bioskop bioskop) {
        this.bioskop = bioskop;
    }

    /**
     * Mengatur scene login untuk proses logout.
     *
     * @param sceneLogin scene halaman login
     */
    public void setSceneLogin(Scene sceneLogin) {
        this.sceneLogin = sceneLogin;
    }

    /**
     * Menghubungkan komponen login untuk dikosongkan saat logout.
     *
     * @param username field username
     * @param password field password
     * @param pesan label pesan login
     */
    public void setLoginFields(
            TextField username,
            PasswordField password,
            Label pesan) {

        this.usernameLogin = username;
        this.passwordLogin = password;
        this.pesanLogin = pesan;
    }

    /**
     * Mengembalikan pengguna ke halaman login.
     *
     * @param event aksi tombol logout
     */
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