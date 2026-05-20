/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View;

import Controller.Loginkontrol;
import javax.swing.*;
import java.awt.*;
/**
 *
 * @author ASUS
 */
public class Loginview extends JFrame {

    public JTextField txtUsername = new JTextField();
    public JPasswordField txtPassword = new JPasswordField();
    JButton btnLogin = new JButton("LOGIN");

    public Loginview() {

        setTitle("LOGIN");
        setSize(350,250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        JLabel title = new JLabel("LOGIN ADMIN");
        title.setBounds(110,20,200,30);
        title.setFont(new Font("Arial",Font.BOLD,20));

        JLabel lbUser = new JLabel("Username");
        lbUser.setBounds(40,70,100,25);

        JLabel lbPass = new JLabel("Password");
        lbPass.setBounds(40,110,100,25);

        txtUsername.setBounds(120,70,150,25);
        txtPassword.setBounds(120,110,150,25);
        btnLogin.setBounds(110,160,120,30);

        add(title);
        add(lbUser);
        add(lbPass);
        add(txtUsername);
        add(txtPassword);
        add(btnLogin);

        Loginkontrol Controller = new Loginkontrol(this);
        btnLogin.addActionListener(Controller);
    }

    public static void main(String[] args) {
        new Loginview().setVisible(true);
    }
}
