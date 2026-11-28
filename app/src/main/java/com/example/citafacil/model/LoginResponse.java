package com.example.citafacil.model;

public class LoginResponse {

    private String token;
    private String tipo;
    private long expiraEn;
    private String nombre;

    public String getToken() {
        return token;
    }

    public String getTipo() {
        return tipo;
    }

    public long getExpiraEn() {
        return expiraEn;
    }

    public String getNombre() {
        return nombre;
    }
}