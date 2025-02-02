import java.util.HashMap;

public class Main {
    public static void main(String[] args) {

        HashMap<Integer, Product> inventory = new HashMap<>();


        Product product1 = new Product(1, "Компудахтер", " Электроника", 3500.0, 4);
        Product product2 = new Product(2, "Alcotel", " Электроника", 1000.0, 20);
        Product product3 = new Product(3, "Lenovo(значит все будет хреново (¬‿¬))", "Электроника", 3232.0, 32);

        inventory.put(product1.getId(), product1);
        inventory.put(product2.getId(), product2);
        inventory.put(product3.getId(), product3);

        System.out.println("Товары в инвентаре:");
        for (Product product : inventory.values()) {
            System.out.println(product);
        }


        int searchId = 1;
        Product foundProduct = inventory.get(searchId);
        if (foundProduct != null) {
            System.out.println("\nНайден товар с ID " + searchId + ": " + foundProduct);
        } else {
            System.out.println("\nТовар с ID " + searchId + " не найден.");
        }


        int deleteId = 3;
        Product removedProduct = inventory.remove(deleteId);
        if (removedProduct != null) {
            System.out.println("\nТовар удалён: " + removedProduct);
        } else {
            System.out.println("\nТовар с ID " + deleteId + " не найден.");
        }


        System.out.println("\nТовары в инвентаре после удаления:");
        for (Product product : inventory.values()) {
            System.out.println(product);
        }
    }
}