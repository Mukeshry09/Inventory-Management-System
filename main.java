import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int productId = 101;
        String productName = "Laptop";
        int quantity = 10;

        while (true) {
            System.out.println("\n--- Inventory Management System ---");
            System.out.println("1. View Product");
            System.out.println("2. Add Stock");
            System.out.println("3. Remove Stock");
            System.out.println("4. Check Quantity");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Product ID: " + productId);
                    System.out.println("Product Name: " + productName);
                    System.out.println("Quantity: " + quantity);
                    break;

                case 2:
                    System.out.print("Enter stock to add: ");
                    int add = sc.nextInt();
                    quantity = quantity + add;
                    System.out.println("Stock Added Successfully");
                    break;

                case 3:
                    System.out.print("Enter stock to remove: ");
                    int remove = sc.nextInt();

                    if (remove <= quantity) {
                        quantity = quantity - remove;
                        System.out.println("Stock Removed Successfully");
                    } else {
                        System.out.println("Not Enough Stock");
                    }
                    break;

                case 4:
                    System.out.println("Available Quantity: " + quantity);
                    break;

                case 5:
                    System.out.println("Thank You");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}