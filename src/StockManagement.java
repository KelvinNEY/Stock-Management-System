import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class StockManagement {

    // Helper method for integer input
    public static int readInt(Scanner sc, String message) {
        while (true) {
            try {
                System.out.print(message);
                int value = Integer.parseInt(sc.nextLine());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter an integer.");
            }
        }
    }

    // Helper method for double input
    public static double readDouble(Scanner sc, String message) {
        while (true) {
            try {
                System.out.print(message);
                double value = Double.parseDouble(sc.nextLine());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }

    // 1. Get maximum number of products
    public static int getMaxProducts(Scanner sc) {
        int max;
        do {
            max = readInt(sc, "Enter number of products to store: ");
            if (max <= 0) {
                System.out.println("Number must be greater than 0.");
            }
        } while (max <= 0);

        return max;
    }

    // 2. Display menu
    public static int menu(Scanner sc) {
        int choice;
        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. View products");
            System.out.println("2. Add stock");
            System.out.println("3. Deduct stock");
            System.out.println("4. Discontinue product");
            System.out.println("0. Exit");

            choice = readInt(sc, "Please enter a menu option:  ");

            if (choice < 0 || choice > 4) {
                System.out.println("Invalid menu choice. Enter 0 to 4 only.");
            }
        } while (choice < 0 || choice > 4);

        return choice;
    }

    // 3. Display products & select index
    public static int selectProduct(Product[] products, int count, Scanner sc) {

        if (count == 0) {
            System.out.println("No products available.");
            return -1;
        }

        for (int i = 0; i < count; i++) {
            System.out.println(i + " - " + products[i].getName());
        }

        int choice;
        do {
            choice = readInt(sc, "Select product index: ");
            if (choice < 0 || choice >= count) {
                System.out.println("Invalid product index.");
            }
        } while (choice < 0 || choice >= count);

        return choice;
    }

    // Find existing product by item number
    public static int findProductByItemNumber(Product[] products, int count, String itemNumber) {
        for (int i = 0; i < count; i++) {
            if (products[i].getItemNumber().equalsIgnoreCase(itemNumber)) {
                return i;
            }
        }
        return -1;
    }

    // 4. Add product
    public static void addProduct(Product[] products, int[] count, Scanner sc) {

        if (count[0] >= products.length) {
            System.out.println("Product list full!");
            return;
        }

        int type;
        do {
            System.out.println("1. Refrigerator");
            System.out.println("2. TV");
            System.out.println("3. Washing Machine");
            type = readInt(sc, "Enter choice: ");

            if (type < 1 || type > 3) {
                System.out.println("Invalid input.");
            }
        } while (type < 1 || type > 3);

        Product newProduct;

        if (type == 1) {
            newProduct = createRefrigerator(sc);
        } else if (type == 2) {
            newProduct = createTV(sc);
        } else {
            newProduct = createWashingMachine(sc);
        }

        int existingIndex = findProductByItemNumber(products, count[0], newProduct.getItemNumber());

        if (existingIndex != -1) {
            int totalQty = products[existingIndex].getQuantity() + newProduct.getQuantity();
            products[existingIndex].setQuantity(totalQty);
            System.out.println("Same product found. Quantity combined successfully!");
        } else {
            products[count[0]] = newProduct;
            count[0]++;
            System.out.println("Product added successfully!");
        }
    }

    public static Product createRefrigerator(Scanner sc) {
        System.out.print("Enter brand name: ");
        String name = sc.nextLine();

        System.out.println("Choose door design (1-3):");
        System.out.println("1. Single Door");
        System.out.println("2. Double Door");
        System.out.println("3. Side-by-Side");

        int doorChoice;
        do {
            doorChoice = readInt(sc, "Enter choice: ");
            if (doorChoice < 1 || doorChoice > 3) {
                System.out.println("Invalid choice.");
            }
        } while (doorChoice < 1 || doorChoice > 3);

        String door = (doorChoice == 1) ? "Single Door" :
                      (doorChoice == 2) ? "Double Door" : "Side-by-Side";

        System.out.print("Enter color: ");
        String color = sc.nextLine();

        System.out.println("Choose capacity (1-3):");
        System.out.println("1. 200 L");
        System.out.println("2. 300 L");
        System.out.println("3. 450 L");

        int capChoice;
        do {
            capChoice = readInt(sc, "Enter choice: ");
            if (capChoice < 1 || capChoice > 3) {
                System.out.println("Invalid choice.");
            }
        } while (capChoice < 1 || capChoice > 3);

        int capacity = (capChoice == 1) ? 200 :
                       (capChoice == 2) ? 300 : 450;

        int qty;
        do {
            qty = readInt(sc, "Enter quantity: ");
            if (qty < 0) {
                System.out.println("Quantity cannot be negative.");
            }
        } while (qty < 0);

        double price;
        do {
            price = readDouble(sc, "Enter price: ");
            if (price < 0) {
                System.out.println("Price cannot be negative.");
            }
        } while (price < 0);

        System.out.print("Enter item number: ");
        String item = sc.nextLine();

        return new Refrigerator(item, name, qty, price, door, color, capacity);
    }

    public static Product createTV(Scanner sc) {
        System.out.print("Enter brand name: ");
        String name = sc.nextLine();

        System.out.println("Choose screen type (1-3):");
        System.out.println("1. LED");
        System.out.println("2. OLED");
        System.out.println("3. QLED");

        int screenChoice;
        do {
            screenChoice = readInt(sc, "Enter choice: ");
            if (screenChoice < 1 || screenChoice > 3) {
                System.out.println("Invalid choice.");
            }
        } while (screenChoice < 1 || screenChoice > 3);

        String screen = (screenChoice == 1) ? "LED" :
                        (screenChoice == 2) ? "OLED" : "QLED";

        System.out.println("Choose resolution (1-3):");
        System.out.println("1. HD");
        System.out.println("2. Full HD");
        System.out.println("3. 4K");

        int resChoice;
        do {
            resChoice = readInt(sc, "Enter choice: ");
            if (resChoice < 1 || resChoice > 3) {
                System.out.println("Invalid choice.");
            }
        } while (resChoice < 1 || resChoice > 3);

        String resolution = (resChoice == 1) ? "HD" :
                            (resChoice == 2) ? "Full HD" : "4K";

        double size;
        do {
            size = readDouble(sc, "Enter display size (inches): ");
            if (size < 0) {
                System.out.println("Display size cannot be negative.");
            }
        } while (size < 0);

        int qty;
        do {
            qty = readInt(sc, "Enter quantity: ");
            if (qty < 0) {
                System.out.println("Quantity cannot be negative.");
            }
        } while (qty < 0);

        double price;
        do {
            price = readDouble(sc, "Enter price: ");
            if (price < 0) {
                System.out.println("Price cannot be negative.");
            }
        } while (price < 0);

        System.out.print("Enter item number: ");
        String item = sc.nextLine();

        return new TV(item, name, qty, price, screen, resolution, size);
    }

    public static Product createWashingMachine(Scanner sc) {
        System.out.print("Enter brand name: ");
        String name = sc.nextLine();

        System.out.println("Choose washer type (1-2):");
        System.out.println("1. Front Load");
        System.out.println("2. Top Load");

        int typeChoice;
        do {
            typeChoice = readInt(sc, "Enter choice: ");
            if (typeChoice < 1 || typeChoice > 2) {
                System.out.println("Invalid choice.");
            }
        } while (typeChoice < 1 || typeChoice > 2);

        String washerType = (typeChoice == 1) ? "Front Load" : "Top Load";

        System.out.println("Choose load capacity (1-3):");
        System.out.println("1. 7 kg");
        System.out.println("2. 9 kg");
        System.out.println("3. 12 kg");

        int capChoice;
        do {
            capChoice = readInt(sc, "Enter choice: ");
            if (capChoice < 1 || capChoice > 3) {
                System.out.println("Invalid choice.");
            }
        } while (capChoice < 1 || capChoice > 3);

        double loadCapacity = (capChoice == 1) ? 7.0 :
                              (capChoice == 2) ? 9.0 : 12.0;

        int qty;
        do {
            qty = readInt(sc, "Enter quantity: ");
            if (qty < 0) {
                System.out.println("Quantity cannot be negative.");
            }
        } while (qty < 0);

        double price;
        do {
            price = readDouble(sc, "Enter price: ");
            if (price < 0) {
                System.out.println("Price cannot be negative.");
            }
        } while (price < 0);

        System.out.print("Enter item number: ");
        String item = sc.nextLine();

        return new WashingMachine(item, name, qty, price, loadCapacity, washerType);
    }

    public static void displayProducts(Product[] products, int count) {

        if (count == 0) {
            System.out.println("No products available.");
            return;
        }

        for (int i = 0; i < count; i++) {
            System.out.println("\nProduct Index: " + i);
            System.out.println(products[i]);
        }
    }

    public static void discontinueProduct(Product[] products, int count, Scanner sc) {

        if (count == 0) {
            System.out.println("No products available.");
            return;
        }

        for (int i = 0; i < count; i++) {
            System.out.println(i + " - " + products[i].getName() +
                    " (" + (products[i].isActive() ? "Active" : "Discontinued") + ")");
        }

        int index;
        do {
            index = readInt(sc, "Select product index: ");
            if (index < 0 || index >= count) {
                System.out.println("Invalid product index.");
            }
        } while (index < 0 || index >= count);

        if (!products[index].isActive()) {
            System.out.println("Product already discontinued!");
            return;
        }

        products[index].setActive(false);
        System.out.println("Product discontinued successfully!");
    }

    public static void execute(int choice, Product[] products, int count, Scanner sc) {

        int index, qty;

        switch (choice) {

            case 1:
                displayProducts(products, count);
                break;

            case 2:
                index = selectProduct(products, count, sc);
                if (index != -1) {
                    do {
                        qty = readInt(sc, "Enter quantity to add: ");
                        if (qty < 0) {
                            System.out.println("Quantity cannot be negative.");
                        }
                    } while (qty < 0);
                    products[index].addStock(qty);
                }
                break;

            case 3:
                index = selectProduct(products, count, sc);
                if (index != -1) {
                    do {
                        qty = readInt(sc, "Enter quantity to deduct: ");
                        if (qty < 0) {
                            System.out.println("Quantity cannot be negative.");
                        }
                    } while (qty < 0);
                    products[index].deductStock(qty);
                }
                break;

            case 4:
                discontinueProduct(products, count, sc);
                break;

            case 0:
                System.out.println("Exiting... GoodBye!");
                break;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        UserInfo user = new UserInfo();

        System.out.println("======================================");
        System.out.println("Welcome to the SMS");
        System.out.println("Group Members:");
        System.out.println("1. Member Leong Shun Cheng");
        System.out.println("2. Member Ng Eng Yi");
        System.out.println("3. Member Tan Chu Lim");
        System.out.println("4. Member Teoh Zi Yan");
        System.out.println("======================================");

        user.inputName(sc);

        int addChoice;
        do {
            addChoice = readInt(sc, "Enter 1 to add product(s) or 0 to exit: ");
            if (addChoice != 0 && addChoice != 1) {
                System.out.println("Invalid input. Enter 1 or 0 only.");
            }
        } while (addChoice != 0 && addChoice != 1);

        if (addChoice == 0) {
            System.out.println("Generated User ID: " + user.getUserID());
            System.out.println("User Name: " + user.getName());
            System.out.println("Thank you for using the system.");
            sc.close();
            return;
        }

        int maxProducts = getMaxProducts(sc);
        Product[] products = new Product[maxProducts];
        int[] count = {0};

        int numToAdd;
        do {
            numToAdd = readInt(sc, "How many products would you like to add? ");
            if (numToAdd <= 0) {
                System.out.println("Please enter a number greater than 0.");
            }
        } while (numToAdd <= 0);

        for (int i = 0; i < numToAdd && count[0] < products.length; i++) {
            System.out.println("\nAdd Product " + (i + 1));
            addProduct(products, count, sc);
        }

        int choice;
        do {
            choice = menu(sc);
            execute(choice, products, count[0], sc);
        } while (choice != 0);

        System.out.println("User ID: " + user.getUserID());
        System.out.println("User Name: " + user.getName());

        sc.close();
    }
}