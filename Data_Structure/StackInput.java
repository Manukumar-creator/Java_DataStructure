package Data_Structure;
import java.util.Scanner;

public class StackInput {
    private int arr[];
    private int top;
    private int capacity;

    // ✅ Constructor name must match class name
    StackInput(int size) {
        arr = new int[size];
        capacity = size;
        top = -1;
    }

    // Push method
    public void push(int x) {
        if (isFull()) {
            System.out.println("❌ Stack Overflow! Cannot insert " + x);
            return;
        }
        arr[++top] = x;
        System.out.println("✅ Inserted: " + x);
    }

    // Pop method
    public int pop() {
        if (isEmpty()) {
            System.out.println("❌ Stack Underflow! Stack is Empty.");
            return -1;
        }
        return arr[top--];
    }

    // Peek method
    public int peek() {
        if (isEmpty()) {
            System.out.println("❌ Stack is Empty!");
            return -1;
        }
        return arr[top];
    }

    // Check if empty
    public boolean isEmpty() {
        return top == -1;
    }

    // Check if full
    public boolean isFull() {
        return top == capacity - 1;
    }

    // Print stack
    public void printStack() {
        if (isEmpty()) {
            System.out.println("❌ Stack is Empty!");
            return;
        }
        System.out.print("📦 Stack elements: ");
        for (int i = 0; i <= top; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    // Main method with user input
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter stack size: ");
        int size = sc.nextInt();

        // ✅ Create stack object properly
        StackInput stack = new StackInput(size);

        while (true) {
            System.out.println("\nChoose operation: ");
            System.out.println("1. Push");
            System.out.println("2. Pop");
            System.out.println("3. Peek");
            System.out.println("4. Print Stack");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter value to push: ");
                    int value = sc.nextInt();
                    stack.push(value);
                    break;
                case 2:
                    int popped = stack.pop();
                    if (popped != -1) {
                        System.out.println("✅ Popped: " + popped);
                    }
                    break;
                case 3:
                    int topValue = stack.peek();
                    if (topValue != -1) {
                        System.out.println("🔝 Top element is: " + topValue);
                    }
                    break;
                case 4:
                    stack.printStack();
                    break;
                case 5:
                    System.out.println("👋 Exiting...");
                    sc.close();
                    System.exit(0);
                default:
                    System.out.println("⚠️ Invalid choice! Try again.");
            }
        }
    }
}
