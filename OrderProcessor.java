package org.example.processing;

import org.example.exception.OrderProcessingException;
import org.example.model.Product;
import org.example.processing.internal.OrderValidator;

public class OrderProcessor<T extends Product> {
    private final T item;

    public OrderProcessor(T item) {
        this.item = item;
    }

    public void processOrder() throws OrderProcessingException {
        OrderValidator.validate(item);
        System.out.println("[" + Thread.currentThread().getName() + "] Опрацьовано замовлення: "
                + item.getName() + " (" + item.getPrice() + ")");
    }

    public boolean processSafely() {
        try {
            processOrder();
            return true;
        } catch (OrderProcessingException ex) {
            System.err.println("[Потік: " + Thread.currentThread().getName() + "] " + ex.getMessage());
            return false;
        }
    }

    public T getProduct() {
        return item;
    }

    public static <T extends Product> OrderProcessor<T> forType(Product rawItem, Class<T> expectedType)
            throws OrderProcessingException {
        try {
            return new OrderProcessor<>(expectedType.cast(rawItem));
        } catch (ClassCastException ex) {
            throw new OrderProcessingException("Невідповідність типу: \"" + rawItem.getName() + "\" ("
                    + rawItem.getClass().getSimpleName() + ") не можна привести до " + expectedType.getSimpleName(), ex);
        }
    }
}
