package org.pi.Models;

public class Estilista extends Empleado {
    private int idHorario;
<<<<<<< HEAD

    public Estilista() {
        super();
    }

    public Estilista(int idUsuario, String nombre, String email, String telefono, String password, int idRol, boolean activo, int idEmpleado, String puesto, String imagenPerfil, int idHorario) {
        super(idUsuario, nombre, email, telefono, password, idRol, activo, idEmpleado, puesto, imagenPerfil);
        this.idHorario = idHorario;
=======
    private int idServicio;

    public Estilista() {
    }

    public Estilista(int idUsuario, String email, String password, int idRol, String nombre, String telefono, int idEmpleado, String imagenPerfil, int idHorario, int idServicio) {
        super(idUsuario, email, password, idRol, nombre, telefono, idEmpleado, imagenPerfil);
        this.idHorario = idHorario;
        this.idServicio = idServicio;
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
    }

    public int getIdHorario() {
        return idHorario;
    }

    public void setIdHorario(int idHorario) {
        this.idHorario = idHorario;
    }
<<<<<<< HEAD
=======

    public int getIdServicio() {
        return idServicio;
    }

    public void setIdServicio(int idServicio) {
        this.idServicio = idServicio;
    }
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
}
