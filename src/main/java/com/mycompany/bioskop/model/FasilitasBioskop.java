package com.mycompany.bioskop.model;

/**
 * Mengelola informasi fasilitas yang tersedia di bioskop.
 */
public class FasilitasBioskop {

    /**
     * Membuat objek fasilitas bioskop.
     */
    public FasilitasBioskop() {
        System.out.println("Fasilitas Bioskop berhasil dibuat.");
    }

    /**
     * Menampilkan daftar fasilitas bioskop.
     */
    public void tampilkanFasilitas() {
        System.out.println("===== FASILITAS BIOSKOP =====");
        System.out.println("1. Ruang Tunggu");
        System.out.println("2. Loket Tiket");
        System.out.println("3. Studio Film");
    }
}