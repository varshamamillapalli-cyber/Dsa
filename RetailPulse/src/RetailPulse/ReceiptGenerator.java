package RetailPulse;

public class ReceiptGenerator {

    static void printReceipt(String product,int qty,int price) {

        int total = qty * price;

        System.out.println("----- RECEIPT -----");
        System.out.println("Product : " + product);
        System.out.println("Quantity: " + qty);
        System.out.println("Price   : " + price);
        System.out.println("Total   : " + total);
        System.out.println("None");
    }
}