package uk.ac.westminster.productapi;

public record CreateProductRequest(
        String name,
        int qty,
        boolean inStock,
        Double unitPrice
        
) {
}
