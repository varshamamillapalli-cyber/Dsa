package RetailPulse;
import java.util.Scanner;

public class RetailpulseMain {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        BarcodeHash.initialize();

        int role;

        while(true) {
            role = LoginSystem.login();

            if(role == 0) {
                System.out.println("Invalid Login. Try again.");
                continue;
            }

            int ch;

            do {

                System.out.println("===== RETAIL PULSE SYSTEM =====");
                System.out.println("1. Add Product");
                System.out.println("2. Display Products");
                System.out.println("3. Search Product");

                System.out.println("4. Add Customer to Queue");
                System.out.println("5. Serve Customer");

                System.out.println("6. Add Bill (Stack)");
                System.out.println("7. Undo Bill");

                System.out.println("8. Discount Module");
                System.out.println("9. Tax Calculator");
                System.out.println("10. Total Bill Calculator");
                System.out.println("11. Final Bill (Discount + Tax)");
                System.out.println("12. Generate Receipt");

                System.out.println("13. Daily Sales Report");
                System.out.println("14. Sort Sales Data");
                System.out.println("15. Barcode Hashing");

                System.out.println("16. Logout");

                System.out.print("Enter choice: ");
                ch = sc.nextInt();

                switch(ch) {

                    case 1:
                        if(role == 1)
                            ProductModule.addProduct();
                        else
                            System.out.println("Access Denied! Only Admin can add products.");
                        break;

                    case 2:
                        ProductModule.display();
                        break;

                    case 3:
                        ProductModule.search();
                        break;

                    case 4:
                        System.out.print("Enter Customer ID: ");
                        int c = sc.nextInt();
                        CustomerQueue.enqueue(c);
                        break;

                    case 5:
                        CustomerQueue.dequeue();
                        break;

                    case 6:
                        System.out.print("Enter Bill Amount: ");
                        int b = sc.nextInt();
                        BillingStack.push(b);
                        break;

                    case 7:
                        BillingStack.pop();
                        break;

                    case 8:
                        DiscountModule.applyDiscount();
                        break;

                    case 9:
                        TaxCalculator.calculateTax();
                        break;

                    case 10:
                        TotalBillCalculator.inputItems();
                        TotalBillCalculator.calculateBill();
                        break;

                    case 11:
                        FinalBillCalculator.calculateFinalBill();
                        break;

                    case 12:
                        System.out.print("Enter Product Name: ");
                        String p = sc.next();

                        System.out.print("Enter Quantity: ");
                        int q = sc.nextInt();

                        System.out.print("Enter Price: ");
                        int pr = sc.nextInt();

                        ReceiptGenerator.printReceipt(p, q, pr);
                        break;

                    case 13:
                        if(role == 1){
                            DailySalesReport.inputSales();
                            DailySalesReport.totalSales();
                        }
                        else{
                            System.out.println("Access Denied! Only Admin can view sales report.");
                        }
                        break;

                    case 14:
                    	 if(role == 1){
                        System.out.println("Enter number of sales values:");
                        int n = sc.nextInt();

                        int arr[] = new int[n];

                        for(int i=0;i<n;i++){
                            System.out.print("Enter value: ");
                            arr[i] = sc.nextInt();
                        }

                        SalesSort.insertionSort(arr,n);
                        SalesSort.display(arr,n);}
                    	 else {
                    		 System.out.println("Access Denied! Only Admin can view sort sales data.");
                         }
                        break;

                    case 15:
                    	if(role == 1){
                        BarcodeHash.insert();
                        BarcodeHash.display();
                        }
                    	else {
                    		System.out.println("only admin can able to acess this");
                    	}
                        break;

                    case 16:
                        System.out.println("Logging out...");
                        break;

                    default:
                        System.out.println("Invalid Choice");
                }

            } while(ch != 16); 
        }
    }
}