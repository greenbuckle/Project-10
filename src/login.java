import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
//
//Author: Johan
public class login extends JFrame  {
//mostly used as a frame to add the login boxes
    login() {

        //form itself
        this.setSize(750, 750);
        this.setTitle("Login Form");
        this.getContentPane().setBackground(Color.lightGray);
        this.setDefaultCloseOperation(login.EXIT_ON_CLOSE);
        this.setResizable(false);

        //invoking login form
        LoginProcess LP=new LoginProcess();
        this.add(LP);
    setVisible(true);

            }

        }
