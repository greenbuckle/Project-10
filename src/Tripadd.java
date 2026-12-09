import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
//
//Author: Johan


public class Tripadd extends JFrame implements ActionListener {
    //trip editor or searcher thats supposed to add and help you search for the info- the trip info is in trips.txt

    JButton saveButton;
    JTextField ID,route,purpose,time;
    JLabel message;

    Tripadd() {
        this.setSize(500, 500);
        this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        this.setLayout(new BorderLayout(10, 20));



        // Create panel

        JPanel panel = new JPanel();

        // Setting color for panel
        panel.setBackground(Color.yellow);

        // Set size for panel
        panel.setPreferredSize(new Dimension(500, 700));




        this.add(panel, BorderLayout.CENTER);

        //the text boxes
        ID = new JTextField("ID of the vehicle");
        route= new JTextField("route vehicle takes-from what points a to b or c to e");
                purpose= new JTextField("purpose of trip-school,general?");
                time= new JTextField("what time does it arrive at?-5:00 am, 6:00 pm");
        ID.setBounds(20, 20, 250, 40);
        route.setBounds(20, 60, 350, 40);
        purpose.setBounds(20, 120, 450, 40);
        time.setBounds(20, 180, 450, 40);

        //save button
        saveButton = new JButton("Save");
        saveButton.setBounds(20, 270, 150, 50);
        saveButton.addActionListener(this);

        message=new JLabel();
        panel.setLayout(null);

        panel.add(message);

        panel.add(ID);
        panel.add(route);
        panel.add(purpose);
        panel.add(time);

        panel.add(saveButton);
        this.setVisible(true);
    }

    @Override
    //what happes when buttons are clicked
    public void actionPerformed(ActionEvent e) {

        //when the buttton is clicked it adds to trips.txt
        if (e.getSource() == saveButton) {
            //displays in system so that we can tell if it worked
            System.out.println("trip add");

            try {
               File f= new File("trips.txt");
               f.createNewFile();
                FileWriter fw= new FileWriter(f,true);

                //s added to the end so that it doesnt have the same variable as the infos
                String IDs= ID.getText();
                String routes=route.getText();
                String purposes=purpose.getText();
                String times= time.getText();

                //adds to the trips.txt and displays it
                //WARNING: FOR ANY THING WRITING TO A TXT FILE MAKE SURE THERE ARE NO SPACES BELOW IT AS WHEN THE CODE SEARCHES FOR IT IT CAUSES AN ERROR
                String trips_info= IDs+";"+routes+";"+purposes+";"+times;
                System.out.println("ID: "+IDs);
                System.out.println("Route: "+routes);
                System.out.println("Purpose: "+purposes);
                System.out.println("Time: "+times);

                fw.write("\n");
                fw.write(trips_info);

                //success message
                message.setForeground(Color.green);
                message.setBounds(300,10,300,30);
                message.setText("Successfully saved");
                setVisible(true);
                fw.close();

            } catch (IOException el) {
                System.out.println("error found: " + el.getMessage());
            }
        }
    }
}
