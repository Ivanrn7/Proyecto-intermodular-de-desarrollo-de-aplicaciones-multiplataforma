package com.example.citafacil;

import org.junit.Test;
import static org.junit.Assert.*;

public class ClienteTest {

    @Test
    public void constructorAsignaLosDatosCorrectamente() {
        Cliente cliente = new Cliente(
                "1", "Ana", "Lopez", "ana@example.com",
                "Clave1234", "600123456", "Calle Mayor 1"
        );

        assertEquals("1", cliente.getId());
        assertEquals("Ana", cliente.getNombre());
        assertEquals("Lopez", cliente.getApellido());
        assertEquals("ana@example.com", cliente.getEmail());
        assertEquals("Clave1234", cliente.getContrasena());
        assertEquals("600123456", cliente.getTelefono());
        assertEquals("Calle Mayor 1", cliente.getDireccion());
        assertEquals("CLIENTE", cliente.getRol());
    }

    @Test
    public void constructorVacioPermiteAsignarDatos() {
        Cliente cliente = new Cliente();
        cliente.setNombre("Carlos");
        cliente.setEmail("carlos@example.com");

        assertEquals("Carlos", cliente.getNombre());
        assertEquals("carlos@example.com", cliente.getEmail());
    }

    @Test
    public void toStringIncluyeDatosPublicosDelCliente() {
        Cliente cliente = new Cliente(
                "2", "Lucia", "Garcia", "lucia@example.com",
                "Clave1234", "611222333", "Calle Sol 5"
        );

        String resultado = cliente.toString();

        assertTrue(resultado.contains("Lucia"));
        assertTrue(resultado.contains("lucia@example.com"));
        assertTrue(resultado.contains("Calle Sol 5"));
        assertFalse(resultado.contains("Clave1234"));
    }
}
