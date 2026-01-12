/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package configdb;
import java.io.File;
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
public class tbl_agenda {
    private String namadb = "pbo2_2310010059";
    private String url = "jdbc:mysql://localhost:3306/" + namadb;
    private String username = "root";
    private String password = "";
    private Connection koneksi;
    public Integer VAR_id = null;
    public String VAR_agenda = null;
    public String VAR_jadwal = null;
    public String VAR_lokasi = null;
    public String VAR_keterangan = null;
    public boolean validasi = false;
    
    public tbl_agenda() {
        try {
            Driver mysqlDriver = new com.mysql.cj.jdbc.Driver();
            DriverManager.registerDriver(mysqlDriver);
            koneksi = DriverManager.getConnection(url, username, password);
            System.out.println("Berhasil terhubung ke database!");
        } catch (SQLException error) {
            JOptionPane.showMessageDialog(null, "Gagal konek: " + error.getMessage());
        }
    }
    
    public void simpanData(String agenda, String jadwal, String lokasi, String keterangan) {
        try {
            String sql = "INSERT INTO tbl_agenda (agenda, jadwal, lokasi, keterangan) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = koneksi.prepareStatement(sql);
            ps.setString(1, agenda);
            ps.setString(2, jadwal);
            ps.setString(3, lokasi);
            ps.setString(4, keterangan);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(null, "Data agenda berhasil disimpan!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Terjadi kesalahan saat menyimpan: " + e.getMessage());
        }
    }
    
    public void ubahData(Integer id, String agenda, String jadwal, String lokasi, String keterangan) {
        try {
            String sql = "UPDATE tbl_agenda SET agenda=?, jadwal=?, lokasi=?, keterangan=? WHERE id=?";
            PreparedStatement ps = koneksi.prepareStatement(sql);
            ps.setString(1, agenda);
            ps.setString(2, jadwal);
            ps.setString(3, lokasi);
            ps.setString(4, keterangan);
            ps.setInt(5, id);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(null, "Data agenda berhasil diubah!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Terjadi kesalahan saat mengubah: " + e.getMessage());
        }
    }
    
    public void hapusData(Integer id) {
        try {
            String sql = "DELETE FROM tbl_agenda WHERE id=?";
            PreparedStatement ps = koneksi.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(null, "Data agenda berhasil dihapus!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Terjadi kesalahan saat menghapus: " + e.getMessage());
        }
    }
     
    public void tampilDataAgenda (JTable komponenTable, String SQL) {
        try {
            Statement perintah = koneksi.createStatement();
            ResultSet data = perintah.executeQuery(SQL);
            ResultSetMetaData meta = data.getMetaData();
            int jumKolom = meta.getColumnCount();
            DefaultTableModel modelTable = new DefaultTableModel();
            modelTable.addColumn("Id");
            modelTable.addColumn("Agenda");
            modelTable.addColumn("Jadwal");
            modelTable.addColumn("Lokasi");
            modelTable.addColumn("Keterangan");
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
