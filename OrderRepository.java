package org.example.storage;

import org.example.model.Product;
import org.example.storage.internal.ProductFactory;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class OrderRepository {
    private final List<Product> catalog = new CopyOnWriteArrayList<>();
    private final List<Product> completedOrders = new CopyOnWriteArrayList<>();
    private final ProductFactory productFactory = new ProductFactory();

    public void generateFakeData(int amount) {
        for (int idx = 0; idx < amount; idx++) {
            Product generated = (idx % 2 == 0)
                    ? productFactory.createElectronics()
                    : productFactory.createClothing();
            catalog.add(generated);
        }
    }

    public void addProduct(Product item) {
        catalog.add(item);
    }

    public List<Product> getProducts() {
        return List.copyOf(catalog);
    }

    public <T extends Product> List<T> getProductsByType(Class<T> targetClass) {
        if (targetClass == null) {
            throw new IllegalArgumentException("Клас товару не може бути null");
        }
        return catalog.stream()
                .filter(targetClass::isInstance)
                .map(targetClass::cast)
                .toList();
    }

    public void markProcessed(Product item) {
        completedOrders.add(item);
    }

    public List<Product> getProcessedOrders() {
        return List.copyOf(completedOrders);
    }
}
