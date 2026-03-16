package RetailPulse;
import java.util.Scanner;

public class DailySalesReport {

    static int sales[] = new int[10];
    static int n;
    static Scanner sc = new Scanner(System.in);

    static void inputSales() {

        System.out.print("Enter number of transactions: ");
        n = sc.nextInt();

        for(int i=0;i<n;i++) {

            System.out.print("Enter sale amount: ");
            sales[i] = sc.nextInt();
        }
    }

    static void totalSales() {

        int total = 0;

        for(int i=0;i<n;i++)
            total = total + sales[i];

        System.out.println("Total Daily Sales = " + total);
    }
}