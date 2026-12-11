/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author yandra saffanah
 */

package com.mycompany.transaksi;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class KoneksiDB {
   private static Connection conn;
   
   public static Connection getConnection(){
       try {
           return DriverManager.getConnection(
           "jdbc:mysql://localhost:3360/db_minimarket",
                      "root","");
        } catch (SQLException e){
        System.out.println("Koneksi DB gagal:" + e.getMessage());
         return null;
        }  
   }
}
