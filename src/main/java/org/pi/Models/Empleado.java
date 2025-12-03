package org.pi.Models;

public class Empleado extends Usuario {
<<<<<<< HEAD
    private int idEmpleado;
    private String puesto;
    private String imagenPerfil;
    // Los campos nombre, telefono, email, etc., se heredan de Usuario.

    public Empleado() {
        super();
    }

    public Empleado(int idUsuario, String nombre, String email, String telefono, String password, int idRol, boolean activo, int idEmpleado, String puesto, String imagenPerfil) {
        super(idUsuario, nombre, email, telefono, password, idRol, activo);
        this.idEmpleado = idEmpleado;
        this.puesto = puesto;
        this.imagenPerfil = imagenPerfil;
    }

    // Getters y Setters para los campos específicos de Empleado
=======
    private String nombre;
    private String telefono;
    private int idEmpleado;
    private String imagenPerfil;

    public Empleado() {
    }


    public Empleado(int idUsuario, String email, String password, int idRol, String nombre, String telefono, int idEmpleado, String imagenPerfil) {
        super(idUsuario, email, password, idRol);
        this.nombre = nombre;
        this.telefono = telefono;
        this.idEmpleado = idEmpleado;
        
        this.imagenPerfil = imagenPerfil;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
    public int getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(int idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

<<<<<<< HEAD
    public String getPuesto() {
        return puesto;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

=======
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
    public String getImagenPerfil() {
        return imagenPerfil;
    }

    public void setImagenPerfil(String imagenPerfil) {
        this.imagenPerfil = imagenPerfil;
    }
<<<<<<< HEAD
=======


>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
}
