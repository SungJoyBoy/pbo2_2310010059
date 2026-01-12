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
public class tbl_persyaratan {
    private String namadb = "pbo2_2310010059";
    private String url = "jdbc:mysql://localhost:3306/" + namadb;
    private String username = "root";
    private String password = "";
    private Connection koneksi;
    public String VAR_username = null;
    public String VAR_status_foto = null;
    public String VAR_bukti_pembayaran = null;
    public boolean validasi = false;
    
    public tbl_persyaratan(){
        try {
            Driver mysqlDriver = new com.mysql.cj.jdbc.Driver();
            DriverManager.registerDriver(mysqlDriver);
            koneksi = DriverManager.getConnection(url, username, password);
            System.out.println("Berhasil dikoneksikan ke database");
        } catch (SQLException error) {
            JOptionPane.showMessageDialog(null, error.getMessage());
        }
    }
    
      public void simpanData(String uname, String statusFoto, String bukti) {
        try {
            // Cek apakah username sudah ada
            String cek = "SELECT * FROM tbl_persyaratan WHERE username = ?";
            PreparedStatement psCek = koneksi.prepareStatement(cek);
            psCek.setString(1, uname);
            ResultSet data = psCek.executeQuery();

            if (data.next()) {
                JOptionPane.showMessageDialog(null, "Username sudah terdaftar!");
                this.VAR_username = data.getString("username");
                this.VAR_status_foto = data.getString("status_foto");
                this.VAR_bukti_pembayaran = data.getString("bukti_pembayaran");
            } else {
                String sql = "INSERT INTO tbl_persyaratan(username, status_foto, bukti_pembayaran) VALUES (?, ?, ?)";
                PreparedStatement ps = koneksi.prepareStatement(sql);
                ps.setString(1, uname);
                ps.setString(2, statusFoto);
                ps.setString(3, bukti);
                ps.executeUpdate();
                JOptionPane.showMessageDialog(null, "Data berhasil disimpan!");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Terjadi kesalahan saat menyimpan data: " + e.getMessage());
        }
    }


    public void ubahData(String uname, String statusFoto, String bukti) {
        try {
            String sql = "UPDATE tbl_persyaratan SET status_foto=?, bukti_pembayaran=? WHERE username=?";
            PreparedStatement ps = koneksi.prepareStatement(sql);
            ps.setString(1, statusFoto);
            ps.setString(2, bukti);
            ps.setString(3, uname);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil diubah!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Terjadi kesalahan saat mengubah data: " + e.getMessage());
        }
    }

    public void hapusData(String uname) {
        try {
            String sql = "DELETE FROM tbl_persyaratan WHERE username=?";
            PreparedStatement ps = koneksi.prepareStatement(sql);
            ps.setString(1, uname);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Terjadi kesalahan saat menghapus data: " + e.getMessage());
        }
    
       
}
    
        public void tampilDataPersyaratan (JTable komponenTable, String SQL) {
        try {
            Statement perintah = koneksi.createStatement();
            ResultSet data = perintah.executeQuery(SQL);
            ResultSetMetaData meta = data.getMetaData();
            int jumKolom = meta.getColumnCount();
            DefaultTableModel modelTable = new DefaultTableModel();
            modelTable.addColumn("Username");
            modelTable.addColumn("Status Foto");
            modelTable.addColumn("Bukti Pembayaran");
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