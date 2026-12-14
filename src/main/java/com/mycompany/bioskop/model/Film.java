package com.mycompany.bioskop.model;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * Kelas abstrak yang menjadi dasar untuk seluruh jenis film.
 * Menyimpan informasi dan mengatur validasi data film.
 */
public abstract class Film implements Serializable {

    private static final long serialVersionUID = 1L;

    /** Pola format jam tayang (HH:mm, 00:00 - 23:59). */
    public static final String POLA_JAM = "([01]\\d|2[0-3]):[0-5]\\d";

    private String judul;
    private int nomorFilm;
    private String jamTayang;

    private String sinopsis;
    private LocalDate tanggalTayang;
    private boolean subtitle;

    private static int jumlahFilm = 0;

    /**
     * Membuat objek film baru.
     *
     * @param judul judul film
     * @param nomorFilm nomor identitas film
     * @param jamTayang jadwal tayang film
     */
    public Film(
            String judul,
            int nomorFilm,
            String jamTayang) {

        setJudul(judul);
        setNomorFilm(nomorFilm);
        setJamTayang(jamTayang);

        this.sinopsis = "";
        this.tanggalTayang = null;
        this.subtitle = false;

        jumlahFilm++;
    }

    /**
     * Mengambil judul film.
     *
     * @return judul film
     */
    public String getJudul() {
        return judul;
    }

    /**
     * Mengubah judul film.
     *
     * @param judul judul baru
     * @throws IllegalArgumentException jika judul kosong
     */
    public void setJudul(String judul) {

        if (judul == null || judul.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Judul film tidak boleh kosong."
            );
        }

        this.judul = judul.trim();
    }

    /**
     * Mengambil nomor film.
     *
     * @return nomor film
     */
    public int getNomorFilm() {
        return nomorFilm;
    }

    /**
     * Mengubah nomor film.
     *
     * @param nomorFilm nomor baru
     * @throws IllegalArgumentException jika nomor tidak valid
     */
    public void setNomorFilm(int nomorFilm) {

        if (nomorFilm <= 0) {
            throw new IllegalArgumentException(
                    "Nomor film harus lebih dari 0."
            );
        }

        this.nomorFilm = nomorFilm;
    }

    /**
     * Mengambil jam tayang film.
     *
     * @return jam tayang
     */
    public String getJamTayang() {
        return jamTayang;
    }

    /**
     * Mengubah jam tayang film.
     *
     * @param jamTayang jam tayang baru
     * @throws IllegalArgumentException jika format jam salah
     */
    public void setJamTayang(String jamTayang) {

        if (jamTayang == null || !jamTayang.matches(POLA_JAM)) {
            throw new IllegalArgumentException(
                    "Format jam harus HH:mm, contoh 10:00."
            );
        }

        this.jamTayang = jamTayang;
    }

    /**
     * Mengambil sinopsis film.
     *
     * @return sinopsis film
     */
    public String getSinopsis() {
        return sinopsis;
    }

    /**
     * Mengubah sinopsis film.
     *
     * @param sinopsis sinopsis baru
     */
    public void setSinopsis(String sinopsis) {
        this.sinopsis = sinopsis == null ? "" : sinopsis.trim();
    }

    /**
     * Mengambil tanggal tayang film.
     *
     * @return tanggal tayang
     */
    public LocalDate getTanggalTayang() {
        return tanggalTayang;
    }

    /**
     * Mengubah tanggal tayang film.
     *
     * @param tanggalTayang tanggal tayang baru
     */
    public void setTanggalTayang(LocalDate tanggalTayang) {
        this.tanggalTayang = tanggalTayang;
    }

    /**
     * Memeriksa ketersediaan subtitle.
     *
     * @return true jika subtitle tersedia
     */
    public boolean isSubtitle() {
        return subtitle;
    }

    /**
     * Mengatur ketersediaan subtitle.
     *
     * @param subtitle status subtitle
     */
    public void setSubtitle(boolean subtitle) {
        this.subtitle = subtitle;
    }

    /**
     * Mengambil jumlah film yang telah dibuat.
     *
     * @return jumlah objek film
     */
    public static int getJumlahFilm() {
        return jumlahFilm;
    }

    /**
     * Menampilkan informasi lengkap film.
     */
    public void tampilkanInfo() {

        System.out.println("Judul         : " + judul);
        System.out.println("Nomor Film    : " + nomorFilm);
        System.out.println("Jam Tayang    : " + jamTayang);
        System.out.println("Sinopsis      : " + sinopsis);
        System.out.println("Tanggal Tayang: " + tanggalTayang);
        System.out.println("Subtitle      : "
                + (subtitle ? "Tersedia" : "Tidak tersedia"));

        tampilkanJenisFilm();
    }

    /**
     * Menampilkan jenis film sesuai kelas turunannya.
     */
    public abstract void tampilkanJenisFilm();
}