package uk.ac.westminster.productapi;

public interface Discountable {
    void applyDiscount(Double rate);
    Double getDiscountedPrice();
}
