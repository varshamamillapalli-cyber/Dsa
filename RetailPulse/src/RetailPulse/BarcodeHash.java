package RetailPulse;
import java.util.Scanner;

public class BarcodeHash {

    static int m = 10;
    static int table[] = new int[m];
    static Scanner sc = new Scanner(System.in);

    static void initialize() {

        for (int i = 0; i < m; i++)
            table[i] = -1;
    }
    static void display() {

        for(int i=0;i<m;i++) {

            if(table[i] != -1)
                System.out.println("Index " + i + " -> " + table[i]);
        }
    }

    static void insert() {

        int key;

        System.out.print("Enter barcode: ");
        key = sc.nextInt();

        int k = key % m;

        if (table[k] == -1) {
            table[k] = key;
            System.out.println("Inserted");
        }
        else
            System.out.println("Collision Occurred");
    }

    static void search() {

        int key;

        System.out.print("Enter barcode: ");
        key = sc.nextInt();

        int k = key % m;

        if (table[k] == key)
            System.out.println("Product Found");
        else
            System.out.println("Product Not Found");
    }
}