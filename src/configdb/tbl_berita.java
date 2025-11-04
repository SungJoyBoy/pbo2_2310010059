/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package configdb;
import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import java.sql.ResultSetMetaData;
import java.sql.Statement;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author Asus
 */
public class tbl_berita {
    private String namadb = "pbo2_2310010059";
    private String url = "jdbc:mysql://localhost:3306/" + namadb;
    private String username = "root";
    private String password = "";
    private Connection koneksi;
    public Integer VAR_id = null;
    public String VAR_judul = null;
    public String VAR_isi = null;
    public String VAR_tgl = null;
    public String VAR_tgl_update = null;
    public boolean validasi = false;
    
     public tbl_berita() {
        try {
            Driver mysqlDriver = new com.mysql.cj.jdbc.Driver();
            DriverManager.registerDriver(mysqlDriver);
            koneksi = DriverManager.getConnection(url, username, password);
            System.out.println("Berhasil terhubung ke database!");
        } catch (SQLException error) {
            JOptionPane.showMessageDialog(null, "Gagal konek: " + error.getMessage());
        }
     }
     
      public void simpanData(String judul, String isi, String tgl, String tgl_update) {
        try {
            String sql = "INSERT INTO tbl_berita (judul, isi, tgl, tgl_update) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = koneksi.prepareStatement(sql);
            ps.setString(1, judul);
            ps.setString(2, isi);
            ps.setString(3, tgl);
            ps.setString(4, tgl_update);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(null, "Data berita berhasil disimpan!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Terjadi kesalahan saat menyimpan: " + e.getMessage());
        }
    }
      
      public void ubahData(Integer id, String judul, String isi, String tgl, String tgl_update) {
        try {
            String sql = "UPDATE tbl_berita SET judul=?, isi=?, tgl=?, tgl_update=? WHERE id=?";
            PreparedStatement ps = koneksi.prepareStatement(sql);
            ps.setString(1, judul);
            ps.setString(2, isi);
            ps.setString(3, tgl);
            ps.setString(4, tgl_update);
            ps.setInt(5, id);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(null, "Data berita berhasil diubah!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Terjadi kesalahan saat mengubah: " + e.getMessage());
        }
    }
      
     public void hapusData(Integer id) {
        try {
            String sql = "DELETE FROM tbl_berita WHERE id=?";
            PreparedStatement ps = koneksi.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(null, "Data berita berhasil dihapus!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Terjadi kesalahan saat menghapus: " + e.getMessage());
        }
    } 
     
     public void tampilDataBerita (JTable komponenTable, String SQL) {
        try {
            Statement perintah = koneksi.createStatement();
            ResultSet data = perintah.executeQuery(SQL);
            ResultSetMetaData meta = data.getMetaData();
            int jumKolom = meta.getColumnCount();
            DefaultTableModel modelTable = new DefaultTableModel();
            modelTable.addColumn("Id");
            modelTable.addColumn("Judul");
            modelTable.addColumn("Isi");
            modelTable.addColumn("Tanggal");
            modelTable.addColumn("Tanggal Upddate");
            modelTable.getDataVector().clear();
            modelTable.fireTableDataChanged();
            while (data.next()) {
                Object[] row = new Object[jumKolom];
                
                for(int i = 1; i <= jumKolom; i++) {
                    row [i - 1] = data.getObject(i);
                }
                modelTable.addRow(row);
            }
            komponenTable.setModel(modelTable);
        } catch (Exception e) {
            
        }
    }
}
