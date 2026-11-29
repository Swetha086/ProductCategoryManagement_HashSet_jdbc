
import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ProductDAO dao = new ProductDAO();

        ArrayList<Product> products = dao.getAllProducts();

        HashSet<String> categories = new HashSet<>();

        for (Product p : products) {
            categories.add(p.getCategory());
        }

        int choice;

        do {
            System.out.println("\n===== PRODUCT CATEGORY MANAGEMENT =====");
            System.out.println("1. Display All Products");
            System.out.println("2. Display Unique Categories");
            System.out.println("3. Search Category");
            System.out.println("4. Add New Category");
            System.out.println("5. Remove Category");
            System.out.println("6. Display Total Unique Categories");
            System.out.println("7. Add New Product to Database");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.println("\nAll Products:");

                    for (Product p : products) {
                        p.displayDetails();
                    }
                    break;

                case 2:
                    System.out.println("\nUnique Categories:");

                    for (String category : categories) {
                        System.out.println(category);
                    }
                    break;

                case 3:
                    System.out.print("Enter category to search: ");
                    String searchCategory = sc.nextLine();

                    if (categories.contains(searchCategory)) {
                        System.out.println("Category exists.");
                    } else {
                        System.out.println("Category does not exist.");
                    }
                    break;

                case 4:
                    System.out.print("Enter new category: ");
                    String newCategory = sc.nextLine().trim();

                    if (newCategory.isEmpty()) {
                        System.out.println("Category cannot be empty.");
                    } else if (categories.add(newCategory)) {
                        System.out.println("Category added successfully.");
                    } else {
                        System.out.println("Category already exists.");
                    }
                    break;

                case 5:
                    System.out.print("Enter category to remove: ");
                    String removeCategory = sc.nextLine();

                    if (categories.remove(removeCategory)) {
                        System.out.println("Category removed successfully.");
                    } else {
                        System.out.println("Category not found.");
                    }
                    break;

                case 6:
                    System.out.println(
                        "Total Unique Categories: " + categories.size()
                    );
                    break;

                case 7:
                    System.out.print("Enter Product ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Product Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Category: ");
                    String category = sc.nextLine().trim();

                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();
                    sc.nextLine();

                    if (category.isEmpty() || price < 0) {
                        System.out.println("Invalid category or price.");
                        break;
                    }

                    Product p = new Product(id, name, category, price);

                    if (dao.insertProduct(p)) {
                        products.add(p);
                        categories.add(category);

                        System.out.println("Product inserted successfully.");
                        System.out.println("Category added to HashSet if new.");
                    } else {
                        System.out.println("Product insertion failed.");
                    }
                    break;

                case 8:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 8);

        sc.close();
    }
}
