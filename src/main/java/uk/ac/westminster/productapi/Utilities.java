package uk.ac.westminster.productapi;

import org.springframework.stereotype.Component;

@Component
public class Utilities {
    public String allCaps(String text) {
        return text.toUpperCase();
    }
}
