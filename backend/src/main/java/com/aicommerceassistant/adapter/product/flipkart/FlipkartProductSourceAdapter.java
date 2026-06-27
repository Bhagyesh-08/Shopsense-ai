package com.aicommerceassistant.adapter.product.flipkart;

import com.aicommerceassistant.adapter.product.ProductSourceAdapter;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
public class FlipkartProductSourceAdapter implements ProductSourceAdapter<FlipkartProductRecord> {

    @Override
    public String sourceName() {
        return "Flipkart";
    }

    @Override
    public List<FlipkartProductRecord> fetchProducts() {
        return List.of(
                new FlipkartProductRecord(
                        "FKT-LP-101",
                        "HP Victus 15 Ryzen 7 Gaming Laptop",
                        BigDecimal.valueOf(61999),
                        BigDecimal.valueOf(78999),
                        4.5,
                        940,
                        "https://example.com/images/hp-victus-flipkart.jpg",
                        2,
                        sourceName(),
                        "laptop",
                        "Performance laptop for gaming and multitasking",
                        List.of("Ryzen 7", "16GB RAM", "512GB SSD", "RTX GPU"),
                        List.of("Display: 15.6-inch FHD", "Weight: 2.3 kg"),
                        "https://example.com/products/hp-victus-flipkart",
                        true),
                new FlipkartProductRecord(
                        "FKT-TB-202",
                        "Lenovo IdeaPad Slim 3",
                        BigDecimal.valueOf(42999),
                        BigDecimal.valueOf(48999),
                        4.2,
                        760,
                        "https://example.com/images/lenovo-slim3-flipkart.jpg",
                        4,
                        sourceName(),
                        "laptop",
                        "Slim laptop for day-to-day productivity",
                        List.of("Intel i5", "8GB RAM", "512GB SSD"),
                        List.of("Display: 15.6-inch", "Battery: Up to 6.5 hours"),
                        "https://example.com/products/lenovo-slim3-flipkart",
                        true));
    }
}