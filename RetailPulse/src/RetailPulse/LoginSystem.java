package RetailPulse;
import java.util.Scanner;

public class LoginSystem {

    static Scanner sc = new Scanner(System.in);

    static int login() {

        String username;
        String password;

        System.out.println("===== LOGIN SYSTEM =====");

        System.out.print("Enter Username: ");
        username = sc.next();

        System.out.print("Enter Password: ");
        password = sc.next();

        if(username.equals("admin") && password.equals("1234")) {
            System.out.println("Admin Login Successful");
            return 1;
        }
        else if(username.equals("user") && password.equals("1111")) {
            System.out.println("User Login Successful");
            return 2;
        }
        else {
            System.out.println("Invalid Login");
            return 0;
        }
    }
}