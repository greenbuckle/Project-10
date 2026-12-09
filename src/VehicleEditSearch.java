//import javax.swing.*;
//import java.awt.*;
//import java.awt.event.ActionEvent;
//import java.awt.event.ActionListener;
//import java.io.BufferedReader;
//import java.io.FileReader;
//import java.io.IOException;
//
//public class VehicleEditSearch extends JFrame implements ActionListener {
//    JButton button;
//    JTextField textField;
//
//    public JTextField getTextField() {
//        return textField;
//    }
//
//    public void setTextField(JTextField textField) {
//        this.textField = textField;
//    }
//
//    VehicleEditSearch(){
////frame
//        setTitle("EDIT VEHICLE INFO");
//        setLayout(new FlowLayout());
//        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
//        setSize(400, 200);
//
//
//        //search button
//        button = new JButton("EDIT");
//        button.addActionListener(this);
//
//        //search box
//        textField = new JTextField();
//        textField.setPreferredSize(new Dimension(250, 40));
//        textField.setFont(new Font("Consolas", Font.PLAIN, 35));
//        textField.setForeground(new Color(0x00FF00));
//        textField.setBackground(Color.black);
//        textField.setCaretColor(Color.white);
//        textField.setText("ID");
//        textField.setEditable(true);
//
//        this.add(button);
//        this.add(textField);
//
//setVisible(true);
//
//
//    }
//
//    @Override
//    public void actionPerformed(ActionEvent e) {
//        if (e.getSource() == button) {
//            System.out.println("ID searched for editing");
//            System.out.println("ID: " + getTextField().getText());
//
//            try {
//                //reads through vehicle.txt and checks if id matches and displays everything about the vehicle
//                BufferedReader br = new BufferedReader(new FileReader("vehicle.txt"));
//                String l = br.readLine();
//
//                String idv;//vehicle id
//
//                String[] h = new String[50];
//                int a = 0;
//
//
//                while (((l = br.readLine()) != null)) {
////sepeartes the line into different categories of the information stored on it
//                    String data[] = l.split(";");
//
//                    idv = data[0];
//                    h[a] = idv;
//                    a = a + 5;
//
//                }
//                String IDT = textField.getText();
//                for (int r = 0; r <= h.length - 1; r = r + 5) {
//                    if ((IDT.equals(h[r]))) {
//                        System.out.println("ID Found");
//                        new VehicleEdit();
//
//                        break;
//
//                    } else {
//                        if (r > 0) {
//                            System.out.println("no");
//
//                            break;
//
//                        }
//
//                    }
//                }
//
//            } catch (IOException ea) {
//                System.out.println("error found: " + ea.getMessage());
//            }
//        }
//    }public static void main(String[] args) {//allows for it to be tested without going through log in screen
//        new VehicleEditSearch();
//    }
//    }
//
//
//
//
//
//
