package com.aicommerceassistant.adapter.product.amazon;

import com.aicommerceassistant.adapter.product.ProductSourceAdapter;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
public class AmazonProductSourceAdapter implements ProductSourceAdapter<AmazonProductRecord> {

    @Override
    public String sourceName() {
        return "Amazon";
    }

    @Override
    public List<AmazonProductRecord> fetchProducts() {
        return List.of(
                new AmazonProductRecord(
                        "AMZ-LP-001",
                        "HP Victus Gaming Laptop 15",
                        BigDecimal.valueOf(62999),
                        BigDecimal.valueOf(75999),
                        4.4,
                        1280,
                        "https://example.com/images/hp-victus-amazon.jpg",
                        2,
                        sourceName(),
                        "laptop",
                        "Gaming laptop suitable for creators and students",
                        List.of("Ryzen 7", "16GB RAM", "512GB SSD", "RTX Graphics"),
                        List.of("Display: 15.6-inch FHD", "Battery: Up to 6 hours"),
                        "https://example.com/products/hp-victus-amazon",
                        true),
                new AmazonProductRecord(
                        "AMZ-HP-002",
                        "HP Laptop 15s for Productivity",
                        BigDecimal.valueOf(45999),
                        BigDecimal.valueOf(51999),
                        4.1,
                        540,
                        "https://example.com/images/hp-15s-amazon.jpg",
                        3,
                        sourceName(),
                        "laptop",
                        "Lightweight laptop for office and study",
                        List.of("Intel i5", "8GB RAM", "512GB SSD"),
                        List.of("Display: 15.6-inch", "Battery: Up to 7 hours"),
                        "https://example.com/products/hp-15s-amazon",
                        true));
    }
}