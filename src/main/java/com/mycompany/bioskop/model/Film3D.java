package com.mycompany.bioskop.model;

/**
 * Merepresentasikan film dengan format tiga dimensi (3D).
 */
public class Film3D extends Film
        implements DapatDinilai, DapatDipesan {

    private int studio;

    /**
     * Membuat objek film 3D.
     *
     * @param judul judul film
     * @param nomorFilm nomor identitas film
     * @param jamTayang jadwal tayang film
     * @param studio nomor studio (harus lebih dari 0)
     * @throws IllegalArgumentException jika data film atau nomor studio tidak valid
     */
    public Film3D(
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
     * @throws IllegalArgumentException jika nomor studio kurang dari atau sama dengan 0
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
     * Menampilkan informasi lengkap film 3D.
     */
    @Override
    public void tampilkanInfo() {

        System.out.println("===== FILM 3D =====");

        super.tampilkanInfo();

        System.out.println("Studio     : " + studio);
    }

    /**
     * Menampilkan jenis film.
     */
    @Override
    public void tampilkanJenisFilm() {
        System.out.println("Jenis Film : 3D");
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
                "Pemesanan tiket film 3D berhasil diproses."
        );
    }
}