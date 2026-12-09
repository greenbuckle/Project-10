import javax.swing.*;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
//
//Author: Johan

//this checks the credentials to see if they can log in
public class CredChek  {
    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    private String type;
    boolean CredChek(String user, String pass){
        //looks in the file login
        String file_name="logins.txt";
        File f=new File(file_name);

        try{
            FileReader fr = new FileReader(f);

            BufferedReader br = new BufferedReader(fr);
            String str;
            String u;
            String p;
            str = br.readLine();

            String[] i = new String[12];
            int a = 0;
            int b = 1;
            int z= 2;
            while (((str = br.readLine()) != null)) {

                String[] info = str.split(" ");

                u = info[0];
                p = info[1];
                type=info[2];
                i[a] = u;
                i[b] = p;
                i[z]=type;
                a = a + 3;
                b = b + 3;
                z=z+3;

            }
            //compares credentials with the stuff lin login.txt to see if its the right one
            boolean check = false;
            for (int c = 0; c <= i.length - 1; c = c + 3){
                if (((user.equals(i[c])) && pass.equals(i[c + 1]))) {
                    //the third array in logins.txt is the user type so the it checks the type of the correct credentials put in and assigns it to type
                    type=i[c+2];
                    check = true;

                    if (check == true) {
                        System.out.println("credentials right");

                        return true;
                    }

                }

            }
            if ((check == false)) {
                System.out.println("credentials wrong");

                return false;
            }


            fr.close();
            br.close();


        }
        catch (IOException e){
            System.out.println("error is : "+e.getMessage());
        }
return false;
    }

}
