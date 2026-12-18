APLIKASI LAUNDRY - NETBEANS
============================

Isi project:
- Java Swing untuk antarmuka.
- MySQL untuk penyimpanan data.
- JDBC MySQL Connector dikelola otomatis oleh Maven.
- Package: modul

CARA MENJALANKAN
1. Pastikan JDK 17 (atau lebih baru) dan NetBeans yang mendukung Maven sudah terpasang.
2. Jalankan MySQL melalui XAMPP atau MySQL Server.
3. Buka phpMyAdmin, pilih menu SQL, lalu jalankan isi file database.sql.
   Database db_laundry dan tabel laundry akan dibuat.
4. Buka project ini melalui NetBeans:
   File > Open Project > pilih folder Aplikasi_Laundry.
5. Buka Koneksi_Akhir.java.
   Pengaturan default:
   URL      jdbc:mysql://localhost:3306/db_laundry
   Username root
   Password kosong
   Jika MySQL Anda memakai password atau port lain, ubah bagian tersebut.
6. Klik kanan project > Clean and Build, lalu Run.

CARA PAKAI
- Isi nama, nomor HP, jenis laundry, berat (kg), dan harga per kg.
- Total dihitung otomatis dari berat x harga per kg.
- Simpan untuk menambah data.
- Cari dengan memasukkan ID transaksi.
- Ubah setelah data ditemukan dan diedit.
- Hapus berdasarkan ID transaksi.
- Lihat Data untuk membuka tabel seluruh transaksi.
- Bersih untuk mengosongkan form.

CATATAN
Kode disusun ulang agar dapat dikompilasi dan dijalankan sebagai satu project
NetBeans. Alur dan pembagian class mengikuti materi PDF, dengan beberapa
perbaikan teknis seperti validasi input, PreparedStatement, dan refresh tabel.
