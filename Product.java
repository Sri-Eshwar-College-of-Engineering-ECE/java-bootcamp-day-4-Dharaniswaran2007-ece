import java.util.Scanner;

public class Product {

    int productId;
    String productName;
    static int totalProducts = 0;

    Product() {
        totalProducts++;
    }

    void display() {
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + productName);
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Product product1 = new Product();
        Product product2 = new Product();

        System.out.println("Enter details of Product 1:");
        System.out.print("Enter Product ID: ");
        product1.productId = scanner.nextInt();
        System.out.print("Enter Product Name: ");
        product1.productName = scanner.next();

        System.out.println("\nEnter details of Product 2:");
        System.out.print("Enter Product ID: ");
        product2.productId = scanner.nextInt();
        System.out.print("Enter Product Name: ");
        product2.productName = scanner.next();

        System.out.println("\nProduct 1 Details:");
        product1.display();

        System.out.println("\nProduct 2 Details:");
        product2.display();

        System.out.println("\nTotal Products Created: " + totalProducts);

        scanner.close();
    }
}