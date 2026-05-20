/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author ASUS
 */
public class suplier{
    private int id;
    private String nama;
    private String no_telepon;
    private String alamat;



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

    public String getno_telepon() {
        return no_telepon;
    }
    
    public void setkategori(String no_telepon) {
        this.no_telepon = no_telepon;
    }
    
    public String getalamat() {
        return alamat;
    }
    
    public void setalamat(String alamat) {
        this.alamat= alamat;
    }
    
}
