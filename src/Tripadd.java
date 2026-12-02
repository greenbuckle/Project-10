import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;


public class Tripadd extends JFrame implements ActionListener {
    //trip editor or searcher thats supposed to add and help you search for the info- the trip info is in trips.txt

    JButton saveButton;
    JTextField ID,route,purpose,time;

    Tripadd() {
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

        panel5.setLayout(null);

        panel5.add(ID);
        panel5.add(route);
        panel5.add(purpose);
        panel5.add(time);

        panel5.add(saveButton);

    }

    @Override
    //what happes when buttons are clicked
    public void actionPerformed(ActionEvent e) {

        //when the buttton is clicked it adds to trips.txt
        if (e.getSource() == saveButton) {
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

                fw.close();

            } catch (IOException el) {
                System.out.println("error found: " + el.getMessage());
            }
        }
    }
}
