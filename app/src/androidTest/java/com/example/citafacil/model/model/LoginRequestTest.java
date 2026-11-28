package com.example.citafacil.model.model;

import static org.junit.Assert.assertEquals;

import com.example.citafacil.model.LoginRequest;

import org.junit.Test;

public class LoginRequestTest {

    @Test
    public void constructorGuardaCorreoYContrasena() {
        LoginRequest request = new LoginRequest("usuario@example.com", "Clave1234");

        assertEquals("usuario@example.com", request.getEmail());
        assertEquals("Clave1234", request.getPassword());
    }

    @Test
    public void permiteCrearPeticionConValoresVacios() {
        LoginRequest request = new LoginRequest("", "");

        assertEquals("", request.getEmail());
        assertEquals("", request.getPassword());
    }
}
