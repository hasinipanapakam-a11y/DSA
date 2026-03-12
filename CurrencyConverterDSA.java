package DSA;
import java.util.*;

// Linked List Node for History
class HistoryNode {
    String data;
    HistoryNode next;

    public HistoryNode(String data) {
        this.data = data;
        this.next = null;
    }
}
public class CurrencyConverterDSA {
    // HashMap for currency rates
    private static Map<String, Double> rates = new HashMap<>();

    // Linked List for history
    private static HistoryNode head = null;

    // Stack for undo
    private static Stack<String> undoStack = new Stack<>();

    static {
        rates.put("USD", 1.0);
        rates.put("INR", 83.0);
        rates.put("EUR", 0.92);
        rates.put("GBP", 0.78);
        rates.put("JPY", 150.5);
    }

    // Currency Conversion
    public static void convert(double amount, String from, String to) {

        if (!rates.containsKey(from) || !rates.containsKey(to)) {
            System.out.println("Invalid currency code.");
            return;
        }

        double result = (amount / rates.get(from)) * rates.get(to);

        String record = String.format("%.2f %s = %.2f %s", amount, from, result, to);

        System.out.println("\n>>> " + record);

        // Add to Linked List history
        HistoryNode newNode = new HistoryNode(record);
        newNode.next = head;
        head = newNode;

        // Push to stack
        undoStack.push(record);
    }

    // Show conversion history
    public static void showHistory() {

        System.out.println("\n--- Conversion History ---");

        HistoryNode current = head;

        if (current == null) {
            System.out.println("History is empty.");
        }

        while (current != null) {
            System.out.println("-> " + current.data);
            current = current.next;
        }
    }

    // Calculator Feature
    public static void calculator(Scanner sc) {

        System.out.println("\n--- Calculator ---");

        System.out.print("Enter first number: ");
        double a = sc.nextDouble();

        System.out.print("Enter operator (+ - * /): ");
        char op = sc.next().charAt(0);

        System.out.print("Enter second number: ");
        double b = sc.nextDouble();

        double result = 0;

        switch (op) {

            case '+':
                result = a + b;
                break;

            case '-':
                result = a - b;
                break;

            case '*':
                result = a * b;
                break;

            case '/':
                if (b != 0)
                    result = a / b;
                else {
                    System.out.println("Cannot divide by zero.");
                    return;
                }
                break;

            default:
                System.out.println("Invalid operator.");
                return;
        }

        System.out.println("Result: " + result);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to Currency Converter + Calculator");

        while (true) {

            System.out.println("\n1. Convert Currency");
            System.out.println("2. View History");
            System.out.println("3. Calculator");
            System.out.println("4. Exit");

            System.out.print("Choice: ");

            int choice = sc.nextInt();

            if (choice == 1) {

                System.out.print("Enter Amount: ");
                double amt = sc.nextDouble();

                System.out.print("From Currency (USD, INR, EUR, GBP, JPY): ");
                String from = sc.next().toUpperCase();

                System.out.print("To Currency: ");
                String to = sc.next().toUpperCase();

                convert(amt, from, to);
            }

            else if (choice == 2) {
                showHistory();
            }

            else if (choice == 3) {
                calculator(sc);
            }

            else if (choice == 4) {
                System.out.println("Goodbye!");
                break;
            }

            else {
                System.out.println("Invalid choice.");
            }
        }

        sc.close();
    }
}


