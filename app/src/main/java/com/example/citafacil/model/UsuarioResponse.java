
package com.example.citafacil.model;

public class    UsuarioResponse {

    private Long idUsuario;
    private String nombre;
    private String apellidos;
    private String email;
    private String telefono;
    private String rol;
    private String fechaRegistro;

    public Long getIdUsuario() {
        return idUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public String getEmail() {
        return email;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getRol() {
        return rol;
    }

    public String getFechaRegistro() {
        return fechaRegistro;
    }
}
