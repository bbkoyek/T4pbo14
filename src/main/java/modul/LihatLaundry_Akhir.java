package modul;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class LihatLaundry_Akhir extends JFrame {
    private final DefaultTableModel model;
    private final JTable tabel;
    private final LaundryDAO_Akhir dao = new LaundryDAO_Akhir();

    public LihatLaundry_Akhir() {
        setTitle("Data Laundry");
        setSize(800, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JLabel judul = new JLabel("DATA LAUNDRY", SwingConstants.CENTER);
        judul.setFont(judul.getFont().deriveFont(20f));
        add(judul, BorderLayout.NORTH);

        model = new DefaultTableModel(
                new String[]{"ID", "Nama Pelanggan", "No HP", "Jenis Laundry",
                    "Berat (Kg)", "Harga/Kg", "Total"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        tabel = new JTable(model);
        add(new JScrollPane(tabel), BorderLayout.CENTER);

        JButton refresh = new JButton("Refresh");
        JButton kembali = new JButton("Kembali");
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panel.add(refresh);
        panel.add(kembali);
        add(panel, BorderLayout.SOUTH);

        refresh.addActionListener(e -> tampilData());
        kembali.addActionListener(e -> dispose());
        tampilData();
    }

    private void tampilData() {
        model.setRowCount(0);
        try {
            ArrayList<Laundry_Akhir> daftar = dao.tampilSemua();
            for (Laundry_Akhir l : daftar) {
                model.addRow(new Object[]{
                    l.getIdTransaksi(), l.getNamaPelanggan(), l.getNoHP(),
                    l.getJenisLaundry(), l.getBerat(), l.getHargaPerKg(),
                    l.hitungTotal()
                });
            }
        } catch (RuntimeException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(),
                    "Kesalahan", JOptionPane.ERROR_MESSAGE);
        }
    }
}
