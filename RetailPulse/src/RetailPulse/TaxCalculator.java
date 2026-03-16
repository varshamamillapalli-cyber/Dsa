package RetailPulse;
import java.util.Scanner;

public class TaxCalculator {

    static Scanner sc = new Scanner(System.in);

    static void calculateTax() {

        int amount;
        double tax;
        double total;

        System.out.print("Enter bill amount: ");
        amount = sc.nextInt();

        tax = amount * 0.05;

        total = amount + tax;

        System.out.println("GST = " + tax);
        System.out.println("Total with GST = " + total);
    }
}