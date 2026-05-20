/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Config.Koneksi;
import View.Loginview;
import View.Menuview;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
/**
 *
 * @author ASUS
 */
public class Loginkontrol implements ActionListener {

    Loginview view;

    public Loginkontrol(Loginview view) {
        this.view = view;
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        try {
            String username = view.txtUsername.getText();
            String password = view.txtPassword.getText();

            if(username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(null,
                        "Field tidak boleh kosong!");
                return;
            }

            Connection con = Koneksi.getConnection();

            String sql = "SELECT * FROM users WHERE username=? AND password=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {
                JOptionPane.showMessageDialog(null,
                        "Login Berhasil");

                Menuview menu = new Menuview(username);
                menu.setVisible(true);

                view.dispose();

            } else {
                JOptionPane.showMessageDialog(null,
                        "Username atau Password Salah!");
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null,
                    ex.getMessage());
        }
    }
}
