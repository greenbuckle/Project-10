import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Drivermenu extends JFrame implements ActionListener {
        //system to add and search for vehicles, with an unfinsihed trip configuer that might be taken out if time isnt enough

        JButton TripsButton;
        JButton TripsAdd;


        //the admin system screen
        public Drivermenu() {
            setTitle("Driver system");
            setSize(400, 200);
            setLayout(new FlowLayout());
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

//buttons
            TripsButton= new JButton("search trip info");
            TripsAdd=new JButton("Add trip info");
            add(TripsAdd);

            add(TripsButton);

            // Register event listeners
            TripsAdd.addActionListener(this);

            TripsButton.addActionListener(this);

            setVisible(true);
        }

        @Override
        //what happens when trip search or add is pressed
        public void actionPerformed(ActionEvent e) {
 if (e.getSource()==TripsButton){
                System.out.println("Trip Searcher clicked");
                TripSearch TS= new TripSearch();
            }else if(e.getSource()==TripsAdd){
                Tripadd ta= new Tripadd();
            }
        }

        public static void main(String[] args) {
            new VehicleManagement();
        }
    }


