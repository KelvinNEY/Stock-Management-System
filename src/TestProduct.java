import java.util.Scanner;

public class TestProduct {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // User Info
        UserInfo user = new UserInfo();
        user.inputName(sc);

        System.out.println("\nUser: " + user.getName());
        System.out.println("ID  : " + user.getUserID());

        // Stock system
        int max = StockManagement.getMaxProducts(sc);
        Product[] products = new Product[max];

        int[] count = {0}; // trick to pass by reference

        int choice;

        do {
            choice = StockManagement.menu(sc);

            if (choice == 1) {
                StockManagement.displayProducts(products, count[0]);
            } else if (choice == 2) {
                StockManagement.addProduct(products, count, sc);
            } else {
                StockManagement.execute(choice, products, count[0], sc);
            }

        } while (choice != 0);

        sc.close();
    }
}
