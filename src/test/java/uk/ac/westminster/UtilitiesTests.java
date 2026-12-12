package uk.ac.westminster;

import org.junit.jupiter.api.Test;
import uk.ac.westminster.productapi.Utilities;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class UtilitiesTests {
    private final Utilities utilities = new Utilities();

    @Test
    void shouldConvertTextToUppercase() {
        String result = utilities.allCaps("hello");
        assertEquals("HELLO", result);
    }

    @Test
    void shouldHandleEmptyString() {
        assertEquals("", utilities.allCaps(""));
    }
}
