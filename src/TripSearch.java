import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
//
//Author: Johan


public class TripSearch extends JFrame implements ActionListener {
    //trip editor or searcher thats supposed to add and help you search for the info- the trip info is in trips.txt

    JButton searchButton;
    JTextField ID;
    JLabel o1,o2,o3,o4,o5;
    JLabel i1,i2,i3;

    TripSearch() {
        this.setSize(700, 500);
        this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        this.setLayout(new BorderLayout(10, 20));

        this.setVisible(true);

        // Create panels=
        JPanel panel = new JPanel();

        // Setting color for panel
        panel.setBackground(Color.gray);

        // Set size panel
        panel.setPreferredSize(new Dimension(500, 700));


        this.add(panel, BorderLayout.CENTER);

        //text boxes
        ID = new JTextField("ID of the vehicle");
        ID.setBounds(20, 20, 250, 40);

        //buttons
        searchButton = new JButton("Search");
        searchButton.setBounds(20, 270, 150, 50);
        searchButton.addActionListener(this);
        panel.setLayout(null);

        //information display
        o1=new JLabel();
        o2= new JLabel();
        o3= new JLabel();
        o4= new JLabel();
        o5= new JLabel();
        i1=new JLabel();
        i2=new JLabel();
        i3=new JLabel();

        //vehicle info
        o1.setBounds(300,20, 250, 40);
        o2.setBounds(300,40, 250, 40);
        o3.setBounds(300,60, 250, 40);
        o4.setBounds(300,80, 250, 40);
        o5.setBounds(300,100, 250, 40);

        //trip info
        i1.setBounds(300,140, 250, 40);
        i2.setBounds(300,160, 250, 40);
        i3.setBounds(300,180, 250, 40);


        panel.add(o1);
        panel.add(o2);
        panel.add(o3);
        panel.add(o4);
        panel.add(o5);
        panel.add(i1);
        panel.add(i2);
        panel.add(i3);

        panel.add(ID);
        panel.add(searchButton);

    }

    @Override
    //what happens when button is presses and it checks the id put on the trip search to see if it can find a matching vehicle with an id and displays the information for it
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == searchButton) {
            System.out.println("trip search");
            try {
                BufferedReader tr = new BufferedReader(new FileReader("trips.txt"));
                BufferedReader vr = new BufferedReader(new FileReader("vehicle.txt"));

                String triline = tr.readLine();
                String vehiline = vr.readLine();

                String IdVr;//vehicle id
                String mod;//model
                String bran;//brand
                String sat;//seating capacity
                String maint;//maintenance date

                String IdTr;
                String route;
                String purpose;
                String time;

                String[] ve = new String[50];//vehicle data will be put
                int a = 0;
                int b = 1;
                int c = 2;
                int d = 3;
                int f = 4;

                String[] tri = new String[50];//where the trip info will be put
                int z = 0;
                int x = 1;
                int v = 2;
                int n = 3;

                while (((triline = tr.readLine()) != null)) {

                    String tripinfo[] = triline.split(";");

                    IdTr = tripinfo[0];
                    route = tripinfo[1];
                    purpose = tripinfo[2];
                    time = tripinfo[3];

                    tri[z] = tripinfo[0];
                    tri[x] = tripinfo[1];
                    tri[v] = tripinfo[2];
                    tri[n] = tripinfo[3];

                    z = z + 4;
                    x = x + 4;
                    v = v + 4;
                    n = n + 4;
                }
                String IDT = ID.getText();

                boolean result=false;

                while (((vehiline = vr.readLine()) != null)) {

                    String vehicleinfo[] = vehiline.split(";");
                    IdTr = vehicleinfo[0];
                    mod = vehicleinfo[1];
                    bran = vehicleinfo[2];
                    sat = vehicleinfo[3];
                    maint = vehicleinfo[4];

                    ve[a] = vehicleinfo[0];
                    ve[b] = vehicleinfo[1];
                    ve[c] = vehicleinfo[2];
                    ve[d] = vehicleinfo[3];
                    ve[f] = vehicleinfo[4];

                    a = a + 5;
                    b = b + 5;
                    c = c + 5;
                    d = d + 5;
                    f = f + 5;


                }
                //goes through the array and displays vehicle info
                for (int r = 0; r <= ve.length - 1; r = r + 5) {
                    if ((IDT.equals(ve[r]))) {
                        System.out.println();
                        System.out.println("Vehicle information");
                        System.out.println("ID: " + ve[r]);
                        System.out.println("Model: " + ve[r + 1]);
                        System.out.println("Brand: " + ve[r + 2]);
                        System.out.println("Seating Capacity: " + ve[r+3]);
                        System.out.println("Last Maintenance date: " + ve[r+4]);

                        o1.setForeground(Color.black);
                        o2.setForeground(Color.black);
                        o3.setForeground(Color.black);
                        o4.setForeground(Color.black);
                        o5.setForeground(Color.black);

                        //displays car info to GUI
                        o1.setText("ID: " + ve[r]);
                        o2.setText("Model: " + ve[r + 1]);
                        o3.setText("Brand: " + ve[r + 2]);
                        o4.setText("Seating Capacity: " + ve[r + 3]);
                        o5.setText("Last Maintenance date: " + ve[r + 4]);

                        result=true;
                    }

                    //goes through the array and displays trip info
                } for (int j = 0; j <= tri.length - 1; j = j + 4) {
                    if ((IDT.equals(tri[j]))) {
                        System.out.println();
                        System.out.println("Vehicle route information");
                        System.out.println("Route " + tri[j + 1]);
                        System.out.println("Purpose " + tri[j + 2]);
                        System.out.println("Time: " + tri[j+3]);

                        //Displays Trip info to GUI
                        i1.setText("Route " + tri[j + 1]);
                        i2.setText("Purpose " + tri[j + 2]);
                        i3.setText("Time: " + tri[j+3]);
                        break;

                    }
                        //if id not found this is displayed
                        if (result==false) {
                            System.out.println("no");
                            o1.setText("Invalid ID- Try Again");
                            o1.setForeground(Color.red);
                            o2.setText(" ");
                            o3.setText(" ");
                            o4.setText(" ");
                            o5.setText(" ");

                            i1.setText(" ");
                            i2.setText(" ");
                            i3.setText(" ");
                            break;

                        }

                    }


            } catch (IOException el) {
                System.out.println("error found: " + el.getMessage());
            }
        }
    }
}
