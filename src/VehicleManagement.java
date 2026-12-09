import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
//
//Author: Johan

public class VehicleManagement extends JFrame implements ActionListener {
//system to add and search for vehicles, with an unfinsihed trip configuer that might be taken out if time isnt enough
     JButton addButton;
     JButton searchButton;
     JButton TripsButton;
     JButton TripsAdd;


    //the admin system screen
    public VehicleManagement() {
        setTitle("Transport Management System");
        setSize(400, 200);
        setLayout(new FlowLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

//buttons for options
        addButton = new JButton("Add New Vehicle");
        searchButton = new JButton("Search Vehicle");
        TripsButton= new JButton("search trip info");
        TripsAdd=new JButton("Add trip info");
        add(TripsAdd);
        add(addButton);
        add(searchButton);
        add(TripsButton);

        // Register event listeners
        TripsAdd.addActionListener(this);
        addButton.addActionListener(this);
        searchButton.addActionListener(this);
        TripsButton.addActionListener(this);

        setVisible(true);
    }

    @Override
    //what happens when buttons are clicked
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addButton) { //when add button is clicked it adds info boxes so that it can type in
            System.out.println("Add New Vehicle clicked");
            PanelFrame PF=new PanelFrame();
        }
        else if (e.getSource() == searchButton) { //search button brings up search system
            System.out.println("Search Vehicle clicked");
            VehicleSearch SS=new VehicleSearch();
        }else if (e.getSource()==TripsButton){//trip searcher clicked
            System.out.println("Trip Searcher clicked");
            TripSearch TS= new TripSearch();
        }else if(e.getSource()==TripsAdd){//trip add button clicked
            Tripadd ta= new Tripadd();
        }
    }

    public static void main(String[] args) {//allows for it to be tested without going through log in screen
        new VehicleManagement();
    }
}
