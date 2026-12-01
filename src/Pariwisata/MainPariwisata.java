/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pariwisata;

import CRUD.loginCrud;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 *
 * @author User
 */
public class MainPariwisata {
 public static void main(String[] args) throws SQLException {
        loginCrud crud = new loginCrud();

        System.out.println(crud.duplicateKey("admin", "username", "Ahmad Reno Irawan"));
        System.out.println(crud.duplicateKey("admin", "username", "ngasal"));

        Statement stmt = crud.getKoneksi().createStatement();
        ResultSet hasil = stmt.executeQuery("select * from tb_destinasi");
        while (hasil.next()) {
            System.out.println(hasil.getInt("id") + "  "
                    + hasil.getString("judul") + "  "
                    + hasil.getString("lokasi"));
        }
        hasil.close();
        stmt.close();

        crud.tutupKoneksi();
    }
   
}
