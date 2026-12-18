package modul;

import java.sql.*;
import java.util.ArrayList;

public class LaundryDAO_Akhir implements CRUDLaundry_Akhir {

    @Override
    public void simpan(Laundry_Akhir laundry) {
        String sql = "INSERT INTO laundry "
                + "(nama_pelanggan, no_hp, jenis_laundry, berat, harga_perkg, total) "
                + "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = Koneksi_Akhir.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            isiParameter(ps, laundry);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Gagal menyimpan data: " + e.getMessage(), e);
        }
    }

    @Override
    public void ubah(Laundry_Akhir laundry) {
        String sql = "UPDATE laundry SET nama_pelanggan=?, no_hp=?, jenis_laundry=?, "
                + "berat=?, harga_perkg=?, total=? WHERE id_transaksi=?";
        try (Connection conn = Koneksi_Akhir.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            isiParameter(ps, laundry);
            ps.setInt(7, laundry.getIdTransaksi());
            int hasil = ps.executeUpdate();
            if (hasil == 0) {
                throw new RuntimeException("ID transaksi tidak ditemukan.");
            }
        } catch (SQLException e) {
            throw new RuntimeException("Gagal mengubah data: " + e.getMessage(), e);
        }
    }

    private void isiParameter(PreparedStatement ps, Laundry_Akhir laundry)
            throws SQLException {
        ps.setString(1, laundry.getNamaPelanggan());
        ps.setString(2, laundry.getNoHP());
        ps.setString(3, laundry.getJenisLaundry());
        ps.setDouble(4, laundry.getBerat());
        ps.setDouble(5, laundry.getHargaPerKg());
        ps.setDouble(6, laundry.hitungTotal());
    }

    @Override
    public void hapus(int idTransaksi) {
        String sql = "DELETE FROM laundry WHERE id_transaksi=?";
        try (Connection conn = Koneksi_Akhir.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idTransaksi);
            int hasil = ps.executeUpdate();
            if (hasil == 0) {
                throw new RuntimeException("ID transaksi tidak ditemukan.");
            }
        } catch (SQLException e) {
            throw new RuntimeException("Gagal menghapus data: " + e.getMessage(), e);
        }
    }

    @Override
    public Laundry_Akhir cari(int idTransaksi) {
        String sql = "SELECT * FROM laundry WHERE id_transaksi=?";
        try (Connection conn = Koneksi_Akhir.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idTransaksi);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return dariResultSet(rs);
                }
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException("Gagal mencari data: " + e.getMessage(), e);
        }
    }

    @Override
    public ArrayList<Laundry_Akhir> tampilSemua() {
        ArrayList<Laundry_Akhir> daftar = new ArrayList<>();
        String sql = "SELECT * FROM laundry ORDER BY id_transaksi DESC";
        try (Connection conn = Koneksi_Akhir.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                daftar.add(dariResultSet(rs));
            }
            return daftar;
        } catch (SQLException e) {
            throw new RuntimeException("Gagal mengambil data: " + e.getMessage(), e);
        }
    }

    private Laundry_Akhir dariResultSet(ResultSet rs) throws SQLException {
        return new Laundry_Akhir(
                rs.getInt("id_transaksi"),
                rs.getString("nama_pelanggan"),
                rs.getString("no_hp"),
                rs.getString("jenis_laundry"),
                rs.getDouble("berat"),
                rs.getDouble("harga_perkg")
        );
    }
}
