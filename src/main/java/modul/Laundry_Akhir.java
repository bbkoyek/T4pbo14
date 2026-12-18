package modul;

public class Laundry_Akhir {
    private int idTransaksi;
    private String namaPelanggan;
    private String noHP;
    private String jenisLaundry;
    private double berat;
    private double hargaPerKg;

    public Laundry_Akhir() {
    }

    public Laundry_Akhir(int idTransaksi, String namaPelanggan, String noHP,
                         String jenisLaundry, double berat, double hargaPerKg) {
        this.idTransaksi = idTransaksi;
        this.namaPelanggan = namaPelanggan;
        this.noHP = noHP;
        this.jenisLaundry = jenisLaundry;
        this.berat = berat;
        this.hargaPerKg = hargaPerKg;
    }

    public int getIdTransaksi() { return idTransaksi; }
    public void setIdTransaksi(int idTransaksi) { this.idTransaksi = idTransaksi; }

    public String getNamaPelanggan() { return namaPelanggan; }
    public void setNamaPelanggan(String namaPelanggan) { this.namaPelanggan = namaPelanggan; }

    public String getNoHP() { return noHP; }
    public void setNoHP(String noHP) { this.noHP = noHP; }

    public String getJenisLaundry() { return jenisLaundry; }
    public void setJenisLaundry(String jenisLaundry) { this.jenisLaundry = jenisLaundry; }

    public double getBerat() { return berat; }
    public void setBerat(double berat) { this.berat = berat; }

    public double getHargaPerKg() { return hargaPerKg; }
    public void setHargaPerKg(double hargaPerKg) { this.hargaPerKg = hargaPerKg; }

    public double hitungTotal() {
        return berat * hargaPerKg;
    }

    public void tampilData() {
        System.out.println("===== DATA LAUNDRY =====");
        System.out.println("ID Transaksi : " + idTransaksi);
        System.out.println("Nama         : " + namaPelanggan);
        System.out.println("No HP        : " + noHP);
        System.out.println("Jenis Laundry: " + jenisLaundry);
        System.out.println("Berat        : " + berat + " Kg");
        System.out.println("Harga/Kg     : " + hargaPerKg);
        System.out.println("Total        : " + hitungTotal());
    }
}
