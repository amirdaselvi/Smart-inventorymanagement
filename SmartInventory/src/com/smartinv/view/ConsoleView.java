package com.smartinv.view;

import com.smartinv.controller.MainController;
import com.smartinv.model.Product;
import com.smartinv.model.InventoryTransaction;
import com.smartinv.util.InputUtil;

import java.util.List;

public class ConsoleView {
    private final MainController controller;

    public ConsoleView(MainController controller) {
        this.controller = controller;
    }

    public void start() {
        while (true) {
            showMainMenu();
            int choice = InputUtil.nextInt("Enter choice: ");
            try {
                switch (choice) {
                    case 1: listProducts(); break;
                    case 2: addProduct(); break;
                    case 3: updateProduct(); break;
                    case 4: deleteProduct(); break;
                    case 5: stockIn(); break;
                    case 6: stockOut(); break;
                    case 7: showLowStock(); break;
                    case 8: showInventoryValue(); break;
                    case 9: showTransactions(); break;
                    case 0: System.out.println("Exiting..."); return;
                    default: System.out.println("Invalid choice");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
            System.out.println();
        }
    }

    private void showMainMenu() {
        System.out.println("=== Smart Inventory Management ===");
        System.out.println("1. List Products");
        System.out.println("2. Add Product");
        System.out.println("3. Update Product");
        System.out.println("4. Delete Product");
        System.out.println("5. Stock In");
        System.out.println("6. Stock Out");
        System.out.println("7. Show Low Stock Products");
        System.out.println("8. Show Total Inventory Value");
        System.out.println("9. Show Transactions (all)");
        System.out.println("0. Exit");
    }

    private void listProducts() {
        List<Product> list = controller.getProductService().listAll();
        System.out.println("--- Products ---");
        if (list.isEmpty()) System.out.println("No products.");
        for (Product p : list) System.out.println(p);
    }

    private void addProduct() throws Exception {

        InputUtil.nextLine("");

        String sku = InputUtil.nextLine("SKU: ");
        String name = InputUtil.nextLine("Name: ");
        double price = InputUtil.nextDouble("Unit price: ");
        int qty = InputUtil.nextInt("Quantity: ");
        int minQty = InputUtil.nextInt("Min quantity (reorder threshold): ");
        InputUtil.nextLine(""); 
        String desc = InputUtil.nextLine("Description: ");

        Product p = new Product();
        p.setSku(sku);
        p.setName(name);
        p.setUnitPrice(price);
        p.setQuantity(qty);
        p.setMinQuantity(minQty);
        p.setDescription(desc);

        controller.getProductService().addProduct(p);
        System.out.println("Product added successfully");
    }

    private void updateProduct() throws Exception {
        System.out.println("--- Update Product ---");

        int id = InputUtil.nextInt("Enter product ID: ");
        InputUtil.nextLine(""); 

        Product p = controller.getProductService().findById(id).orElse(null);
        if (p == null) {
            System.out.println("Product not found.");
            return;
        }

        System.out.println("Current: " + p);

        String sku = InputUtil.nextLine("SKU (" + p.getSku() + "): ");
        if (!sku.trim().isEmpty()) p.setSku(sku);

        String name = InputUtil.nextLine("Name (" + p.getName() + "): ");
        if (!name.trim().isEmpty()) p.setName(name);

        String priceS = InputUtil.nextLine("Unit price (" + p.getUnitPrice() + "): ");
        if (!priceS.trim().isEmpty())
            p.setUnitPrice(Double.parseDouble(priceS));

        String qtyS = InputUtil.nextLine("Quantity (" + p.getQuantity() + "): ");
        if (!qtyS.trim().isEmpty())
            p.setQuantity(Integer.parseInt(qtyS));

        String minS = InputUtil.nextLine("Min qty (" + p.getMinQuantity() + "): ");
        if (!minS.trim().isEmpty())
            p.setMinQuantity(Integer.parseInt(minS));

        String desc = InputUtil.nextLine("Description (" + p.getDescription() + "): ");
        if (!desc.trim().isEmpty())
            p.setDescription(desc);

        controller.getProductService().updateProduct(p);
        System.out.println("Product updated.");
    }


    private void deleteProduct() throws Exception {
        System.out.println("--- Delete Product ---");
        int id = InputUtil.nextInt("Enter product ID: ");
        if (controller.getProductService().deleteProduct(id)) System.out.println("Deleted.");
        else System.out.println("Not found or could not delete.");
    }

    private void stockIn() throws Exception {
        System.out.println("--- Stock In ---");
        int id = InputUtil.nextInt("Enter product ID: ");
        int amt = InputUtil.nextInt("Amount to add: ");
        String note = InputUtil.nextLine("Note (optional): ");
        InventoryTransaction txn = controller.getTransactionService().stockIn(id, amt, note);
        System.out.println("Stock IN recorded: " + txn);
    }

    private void stockOut() throws Exception {
        System.out.println("--- Stock Out ---");
        int id = InputUtil.nextInt("Enter product ID: ");
        int amt = InputUtil.nextInt("Amount to remove: ");
        String note = InputUtil.nextLine("Note (optional): ");
        InventoryTransaction txn = controller.getTransactionService().stockOut(id, amt, note);
        System.out.println("Stock OUT recorded: " + txn);
    }

    private void showLowStock() {
        System.out.println("--- Low Stock Products ---");
        List<Product> low = controller.getProductService().getLowStockProducts();
        if (low.isEmpty()) System.out.println("No low stock items.");
        for (Product p : low) System.out.println(p);
    }

    private void showInventoryValue() {
        double val = controller.getProductService().getTotalInventoryValue();
        System.out.printf("Total Inventory Value: ₹ %.2f%n", val);
    }

    private void showTransactions() throws Exception {
        System.out.println("--- All Transactions ---");
        List<InventoryTransaction> list = controller.getTransactionService().getAllTransactions();
        if (list.isEmpty()) System.out.println("No transactions.");
        for (InventoryTransaction t : list) System.out.println(t);
    }
}
//my first git push

