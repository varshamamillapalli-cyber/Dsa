package RetailPulse;
import java.util.Scanner;

public class TotalBillCalculator {

    static int price[] = new int[20];
    static int qty[] = new int[20];
    static int n;
    static Scanner sc = new Scanner(System.in);

    static void inputItems() {

        System.out.print("Enter number of items: ");
        n = sc.nextInt();

        for(int i=0;i<n;i++) {

            System.out.print("Enter price: ");
            price[i] = sc.nextInt();

            System.out.print("Enter quantity: ");
            qty[i] = sc.nextInt();
        }
    }

    static void calculateBill() {

        int total = 0;

        for(int i=0;i<n;i++) {

            total = total + (price[i] * qty[i]);
        }

        System.out.println("Total Bill = " + total);
    }
}