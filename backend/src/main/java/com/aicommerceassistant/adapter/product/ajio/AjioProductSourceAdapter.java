package com.aicommerceassistant.adapter.product.ajio;

import com.aicommerceassistant.adapter.product.ProductSourceAdapter;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
public class AjioProductSourceAdapter implements ProductSourceAdapter<AjioProductRecord> {

    @Override
    public String sourceName() {
        return "Ajio";
    }

    @Override
    public List<AjioProductRecord> fetchProducts() {
        return List.of(
                new AjioProductRecord(
                        "AJO-SH-401",
                        "College Laptop Backpack",
                        BigDecimal.valueOf(1599),
                        BigDecimal.valueOf(2199),
                        4.2,
                        870,
                        "https://example.com/images/college-backpack-ajio.jpg",
                        4,
                        sourceName(),
                        "backpack",
                        "Daily use backpack with laptop compartment",
                        List.of("Laptop sleeve", "Durable fabric", "Side bottle pocket"),
                        List.of("Capacity: 28L", "Material: Nylon"),
                        "https://example.com/products/college-backpack-ajio",
                        true),
                new AjioProductRecord(
                        "AJO-FN-402",
                        "Casual Running Shoes",
                        BigDecimal.valueOf(2799),
                        BigDecimal.valueOf(3499),
                        4.1,
                        640,
                        "https://example.com/images/casual-shoes-ajio.jpg",
                        3,
                        sourceName(),
                        "shoes",
                        "Versatile running shoes for everyday wear",
                        List.of("Lightweight", "Flexible sole", "Breathable upper"),
                        List.of("Type: Running", "Closure: Lace-up"),
                        "https://example.com/products/casual-shoes-ajio",
                        true));
    }
}