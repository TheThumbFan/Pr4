package org.example.processing.internal;

import org.example.exception.OrderProcessingException;
import org.example.model.Product;

public final class OrderValidator {
    private OrderValidator() {
    }

    public static void validate(Product item) throws OrderProcessingException {
        if (item == null) {
            throw new OrderProcessingException("Помилка валідації: замовлення не містить товару (null)");
        }
        if (item.getName() == null || item.getName().isBlank()) {
            throw new OrderProcessingException("Помилка валідації: відсутня назва для товару " + item.getId());
        }
        if (item.getPrice() <= 0) {
            throw new OrderProcessingException("Помилка валідації: ціна товару \"" + item.getName()
                    + "\" має бути більшою за 0 (поточне значення: " + item.getPrice() + ")");
        }
    }
}
