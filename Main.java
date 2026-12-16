package org.example;

import org.example.model.Clothing;
import org.example.model.Electronics;
import org.example.storage.OrderRepository;
import org.example.threading.OrderManager;

import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public class Main {
    public static void main(String[] args) {
        System.setOut(new PrintStream(new FileOutputStream(FileDescriptor.out), true, StandardCharsets.UTF_8));
        System.setErr(new PrintStream(new FileOutputStream(FileDescriptor.err), true, StandardCharsets.UTF_8));

        System.out.println("Запуск системи управління замовленнями...");

        OrderRepository repository = new OrderRepository();
        repository.generateFakeData(6);

        repository.addProduct(Electronics.builder()
                .id("ERR-01")
                .name("Ноутбук з нульовою ціною")
                .price(0)
                .brand("GenericBrand")
                .warrantyMonths(0)
                .build());

        OrderManager orderManager = new OrderManager(repository);

        System.out.println("\n[Етап 1] Паралельне виконання замовлень:");
        orderManager.processOrdersConcurrently();

        orderManager.processByType(Electronics.class);
        orderManager.processByType(Clothing.class);

        orderManager.filterAndProcessExpensiveOrders(100.0);

        Clothing sampleClothing = repository.getProductsByType(Clothing.class).getFirst();
        orderManager.tryProcessAs(sampleClothing, Electronics.class);

        System.out.println("\n[Завершення] Роботу програми завершено.");
    }
}
