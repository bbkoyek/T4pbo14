package modul;

import java.awt.*;
import javax.swing.*;

public class FormLaundry_Akhir extends JFrame {
    private final JTextField txtId = new JTextField();
    private final JTextField txtNama = new JTextField();
    private final JTextField txtHP = new JTextField();
    private final JTextField txtJenis = new JTextField();
    private final JTextField txtBerat = new JTextField();
    private final JTextField txtHarga = new JTextField();
    private final JTextField txtTotal = new JTextField();

    private final LaundryDAO_Akhir dao = new LaundryDAO_Akhir();

    public FormLaundry_Akhir() {
        setTitle("Aplikasi Laundry");
        setSize(570, 490);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel utama = new JPanel(new BorderLayout(12, 12));
        utama.setBorder(BorderFactory.createEmptyBorder(18, 22, 18, 22));
        JLabel judul = new JLabel("APLIKASI LAUNDRY", SwingConstants.CENTER);
        judul.setFont(new Font("SansSerif", Font.BOLD, 22));
        utama.add(judul, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(7, 2, 10, 10));
        tambahBaris(form, "ID Transaksi", txtId);
        tambahBaris(form, "Nama Pelanggan", txtNama);
        tambahBaris(form, "No HP", txtHP);
        tambahBaris(form, "Jenis Laundry", txtJenis);
        tambahBaris(form, "Berat (Kg)", txtBerat);
        tambahBaris(form, "Harga / Kg", txtHarga);
        tambahBaris(form, "Total", txtTotal);
        txtId.setToolTipText("Kosongkan saat menyimpan transaksi baru");
        txtTotal.setEditable(false);
        utama.add(form, BorderLayout.CENTER);

        JPanel tombol = new JPanel(new GridLayout(2, 4, 8, 8));
        JButton simpan = new JButton("Simpan");
        JButton cari = new JButton("Cari");
        JButton ubah = new JButton("Ubah");
        JButton hapus = new JButton("Hapus");
        JButton bersih = new JButton("Bersih");
        JButton lihat = new JButton("Lihat Data");
        JButton keluar = new JButton("Keluar");
        tombol.add(simpan);
        tombol.add(cari);
        tombol.add(ubah);
        tombol.add(hapus);
        tombol.add(bersih);
        tombol.add(lihat);
        tombol.add(keluar);
        utama.add(tombol, BorderLayout.SOUTH);

        setContentPane(utama);

        txtBerat.getDocument().addDocumentListener(new SimpleDocumentListener(this::hitungPreview));
        txtHarga.getDocument().addDocumentListener(new SimpleDocumentListener(this::hitungPreview));

        simpan.addActionListener(e -> simpan());
        cari.addActionListener(e -> cari());
        ubah.addActionListener(e -> ubah());
        hapus.addActionListener(e -> hapus());
        bersih.addActionListener(e -> bersih());
        lihat.addActionListener(e -> new LihatLaundry_Akhir().setVisible(true));
        keluar.addActionListener(e -> dispose());
    }

    private void tambahBaris(JPanel panel, String label, JTextField field) {
        panel.add(new JLabel(label));
        panel.add(field);
    }

    private void hitungPreview() {
        try {
            double berat = Double.parseDouble(txtBerat.getText().trim().replace(',', '.'));
            double harga = Double.parseDouble(txtHarga.getText().trim().replace(',', '.'));
            txtTotal.setText(String.valueOf(berat * harga));
        } catch (NumberFormatException ex) {
            txtTotal.setText("");
        }
    }

    private Laundry_Akhir ambilInput() {
        String nama = txtNama.getText().trim();
        String hp = txtHP.getText().trim();
        String jenis = txtJenis.getText().trim();
        if (nama.isEmpty() || hp.isEmpty() || jenis.isEmpty()) {
            throw new IllegalArgumentException("Nama, No HP, dan jenis laundry wajib diisi.");
        }
        double berat = Double.parseDouble(txtBerat.getText().trim().replace(',', '.'));
        double harga = Double.parseDouble(txtHarga.getText().trim().replace(',', '.'));
        if (berat <= 0 || harga < 0) {
            throw new IllegalArgumentException("Berat harus lebih dari 0 dan harga tidak boleh negatif.");
        }
        Laundry_Akhir l = new Laundry_Akhir();
        l.setNamaPelanggan(nama);
        l.setNoHP(hp);
        l.setJenisLaundry(jenis);
        l.setBerat(berat);
        l.setHargaPerKg(harga);
        return l;
    }

    private int ambilId() {
        return Integer.parseInt(txtId.getText().trim());
    }

    private void simpan() {
        try {
            Laundry_Akhir l = ambilInput();
            dao.simpan(l);
            JOptionPane.showMessageDialog(this, "Data berhasil disimpan.");
            bersih();
        } catch (NumberFormatException ex) {
            pesan("ID/berat/harga harus berupa angka yang valid.");
        } catch (Exception ex) {
            pesan(ex.getMessage());
        }
    }

    private void cari() {
        try {
            Laundry_Akhir l = dao.cari(ambilId());
            if (l == null) {
                pesan("Data tidak ditemukan.");
                return;
            }
            txtNama.setText(l.getNamaPelanggan());
            txtHP.setText(l.getNoHP());
            txtJenis.setText(l.getJenisLaundry());
            txtBerat.setText(String.valueOf(l.getBerat()));
            txtHarga.setText(String.valueOf(l.getHargaPerKg()));
            txtTotal.setText(String.valueOf(l.hitungTotal()));
        } catch (Exception ex) {
            pesan("Masukkan ID transaksi yang benar. " + ex.getMessage());
        }
    }

    private void ubah() {
        try {
            Laundry_Akhir l = ambilInput();
            l.setIdTransaksi(ambilId());
            dao.ubah(l);
            JOptionPane.showMessageDialog(this, "Data berhasil diubah.");
            bersih();
        } catch (NumberFormatException ex) {
            pesan("Masukkan ID, berat, dan harga dalam format angka.");
        } catch (Exception ex) {
            pesan(ex.getMessage());
        }
    }

    private void hapus() {
        try {
            int id = ambilId();
            int jawaban = JOptionPane.showConfirmDialog(this,
                    "Yakin ingin menghapus transaksi ID " + id + "?",
                    "Konfirmasi", JOptionPane.YES_NO_OPTION);
            if (jawaban == JOptionPane.YES_OPTION) {
                dao.hapus(id);
                JOptionPane.showMessageDialog(this, "Data berhasil dihapus.");
                bersih();
            }
        } catch (NumberFormatException ex) {
            pesan("Masukkan ID transaksi terlebih dahulu.");
        } catch (Exception ex) {
            pesan(ex.getMessage());
        }
    }

    private void bersih() {
        txtId.setText("");
        txtNama.setText("");
        txtHP.setText("");
        txtJenis.setText("");
        txtBerat.setText("");
        txtHarga.setText("");
        txtTotal.setText("");
        txtNama.requestFocus();
    }

    private void pesan(String isi) {
        JOptionPane.showMessageDialog(this, isi, "Informasi",
                JOptionPane.INFORMATION_MESSAGE);
    }
}
