import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

import static javax.swing.WindowConstants.EXIT_ON_CLOSE;
//
//Author: Johan

public class PanelFrame extends JFrame implements ActionListener {
//used to type in student info
    JButton saveButton;
    JTextField tf1, tf2, tf3, tf4, tf5;
    JLabel message;

    PanelFrame(){

        //buttons and text boxes
        this.setSize(700, 500);
        this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        this.setLayout(new BorderLayout(10,20));

        this.setVisible(true);

        // Create panels
        JPanel panel = new JPanel();

        // Setting color for each panel
        panel.setBackground(Color.cyan);

        // Set size for each panel

        panel.setPreferredSize(new Dimension(500, 700));

        //

        this.add(panel, BorderLayout.CENTER);

        //makes each textfield and  the text thats in them
        tf1 = new JTextField("ID");
        tf2 =new JTextField("Vehicle Model");
        tf3 =new JTextField("Vehicle Brand");
        tf4 =new JTextField("Seating Capacity");
        tf5 =new JTextField("Last Maintenece date DD-MM-YYYY");

        tf1.setBounds(20,20, 250, 40);
        tf2.setBounds(20,70, 250, 40);
        tf3.setBounds(20,120, 250, 40);
        tf4.setBounds(20,170, 250, 40);
        tf5.setBounds(20,220, 250, 40);

        message= new JLabel();
        saveButton = new JButton("Save");
        saveButton.setBounds(20,270, 150, 50);
        saveButton.addActionListener(this);

        panel.setLayout(null);

        panel.add(message);

        panel.add(tf1);
        panel.add(tf2);
        panel.add(tf3);
        panel.add(tf4);
        panel.add(tf5);

        panel.add(saveButton);

    }

    @Override
    public void actionPerformed(ActionEvent e) {//when button is clicekd
        if(e.getSource() == saveButton) {
            // Open a file "vehicle.txt" in append mode

            try {
                //adds info put in to vehicle.txt
                File f = new File("vehicle.txt");
                f.createNewFile();
                FileWriter fw = new FileWriter(f,true);

                //makes the strings what was typed in
                String ID = tf1.getText();
                String model = tf2.getText();
                String brand = tf3.getText();
                String seating = tf4.getText();
                String maintenance = tf5.getText();

                //formatts how it will be written in the txt file
                String stu_infor =ID + ";" + model + ';' + brand + ';' + seating + ';' + maintenance;
                System.out.println(stu_infor);
                fw.write("\n");
                fw.write(stu_infor);

//message saying that it was succesfully saved
                message.setForeground(Color.green);
                message.setBounds(300,10,300,30);
                message.setText("Successfully saved");
                setVisible(true);
                fw.close();
            } catch (IOException ex) {
                System.out.println(ex.getMessage());
            }
        }
    }

}
