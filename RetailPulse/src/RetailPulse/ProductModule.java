package RetailPulse;
import java.util.Scanner;

class Product {
    int barcode;
    String name;
    int price;
    int stock;
}

public class ProductModule {

    static Product p[] = new Product[20];
    static int count = 0;
    static Scanner sc = new Scanner(System.in);

    static void addProduct() {

        Product newp = new Product();

        System.out.print("Enter Barcode: ");
        newp.barcode = sc.nextInt();
        for (int i = 0; i < count; i++) {
            if (p[i].barcode == newp.barcode) {
                System.out.println("Barcode already exists!");
                return;
            }
        }

        System.out.print("Enter Product Name: ");
        newp.name = sc.next();

        System.out.print("Enter Price: ");
        newp.price = sc.nextInt();

        System.out.print("Enter Stock: ");
        newp.stock = sc.nextInt();

        p[count] = newp;
        count++;

        System.out.println("Product Added Successfully");
    }
    static void display() {

        for (int i = 0; i < count; i++) {
            System.out.println(p[i].barcode + " " + p[i].name +
                    " " + p[i].price + " Stock:" + p[i].stock);
        }
    }

    static void search() {

        int code;
        System.out.print("Enter barcode: ");
        code = sc.nextInt();

        for (int i = 0; i < count; i++) {

            if (p[i].barcode == code) {

                System.out.println("Product Found");
                System.out.println(p[i].name + " Price:" + p[i].price);
                return;
            }
        }

        System.out.println("Product Not Found");
    }
}

