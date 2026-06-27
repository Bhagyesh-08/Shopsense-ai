package com.aicommerceassistant.adapter.product;

import java.math.BigDecimal;
import java.util.List;

public interface VendorProductRecord {

    String sku();

    String title();

    BigDecimal price();

    BigDecimal originalPrice();

    Double rating();

    Integer reviewCount();

    String imageUrl();

    Integer deliveryDays();

    String store();

    String category();

    String description();

    List<String> features();

    List<String> specifications();

    String productUrl();

    boolean available();
}