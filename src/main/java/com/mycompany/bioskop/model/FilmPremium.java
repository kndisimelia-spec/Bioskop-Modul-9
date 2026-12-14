package com.mycompany.bioskop.model;

/**
 * Merepresentasikan film dengan kategori Premium.
 */
public class FilmPremium extends Film
        implements DapatDinilai, DapatDipesan {

    private int studio;

    /**
     * Membuat objek film Premium.
     *
     * @param judul judul film
     * @param nomorFilm nomor film
     * @param jamTayang jadwal tayang
     * @param studio nomor studio
     */
    public FilmPremium(
            String judul,
            int nomorFilm,
            String jamTayang,
            int studio) {

        super(judul, nomorFilm, jamTayang);
        setStudio(studio);
    }

    /**
     * Mengambil nomor studio.
     *
     * @return nomor studio
     */
    public int getStudio() {
        return studio;
    }

    /**
     * Mengubah nomor studio.
     *
     * @param studio nomor studio baru
     * @throws IllegalArgumentException jika studio tidak valid
     */
    public void setStudio(int studio) {

        if (studio <= 0) {
            throw new IllegalArgumentException(
                    "Nomor studio harus lebih dari 0."
            );
        }

        this.studio = studio;
    }

    /**
     * Menampilkan informasi lengkap film Premium.
     */
    @Override
    public void tampilkanInfo() {

        System.out.println("===== FILM PREMIUM =====");

        super.tampilkanInfo();

        System.out.println("Studio     : " + studio);
    }

    /**
     * Menampilkan jenis film.
     */
    @Override
    public void tampilkanJenisFilm() {
        System.out.println("Jenis Film : Premium");
    }

    /**
     * Menampilkan informasi bahwa film dapat diberi rating.
     */
    @Override
    public void beriRating() {

        System.out.println(
                "Film " + getJudul()
                + " dapat diberi rating."
        );
    }

    /**
     * Menampilkan informasi proses pemesanan tiket.
     */
    @Override
    public void prosesPemesanan() {

        System.out.println(
                "Pemesanan tiket film Premium berhasil diproses."
        );
    }
}