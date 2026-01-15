package com.example.top_k_service.service;

import com.example.top_k_service.enums.IdemStatus;
import com.example.top_k_service.model.PopularityEvent;
import com.example.top_k_service.model.ProductData;
import com.example.top_k_service.pojo.Idempotency;
import com.example.top_k_service.pojo.Product;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class Helper {

    public ProductData convertToProductData(Product product) {
        if(Objects.isNull(product))
            return new ProductData();
        ProductData productData = new ProductData();
        productData.setName(product.getName());
        productData.setCategory(product.getCategory());
        return productData;
    }

    public Idempotency createIdemObject(int eventId, IdemStatus idemStatus) {
        return new Idempotency();
    }

    public Product createProduct(PopularityEvent event) {
        return new Product();
    }
}
