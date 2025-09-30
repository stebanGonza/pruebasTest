package org.uniquindio.edu.co.poo.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class VeterinariaTest {

    private Veterinaria veterinaria;
    private Propietario propietario;
    private Mascota mascota;

    @BeforeEach
    void setUp() {
        veterinaria = new Veterinaria("Veterinaria Central");
        propietario = new Propietario("Carlos", "1010");
        mascota = new Mascota("Rocky", "Perro", 5, propietario);
        veterinaria.agregarMascota(mascota);
    }

    @Test
    void testAgregarMascota() {
        assertEquals(1, veterinaria.listaMascotas.size(),
                "La lista de mascotas debería contener una mascota.");
    }

    @Test
    void testBuscarMascotaExistente() {
        Mascota encontrada = veterinaria.buscarMascota("Rocky");
        assertNotNull(encontrada, "La mascota Rocky debería encontrarse en la veterinaria.");
    }

    @Test
    void testBuscarMascotaInexistente() {
        Mascota encontrada = veterinaria.buscarMascota("Tom");
        assertNull(encontrada, "No debería encontrarse una mascota inexistente.");
    }

    @Test
    void testRelacionMascotaYPropietario() {
        assertSame(propietario, mascota.propietario,
                "La mascota debería estar asociada al propietario correcto.");
    }

    @Test
    void testDatosMascota() {
        assertEquals("Rocky", mascota.nombre);
        assertEquals("Perro", mascota.especie);
        assertEquals(5, mascota.edad);
    }
}