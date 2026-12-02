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
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setLayout(new BorderLayout(10,20));

        this.setVisible(true);

        // Create five panels
        JPanel panel1 = new JPanel();
        JPanel panel2 = new JPanel();
        JPanel panel3 = new JPanel();
        JPanel panel4 = new JPanel();
        JPanel panel5 = new JPanel();

        // Setting color for each panel
        panel1.setBackground(Color.red);
        panel2.setBackground(Color.green);
        panel3.setBackground(Color.yellow);
        panel4.setBackground(Color.magenta);
        panel5.setBackground(Color.blue);

        // Set size for each panel
        panel1.setPreferredSize(new Dimension(100, 100));
        panel2.setPreferredSize(new Dimension(100, 100));
        panel3.setPreferredSize(new Dimension(100, 100));
        panel4.setPreferredSize(new Dimension(100, 100));
        panel5.setPreferredSize(new Dimension(100, 100));


        //
        this.add(panel1, BorderLayout.NORTH);
        this.add(panel2, BorderLayout.WEST);
        this.add(panel3, BorderLayout.EAST);
        this.add(panel4, BorderLayout.SOUTH);
        this.add(panel5, BorderLayout.CENTER);

        //text asking for id of the vehicle
        ID = new JTextField("ID of the vehicle");
        ID.setBounds(20,20, 250, 40);

        ID.setBounds(20,20, 250, 40);


//search button
        searchButton = new JButton("Search");
        searchButton.setBounds(20,270, 150, 50);
        searchButton.addActionListener(this);
        panel5.setLayout(null);

        panel5.add(ID);
        panel5.add(searchButton);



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
                            System.out.println("Seating Capacity: "+h[+3]);
                            System.out.println("Last Maintenance date: "+h[+4]);



                        }

                }
            }catch(IOException ea){
System.out.println("error found: "+ ea.getMessage());
            }
        }
    }
}
