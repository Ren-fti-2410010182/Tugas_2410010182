/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CRUD;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import javax.swing.JOptionPane;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.table.DefaultTableModel;

public class loginCrud {

    private Connection koneksi;
    private String user = "root";
    private String pass = "";
    private String Urldb = "jdbc:mysql://localhost/db_pariwisata_2410010182";

// =========================== KONEKSI ==============================
// ==================================================================

    public loginCrud() {
        bukaKoneksi();
    }

    public loginCrud(String Urldb, String user, String pass) {
        this.Urldb = Urldb;
        this.user = user;
        this.pass = pass;
        bukaKoneksi();
    }

    private void bukaKoneksi() {
        try {
            Driver driverku = new com.mysql.jdbc.Driver();
            DriverManager.registerDriver(driverku);
            this.koneksi = DriverManager.getConnection(Urldb, user, pass);
            System.out.println("Berhasil dikoneksikan...");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.out.println("gagal dikoneksikan pastikan nama data base (db_pariwisata_2410010182)");

        }
    }

    public Connection getKoneksi() {
        return this.koneksi;
    }

    public void tutupKoneksi() {
        try {
            if (this.koneksi != null) {
                this.koneksi.close();
                System.out.println("Koneksi ditutup");
            }
        } catch (SQLException e) {
            System.err.println(e.toString());
        }
    }

// ========================= DUPLICATE KEY ==========================
// ==================================================================

    public boolean duplicateKey(String tabel, String kolom, String nilai) {
        boolean hasil = false;
        try {
            String sqlcek = "select * from " + tabel + " where " + kolom + "=?";
            PreparedStatement cek = this.koneksi.prepareStatement(sqlcek);
            cek.setString(1, nilai);
            ResultSet rs = cek.executeQuery();

            hasil = rs.next();

            rs.close();
            cek.close();
        } catch (Exception e) {
            System.err.println(e.toString());
        }
        return hasil;
    }

// ============================= CREATE =============================
// ==================================================================

// ----------------------------- ADMIN -----------------------------

    public boolean simpanAdmin(String username, String password){
        try {
            if (duplicateKey("admin", "username", username)) {
                JOptionPane.showMessageDialog(null, "Username sudah terdaftar");
                return false;
            }
            String sqlsimpan = "insert into admin (username,password)" +
                    "value(?,?)";
            PreparedStatement simpan = this.koneksi.prepareStatement(sqlsimpan);
            simpan.setString(1, username);
            simpan.setString(2, password);
            
            simpan.executeUpdate();
            simpan.close();
            return true;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
    }

// ---------------------------- MESSAGES ---------------------------

    public boolean SimpanMassages(String email, String massage){
        try {
            String sqlsimpan = "insert into messages (email,message)" +
                    "value(?,?)";
            PreparedStatement simpan = this.koneksi.prepareStatement(sqlsimpan);
            simpan.setString(1, email);
            simpan.setString(2, massage);
            
            simpan.executeUpdate();
            simpan.close();
            return true;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
    }

// ---------------------------- DESTINASI --------------------------

    public boolean SimpanTb_destinasi(String judul, String gambar, String lokasi, String artikel){
        try {
            String sqlsimpan = "insert into tb_destinasi (judul,gambar,lokasi,artikel)" +
                    "value(?,?,?,?)";
            PreparedStatement simpan = this.koneksi.prepareStatement(sqlsimpan);
            simpan.setString(1, judul);
            simpan.setString(2, gambar);
            simpan.setString(3, lokasi);
            simpan.setString(4, artikel);

            simpan.executeUpdate();
            simpan.close();
            return true;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
    }

    public void SimpanTb_destinasiStatement(String judul, String gambar, String lokasi, String artikel){
        try {
            String sqlsimpan = "insert into tb_destinasi (judul,gambar,lokasi,artikel) "
                    + "value('" + judul + "','" + gambar + "','" + lokasi + "','" + artikel + "')";
            Statement perintah = this.koneksi.createStatement();
            perintah.executeUpdate(sqlsimpan);
            perintah.close();
            JOptionPane.showMessageDialog(null, "data berhasil disimpan");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public boolean SimpanTb_kom_desti(int id_destinasi, String nama, String komentar){
        try {
            String sqlsimpan = "insert into tb_kom_desti (id_destinasi,nama,komentar)" +
                    "value(?,?,?)";
            PreparedStatement simpan = this.koneksi.prepareStatement(sqlsimpan);
            simpan.setInt(1, id_destinasi);
            simpan.setString(2, nama);
            simpan.setString(3, komentar);
            
            simpan.executeUpdate();
            simpan.close();
            return true;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
    }

// ---------------------------- AKOMODASI --------------------------

    public boolean SimpanTb_akomodasi(String nama, String gambar, String lokasi, String artikel){
        try {
            String sqlsimpan = "insert into tb_akomodasi (nama,gambar,lokasi,artikel)" +
                    "value(?,?,?,?)";
            PreparedStatement simpan = this.koneksi.prepareStatement(sqlsimpan);
            simpan.setString(1, nama);
            simpan.setString(2, gambar);
            simpan.setString(3, lokasi);
            simpan.setString(4, artikel);
            
            simpan.executeUpdate();
            simpan.close();
            return true;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
    }
    
    public boolean SimpanTb_kom_akomodasi(int id_akomodasi, String nama, String komentar){
        try {
            String sqlsimpan = "insert into tb_kom_akomodasi (id_akomodasi,nama,komentar)" +
                    "value(?,?,?)";
            PreparedStatement simpan = this.koneksi.prepareStatement(sqlsimpan);
            simpan.setInt(1, id_akomodasi);
            simpan.setString(2, nama);
            simpan.setString(3, komentar);
            
            simpan.executeUpdate();
            simpan.close();
            return true;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
    }

// ----------------------------- KULINER ---------------------------

    public boolean SimpanTb_kuliner(String nama, String gambar, String letak, String artikel){
        try {
            String sqlsimpan = "insert into tb_kuliner (nama,gambar,letak,artikel)" +
                    "value(?,?,?,?)";
            PreparedStatement simpan = this.koneksi.prepareStatement(sqlsimpan);
            simpan.setString(1, nama);
            simpan.setString(2, gambar);
            simpan.setString(3, letak);
            simpan.setString(4, artikel);
            
            simpan.executeUpdate();
            simpan.close();
            return true;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
    }
    
    public boolean SimpanTb_kom_kuliner(int id_kuliner, String nama, String komentar){
        try {
            String sqlsimpan = "insert into tb_kom_kuliner (id_kuliner,nama,komentar)" +
                    "value(?,?,?)";
            PreparedStatement simpan = this.koneksi.prepareStatement(sqlsimpan);
            simpan.setInt(1, id_kuliner);
            simpan.setString(2, nama);
            simpan.setString(3, komentar);
            
            simpan.executeUpdate();
            simpan.close();
            return true;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
    }

// --------------------------- SENI BUDAYA -------------------------

    public boolean SimpanTb_senibudaya(String nama, String gambar, String artikel){
        try {
            String sqlsimpan = "insert into tb_senibudaya (nama,gambar,artikel)" +
                    "value(?,?,?)";
            PreparedStatement simpan = this.koneksi.prepareStatement(sqlsimpan);
            simpan.setString(1, nama);
            simpan.setString(2, gambar);
            simpan.setString(3, artikel);
            
            simpan.executeUpdate();
            simpan.close();
            return true;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
    }
    
    public boolean SimpanTb_kom_seni(int id_seni, String nama, String komentar){
        try {
            String sqlsimpan = "insert into tb_kom_seni (id_seni,nama,komentar)" +
                    "value(?,?,?)";
            PreparedStatement simpan = this.koneksi.prepareStatement(sqlsimpan);
            simpan.setInt(1, id_seni);
            simpan.setString(2, nama);
            simpan.setString(3, komentar);
            
            simpan.executeUpdate();
            simpan.close();
            return true;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
    }





// ============================== READ ==============================
// ==================================================================

// ----------------------------- ADMIN -----------------------------

    public DefaultTableModel tampilAdmin(){
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Username");
        model.addColumn("Password");
        try {
            String sqltampil = "select * from admin";
            PreparedStatement tampil = this.koneksi.prepareStatement(sqltampil);
            ResultSet hasil = tampil.executeQuery();

            while (hasil.next()) {
                model.addRow(new Object[]{
                    hasil.getInt("id"),
                    hasil.getString("username"),
                    hasil.getString("password")
                });
            }
            hasil.close();
            tampil.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return model;
    }

    public boolean cekLogin(String username, String password){
        boolean cocok = false;
        try {
            String sqlcek = "select * from admin where username=? and password=?";
            PreparedStatement cek = this.koneksi.prepareStatement(sqlcek);
            cek.setString(1, username);
            cek.setString(2, password);

            ResultSet hasil = cek.executeQuery();
            cocok = hasil.next();

            hasil.close();
            cek.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return cocok;
    }

// ---------------------------- MESSAGES ---------------------------

    public DefaultTableModel tampilMassages(){
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Email");
        model.addColumn("Message");
        model.addColumn("Dikirim");
        try {
            String sqltampil = "select * from messages order by created_at desc";
            PreparedStatement tampil = this.koneksi.prepareStatement(sqltampil);
            ResultSet hasil = tampil.executeQuery();

            while (hasil.next()) {
                model.addRow(new Object[]{
                    hasil.getInt("id"),
                    hasil.getString("email"),
                    hasil.getString("message"),
                    hasil.getString("created_at")
                });
            }
            hasil.close();
            tampil.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return model;
    }

// ---------------------------- DESTINASI --------------------------

    public DefaultTableModel tampilTb_destinasi(){
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Judul");
        model.addColumn("Gambar");
        model.addColumn("Lokasi");
        model.addColumn("Artikel");
        try {
            String sqltampil = "select * from tb_destinasi";
            PreparedStatement tampil = this.koneksi.prepareStatement(sqltampil);
            ResultSet hasil = tampil.executeQuery();

            while (hasil.next()) {
                model.addRow(new Object[]{
                    hasil.getInt("id"),
                    hasil.getString("judul"),
                    hasil.getString("gambar"),
                    hasil.getString("lokasi"),
                    hasil.getString("artikel")
                });
            }
            hasil.close();
            tampil.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return model;
    }

    public DefaultTableModel tampilTb_kom_desti(int id_destinasi){
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Nama");
        model.addColumn("Komentar");
        model.addColumn("Tanggal");
        try {
            String sqltampil = "select * from tb_kom_desti where id_destinasi=?";
            PreparedStatement tampil = this.koneksi.prepareStatement(sqltampil);
            tampil.setInt(1, id_destinasi);
            ResultSet hasil = tampil.executeQuery();

            while (hasil.next()) {
                model.addRow(new Object[]{
                    hasil.getInt("id"),
                    hasil.getString("nama"),
                    hasil.getString("komentar"),
                    hasil.getString("tanggal")
                });
            }
            hasil.close();
            tampil.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return model;
    }

// ---------------------------- AKOMODASI --------------------------

    public DefaultTableModel tampilTb_akomodasi(){
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Nama");
        model.addColumn("Gambar");
        model.addColumn("Lokasi");
        model.addColumn("Artikel");
        try {
            String sqltampil = "select * from tb_akomodasi";
            PreparedStatement tampil = this.koneksi.prepareStatement(sqltampil);
            ResultSet hasil = tampil.executeQuery();

            while (hasil.next()) {
                model.addRow(new Object[]{
                    hasil.getInt("id"),
                    hasil.getString("nama"),
                    hasil.getString("gambar"),
                    hasil.getString("lokasi"),
                    hasil.getString("artikel")
                });
            }
            hasil.close();
            tampil.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return model;
    }

    public DefaultTableModel tampilTb_kom_akomodasi(int id_akomodasi){
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Nama");
        model.addColumn("Komentar");
        model.addColumn("Tanggal");
        try {
            String sqltampil = "select * from tb_kom_akomodasi where id_akomodasi=?";
            PreparedStatement tampil = this.koneksi.prepareStatement(sqltampil);
            tampil.setInt(1, id_akomodasi);
            ResultSet hasil = tampil.executeQuery();

            while (hasil.next()) {
                model.addRow(new Object[]{
                    hasil.getInt("id"),
                    hasil.getString("nama"),
                    hasil.getString("komentar"),
                    hasil.getString("tanggal")
                });
            }
            hasil.close();
            tampil.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return model;
    }

// ----------------------------- KULINER ---------------------------

    public DefaultTableModel tampilTb_kuliner(){
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Nama");
        model.addColumn("Gambar");
        model.addColumn("Letak");
        model.addColumn("Artikel");
        try {
            String sqltampil = "select * from tb_kuliner";
            PreparedStatement tampil = this.koneksi.prepareStatement(sqltampil);
            ResultSet hasil = tampil.executeQuery();

            while (hasil.next()) {
                model.addRow(new Object[]{
                    hasil.getInt("id"),
                    hasil.getString("nama"),
                    hasil.getString("gambar"),
                    hasil.getString("letak"),
                    hasil.getString("artikel")
                });
            }
            hasil.close();
            tampil.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return model;
    }

    public DefaultTableModel tampilTb_kom_kuliner(int id_kuliner){
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Nama");
        model.addColumn("Komentar");
        model.addColumn("Tanggal");
        try {
            String sqltampil = "select * from tb_kom_kuliner where id_kuliner=?";
            PreparedStatement tampil = this.koneksi.prepareStatement(sqltampil);
            tampil.setInt(1, id_kuliner);
            ResultSet hasil = tampil.executeQuery();

            while (hasil.next()) {
                model.addRow(new Object[]{
                    hasil.getInt("id"),
                    hasil.getString("nama"),
                    hasil.getString("komentar"),
                    hasil.getString("tanggal")
                });
            }
            hasil.close();
            tampil.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return model;
    }

// --------------------------- SENI BUDAYA -------------------------

    public DefaultTableModel tampilTb_senibudaya(){
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Nama");
        model.addColumn("Gambar");
        model.addColumn("Artikel");
        try {
            String sqltampil = "select * from tb_senibudaya";
            PreparedStatement tampil = this.koneksi.prepareStatement(sqltampil);
            ResultSet hasil = tampil.executeQuery();

            while (hasil.next()) {
                model.addRow(new Object[]{
                    hasil.getInt("id"),
                    hasil.getString("nama"),
                    hasil.getString("gambar"),
                    hasil.getString("artikel")
                });
            }
            hasil.close();
            tampil.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return model;
    }

    public DefaultTableModel tampilTb_kom_seni(int id_seni){
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Nama");
        model.addColumn("Komentar");
        model.addColumn("Tanggal");
        try {
            String sqltampil = "select * from tb_kom_seni where id_seni=?";
            PreparedStatement tampil = this.koneksi.prepareStatement(sqltampil);
            tampil.setInt(1, id_seni);
            ResultSet hasil = tampil.executeQuery();

            while (hasil.next()) {
                model.addRow(new Object[]{
                    hasil.getInt("id"),
                    hasil.getString("nama"),
                    hasil.getString("komentar"),
                    hasil.getString("tanggal")
                });
            }
            hasil.close();
            tampil.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return model;
    }



// ============================= UPDATE =============================
// ==================================================================

// ----------------------------- ADMIN -----------------------------

    public boolean ubahAdmin(int id, String username, String password){
        try {
            String sqlubah = "update admin set username=?, password=? where id=?";
            PreparedStatement ubah = this.koneksi.prepareStatement(sqlubah);
            ubah.setString(1, username);
            ubah.setString(2, password);
            ubah.setInt(3, id);

            int jumlah = ubah.executeUpdate();
            ubah.close();
            if (jumlah > 0) {
                return true;
            }
            JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            return false;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
    }

// ---------------------------- MESSAGES ---------------------------

    public void ubahMassages(int id, String email, String massage){
        try {
            String sqlubah = "update messages set email=?, message=? where id=?";
            PreparedStatement ubah = this.koneksi.prepareStatement(sqlubah);
            ubah.setString(1, email);
            ubah.setString(2, massage);
            ubah.setInt(3, id);

            int jumlah = ubah.executeUpdate();
            ubah.close();
            if (jumlah > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil diubah");
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

// ---------------------------- DESTINASI --------------------------

    public boolean ubahTb_destinasi(int id, String judul, String gambar, String lokasi, String artikel){
        try {
            String sqlubah = "update tb_destinasi set judul=?, gambar=?, lokasi=?, artikel=? where id=?";
            PreparedStatement ubah = this.koneksi.prepareStatement(sqlubah);
            ubah.setString(1, judul);
            ubah.setString(2, gambar);
            ubah.setString(3, lokasi);
            ubah.setString(4, artikel);
            ubah.setInt(5, id);

            int jumlah = ubah.executeUpdate();
            ubah.close();
            if (jumlah > 0) {
                return true;
            }
            JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            return false;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
    }

    public void ubahTb_kom_desti(int id, String nama, String komentar){
        try {
            String sqlubah = "update tb_kom_desti set nama=?, komentar=? where id=?";
            PreparedStatement ubah = this.koneksi.prepareStatement(sqlubah);
            ubah.setString(1, nama);
            ubah.setString(2, komentar);
            ubah.setInt(3, id);

            int jumlah = ubah.executeUpdate();
            ubah.close();
            if (jumlah > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil diubah");
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

// ---------------------------- AKOMODASI --------------------------

    public boolean ubahTb_akomodasi(int id, String nama, String gambar, String lokasi, String artikel){
        try {
            String sqlubah = "update tb_akomodasi set nama=?, gambar=?, lokasi=?, artikel=? where id=?";
            PreparedStatement ubah = this.koneksi.prepareStatement(sqlubah);
            ubah.setString(1, nama);
            ubah.setString(2, gambar);
            ubah.setString(3, lokasi);
            ubah.setString(4, artikel);
            ubah.setInt(5, id);

            int jumlah = ubah.executeUpdate();
            ubah.close();
            if (jumlah > 0) {
                return true;
            }
            JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            return false;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
    }

    public void ubahTb_kom_akomodasi(int id, String nama, String komentar){
        try {
            String sqlubah = "update tb_kom_akomodasi set nama=?, komentar=? where id=?";
            PreparedStatement ubah = this.koneksi.prepareStatement(sqlubah);
            ubah.setString(1, nama);
            ubah.setString(2, komentar);
            ubah.setInt(3, id);

            int jumlah = ubah.executeUpdate();
            ubah.close();
            if (jumlah > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil diubah");
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

// ----------------------------- KULINER ---------------------------

    public boolean ubahTb_kuliner(int id, String nama, String gambar, String letak, String artikel){
        try {
            String sqlubah = "update tb_kuliner set nama=?, gambar=?, letak=?, artikel=? where id=?";
            PreparedStatement ubah = this.koneksi.prepareStatement(sqlubah);
            ubah.setString(1, nama);
            ubah.setString(2, gambar);
            ubah.setString(3, letak);
            ubah.setString(4, artikel);
            ubah.setInt(5, id);

            int jumlah = ubah.executeUpdate();
            ubah.close();
            if (jumlah > 0) {
                return true;
            }
            JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            return false;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
    }

    public void ubahTb_kom_kuliner(int id, String nama, String komentar){
        try {
            String sqlubah = "update tb_kom_kuliner set nama=?, komentar=? where id=?";
            PreparedStatement ubah = this.koneksi.prepareStatement(sqlubah);
            ubah.setString(1, nama);
            ubah.setString(2, komentar);
            ubah.setInt(3, id);

            int jumlah = ubah.executeUpdate();
            ubah.close();
            if (jumlah > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil diubah");
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

// --------------------------- SENI BUDAYA -------------------------

    public boolean ubahTb_senibudaya(int id, String nama, String gambar, String artikel){
        try {
            String sqlubah = "update tb_senibudaya set nama=?, gambar=?, artikel=? where id=?";
            PreparedStatement ubah = this.koneksi.prepareStatement(sqlubah);
            ubah.setString(1, nama);
            ubah.setString(2, gambar);
            ubah.setString(3, artikel);
            ubah.setInt(4, id);

            int jumlah = ubah.executeUpdate();
            ubah.close();
            if (jumlah > 0) {
                return true;
            }
            JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            return false;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
    }

    public void ubahTb_kom_seni(int id, String nama, String komentar){
        try {
            String sqlubah = "update tb_kom_seni set nama=?, komentar=? where id=?";
            PreparedStatement ubah = this.koneksi.prepareStatement(sqlubah);
            ubah.setString(1, nama);
            ubah.setString(2, komentar);
            ubah.setInt(3, id);

            int jumlah = ubah.executeUpdate();
            ubah.close();
            if (jumlah > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil diubah");
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }



// ============================= DELETE =============================
// ==================================================================

// ----------------------------- ADMIN -----------------------------

    public boolean hapusAdmin(int id){
        try {
            String sqlhapus = "delete from admin where id=?";
            PreparedStatement hapus = this.koneksi.prepareStatement(sqlhapus);
            hapus.setInt(1, id);

            int jumlah = hapus.executeUpdate();
            hapus.close();
            if (jumlah > 0) {
                return true;
            }
            JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            return false;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
    }

// ---------------------------- MESSAGES ---------------------------

    public boolean hapusMassages(int id){
        try {
            String sqlhapus = "delete from messages where id=?";
            PreparedStatement hapus = this.koneksi.prepareStatement(sqlhapus);
            hapus.setInt(1, id);

            int jumlah = hapus.executeUpdate();
            hapus.close();
            if (jumlah > 0) {
                return true;
            }
            JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            return false;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
    }

// ---------------------------- DESTINASI --------------------------

    public boolean hapusTb_destinasi(int id){
        try {
            String sqlhapusKom = "delete from tb_kom_desti where id_destinasi=?";
            PreparedStatement hapusKom = this.koneksi.prepareStatement(sqlhapusKom);
            hapusKom.setInt(1, id);
            hapusKom.executeUpdate();
            hapusKom.close();

            String sqlhapus = "delete from tb_destinasi where id=?";
            PreparedStatement hapus = this.koneksi.prepareStatement(sqlhapus);
            hapus.setInt(1, id);

            int jumlah = hapus.executeUpdate();
            hapus.close();
            if (jumlah > 0) {
                return true;
            }
            JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            return false;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
    }

    public boolean hapusTb_kom_desti(int id){
        try {
            String sqlhapus = "delete from tb_kom_desti where id=?";
            PreparedStatement hapus = this.koneksi.prepareStatement(sqlhapus);
            hapus.setInt(1, id);

            int jumlah = hapus.executeUpdate();
            hapus.close();
            if (jumlah > 0) {
                return true;
            }
            JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            return false;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
    }

// ---------------------------- AKOMODASI --------------------------

    public boolean hapusTb_akomodasi(int id){
        try {
            String sqlhapusKom = "delete from tb_kom_akomodasi where id_akomodasi=?";
            PreparedStatement hapusKom = this.koneksi.prepareStatement(sqlhapusKom);
            hapusKom.setInt(1, id);
            hapusKom.executeUpdate();
            hapusKom.close();

            String sqlhapus = "delete from tb_akomodasi where id=?";
            PreparedStatement hapus = this.koneksi.prepareStatement(sqlhapus);
            hapus.setInt(1, id);

            int jumlah = hapus.executeUpdate();
            hapus.close();
            if (jumlah > 0) {
                return true;
            }
            JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            return false;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
    }

    public boolean hapusTb_kom_akomodasi(int id){
        try {
            String sqlhapus = "delete from tb_kom_akomodasi where id=?";
            PreparedStatement hapus = this.koneksi.prepareStatement(sqlhapus);
            hapus.setInt(1, id);

            int jumlah = hapus.executeUpdate();
            hapus.close();
            if (jumlah > 0) {
                return true;
            }
            JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            return false;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
    }

// ----------------------------- KULINER ---------------------------

    public boolean hapusTb_kuliner(int id){
        try {
            String sqlhapusKom = "delete from tb_kom_kuliner where id_kuliner=?";
            PreparedStatement hapusKom = this.koneksi.prepareStatement(sqlhapusKom);
            hapusKom.setInt(1, id);
            hapusKom.executeUpdate();
            hapusKom.close();

            String sqlhapus = "delete from tb_kuliner where id=?";
            PreparedStatement hapus = this.koneksi.prepareStatement(sqlhapus);
            hapus.setInt(1, id);

            int jumlah = hapus.executeUpdate();
            hapus.close();
            if (jumlah > 0) {
                return true;
            }
            JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            return false;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
    }

    public boolean hapusTb_kom_kuliner(int id){
        try {
            String sqlhapus = "delete from tb_kom_kuliner where id=?";
            PreparedStatement hapus = this.koneksi.prepareStatement(sqlhapus);
            hapus.setInt(1, id);

            int jumlah = hapus.executeUpdate();
            hapus.close();
            if (jumlah > 0) {
                return true;
            }
            JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            return false;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
    }

// --------------------------- SENI BUDAYA -------------------------

    public boolean hapusTb_senibudaya(int id){
        try {
            String sqlhapusKom = "delete from tb_kom_seni where id_seni=?";
            PreparedStatement hapusKom = this.koneksi.prepareStatement(sqlhapusKom);
            hapusKom.setInt(1, id);
            hapusKom.executeUpdate();
            hapusKom.close();

            String sqlhapus = "delete from tb_senibudaya where id=?";
            PreparedStatement hapus = this.koneksi.prepareStatement(sqlhapus);
            hapus.setInt(1, id);

            int jumlah = hapus.executeUpdate();
            hapus.close();
            if (jumlah > 0) {
                return true;
            }
            JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            return false;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
    }

    public boolean hapusTb_kom_seni(int id){
        try {
            String sqlhapus = "delete from tb_kom_seni where id=?";
            PreparedStatement hapus = this.koneksi.prepareStatement(sqlhapus);
            hapus.setInt(1, id);

            int jumlah = hapus.executeUpdate();
            hapus.close();
            if (jumlah > 0) {
                return true;
            }
            JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            return false;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
    }
}