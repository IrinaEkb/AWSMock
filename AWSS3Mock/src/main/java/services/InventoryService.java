package services;

/*
 Simulates inventory update service.
*/

public class InventoryService {

    public void reduceStock(String product, int qty) {
        System.out.println("Inventory reduced for " + product + " qty " + qty);
    }
}