package org.pi.Models;

public class Categoria {
    private int idCategoria;
    private String nombreCategoria;
<<<<<<< HEAD
    private String descripcion;
    private boolean activo;
=======
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8

    public Categoria() {
    }

    public Categoria(String nombreCategoria) {
        this.nombreCategoria = nombreCategoria;
    }
<<<<<<< HEAD
    
=======

>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
    public Categoria(int idCategoria, String nombreCategoria) {
        this.idCategoria = idCategoria;
        this.nombreCategoria = nombreCategoria;
    }

<<<<<<< HEAD
    public Categoria(String nombreCategoria, String descripcion, boolean activo) {
        this.nombreCategoria = nombreCategoria;
        this.descripcion = descripcion;
        this.activo = activo;
    }

    public Categoria(int idCategoria, String nombreCategoria, String descripcion, boolean activo) {
        this.idCategoria = idCategoria;
        this.nombreCategoria = nombreCategoria;
        this.descripcion = descripcion;
        this.activo = activo;
    }

=======
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
    public int getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }

    public String getNombreCategoria() {
        return nombreCategoria;
    }

    public void setNombreCategoria(String nombreCategoria) {
        this.nombreCategoria = nombreCategoria;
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
