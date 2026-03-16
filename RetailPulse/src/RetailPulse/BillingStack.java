package RetailPulse;
import java.util.Scanner;

public class BillingStack {

    static int stack[] = new int[10];
    static int top = -1;

    static void push(int bill) {

        if (top == 9)
            System.out.println("Stack Overflow");

        else {
            top++;
            stack[top] = bill;
        }
    }

    static void pop() {

        if (top == -1)
            System.out.println("Nothing to undo");

        else {
            System.out.println("Last Bill Cancelled: " + stack[top]);
            top--;
        }
    }

    static void display() {

        if (top == -1)
            System.out.println("No Bills");

        else {

            System.out.println("Bill History");

            for (int i = top; i >= 0; i--) {
                System.out.println(stack[i]);
            }
        }
    }
}