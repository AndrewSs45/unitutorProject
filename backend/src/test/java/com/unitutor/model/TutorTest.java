package com.unitutor.model;

import com.unitutor.model.Tutor;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TutorTest {

    @Test
    void testDefaultConstructor() {
        Tutor t = new Tutor();
        assertEquals(0, t.getId());
        assertEquals(0, t.getMateria_id());
    }

    @Test
    void testParameterizedConstructor() {
        Tutor t = new Tutor("Carlos", "carlos@test.com", "5551234", 1);
        assertEquals("Carlos", t.getNombre());
        assertEquals(1, t.getMateria_id());
    }

    @Test
    void testFullConstructor() {
        Tutor t = new Tutor(10, "Ana", "ana@test.com", "999888777", 2);
        assertEquals(10, t.getId());
        assertEquals("Ana", t.getNombre());
        assertEquals(2, t.getMateria_id());
    }
}
