import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
//
//Author: Johan

public class LoginProcess extends JPanel implements ActionListener {
//the text boxes and buttons and invokes credchek to check credentials- and opens window depending on the result

    JButton button;
    JTextField textField;
    JTextField passf;
    JLabel label;

    LoginProcess() {
        //submit button
        button = new JButton("Submit");
        button.addActionListener(this);

        //username box
        textField = new JTextField();
        textField.setPreferredSize(new Dimension(250, 40));
        textField.setFont(new Font("Consolas", Font.PLAIN, 35));
        textField.setForeground(new Color(0x00FF00));
        textField.setBackground(Color.black);
        textField.setCaretColor(Color.white);
        textField.setText("username");
        textField.setEditable(true);

        //password box
        passf = new JTextField();
        passf.setPreferredSize(new Dimension(250, 40));
        passf.setFont(new Font("Consolas", Font.PLAIN, 35));
        passf.setForeground(new Color(0x00FF00));
        passf.setBackground(Color.black);
        passf.setCaretColor(Color.white);
        passf.setText("password");
        passf.setEditable(true);
        label= new JLabel();

        this.add(label);
        this.add(button);
        this.add(textField);
        this.add(passf);


        setVisible(true);

    }
    public JTextField getPassf() {
        return passf;
    }

    public void setPassf(JTextField passf) {
        this.passf = passf;
    }

    public JTextField getTextField() {
        return textField;
    }

    public void setTextField(JTextField textField) {
        this.textField = textField;
    }
//what happens when submit is pressed
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == button) {
            System.out.println(textField.getText());
            System.out.println(passf.getText());
            button.setEnabled(false);
            textField.setEditable(false);
            passf.setEditable(false);

                //when log in in successful it opens student management
                CredChek c = new CredChek();
                boolean result = c.CredChek(getTextField().getText(), getPassf().getText());
                String type= c.getType();
                String Admin="Admin";
                String coordinator="Coordinator";
                String student="Student";
                String driver= "Driver";
                //checks if its an admin or coordinator account
                if ((result == true)&&((Admin.equals(type))||coordinator.equals(type))){
                    VehicleManagement sm = new VehicleManagement();
                    setVisible(true);
                }
                //check if driver account
                if((result==true)&&(driver.equals(type))){
                Drivermenu dm= new Drivermenu();
                    setVisible(true);
                }
//check is student account
            if((result==true)&&(student.equals(type))) {
                 System.out.println("Student Trip Searcher clicked");
            TripSearch TS= new TripSearch();
                setVisible(true);

            }if(result==false){
                label.setPreferredSize(new Dimension(200, 40));
                label.setText("Username or Password is incorrect");
                label.setForeground(Color.red);

                setVisible(true);


            }



            }
        }
    }
