/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author ASUS
 */
public class Barang {
    private int id;
    private String nama;
    private String kategori;
    private String stok;
    private String status;



    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return nama;
    }

    public void setUsername(String nama) {
        this.nama = nama;
    }

    public String getkategori() {
        return kategori;
    }
    
    public void setkategori(String kategori) {
        this.kategori = kategori;
    }
    
    public String getstok() {
        return stok;
    }
    
    public void setstok(String stok) {
        this.stok= stok;
    }
    
    public String getstatus() {
        return status;
    }
    
    public void setstatus(String status) {
        this.status= status;
    }
}
