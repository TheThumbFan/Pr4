package org.example.storage.internal;

import net.datafaker.Faker;
import org.example.model.Clothing;
import org.example.model.Electronics;

import java.util.UUID;

/**
 * Приватний генератор тестових позицій усередині модуля order.storage.
 * Пакет internal не відкритий для інших модулів, тому доступ закрито на рівні JPMS.
 */
public class ProductFactory {
    private final Faker dataFaker = new Faker();

    public Electronics createElectronics() {
        String shortCode = UUID.randomUUID().toString().substring(0, 8);
        return Electronics.builder()
                .id("TECH-" + shortCode)
                .name(dataFaker.device().modelName())
                .price(dataFaker.number().randomDouble(2, 80, 2200))
                .brand(dataFaker.device().manufacturer())
                .warrantyMonths(dataFaker.number().numberBetween(12, 36))
                .build();
    }

    public Clothing createClothing() {
        String shortCode = UUID.randomUUID().toString().substring(0, 8);
        return Clothing.builder()
                .id("APPAREL-" + shortCode)
                .name(dataFaker.color().name() + " "
                        + dataFaker.options().option("T-Shirt", "Jeans", "Jacket", "Hoodie", "Sweater", "Coat"))
                .price(dataFaker.number().randomDouble(2, 15, 320))
                .size(dataFaker.options().option("XS", "S", "M", "L", "XL"))
                .material(dataFaker.commerce().material())
                .build();
    }
}
