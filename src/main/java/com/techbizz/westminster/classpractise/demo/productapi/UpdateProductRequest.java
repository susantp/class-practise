package com.techbizz.westminster.classpractise.demo.productapi;

import java.util.Objects;

public record UpdateProductRequest(
        String name,
        Double unitPrice
        
) {
    public Product applyTo(Product product) {

        product.setName(
                Objects.requireNonNullElse(name, product.getName())
        );

        product.setUnitPrice(
                Objects.requireNonNullElse(unitPrice, product.getUnitPrice())
        );

        return product;
    }
}
