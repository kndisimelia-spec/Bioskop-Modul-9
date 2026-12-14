package com.mycompany.bioskop.model;

import java.io.Serializable;

/**
 * Menyimpan informasi identitas pelanggan bioskop.
 */
public class Pelanggan implements Serializable {

    private static final long serialVersionUID = 1L;

    private final String idPelanggan;
    private final String nama;

    /**
     * Membuat objek pelanggan baru.
     *
     * @param idPelanggan identitas pelanggan
     * @param nama nama pelanggan
     * @throws IllegalArgumentException jika data tidak valid
     */
    public Pelanggan(String idPelanggan, String nama) {

        if (idPelanggan == null
                || idPelanggan.trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "ID pelanggan tidak boleh kosong."
            );
        }

        if (nama == null || nama.trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Nama pelanggan tidak boleh kosong."
            );
        }

        this.idPelanggan = idPelanggan.trim();
        this.nama = nama.trim();
    }

    /**
     * Mengambil ID pelanggan.
     *
     * @return ID pelanggan
     */
    public String getIdPelanggan() {
        return idPelanggan;
    }

    /**
     * Mengambil nama pelanggan.
     *
     * @return nama pelanggan
     */
    public String getNama() {
        return nama;
    }

    /**
     * Menampilkan informasi pelanggan.
     */
    public void tampilkanInfo() {
        System.out.println("ID Pelanggan : " + idPelanggan);
        System.out.println("Nama         : " + nama);
    }
}