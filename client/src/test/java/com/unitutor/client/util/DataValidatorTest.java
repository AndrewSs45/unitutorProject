package com.unitutor.client.util;

import com.unitutor.client.util.DataValidator;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DataValidatorTest {

    @Test
    void testValidEmail() {
        assertTrue(DataValidator.isValidEmail("user@example.com"));
        assertTrue(DataValidator.isValidEmail("test.user@domain.co"));
    }

    @Test
    void testInvalidEmail() {
        assertFalse(DataValidator.isValidEmail("invalid"));
        assertFalse(DataValidator.isValidEmail(""));
        assertFalse(DataValidator.isValidEmail(null));
    }

    @Test
    void testValidPhone() {
        assertTrue(DataValidator.isValidPhone("123-456-7890"));
        assertTrue(DataValidator.isValidPhone("+1 (555) 123-4567"));
    }

    @Test
    void testInvalidPhone() {
        assertFalse(DataValidator.isValidPhone(""));
        assertFalse(DataValidator.isValidPhone(null));
    }

    @Test
    void testValidDate() {
        assertTrue(DataValidator.isValidDate("2025-01-15"));
    }

    @Test
    void testInvalidDate() {
        assertFalse(DataValidator.isValidDate("15-01-2025"));
        assertFalse(DataValidator.isValidDate(null));
    }

    @Test
    void testValidTime() {
        assertTrue(DataValidator.isValidTime("14:30"));
        assertTrue(DataValidator.isValidTime("09:00"));
    }

    @Test
    void testInvalidTime() {
        assertFalse(DataValidator.isValidTime("25:00"));
        assertFalse(DataValidator.isValidTime(null));
    }

    @Test
    void testValidRating() {
        assertTrue(DataValidator.isValidRating(3));
        assertTrue(DataValidator.isValidRating(1));
        assertTrue(DataValidator.isValidRating(5));
    }

    @Test
    void testInvalidRating() {
        assertFalse(DataValidator.isValidRating(0));
        assertFalse(DataValidator.isValidRating(6));
    }

    @Test
    void testValidName() {
        assertTrue(DataValidator.isValidName("Juan Pérez"));
    }

    @Test
    void testInvalidName() {
        assertFalse(DataValidator.isValidName(""));
        assertFalse(DataValidator.isValidName(null));
    }

    @Test
    void testValidTimeRange() {
        assertTrue(DataValidator.isValidTimeRange("09:00", "17:00"));
    }

    @Test
    void testInvalidTimeRange() {
        assertFalse(DataValidator.isValidTimeRange("17:00", "09:00"));
    }

    @Test
    void testValidDayOfWeek() {
        assertTrue(DataValidator.isValidDayOfWeek("Monday"));
        assertTrue(DataValidator.isValidDayOfWeek("lunes"));
    }

    @Test
    void testInvalidDayOfWeek() {
        assertFalse(DataValidator.isValidDayOfWeek("invalid"));
    }
}
