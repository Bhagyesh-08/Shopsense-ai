package com.aicommerceassistant.adapter.product;

import java.util.List;

public interface ProductSourceAdapter<T extends VendorProductRecord> {

    String sourceName();

    List<T> fetchProducts();
}