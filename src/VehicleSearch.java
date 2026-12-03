import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class VehicleSearch extends JFrame implements ActionListener {
    //allows the user to search for a vehilce by id in vhicles.txt
    JButton searchButton;
    JTextField ID;


    VehicleSearch(){

        //sets frame
        this.setSize(500, 500);
        this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        this.setLayout(new BorderLayout(10,20));

        this.setVisible(true);

        // Create five panels
        JPanel panel = new JPanel();

        // Setting color for each panel

        panel.setBackground(Color.magenta);

        // Set size for each panel

        panel.setPreferredSize(new Dimension(500, 700));


        //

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

                    a = a + 5;
                    b = b + 5;
                    c=c+5;
                    d=d+5;
                    f=f+5;

               }
                String IDT=ID.getText();
                for (int r = 0; r <= h.length - 1; r = r + 5){
                        if((IDT.equals(h[r]))){
                            System.out.println("ID: "+h[r]);
                            System.out.println("Model: "+h[r+1]);
                            System.out.println("Brand: "+h[r+2]);
                            System.out.println("Seating Capacity: "+h[r+3]);
                            System.out.println("Last Maintenance date: "+h[r+4]);



                        }

                }
            }catch(IOException ea){
System.out.println("error found: "+ ea.getMessage());
            }
        }
    }
}
