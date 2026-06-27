package com.aicommerceassistant.adapter.product.myntra;

import com.aicommerceassistant.adapter.product.ProductSourceAdapter;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
public class MyntraProductSourceAdapter implements ProductSourceAdapter<MyntraProductRecord> {

    @Override
    public String sourceName() {
        return "Myntra";
    }

    @Override
    public List<MyntraProductRecord> fetchProducts() {
        return List.of(
                new MyntraProductRecord(
                        "MYN-SH-301",
                        "Black Laptop Backpack",
                        BigDecimal.valueOf(1799),
                        BigDecimal.valueOf(2499),
                        4.3,
                        2110,
                        "https://example.com/images/black-backpack-myntra.jpg",
                        3,
                        sourceName(),
                        "backpack",
                        "College backpack with laptop sleeve and water-resistant finish",
                        List.of("Laptop compartment", "Water resistant", "Padded straps"),
                        List.of("Capacity: 30L", "Material: Polyester"),
                        "https://example.com/products/black-backpack-myntra",
                        true),
                new MyntraProductRecord(
                        "MYN-SH-302",
                        "Running Shoes for Daily Jogging",
                        BigDecimal.valueOf(2999),
                        BigDecimal.valueOf(3999),
                        4.4,
                        1540,
                        "https://example.com/images/running-shoes-myntra.jpg",
                        2,
                        sourceName(),
                        "shoes",
                        "Comfortable running shoes for daily workouts",
                        List.of("Breathable mesh", "Cushioned sole", "Lightweight build"),
                        List.of("Type: Running", "Closure: Lace-up"),
                        "https://example.com/products/running-shoes-myntra",
                        true));
    }
}