import java.util.Scanner;

public class p2_queue_using_array {
    int size;
    int[] arr;
    int front, rear;

    // Constructor to initialize queue
    p2_queue_using_array (int size) {
        this.size = size;
        arr = new int[size];
        front = -1;
        rear = -1;
    }

    // Enqueue operation (insert element into queue)
    void enqueue(int x) {
        if (rear == size - 1) {
            System.out.println("Queue is Full (Overflow)");
            return;
        }
        if (front == -1) front = 0; // First element
        rear++;
        arr[rear] = x;
        System.out.println(x + " enqueued to queue");
    }

    // Dequeue operation (remove element from queue)
    int dequeue() {
        if (front == -1 || front > rear) {
            System.out.println("Queue is Empty (Underflow)");
            return -1;
        }
        int x = arr[front];
        front++;
        return x;
    }

    // Peek operation (view front element)
    int peek() {
        if (front == -1 || front > rear) {
            System.out.println("Queue is Empty");
            return -1;
        }
        return arr[front];
    }

    // Check if queue is empty
    boolean isEmpty() {
        return (front == -1 || front > rear);
    }

    // Display queue elements
    void display() {
        if (isEmpty()) {
            System.out.println("Queue is Empty");
            return;
        }
        System.out.print("Queue Elements: ");
        for (int i = front; i <= rear; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    // Main method to test the queue
    public static void main(String[] args) {
        QueueUsingArray q = new QueueUsingArray(5);
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n1. Enqueue");
            System.out.println("2. Dequeue");
            System.out.println("3. Peek");
            System.out.println("4. Display");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter element to enqueue: ");
                    int x = sc.nextInt();
                    q.enqueue(x);
                    break;
                case 2:
                    int removed = q.dequeue();
                    if (removed != -1)
                        System.out.println("Dequeued element: " + removed);
                    break;
                case 3:
                    int front = q.peek();
                    if (front != -1)
                        System.out.println("Front element: " + front);
                    break;
                case 4:
                    q.display();
                    break;
                case 5:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);
        sc.close();
    }
}
