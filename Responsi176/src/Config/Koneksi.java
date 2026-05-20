/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Config;

import java.sql.Connection;
import java.sql.DriverManager;
/**
 *
 * @author Lab Informatika
 */
public class Koneksi {
    private static Connection koneksi;
    public static Connection getConnection(){
        try{
            String url ="jdbc:mysql://localhost:3306/inventory_db";
            String user = "root";
            String pass = "";
            
            DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
            koneksi = DriverManager.getConnection(url,user,pass);
         
        } catch (Exception e) {
            System.out.println("koneksi gagal : "+ e.getMessage());
        }
        return koneksi;
    }
    
}
