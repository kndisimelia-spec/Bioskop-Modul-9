package com.mycompany.bioskop.model;

/**
 * Exception yang digunakan ketika film tidak ditemukan.
 */
public class FilmTidakDitemukanException extends Exception {

    /**
     * Membuat exception dengan pesan tertentu.
     *
     * @param pesan pesan kesalahan
     */
    public FilmTidakDitemukanException(String pesan) {
        super(pesan);
    }
}