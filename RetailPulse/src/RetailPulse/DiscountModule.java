package RetailPulse;
import java.util.Scanner;

public class DiscountModule {

    static Scanner sc = new Scanner(System.in);

    static void applyDiscount() {

        int bill;
        int discount;
        int finalAmount;

        System.out.print("Enter Bill Amount: ");
        bill = sc.nextInt();

        if(bill > 1000)
            discount = 10;
        else
            discount = 5;

        finalAmount = bill - (bill * discount / 100);

        System.out.println("Discount Applied: " + discount + "%");
        System.out.println("Final Bill: " + finalAmount);
    }
}