package com.mycompany.bioskop.test;

import com.mycompany.bioskop.model.Bioskop;
import com.mycompany.bioskop.model.Film;
import com.mycompany.bioskop.model.Film2D;
import com.mycompany.bioskop.model.FilmTidakDitemukanException;
import com.mycompany.bioskop.model.Pelanggan;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

/**
 * Pengujian unit dan integrasi terisolasi untuk lapisan Model Bioskop.
 * Jalankan dengan opsi VM -ea agar assertion aktif.
 */
public class ModelTest {

    private static final String FILE_DATA = "data_bioskop.dat";
    private static final String FILE_LOG = "log_transaksi.txt";

    public static void main(String[] args) throws Exception {

        File dataFile = new File(FILE_DATA);
        File logFile = new File(FILE_LOG);

        Path backupData = null;
        Path backupLog = null;

        // Membuat cadangan data & log asli sebelum pengujian
        if (dataFile.exists()) {
            backupData = Files.createTempFile("bioskop-data-backup", ".dat");
            Files.copy(
                    dataFile.toPath(),
                    backupData,
                    StandardCopyOption.REPLACE_EXISTING
            );
        }

        if (logFile.exists()) {
            backupLog = Files.createTempFile("bioskop-log-backup", ".txt");
            Files.copy(
                    logFile.toPath(),
                    backupLog,
                    StandardCopyOption.REPLACE_EXISTING
            );
        }

        try {

            System.out.println("=== PENGUJIAN MODEL BIOSKOP (-ea) ===");

            testTambahFilm();
            testValidasiFilm();
            testFilmDuplikat();
            testPelangganDuplikat();
            testKoleksiTidakDapatDiubah();
            testPenyimpananDanLogTransaksi();

            System.out.println("\nSEMUA PENGUJIAN BERHASIL!");

        } finally {

            // Mengembalikan data asli setelah pengujian
            if (backupData != null) {
                Files.copy(
                        backupData,
                        dataFile.toPath(),
                        StandardCopyOption.REPLACE_EXISTING
                );
                Files.deleteIfExists(backupData);
            } else {
                Files.deleteIfExists(dataFile.toPath());
            }

            if (backupLog != null) {
                Files.copy(
                        backupLog,
                        logFile.toPath(),
                        StandardCopyOption.REPLACE_EXISTING
                );
                Files.deleteIfExists(backupLog);
            } else {
                Files.deleteIfExists(logFile.toPath());
            }
        }
    }

    /**
     * Pengujian 1 (Positive): Menambahkan film baru yang valid.
     */
    private static void testTambahFilm() throws Exception {

        Bioskop bioskop = new Bioskop();

        bioskop.tambahFilm(
                new Film2D("Film Test 1", 901, "10:00", 1)
        );

        assert bioskop.getDaftarFilm().size() == 1
                : "Jumlah film seharusnya 1.";

        System.out.println("[PASS] TC-01: Tambah film valid berhasil.");
    }

    /**
     * Pengujian 2 (Negative): Menolak judul film kosong.
     */
    private static void testValidasiFilm() {

        boolean tertolak = false;

        try {
            new Film2D("", 902, "10:00", 1);
        } catch (IllegalArgumentException e) {
            tertolak = true;
        }

        assert tertolak : "Judul kosong seharusnya ditolak.";

        System.out.println("[PASS] TC-02: Validasi judul kosong berhasil.");
    }

    /**
     * Pengujian 3 (Negative): Menolak nomor film duplikat.
     */
    private static void testFilmDuplikat() throws Exception {

        Bioskop bioskop = new Bioskop();

        bioskop.tambahFilm(
                new Film2D("Film Pertama", 903, "11:00", 1)
        );

        boolean tertolak = false;

        try {
            bioskop.tambahFilm(
                    new Film2D("Film Kedua", 903, "12:00", 2)
            );
        } catch (IllegalArgumentException e) {
            tertolak = true;
        }

        assert tertolak : "Nomor film duplikat seharusnya ditolak.";

        System.out.println("[PASS] TC-03: Penolakan nomor film duplikat berhasil.");
    }

    /**
     * Pengujian 4 (Negative): Menolak ID pelanggan duplikat.
     */
    private static void testPelangganDuplikat() {

        Bioskop bioskop = new Bioskop();

        bioskop.tambahPelanggan(
                new Pelanggan("TEST001", "Andi")
        );

        boolean tertolak = false;

        try {
            bioskop.tambahPelanggan(
                    new Pelanggan("TEST001", "Budi")
            );
        } catch (IllegalArgumentException e) {
            tertolak = true;
        }

        assert tertolak : "ID pelanggan duplikat seharusnya ditolak.";

        System.out.println("[PASS] TC-04: Penolakan ID pelanggan duplikat berhasil.");
    }

    /**
     * Pengujian 5 (Negative / Encapsulation): Koleksi tidak dapat dimodifikasi dari luar.
     */
    private static void testKoleksiTidakDapatDiubah() throws Exception {

        Bioskop bioskop = new Bioskop();

        bioskop.tambahFilm(
                new Film2D("Film Test 5", 905, "13:00", 1)
        );

        boolean gagalUbah = false;

        try {
            bioskop.getDaftarFilm().clear();
        } catch (UnsupportedOperationException e) {
            gagalUbah = true;
        }

        assert gagalUbah : "Daftar film seharusnya unmodifiable.";

        System.out.println("[PASS] TC-05: Enkapsulasi koleksi terlindungi.");
    }

    /**
     * Pengujian 6 (Integration): Persistensi file .dat dan pencatatan log transaksi.
     */
    private static void testPenyimpananDanLogTransaksi()
            throws IOException, ClassNotFoundException,
            FilmTidakDitemukanException {

        Bioskop bioskopSimpan = new Bioskop();
        Film filmUji = new Film2D("Film Test 6", 906, "14:00", 1);
        Pelanggan pelangganUji = new Pelanggan("TEST906", "Sari");

        bioskopSimpan.tambahFilm(filmUji);
        bioskopSimpan.tambahPelanggan(pelangganUji);
        bioskopSimpan.pesanTiket(pelangganUji, filmUji);
        bioskopSimpan.simpanDataKeFile();

        Bioskop bioskopMuat = new Bioskop();
        boolean berhasilMuat = bioskopMuat.muatDataDariFile();

        assert berhasilMuat : "Data gagal dimuat dari file.";
        assert bioskopMuat.cariFilm(906) != null : "Film 906 tidak ditemukan.";
        assert bioskopMuat.bacaLogTransaksi().contains("TEST906")
                : "Log transaksi pelanggan TEST906 tidak tercatat.";

        System.out.println("[PASS] TC-06: Integrasi penyimpanan .dat & log transaksi berhasil.");
    }
}