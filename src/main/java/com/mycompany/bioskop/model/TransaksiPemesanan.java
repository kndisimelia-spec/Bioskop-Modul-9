package com.mycompany.bioskop.model;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Mengelola proses pemesanan dan pencatatan transaksi tiket.
 */
public class TransaksiPemesanan {

    private static final String FILE_LOG = "log_transaksi.txt";

    private static final DateTimeFormatter FORMAT_WAKTU =
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

    /**
     * Mencatat transaksi pemesanan tiket ke file log.
     *
     * @param pelanggan pelanggan yang melakukan pemesanan
     * @param film film yang dipesan
     * @throws IllegalArgumentException jika data tidak tersedia
     * @throws IOException jika pencatatan transaksi gagal
     */
    public void prosesTransaksi(Pelanggan pelanggan, Film film)
            throws IOException {

        if (pelanggan == null || film == null) {
            throw new IllegalArgumentException(
                    "Data pelanggan dan film tidak boleh kosong."
            );
        }

        String waktu = LocalDateTime.now()
                .format(FORMAT_WAKTU);

        try (FileWriter penulis =
                new FileWriter(FILE_LOG, true)) {

            penulis.write("===== RIWAYAT PEMESANAN =====\n");
            penulis.write("ID Pelanggan : "
                    + pelanggan.getIdPelanggan() + "\n");
            penulis.write("Nama         : "
                    + pelanggan.getNama() + "\n");
            penulis.write("Film         : "
                    + film.getJudul() + "\n");
            penulis.write("Nomor Film   : "
                    + film.getNomorFilm() + "\n");
            penulis.write("Jam Tayang   : "
                    + film.getJamTayang() + "\n");
            penulis.write("Waktu Pesan  : " + waktu + "\n");
            penulis.write("Status       : Berhasil\n");
            penulis.write("=============================\n\n");
        }
    }
}