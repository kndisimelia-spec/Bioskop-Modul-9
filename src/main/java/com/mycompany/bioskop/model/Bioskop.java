package com.mycompany.bioskop.model;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Bioskop {

    private static final String FILE_DATA = "data_bioskop.dat";
    private static final String FILE_LOG = "log_transaksi.txt";

    private ArrayList<Film> daftarFilm;
    private HashMap<String, Pelanggan> daftarPelanggan;

    private final FasilitasBioskop fasilitas;
    private final TransaksiPemesanan transaksi;

    /**
     * Membuat objek Bioskop baru.
     */
    public Bioskop() {
        daftarFilm = new ArrayList<>();
        daftarPelanggan = new HashMap<>();

        fasilitas = new FasilitasBioskop();
        transaksi = new TransaksiPemesanan();
    }

    /**
     * Menambahkan film ke daftar bioskop.
     *
     * @param film film yang akan ditambahkan
     * @throws IllegalArgumentException jika film tidak valid atau duplikat
     * @throws IOException jika penyimpanan data gagal
     */
    public void tambahFilm(Film film) throws IOException {

        if (film == null) {
            throw new IllegalArgumentException(
                    "Data film tidak boleh kosong."
            );
        }

        if (film.getJudul() == null
                || film.getJudul().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Judul film wajib diisi."
            );
        }

        if (film.getNomorFilm() <= 0) {
            throw new IllegalArgumentException(
                    "Nomor film harus lebih dari 0."
            );
        }

        if (film.getJamTayang() == null
                || film.getJamTayang().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Jam tayang wajib diisi."
            );
        }

        boolean duplikat = daftarFilm.stream()
                .anyMatch(f -> f.getNomorFilm()
                == film.getNomorFilm());

        if (duplikat) {
            throw new IllegalArgumentException(
                    "Nomor film sudah digunakan."
            );
        }

        daftarFilm.add(film);
        simpanDataKeFile();
    }

    /**
     * Menambahkan pelanggan baru.
     *
     * @param pelanggan pelanggan yang akan ditambahkan
     * @throws IllegalArgumentException jika data pelanggan tidak valid
     */
    public void tambahPelanggan(Pelanggan pelanggan) {

        if (pelanggan == null
                || pelanggan.getIdPelanggan() == null
                || pelanggan.getIdPelanggan().trim().isEmpty()
                || pelanggan.getNama() == null
                || pelanggan.getNama().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Data pelanggan tidak valid."
            );
        }

        String id = pelanggan.getIdPelanggan();

        if (daftarPelanggan.containsKey(id)) {
            throw new IllegalArgumentException(
                    "ID pelanggan sudah digunakan."
            );
        }

        daftarPelanggan.put(id, pelanggan);
    }

    /**
     * Mengambil daftar film tanpa memberikan akses untuk mengubah koleksi.
     *
     * @return daftar film yang tidak dapat dimodifikasi
     */
    public List<Film> getDaftarFilm() {
        return Collections.unmodifiableList(daftarFilm);
    }

    /**
     * Mengambil daftar pelanggan tanpa memberikan akses untuk mengubah koleksi.
     *
     * @return peta pelanggan yang tidak dapat dimodifikasi
     */
    public Map<String, Pelanggan> getDaftarPelanggan() {
        return Collections.unmodifiableMap(daftarPelanggan);
    }

    /**
     * Mencari film berdasarkan nomor.
     *
     * @param nomorFilm nomor film yang dicari
     * @return objek film yang ditemukan
     * @throws FilmTidakDitemukanException jika film tidak ditemukan
     */
    public Film cariFilm(int nomorFilm)
            throws FilmTidakDitemukanException {

        for (Film film : daftarFilm) {
            if (film.getNomorFilm() == nomorFilm) {
                return film;
            }
        }

        throw new FilmTidakDitemukanException(
                "Film tidak ditemukan."
        );
    }

    /**
     * Mencari pelanggan berdasarkan ID.
     *
     * @param idPelanggan ID pelanggan
     * @return pelanggan atau null jika tidak ditemukan
     */
    public Pelanggan cariPelanggan(String idPelanggan) {
        return daftarPelanggan.get(idPelanggan);
    }

    /**
     * Memproses pemesanan tiket.
     *
     * @param pelanggan pelanggan yang memesan
     * @param film film yang dipesan
     * @throws IOException jika pencatatan transaksi gagal
     */
    public void pesanTiket(Pelanggan pelanggan, Film film)
            throws IOException {

        if (pelanggan == null || film == null) {
            throw new IllegalArgumentException(
                    "Pelanggan dan film wajib tersedia."
            );
        }

        transaksi.prosesTransaksi(pelanggan, film);
    }

    /**
     * Menampilkan fasilitas bioskop.
     */
    public void tampilkanFasilitas() {
        fasilitas.tampilkanFasilitas();
    }

    /**
     * Menyimpan data film dan pelanggan ke file.
     *
     * @throws IOException jika penyimpanan gagal
     */
    public void simpanDataKeFile() throws IOException {

        try (ObjectOutputStream output =
                new ObjectOutputStream(
                        new FileOutputStream(FILE_DATA))) {

            output.writeObject(daftarFilm);
            output.writeObject(daftarPelanggan);
        }
    }

    /**
     * Memuat data film dan pelanggan dari file.
     *
     * @return true jika data berhasil dimuat
     * @throws IOException jika terjadi kesalahan pembacaan file
     * @throws ClassNotFoundException jika kelas objek tidak ditemukan
     */
    @SuppressWarnings("unchecked")
    public boolean muatDataDariFile()
            throws IOException, ClassNotFoundException {

        File file = new File(FILE_DATA);

        if (!file.exists()) {
            return false;
        }

        try (ObjectInputStream input =
                new ObjectInputStream(
                        new FileInputStream(file))) {

            Object dataFilm = input.readObject();
            Object dataPelanggan = input.readObject();

            if (!(dataFilm instanceof ArrayList)
                    || !(dataPelanggan instanceof HashMap)) {

                throw new IOException(
                        "Format file data bioskop tidak valid."
                );
            }

            daftarFilm = (ArrayList<Film>) dataFilm;
            daftarPelanggan =
                    (HashMap<String, Pelanggan>) dataPelanggan;

            return true;
        }
    }

    /**
     * Membaca isi file log transaksi.
     *
     * @return seluruh isi log transaksi
     * @throws IOException jika file gagal dibaca
     */
    public String bacaLogTransaksi() throws IOException {

        File file = new File(FILE_LOG);

        if (!file.exists()) {
            return "Belum ada riwayat transaksi.";
        }

        StringBuilder hasil = new StringBuilder();

        try (Scanner scanner = new Scanner(file)) {

            while (scanner.hasNextLine()) {
                hasil.append(scanner.nextLine()).append("\n");
            }
        }

        return hasil.toString();
    }
}