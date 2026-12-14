# Sistem Manajemen Bioskop (JavaFX MVC)

Aplikasi desktop berbasis JavaFX untuk mengelola data film (`Film2D`, `Film3D`, `FilmPremium`), data pelanggan, serta transaksi pemesanan tiket dengan menerapkan prinsip **Separation of Concerns (SoC)**, arsitektur **Model-View-Controller (MVC)**, dan penyimpanan persisten berbasis **File I/O** (`.dat` dan `.txt`).

## Arsitektur Paket (MVC)
- `com.mycompany.bioskop`: Kelas utama / bootstrapper (`MainEvent`) untuk inisialisasi Model, pemuatan FXML via `FXMLLoader`, *Dependency Injection*, serta pengaturan *shortcut* (`Ctrl+S`).
- `com.mycompany.bioskop.model`: Entitas domain (`Film`, `Film2D`, `Film3D`, `FilmPremium`, `Pelanggan`, `FasilitasBioskop`), *interface* (`DapatDinilai`, `DapatDipesan`), *exception* (`FilmTidakDitemukanException`), log transaksi (`TransaksiPemesanan`), dan pengelola data/File I/O (`Bioskop`).
- `com.mycompany.bioskop.view`: Tampilan antarmuka deklaratif FXML (`DashboardView.fxml`).
- `com.mycompany.bioskop.controller`: Pengendali interaksi dan validasi form (`DashboardController`).
- `com.mycompany.bioskop.test`: Pengujian unit dan integrasi lapisan Model (`ModelTest`).

## Prasyarat Sistem
- Java Development Kit (JDK) 21 atau lebih baru (proyek menggunakan JDK 26)
- JavaFX (dikelola melalui Maven)
- Apache Maven / Apache NetBeans IDE

## Cara Menjalankan Aplikasi & Pengujian
1. Jalankan aplikasi JavaFX menggunakan Maven:
   ```bash
   mvn clean javafx:run
