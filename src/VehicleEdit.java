//import javax.swing.*;
//import java.awt.*;
//import java.awt.event.ActionEvent;
//import java.awt.event.ActionListener;
//import java.io.*;
//
//public class VehicleEdit extends JFrame implements ActionListener {
//    JButton Button;
//    VehicleEdit() {
//        System.out.println("Vehicle Editor Called");
//
//        //frame
//        setTitle("EDIT VEHICLE INFO");
//        setLayout(new FlowLayout());
//        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
//        setSize(900, 500);
//        setVisible(true);
//    }
//
//    @Override
//    public void actionPerformed(ActionEvent e) {
////when the buttton is clicked it adds to trips.txt
//        if (e.getSource() == Button) {
//            System.out.println("Vehicle editor");
//
//            try {
//                BufferedReader br= new BufferedReader(new FileReader("vehicle.txt"));
//                String l=br.readLine();
//
//                String idv;//vehicle id
//                String mod;//model
//                String bran;//brand
//                String sat;//seating capacity
//                String maint;//maintenance date
//                String[] h = new String[50];
//                int a = 0;
//                int b = 1;
//                int c= 2;
//                int d=3;
//                int f=4;
//
//                while (((l = br.readLine()) != null)) {
////sepeartes the line into different categories of the information stored on it
//                    String data[] = l.split(";");
//
//                    idv = data[0];
//                    mod = data[1];
//                    bran = data[2];
//                    sat = data[3];
//                    maint = data[4];
//
//                    h[a] = idv;
//                    h[b] = mod;
//                    h[c] = bran;
//                    h[d] = sat;
//                    h[f] = maint;
//
//                    a = a + 5;
//                    b = b + 5;
//                    c = c + 5;
//                    d = d + 5;
//                    f = f + 5;
//                }
//
//
//
//            } catch (IOException el) {
//                System.out.println("error found: " + el.getMessage());
//            }
//
//        }
//    }
//}
