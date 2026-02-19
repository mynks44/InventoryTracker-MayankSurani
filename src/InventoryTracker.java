/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author suran
 */
public class InventoryTracker {

    private String itemName;
    private int quantity;

    public InventoryTracker(String itemName, int quantity) {
        this.itemName = itemName;
        this.quantity = quantity;
    }

    public void addStock(int amount) {
        if (amount > 0) {
            quantity += amount;
        }
    }

    public void removeStock(int amount) {
        if (amount > 0 && amount <= quantity) {
            quantity -= amount;
        }
    }

    public int getQuantity() {
        return quantity;
    }

    public String checkStockLevel() {
        if (quantity == 0) {
            return "OUT OF STOCK";
        } else if (quantity < 5) {
            return "LOW STOCK";
        } else {
            return "IN STOCK";
        }
    }

    public String alertLowStock() {
        if (quantity < 5) {
            return "ALERT: Low stock for " + itemName + " (Qty: " + quantity + ")";
        }
        return "Stock level OK for " + itemName + " (Qty: " + quantity + ")";
    }
}