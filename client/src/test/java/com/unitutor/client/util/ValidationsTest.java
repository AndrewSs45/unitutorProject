package com.unitutor.client.util;

import com.unitutor.client.util.Validations;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ValidationsTest {

    @Test
    void testIsValidEmail() {
        assertTrue(Validations.isValidEmail("test@example.com"));
        assertFalse(Validations.isValidEmail("invalid"));
        assertFalse(Validations.isValidEmail(null));
    }

    @Test
    void testIsValidPhone() {
        assertTrue(Validations.isValidPhone("1234567890"));
        assertFalse(Validations.isValidPhone("abc"));
        assertFalse(Validations.isValidPhone(null));
    }

    @Test
    void testIsValidId() {
        assertTrue(Validations.isValidId(1));
        assertFalse(Validations.isValidId(0));
        assertFalse(Validations.isValidId(-1));
    }

    @Test
    void testIsValidRating() {
        assertTrue(Validations.isValidRating(3));
        assertFalse(Validations.isValidRating(0));
        assertFalse(Validations.isValidRating(6));
    }

    @Test
    void testIsValidString() {
        assertTrue(Validations.isValidString("hello"));
        assertFalse(Validations.isValidString(""));
        assertFalse(Validations.isValidString("   "));
        assertFalse(Validations.isValidString(null));
    }
}
