import javax.swing.*;
public class Main {
    //Author:Johan
     //Github: https://github.com/greenbuckle/Project-10.git
//
    //login makes the frame invokes loginprocess
    //loginprocess makes text boxes for login and invokes credchek
    //credchek checks username and pass if they match up with list in login.txt and if its a admin account and then invokes vehicle managment
    //vehiclemanagement frame that asks if you want too searach or add a car if youre the admin
    //vehiucle serach checks the vehicle.txt if the id for the cars match and then displays it
    //panel fram is for adding vehicles in which it asks you the info of the vehicle
    //Driver menu pulls up a menu asking you if you need to add or edit routes as its only intended to show up when logged in using driver credentials
    //tripadd brings up the menu to be able to add information about vehicle trips
    //trip search displays not only the trip information regarding the vehicle from its id but also its vehicle information

    //trips.txt the information regrading the trips
    //vehicle.txt-information regarding the vehicles
    //logins.txt every username and password followed by what role they are under

    public static void main(String[] args) {
       new login();

    }
}