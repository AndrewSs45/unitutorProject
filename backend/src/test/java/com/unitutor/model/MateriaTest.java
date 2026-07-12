package com.unitutor.model;

import com.unitutor.model.Materia;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MateriaTest {

    @Test
    void testConstructor() {
        Materia m = new Materia("Matemáticas", "Curso de álgebra básica");
        assertEquals("Matemáticas", m.getNombre());
        assertEquals("Curso de álgebra básica", m.getDescripcion());
    }

    @Test
    void testSetters() {
        Materia m = new Materia();
        m.setId(3);
        m.setNombre("Física");
        m.setDescripcion("Mecánica clásica");
        assertEquals(3, m.getId());
        assertEquals("Física", m.getNombre());
    }
}
