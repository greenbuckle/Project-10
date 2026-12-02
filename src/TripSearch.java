import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class TripSearch extends JFrame implements ActionListener {
    //trip editor or searcher thats supposed to add and help you search for the info- the trip info is in trips.txt

    JButton searchButton;
    JTextField ID;

    TripSearch() {
        this.setSize(500, 500);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setLayout(new BorderLayout(10, 20));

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

        //text boxes
        ID = new JTextField("ID of the vehicle");
        ID.setBounds(20, 20, 250, 40);

        //buttons
        searchButton = new JButton("Search");
        searchButton.setBounds(20, 270, 150, 50);
        searchButton.addActionListener(this);
        panel5.setLayout(null);

        panel5.add(ID);
        panel5.add(searchButton);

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
                        System.out.println("Seating Capacity: " + ve[+3]);
                        System.out.println("Last Maintenance date: " + ve[+4]);
                    }

                    //goes through the array and displays trip info
                } for (int j = 0; j <= tri.length - 1; j = j + 4) {
                    if ((IDT.equals(tri[j]))) {
                        System.out.println();
                        System.out.println("Vehicle route information");
                        System.out.println("Route " + tri[j + 1]);
                        System.out.println("Purpose " + tri[j + 2]);
                        System.out.println("Time: " + tri[j+3]);
                    }
                }

            } catch (IOException el) {
                System.out.println("error found: " + el.getMessage());
            }
        }
    }
}
