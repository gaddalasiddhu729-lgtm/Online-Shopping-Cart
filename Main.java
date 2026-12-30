import java.util.*;

class Product {
    int id;
    String name;
    double price;

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    void display() {
        System.out.printf("%d\t%-15s\tRs.%.2f%n",
                id, name, price);
    }
}

public class Main {

    static HashMap<Integer, Product> products = new HashMap<>();
    static HashMap<Integer, Integer> cart = new HashMap<>();
    static Scanner sc = new Scanner(System.in);

    static void addProducts() {
        products.put(101, new Product(101, "Laptop", 45000));
        products.put(102, new Product(102, "Mouse", 500));
        products.put(103, new Product(103, "Keyboard", 1200));
        products.put(104, new Product(104, "Headphones", 1500));
        products.put(105, new Product(105, "Mobile", 15000));
    }

    static void viewProducts() {
        System.out.println("\nID\tProduct\t\tPrice");

        TreeMap<Integer, Product> sorted =
                new TreeMap<>(products);

        for (Product p : sorted.values()) {
            p.display();
        }
    }

    static void addNewProduct() {
        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();

        if (products.containsKey(id)) {
            System.out.println("Product ID already exists!");
            return;
        }

        sc.nextLine();

        System.out.print("Enter Product Name: ");
        String name = sc.nextLine();

        if (name.trim().isEmpty()) {
            System.out.println("Product name cannot be empty!");
            return;
        }

        System.out.print("Enter Product Price: ");
        double price = sc.nextDouble();

        if (price <= 0) {
            System.out.println("Invalid price!");
            return;
        }

        products.put(id, new Product(id, name, price));
        System.out.println("New product added successfully!");
    }

    static void addToCart() {
        viewProducts();

        System.out.print("\nEnter Product ID: ");
        int id = sc.nextInt();

        if (products.containsKey(id)) {
            System.out.print("Enter Quantity: ");
            int quantity = sc.nextInt();

            if (quantity > 0) {
                int oldQuantity = cart.getOrDefault(id, 0);
                cart.put(id, oldQuantity + quantity);
                System.out.println("Product added successfully!");
            } else {
                System.out.println("Invalid quantity!");
            }
        } else {
            System.out.println("Product not found!");
        }
    }

    static void searchProduct() {
        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();

        Product p = products.get(id);

        if (p != null) {
            System.out.println("\nProduct Found:");
            p.display();
        } else {
            System.out.println("Product not found!");
        }
    }

    static void updateQuantity() {
        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();

        if (cart.containsKey(id)) {
            System.out.print("Enter New Quantity: ");
            int quantity = sc.nextInt();

            if (quantity > 0) {
                cart.put(id, quantity);
                System.out.println("Quantity updated!");
            } else {
                cart.remove(id);
                System.out.println("Product removed from cart!");
            }
        } else {
            System.out.println("Product is not in cart!");
        }
    }

    static void removeProduct() {
        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();

        if (cart.containsKey(id)) {
            cart.remove(id);
            System.out.println("Product removed successfully!");
        } else {
            System.out.println("Product not found in cart!");
        }
    }

    static void viewCart() {
        if (cart.isEmpty()) {
            System.out.println("\nYour cart is empty!");
            return;
        }

        double total = 0;

        System.out.println("\nID\tProduct\t\tQty\tAmount");

        TreeMap<Integer, Integer> sortedCart =
                new TreeMap<>(cart);

        for (Map.Entry<Integer, Integer> entry :
                sortedCart.entrySet()) {

            Product p = products.get(entry.getKey());
            int quantity = entry.getValue();
            double amount = p.price * quantity;

            System.out.printf("%d\t%-15s\t%d\tRs.%.2f%n",
                    p.id, p.name, quantity, amount);

            total += amount;
        }

        System.out.println("------------------------------------");
        System.out.printf("Total Amount: Rs.%.2f%n", total);
    }

    public static void main(String[] args) {

        addProducts();

        int choice = 0;

        do {
            System.out.println("\n===== ONLINE SHOPPING CART =====");
            System.out.println("1. View Products");
            System.out.println("2. Add Product to Cart");
            System.out.println("3. Search Product");
            System.out.println("4. Update Quantity");
            System.out.println("5. Remove Product");
            System.out.println("6. View Cart");
            System.out.println("7. Add New Product");
            System.out.println("8. Exit");

            System.out.print("\nEnter your choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Please enter a valid number!");
                sc.next();
                continue;
            }

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    viewProducts();
                    break;
                case 2:
                    addToCart();
                    break;
                case 3:
                    searchProduct();
                    break;
                case 4:
                    updateQuantity();
                    break;
                case 5:
                    removeProduct();
                    break;
                case 6:
                    viewCart();
                    break;
                case 7:
                    addNewProduct();
                    break;
                case 8:
                    System.out.println("Thank you for shopping!");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 8);

        sc.close();
    }
}
