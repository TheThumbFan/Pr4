package org.example.threading;

import org.example.exception.OrderProcessingException;
import org.example.model.Product;
import org.example.processing.OrderProcessor;
import org.example.storage.OrderRepository;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class OrderManager {
    private static final int WORKER_THREADS = 3;

    private final OrderRepository storage;

    public OrderManager(OrderRepository storage) {
        this.storage = storage;
    }

    public void processOrdersConcurrently() {
        List<Product> allItems = storage.getProducts();

        try (ExecutorService pool = Executors.newFixedThreadPool(WORKER_THREADS)) {
            for (Product item : allItems) {
                Runnable job = () -> {
                    OrderProcessor<Product> handler = new OrderProcessor<>(item);
                    if (handler.processSafely()) {
                        storage.markProcessed(item);
                    }
                };
                pool.submit(job);
            }
        }
        System.out.println("Підсумок обробки: успішно " + storage.getProcessedOrders().size()
                + " із " + allItems.size());
    }

    public <T extends Product> void processByType(Class<T> type) {
        System.out.println("\n--- Фільтрація та обробка категорії " + type.getSimpleName() + " ---");

        List<T> filtered = storage.getProductsByType(type);
        filtered.stream()
                .map(OrderProcessor::new)
                .forEach(OrderProcessor::processSafely);
    }

    public void filterAndProcessExpensiveOrders(double minPrice) {
        System.out.println("\n--- Замовлення з ціною вище " + minPrice + " ---");

        storage.getProducts().stream()
                .filter(product -> product.getPrice() > minPrice)
                .map(OrderProcessor::new)
                .forEach(OrderProcessor::processSafely);
    }

    public <T extends Product> void tryProcessAs(Product item, Class<T> targetType) {
        System.out.println("\n--- Перевірка приведення \"" + item.getName() + "\" до " + targetType.getSimpleName() + " ---");
        try {
            OrderProcessor<T> typedProcessor = OrderProcessor.forType(item, targetType);
            typedProcessor.processOrder();
        } catch (OrderProcessingException ex) {
            System.err.println("Помилка сумісності типів: " + ex.getMessage());
        }
    }
}
