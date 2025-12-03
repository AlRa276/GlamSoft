package org.pi.Models;

public class Usuario {
    private int idUsuario;
<<<<<<< HEAD
    private String nombre;
    private String email;
    private String telefono;
    private String password;
    private int idRol;
    private boolean activo = true;

    // Constructores
    public Usuario() {}

    public Usuario(int idUsuario, String nombre, String email, String telefono, String password, int idRol, boolean activo) {
        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.email = email;
        this.telefono = telefono;
        this.password = password;
        this.idRol = idRol;
        this.activo = activo;
    }

    // Getters y Setters
=======
    private String email;
    private String password;
    private int idRol;

    public Usuario() {
    }

    public Usuario(String email) {
        this.email = email;
    }

    public Usuario(String email, String password) {

        this.email = email;
        this.password = password;
    }

    public Usuario(int idRol, String email) {
        this.idRol = idRol;
        this.email = email;
    }

    public Usuario(int idUsuario, String email, String password, int idRol) {
        this.idUsuario = idUsuario;
        this.email = email;
        this.password = password;
        this.idRol = idRol;
    }

>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

<<<<<<< HEAD
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

=======
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

<<<<<<< HEAD
    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

=======
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public int getIdRol() {
        return idRol;
    }

    public void setIdRol(int idRol) {
        this.idRol = idRol;
    }
<<<<<<< HEAD

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
}
=======
}

>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
