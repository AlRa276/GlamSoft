package org.pi.Models;
<<<<<<< HEAD
=======
import java.time.Instant;
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
import java.time.LocalDateTime;
import java.util.List;

public class Cita {
    private int idCita;
    private String estadoCita;
<<<<<<< HEAD
    private LocalDateTime fechaHoraCita;
    private LocalDateTime fechaSolicitudCita;
    private String notas;
    private int idCliente;
    private int idEstilista;
    // idHorario ha sido eliminado
=======
    private LocalDateTime fechaCita;
    private LocalDateTime fechaSolicitudCita;
    private int idCliente;
    private int idEstilista;
    private int idHorario;
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
    private List<Integer> servicios;

    //CONSTRUCTORES
    public Cita() {
    }

<<<<<<< HEAD
    public Cita(int idCita, String estadoCita, LocalDateTime fechaHoraCita,
                LocalDateTime fechaSolicitudCita, String notas, int idCliente, int idEstilista, List<Integer> servicios) {
        this.idCita = idCita;
        this.estadoCita = estadoCita;
        this.fechaHoraCita = fechaHoraCita;
        this.fechaSolicitudCita = fechaSolicitudCita;
        this.notas = notas;
        this.idCliente = idCliente;
        this.idEstilista = idEstilista;
=======
    public Cita(int idCita, String estadoCita, LocalDateTime fechaCita,
                LocalDateTime fechaSolicitudCita, int idCliente, int idEstilista, int idHorario, List<Integer> servicios) {
        this.idCita = idCita;
        this.estadoCita = estadoCita;
        this.fechaCita = fechaCita;
        this.fechaSolicitudCita = fechaSolicitudCita;
        this.idCliente = idCliente;
        this.idEstilista = idEstilista;
        this.idHorario = idHorario;
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
        this.servicios = servicios;
    }

    //GETTERS AND SETTERS

<<<<<<< HEAD
=======

>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
    public int getIdCita() {
        return idCita;
    }

    public void setIdCita(int idCita) {
        this.idCita = idCita;
    }

    public String getEstadoCita() {
        return estadoCita;
    }

    public void setEstadoCita(String estadoCita) {
        this.estadoCita = estadoCita;
    }

<<<<<<< HEAD
    public LocalDateTime getFechaHoraCita() {
        return fechaHoraCita;
    }

    public void setFechaHoraCita(LocalDateTime fechaHoraCita) {
        this.fechaHoraCita = fechaHoraCita;
=======
    public LocalDateTime getFechaCita() {
        return fechaCita;
    }

    public void setFechaCita(LocalDateTime fechaCita) {
        this.fechaCita = fechaCita;
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
    }

    public LocalDateTime getFechaSolicitudCita() {
        return fechaSolicitudCita;
    }

    public void setFechaSolicitudCita(LocalDateTime fechaSolicitudCita) {
        this.fechaSolicitudCita = fechaSolicitudCita;
    }

<<<<<<< HEAD
    public String getNotas() {
        return notas;
    }

    public void setNotas(String notas) {
        this.notas = notas;
    }

=======
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public int getIdEstilista() {
        return idEstilista;
    }

    public void setIdEstilista(int idEstilista) {
        this.idEstilista = idEstilista;
    }

<<<<<<< HEAD
=======
    public int getIdHorario() {
        return idHorario;
    }

    public void setIdHorario(int idHorario) {
        this.idHorario = idHorario;
    }

>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
    public List<Integer> getServicios() {
        return servicios;
    }

    public void setServicios(List<Integer> servicios) {
        this.servicios = servicios;
    }
<<<<<<< HEAD
}
=======
}
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
