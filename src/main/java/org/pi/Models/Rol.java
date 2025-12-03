package org.pi.Models;

public class Rol {
    private int idRol;
    private String nombreRol;
<<<<<<< HEAD
    private String descripcion;
    private boolean activo;
=======
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8

    public Rol() {
    }

    public Rol(int idRol, String nombreRol) {
        this.idRol = idRol;
        this.nombreRol = nombreRol;
    }

<<<<<<< HEAD
    public Rol(int idRol, String nombreRol, String descripcion, boolean activo) {
        this.idRol = idRol;
        this.nombreRol = nombreRol;
        this.descripcion = descripcion;
        this.activo = activo;
    }

=======
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
    public int getIdRol() {
        return idRol;
    }

    public void setIdRol(int idRol) {
        this.idRol = idRol;
    }

    public String getNombreRol() {
        return nombreRol;
    }

    public void setNombreRol(String nombreRol) {
        this.nombreRol = nombreRol;
    }
<<<<<<< HEAD

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
=======
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
}
