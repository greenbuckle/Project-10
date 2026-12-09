import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
//
//Author: Johan

public class VehicleSearch extends JFrame implements ActionListener {
    //allows the user to search for a vehilce by id in vhicles.txt
    JButton searchButton;
    JTextField ID;
    JLabel o1,o2,o3,o4,o5;
    JLabel error;


    VehicleSearch(){

        //sets frame
        this.setSize(800, 500);
        this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        this.setLayout(new BorderLayout(10,20));

        this.setVisible(true);

        // Create panels
        JPanel panel = new JPanel();

        // Setting color for panel
        panel.setBackground(Color.gray);

        // Set size for panel
        panel.setPreferredSize(new Dimension(500, 700));




        this.add(panel, BorderLayout.CENTER);

        //text asking for id of the vehicle
        ID = new JTextField("ID of the vehicle");
        ID.setBounds(20,20, 250, 40);

        ID.setBounds(20,20, 250, 40);


//search button
        searchButton = new JButton("Search");
        searchButton.setBounds(20,270, 150, 50);
        searchButton.addActionListener(this);
        panel.setLayout(null);

        //gets labels to displays info
    o1= new JLabel();
        o2= new JLabel();
        o3= new JLabel();
        o4= new JLabel();
        o5= new JLabel();
        error= new JLabel();

        o1.setBounds(300,20, 250, 40);
        o2.setBounds(300,40, 250, 40);
        o3.setBounds(300,60, 250, 40);
        o4.setBounds(300,80, 250, 40);
        o5.setBounds(300,100, 250, 40);

        error.setBounds(20,100, 250, 40);

        panel.add(error);
        panel.add(o1);
        panel.add(o2);
        panel.add(o3);
        panel.add(o4);
        panel.add(o5);

        panel.add(ID);
        panel.add(searchButton);



    }

    @Override //performs when button is clicked
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == searchButton) {
            System.out.println("Search Start");
            try {
                //reads through vehicle.txt and checks if id matches and displays everything about the vehicle
                BufferedReader br = new BufferedReader(new FileReader("vehicle.txt"));
                String l=br.readLine();

                String idv;//vehicle id
                String mod;//model
                String bran;//brand
                String sat;//seating capacity
                String maint;//maintenance date
                String[] h = new String[50];
                int a = 0;
                int b = 1;
                int c= 2;
                int d=3;
                int f=4;

                while (((l = br.readLine()) != null)) {
//sepeartes the line into different categories of the information stored on it
                    String data[]=l.split(";");

                    idv=data[0];
                    mod=data[1];
                    bran=data[2];
                    sat=data[3];
                    maint=data[4];

                    h[a]=idv;
                    h[b]=mod;
                    h[c]=bran;
                    h[d]=sat;
                    h[f]=maint;

                    //since there is five pieces of information in each vehicle info each section would move 5 indexes forward so that they can be in the desired order
                    a = a + 5;
                    b = b + 5;
                    c=c+5;
                    d=d+5;
                    f=f+5;

               }
                boolean result= false;
                String IDT=ID.getText();
                for (int r = 0; r <= h.length - 1; r = r + 5) {
                    if ((IDT.equals(h[r]))) {

                        //system prints info
                        System.out.println("ID: " + h[r]);
                        System.out.println("Model: " + h[r + 1]);
                        System.out.println("Brand: " + h[r + 2]);
                        System.out.println("Seating Capacity: " + h[r + 3]);
                        System.out.println("Last Maintenance date: " + h[r + 4]);

                        //text color
                        o1.setForeground(Color.black);
                        o2.setForeground(Color.black);
                        o3.setForeground(Color.black);
                        o4.setForeground(Color.black);
                        o5.setForeground(Color.black);

                        //display info about vehicle in the GUI
                        o1.setText("ID: " + h[r]);
                        o2.setText("Model: " + h[r + 1]);
                        o3.setText("Brand: " + h[r + 2]);
                        o4.setText("Seating Capacity: " + h[r + 3]);
                        o5.setText("Last Maintenance date: " + h[r + 4]);

                        result=true;
                        break;

                    }}
                    if(result==false) {
                        //if the info put in isn't found an error message will be displayed

                            System.out.println("no");
                            o1.setText("Invalid ID- Try Again");
                            o1.setForeground(Color.red);

                            //so that if there is already info it doesnt get mixed in with the error message
                            o2.setText(" ");
                            o3.setText(" ");
                            o4.setText(" ");
                            o5.setText(" ");





                    }

            }catch(IOException ea){
System.out.println("error found: "+ ea.getMessage());
            }
        }
    }
}
