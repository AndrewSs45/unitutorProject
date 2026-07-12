package com.unitutor.model;

import com.unitutor.model.Estudiante;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EstudianteTest {

    @Test
    void testDefaultConstructor() {
        Estudiante e = new Estudiante();
        assertEquals(0, e.getId());
        assertEquals("", e.getNombre());
        assertEquals("", e.getEmail());
        assertEquals("", e.getTelefono());
    }

    @Test
    void testParameterizedConstructor() {
        Estudiante e = new Estudiante("Juan Perez", "juan@example.com");
        assertEquals("Juan Perez", e.getNombre());
        assertEquals("juan@example.com", e.getEmail());
        assertEquals("", e.getTelefono());
    }

    @Test
    void testFullConstructor() {
        Estudiante e = new Estudiante(1, "Maria", "maria@test.com", "123456789");
        assertEquals(1, e.getId());
        assertEquals("Maria", e.getNombre());
        assertEquals("maria@test.com", e.getEmail());
        assertEquals("123456789", e.getTelefono());
    }

    @Test
    void testSetters() {
        Estudiante e = new Estudiante();
        e.setId(5);
        e.setNombre("Test");
        e.setEmail("test@test.com");
        e.setTelefono("987654321");
        assertEquals(5, e.getId());
        assertEquals("Test", e.getNombre());
        assertEquals("test@test.com", e.getEmail());
        assertEquals("987654321", e.getTelefono());
    }
}
