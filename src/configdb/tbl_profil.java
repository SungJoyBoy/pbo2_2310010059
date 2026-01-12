/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package configdb;
import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Driver;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import java.sql.ResultSetMetaData;
import java.sql.Statement;
import javax.swing.table.DefaultTableModel;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.design.JRDesignQuery;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.xml.JRXmlLoader;
import net.sf.jasperreports.view.JasperViewer;
/**
 *
 * @author Asus
 */
public class tbl_profil {
    private String namadb = "pbo2_2310010059";
    private String url = "jdbc:mysql://localhost:3306/" + namadb;
    private String username = "root";
    private String password = "";
    private Connection koneksi;
    public Integer VAR_id_profil = null;
    public String VAR_visi = null;
    public String VAR_misi = null;
    public String VAR_phone = null;
    public String VAR_email = null;
    public String VAR_alamat = null;
    public String VAR_fb = null;
    public String VAR_ig = null;
    public String VAR_struktur = null;
    public String VAR_alamat_jalan = null;
    public boolean validasi = false;
    
     public tbl_profil() {
        try {
            Driver mysqlDriver = new com.mysql.cj.jdbc.Driver();
            DriverManager.registerDriver(mysqlDriver);
            koneksi = DriverManager.getConnection(url, username, password);
            System.out.println(" Berhasil terhubung ke database!");
        } catch (SQLException error) {
            JOptionPane.showMessageDialog(null, " Gagal konek: " + error.getMessage());
        }
}

        public void simpanData(String visi, String misi, String phone, String email,
                           String alamat, String fb, String ig, String struktur, String alamat_jalan) {
        try {
            String sql = "INSERT INTO tbl_profil (visi, misi, phone, email, alamat, fb, ig, struktur, alamat_jalan) "
                       + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = koneksi.prepareStatement(sql);
            ps.setString(1, visi);
            ps.setString(2, misi);
            ps.setString(3, phone);
            ps.setString(4, email);
            ps.setString(5, alamat);
            ps.setString(6, fb);
            ps.setString(7, ig);
            ps.setString(8, struktur);
            ps.setString(9, alamat_jalan);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(null, " Data profil berhasil disimpan!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, " Terjadi kesalahan saat menyimpan: " + e.getMessage());
        }
    }

    
    public void ubahData(Integer id, String visi, String misi, String phone, String email,
                         String alamat, String fb, String ig, String struktur, String alamat_jalan) {
        try {
            String sql = "UPDATE tbl_profil SET visi=?, misi=?, phone=?, email=?, alamat=?, fb=?, ig=?, struktur=?, alamat_jalan=? "
                       + "WHERE id_profil=?";
            PreparedStatement ps = koneksi.prepareStatement(sql);
            ps.setString(1, visi);
            ps.setString(2, misi);
            ps.setString(3, phone);
            ps.setString(4, email);
            ps.setString(5, alamat);
            ps.setString(6, fb);
            ps.setString(7, ig);
            ps.setString(8, struktur);
            ps.setString(9, alamat_jalan);
            ps.setInt(10, id);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(null, " Data profil berhasil diubah!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, " Terjadi kesalahan saat mengubah: " + e.getMessage());
        }
    }


    public void hapusData(Integer id) {
        try {
            String sql = "DELETE FROM tbl_profil WHERE id_profil=?";
            PreparedStatement ps = koneksi.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, " Data profil berhasil dihapus!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, " Terjadi kesalahan saat menghapus: " + e.getMessage());
        }
    }
    
    public void tampilDataProfil (JTable komponenTable, String SQL) {
        try {
            Statement perintah = koneksi.createStatement();
            ResultSet data = perintah.executeQuery(SQL);
            ResultSetMetaData meta = data.getMetaData();
            int jumKolom = meta.getColumnCount();
            DefaultTableModel modelTable = new DefaultTableModel();
            modelTable.addColumn("Id profil");
            modelTable.addColumn("Visi");
            modelTable.addColumn("Misi");
            modelTable.addColumn("Phone");
            modelTable.addColumn("Email");
            modelTable.addColumn("Alamat");
            modelTable.addColumn("Facebook");
            modelTable.addColumn("Instagram");
            modelTable.addColumn("Struktur");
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
    
        public void cetakLaporan(String fileLaporan, String SQL){
        try {
            File file = new File(fileLaporan);
            JasperDesign jasDes = JRXmlLoader.load(file);
            JRDesignQuery query = new JRDesignQuery();
            query.setText(SQL);
            jasDes.setQuery(query);
            JasperReport jr = JasperCompileManager.compileReport(jasDes);
            JasperPrint jp = JasperFillManager.fillReport(jr, null, this.koneksi);
            JasperViewer.viewReport(jp);
            
        } catch (Exception e) {
        }
    }
}
 
