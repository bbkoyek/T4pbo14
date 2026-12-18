CREATE DATABASE IF NOT EXISTS db_laundry;
USE db_laundry;

CREATE TABLE IF NOT EXISTS laundry (
    id_transaksi INT AUTO_INCREMENT PRIMARY KEY,
    nama_pelanggan VARCHAR(50) NOT NULL,
    no_hp VARCHAR(15) NOT NULL,
    jenis_laundry VARCHAR(30) NOT NULL,
    berat DOUBLE NOT NULL,
    harga_perkg DOUBLE NOT NULL,
    total DOUBLE NOT NULL
);
