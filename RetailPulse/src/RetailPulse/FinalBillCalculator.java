package RetailPulse;
import java.util.Scanner;

public class FinalBillCalculator {

    static Scanner sc = new Scanner(System.in);

    static void calculateFinalBill() {

        int amount;
        int discount;
        double tax;
        double discountAmount;
        double amountAfterDiscount;
        double finalBill;

        System.out.print("Enter Total Purchase Amount: ");
        amount = sc.nextInt();

        System.out.print("Enter Discount Percentage: ");
        discount = sc.nextInt();

        System.out.print("Enter Tax Percentage: ");
        tax = sc.nextDouble();

        
        discountAmount = amount * discount / 100;
        amountAfterDiscount = amount - discountAmount;

        
        finalBill = amountAfterDiscount + (amountAfterDiscount * tax / 100);

        System.out.println("----- BILL DETAILS -----");
        System.out.println("Original Amount: " + amount);
        System.out.println("Discount Applied: " + discountAmount);
        System.out.println("Amount After Discount: " + amountAfterDiscount);
        System.out.println("Tax Added: " + (amountAfterDiscount * tax / 100));
        System.out.println("Final Bill Amount: " + finalBill);
    }
}