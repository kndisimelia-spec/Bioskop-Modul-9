package com.mycompany.bioskop;

import java.io.Serializable;
import java.time.LocalDate;

public abstract class Film implements Serializable {

    private static final long serialVersionUID = 1L;

    private String judul;
    private int nomorFilm;
    private String jamTayang;

    // DATA TAMBAHAN
    private String sinopsis;
    private LocalDate tanggalTayang;
    private boolean subtitle;

    private static int jumlahFilm = 0;

    public Film(
            String judul,
            int nomorFilm,
            String jamTayang) {

        this.judul = judul;
        this.nomorFilm = nomorFilm;
        this.jamTayang = jamTayang;

        this.sinopsis = "";
        this.tanggalTayang = null;
        this.subtitle = false;

        jumlahFilm++;
    }

    public String getJudul() {
        return judul;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public int getNomorFilm() {
        return nomorFilm;
    }

    public void setNomorFilm(int nomorFilm) {
        this.nomorFilm = nomorFilm;
    }

    public String getJamTayang() {
        return jamTayang;
    }

    public void setJamTayang(String jamTayang) {
        this.jamTayang = jamTayang;
    }

    // GETTER DAN SETTER DATA TAMBAHAN
    public String getSinopsis() {
        return sinopsis;
    }

    public void setSinopsis(String sinopsis) {
        this.sinopsis = sinopsis;
    }

    public LocalDate getTanggalTayang() {
        return tanggalTayang;
    }

    public void setTanggalTayang(LocalDate tanggalTayang) {
        this.tanggalTayang = tanggalTayang;
    }

    public boolean isSubtitle() {
        return subtitle;
    }

    public void setSubtitle(boolean subtitle) {
        this.subtitle = subtitle;
    }

    public static int getJumlahFilm() {
        return jumlahFilm;
    }

    public void tampilkanInfo() {

        System.out.println("Judul         : " + judul);
        System.out.println("Nomor Film    : " + nomorFilm);
        System.out.println("Jam Tayang    : " + jamTayang);
        System.out.println("Sinopsis      : " + sinopsis);
        System.out.println("Tanggal Tayang: " + tanggalTayang);
        System.out.println("Subtitle      : " + (subtitle ? "Tersedia" : "Tidak tersedia"));

        tampilkanJenisFilm();
    }

    public abstract void tampilkanJenisFilm();
}