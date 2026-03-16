package RetailPulse;
import java.util.Scanner;

public class CustomerQueue {

    static int queue[] = new int[10];
    static int front = -1;
    static int rear = -1;

    static void enqueue(int x) {

        if (rear == 9)
            System.out.println("Queue Full");

        else {

            if (front == -1)
                front = 0;

            rear++;
            queue[rear] = x;

            System.out.println("Customer Added");
        }
    }

    static void dequeue() {

        if (front == -1 || front > rear)
            System.out.println("Queue Empty");

        else {

            System.out.println("Serving Customer: " + queue[front]);
            front++;
        }
    }

    static void display() {

        if (front == -1 || front > rear)
            System.out.println("Queue Empty");

        else {

            for (int i = front; i <= rear; i++)
                System.out.println(queue[i]);
        }
    }
}