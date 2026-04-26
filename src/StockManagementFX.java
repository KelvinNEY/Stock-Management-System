import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

public class StockManagementFX extends Application {

    private Product[] products;
    private int count = 0;

    private TextArea displayArea;
    private Label userInfoLabel;

    private UserInfo user = new UserInfo();

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Stock Management System");

        // Ask user name first
        if (!getUserName()) {
            System.exit(0);
        }

        // Ask whether user wants to add product or exit
        if (!askStartChoice()) {
            showInfo("Generated User ID: " + user.getUserID() +
                    "\nUser Name: " + user.getName() +
                    "\nThank you for using the system.");
            System.exit(0);
        }

        // Ask max products
        int maxProducts = askMaxProducts();
        if (maxProducts <= 0) {
            System.exit(0);
        }

        products = new Product[maxProducts];

        Label title = new Label("Stock Management System");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        userInfoLabel = new Label(
                "User Name: " + user.getName() + "\n" +
                "User ID: " + user.getUserID()
        );
        userInfoLabel.setStyle("-fx-font-size: 13px; -fx-font-weight: bold;");

        displayArea = new TextArea();
        displayArea.setEditable(false);
        displayArea.setPrefHeight(400);
        displayArea.setStyle("-fx-font-family: 'Consolas'; -fx-font-size: 13px;");

        Button viewBtn = new Button("View Products");
        Button addBtn = new Button("Add Product");
        Button addStockBtn = new Button("Add Stock");
        Button deductBtn = new Button("Deduct Stock");
        Button discontinueBtn = new Button("Discontinue Product");
        Button exitBtn = new Button("Exit");

        viewBtn.setMaxWidth(Double.MAX_VALUE);
        addBtn.setMaxWidth(Double.MAX_VALUE);
        addStockBtn.setMaxWidth(Double.MAX_VALUE);
        deductBtn.setMaxWidth(Double.MAX_VALUE);
        discontinueBtn.setMaxWidth(Double.MAX_VALUE);
        exitBtn.setMaxWidth(Double.MAX_VALUE);

        viewBtn.setOnAction(e -> viewProducts());
        addBtn.setOnAction(e -> showAddProductDialog());
        addStockBtn.setOnAction(e -> addStock());
        deductBtn.setOnAction(e -> deductStock());
        discontinueBtn.setOnAction(e -> discontinueProduct());
        exitBtn.setOnAction(e -> {
            showInfo("User ID: " + user.getUserID() +
                    "\nUser Name: " + user.getName() +
                    "\nExiting... Goodbye!");
            System.exit(0);
        });

        VBox buttonBox = new VBox(10, viewBtn, addBtn, addStockBtn, deductBtn, discontinueBtn, exitBtn);
        buttonBox.setPadding(new Insets(10));
        buttonBox.setPrefWidth(180);

        VBox centerBox = new VBox(10, title, userInfoLabel, displayArea);
        centerBox.setPadding(new Insets(10));

        BorderPane root = new BorderPane();
        root.setLeft(buttonBox);
        root.setCenter(centerBox);

        Scene scene = new Scene(root, 950, 580);
        primaryStage.setScene(scene);
        primaryStage.show();

        showWelcomeMessage();
    }

    private boolean getUserName() {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("User Information");
        dialog.setHeaderText("Welcome to the SMS");
        dialog.setContentText("Enter your full name:");

        Optional<String> result = dialog.showAndWait();

        if (result.isPresent() && !result.get().trim().isEmpty()) {
            // This assumes your UserInfo class has setName()
            user.inputName(result.get().trim());
            return true;
        }

        showError("Name cannot be empty.");
        return false;
    }

    private boolean askStartChoice() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Start");
        alert.setHeaderText("Do you want to add product(s)?");
        alert.setContentText("Press OK to continue or Cancel to exit.");

        Optional<ButtonType> result = alert.showAndWait();
        return result.isPresent() && result.get() == ButtonType.OK;
    }

    private int askMaxProducts() {
        while (true) {
            TextInputDialog dialog = new TextInputDialog();
            dialog.setTitle("Maximum Products");
            dialog.setHeaderText("Enter number of products to store:");
            Optional<String> result = dialog.showAndWait();

            if (!result.isPresent()) {
                return -1;
            }

            try {
                int max = Integer.parseInt(result.get());
                if (max > 0) {
                    return max;
                } else {
                    showError("Number must be greater than 0.");
                }
            } catch (NumberFormatException e) {
                showError("Please enter a valid integer.");
            }
        }
    }

    private void showWelcomeMessage() {
        String dateTime = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

        displayArea.clear();
        displayArea.appendText("======================================\n");
        displayArea.appendText("Welcome to the SMS\n");
        displayArea.appendText("Current Date and Time: " + dateTime + "\n");
        displayArea.appendText("Group Members:\n");
        displayArea.appendText("1. Member Leong Shun Cheng\n");
        displayArea.appendText("2. Member Ng Eng Yi\n");
        displayArea.appendText("3. Member Tan Chu Lim\n");
        displayArea.appendText("4. Member Teoh Zi Yan\n");
        displayArea.appendText("======================================\n\n");
        displayArea.appendText("User Name: " + user.getName() + "\n");
        displayArea.appendText("Generated User ID: " + user.getUserID() + "\n\n");
        displayArea.appendText("System ready.\n");
    }

    private void viewProducts() {
        displayArea.clear();

        if (count == 0) {
            displayArea.setText("No products available.");
            return;
        }

        for (int i = 0; i < count; i++) {
            displayArea.appendText("Product Index: " + i + "\n");
            displayArea.appendText(products[i].toString());
            displayArea.appendText("\n----------------------------------------\n");
        }
    }

    private void showAddProductDialog() {
        if (count >= products.length) {
            showError("Product list full!");
            return;
        }

        Dialog<Product> dialog = new Dialog<>();
        dialog.setTitle("Add Product");
        dialog.getDialogPane().setPrefSize(600, 470);

        ButtonType addButtonType = new ButtonType("Add", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(addButtonType, ButtonType.CANCEL);

        GridPane grid = new GridPane();
        grid.setHgap(15);
        grid.setVgap(15);
        grid.setPadding(new Insets(20));

        ComboBox<String> typeBox = new ComboBox<>();
        typeBox.getItems().addAll("Refrigerator", "TV", "Washing Machine");
        typeBox.setPrefWidth(200);

        TextField nameField = new TextField();
        TextField itemNumberField = new TextField();
        TextField quantityField = new TextField();
        TextField priceField = new TextField();

        grid.add(new Label("Product Type:"), 0, 0);
        grid.add(typeBox, 1, 0);
        grid.add(new Label("Brand Name:"), 0, 1);
        grid.add(nameField, 1, 1);
        grid.add(new Label("Item Number:"), 0, 2);
        grid.add(itemNumberField, 1, 2);
        grid.add(new Label("Quantity:"), 0, 3);
        grid.add(quantityField, 1, 3);
        grid.add(new Label("Price:"), 0, 4);
        grid.add(priceField, 1, 4);

        ComboBox<String> doorDesignBox = new ComboBox<>();
        doorDesignBox.getItems().addAll("Single Door", "Double Door", "Side-by-Side");

        TextField colorField = new TextField();

        ComboBox<Integer> capacityBox = new ComboBox<>();
        capacityBox.getItems().addAll(200, 300, 450);

        ComboBox<String> screenTypeBox = new ComboBox<>();
        screenTypeBox.getItems().addAll("LED", "OLED", "QLED");

        ComboBox<String> resolutionBox = new ComboBox<>();
        resolutionBox.getItems().addAll("HD", "Full HD", "4K");

        TextField displaySizeField = new TextField();

        ComboBox<Double> loadCapacityBox = new ComboBox<>();
        loadCapacityBox.getItems().addAll(7.0, 9.0, 12.0);

        ComboBox<String> washerTypeBox = new ComboBox<>();
        washerTypeBox.getItems().addAll("Front Load", "Top Load");

        typeBox.setOnAction(e -> {
            grid.getChildren().removeIf(node ->
                    GridPane.getRowIndex(node) != null && GridPane.getRowIndex(node) > 4);

            if ("Refrigerator".equals(typeBox.getValue())) {
                grid.add(new Label("Door Design:"), 0, 5);
                grid.add(doorDesignBox, 1, 5);
                grid.add(new Label("Color:"), 0, 6);
                grid.add(colorField, 1, 6);
                grid.add(new Label("Capacity (L):"), 0, 7);
                grid.add(capacityBox, 1, 7);
            } else if ("TV".equals(typeBox.getValue())) {
                grid.add(new Label("Screen Type:"), 0, 5);
                grid.add(screenTypeBox, 1, 5);
                grid.add(new Label("Resolution:"), 0, 6);
                grid.add(resolutionBox, 1, 6);
                grid.add(new Label("Display Size (inches):"), 0, 7);
                grid.add(displaySizeField, 1, 7);
            } else if ("Washing Machine".equals(typeBox.getValue())) {
                grid.add(new Label("Load Capacity (kg):"), 0, 5);
                grid.add(loadCapacityBox, 1, 5);
                grid.add(new Label("Washer Type:"), 0, 6);
                grid.add(washerTypeBox, 1, 6);
            }
        });

        dialog.getDialogPane().setContent(grid);

        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == addButtonType) {
                try {
                    String type = typeBox.getValue();
                    String name = nameField.getText().trim();
                    String itemNumber = itemNumberField.getText().trim();
                    int quantity = Integer.parseInt(quantityField.getText().trim());
                    double price = Double.parseDouble(priceField.getText().trim());

                    if (type == null || name.isEmpty() || itemNumber.isEmpty()) {
                        showError("Please fill in all required fields.");
                        return null;
                    }

                    if (quantity < 0 || price < 0) {
                        showError("Quantity and price cannot be negative.");
                        return null;
                    }

                    if ("Refrigerator".equals(type)) {
                        if (doorDesignBox.getValue() == null || colorField.getText().trim().isEmpty() || capacityBox.getValue() == null) {
                            showError("Please complete all refrigerator details.");
                            return null;
                        }
                        return new Refrigerator(
                                itemNumber, name, quantity, price,
                                doorDesignBox.getValue(),
                                colorField.getText().trim(),
                                capacityBox.getValue()
                        );
                    } else if ("TV".equals(type)) {
                        if (screenTypeBox.getValue() == null || resolutionBox.getValue() == null || displaySizeField.getText().trim().isEmpty()) {
                            showError("Please complete all TV details.");
                            return null;
                        }
                        double size = Double.parseDouble(displaySizeField.getText().trim());
                        if (size < 0) {
                            showError("Display size cannot be negative.");
                            return null;
                        }
                        return new TV(
                                itemNumber, name, quantity, price,
                                screenTypeBox.getValue(),
                                resolutionBox.getValue(),
                                size
                        );
                    } else if ("Washing Machine".equals(type)) {
                        if (loadCapacityBox.getValue() == null || washerTypeBox.getValue() == null) {
                            showError("Please complete all washing machine details.");
                            return null;
                        }
                        return new WashingMachine(
                                itemNumber, name, quantity, price,
                                loadCapacityBox.getValue(),
                                washerTypeBox.getValue()
                        );
                    } else {
                        showError("Please select a product type.");
                        return null;
                    }

                } catch (NumberFormatException ex) {
                    showError("Invalid numeric input.");
                    return null;
                } catch (Exception ex) {
                    showError("Invalid input: " + ex.getMessage());
                    return null;
                }
            }
            return null;
        });

        dialog.showAndWait().ifPresent(product -> {
            int existingIndex = findProductByItemNumber(product.getItemNumber());

            if (existingIndex != -1) {
                int totalQty = products[existingIndex].getQuantity() + product.getQuantity();
                products[existingIndex].setQuantity(totalQty);
                showInfo("Same product found. Quantity combined successfully!");
            } else {
                products[count] = product;
                count++;
                showInfo("Product added successfully!");
            }

            viewProducts();
        });
    }

    private int findProductByItemNumber(String itemNumber) {
        for (int i = 0; i < count; i++) {
            if (products[i].getItemNumber().equalsIgnoreCase(itemNumber)) {
                return i;
            }
        }
        return -1;
    }

    private void addStock() {
        int index = selectProductIndex();
        if (index == -1) return;

        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Add Stock");
        dialog.setHeaderText("Enter quantity to add:");
        Optional<String> result = dialog.showAndWait();

        if (result.isPresent()) {
            try {
                int qty = Integer.parseInt(result.get().trim());
                if (qty < 0) {
                    showError("Quantity cannot be negative.");
                    return;
                }
                products[index].addStock(qty);
                showInfo("Stock added successfully.");
                viewProducts();
            } catch (NumberFormatException e) {
                showError("Invalid number entered.");
            }
        }
    }

    private void deductStock() {
        int index = selectProductIndex();
        if (index == -1) return;

        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Deduct Stock");
        dialog.setHeaderText("Enter quantity to deduct:");
        Optional<String> result = dialog.showAndWait();

        if (result.isPresent()) {
            try {
                int qty = Integer.parseInt(result.get().trim());
                if (qty < 0) {
                    showError("Quantity cannot be negative.");
                    return;
                }
                products[index].deductStock(qty);
                showInfo("Stock deducted successfully.");
                viewProducts();
            } catch (NumberFormatException e) {
                showError("Invalid number entered.");
            }
        }
    }

    private void discontinueProduct() {
        int index = selectProductIndex();
        if (index == -1) return;

        if (!products[index].isActive()) {
            showError("Product already discontinued!");
            return;
        }

        products[index].setActive(false);
        showInfo("Product discontinued successfully.");
        viewProducts();
    }

    private int selectProductIndex() {
        if (count == 0) {
            showError("No products available.");
            return -1;
        }

        StringBuilder list = new StringBuilder();
        for (int i = 0; i < count; i++) {
            list.append(i)
                .append(" - ")
                .append(products[i].getName())
                .append(" (")
                .append(products[i].isActive() ? "Active" : "Discontinued")
                .append(")\n");
        }

        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Select Product");
        dialog.setHeaderText("Available products:\n" + list);
        dialog.setContentText("Enter product index:");

        Optional<String> result = dialog.showAndWait();
        if (!result.isPresent()) return -1;

        try {
            int index = Integer.parseInt(result.get().trim());
            if (index < 0 || index >= count) {
                showError("Invalid product index.");
                return -1;
            }
            return index;
        } catch (NumberFormatException e) {
            showError("Please enter a valid integer.");
            return -1;
        }
    }

    private void showInfo(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Message");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}