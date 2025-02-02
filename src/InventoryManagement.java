import java.util.HashMap;
import java.util.Map;

public class InventoryManagement {
    private Map<Integer, Product> inventory = new HashMap<>();


    public void addProduct(int id, String name, String category, double price, int quantity) {
        Product product = new Product(id, name, category, price, quantity);
        inventory.put(id, product);
        System.out.println("Товар добавлен: " + product);
    }


    public void deleteProduct(int id) {
        if (inventory.remove(id) != null) {
            System.out.println("Товар с ID " + id + " удалён.");
        } else {
            System.out.println("Товар с ID " + id + " не найден.");
        }
    }


    public void updateProduct(int id, String name, String category, double price, int quantity) {
        Product product = inventory.get(id);
        if (product != null) {
            product.setName(name);
            product.setCategory(category);
            product.setPrice(price);
            product.setQuantity(quantity);
            System.out.println("Товар обновлён: " + product);
        } else {
            System.out.println("Товар с ID " + id + " не найден.");
        }
    }


    public void printAllProducts() {
        if (inventory.isEmpty()) {
            System.out.println("Инвентарь пуст.");
        } else {
            for (Product product : inventory.values()) {
                System.out.println(product);
            }
        }
    }
}
