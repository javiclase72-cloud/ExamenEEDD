package eedd.ra3.hogwarts.dao.impl;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

// IMPORTANTE: Importar la clase Casa desde su paquete original
import eedd.ra3.hogwarts.vo.Casa; 

class CasaDaoArrayTest {

    private CasaDaoArray casaDao;

    @BeforeEach
    void setUp() {
        casaDao = new CasaDaoArray();
    }

    @Test
    @DisplayName("Devuelve la casa correcta cuando el nombre existe")
    void testObtenerCasaPorNombre() {
        Casa resultado = (Casa) casaDao.obtenerCasaPorNombre("Gryffindor"); // [cite: 153]
        assertNotNull(resultado);
        assertEquals("Gryffindor", resultado.getNombre());
    }

    @Test
    @DisplayName("Búsqueda insensible a mayúsculas")
    void testObtenerCasaPorNombreCaseInsensitive() {
        Casa resultado = casaDao.obtenerCasaPorNombre("gryffindor"); // [cite: 154]
        assertNotNull(resultado);
    }

    @Test
    @DisplayName("Devuelve null si no existe")
    void testObtenerCasaPorNombreNoExiste() {
        Casa resultado = casaDao.obtenerCasaPorNombre("Inexistente"); // [cite: 155]
        assertNull(resultado);
    }
}
