package com.aicommerceassistant.controller;

import com.aicommerceassistant.dto.product.ProductSearchRequest;
import com.aicommerceassistant.dto.product.ProductSearchResponse;
import com.aicommerceassistant.service.product.ProductSearchService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    private final ProductSearchService productSearchService;

    public ProductController(ProductSearchService productSearchService) {
        this.productSearchService = productSearchService;
    }

    @GetMapping("/search")
    public ProductSearchResponse search(@Valid @ModelAttribute ProductSearchRequest request) {
        return productSearchService.search(request);
    }
}