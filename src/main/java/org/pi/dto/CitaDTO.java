package org.pi.dto;

<<<<<<< HEAD
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CitaDTO {
    // Campos principales de la cita
    private int idCita;
    private LocalDateTime fechaHoraCita;
    private LocalDateTime fechaSolicitud;
    private LocalDateTime fechaFinalizacion;
    private String estadoCita;
    private String notas;
    private double precioTotal;

    // Datos del Cliente
    private int idCliente;
    private String nombreCliente;
    private String telefonoCliente;

    // Datos del Estilista
    private int idEstilista;
    private String nombreEstilista;
    private String especialidadEstilista;

    // Lista de Servicios
    private List<ServicioDTO> servicios = new ArrayList<>();

    // Getters y Setters
    public int getIdCita() { return idCita; }
    public void setIdCita(int idCita) { this.idCita = idCita; }
    public LocalDateTime getFechaHoraCita() { return fechaHoraCita; }
    public void setFechaHoraCita(LocalDateTime fechaHoraCita) { this.fechaHoraCita = fechaHoraCita; }
    public LocalDateTime getFechaSolicitud() { return fechaSolicitud; }
    public void setFechaSolicitud(LocalDateTime fechaSolicitud) { this.fechaSolicitud = fechaSolicitud; }
    public LocalDateTime getFechaFinalizacion() { return fechaFinalizacion; }
    public void setFechaFinalizacion(LocalDateTime fechaFinalizacion) { this.fechaFinalizacion = fechaFinalizacion; }
    public String getEstadoCita() { return estadoCita; }
    public void setEstadoCita(String estadoCita) { this.estadoCita = estadoCita; }
    public String getNotas() { return notas; }
    public void setNotas(String notas) { this.notas = notas; }
    public double getPrecioTotal() { return precioTotal; }
    public void setPrecioTotal(double precioTotal) { this.precioTotal = precioTotal; }
    public int getIdCliente() { return idCliente; }
    public void setIdCliente(int idCliente) { this.idCliente = idCliente; }
    public String getNombreCliente() { return nombreCliente; }
    public void setNombreCliente(String nombreCliente) { this.nombreCliente = nombreCliente; }
    public String getTelefonoCliente() { return telefonoCliente; }
    public void setTelefonoCliente(String telefonoCliente) { this.telefonoCliente = telefonoCliente; }
    public int getIdEstilista() { return idEstilista; }
    public void setIdEstilista(int idEstilista) { this.idEstilista = idEstilista; }
    public String getNombreEstilista() { return nombreEstilista; }
    public void setNombreEstilista(String nombreEstilista) { this.nombreEstilista = nombreEstilista; }
    public String getEspecialidadEstilista() { return especialidadEstilista; }
    public void setEspecialidadEstilista(String especialidadEstilista) { this.especialidadEstilista = especialidadEstilista; }
    public List<ServicioDTO> getServicios() { return servicios; }
    public void setServicios(List<ServicioDTO> servicios) { this.servicios = servicios; }

    public void addServicio(int id, String nombre, double precio, int duracion) {
        this.servicios.add(new ServicioDTO(id, nombre, precio, duracion));
        this.precioTotal += precio; // Auto-calcular precio total
    }

    // Clase interna para representar los servicios dentro de la cita
    public static class ServicioDTO {
        private int idServicio;
        private String nombre;
        private double precio;
        private int duracion;

        public ServicioDTO(int idServicio, String nombre, double precio, int duracion) {
            this.idServicio = idServicio;
            this.nombre = nombre;
            this.precio = precio;
            this.duracion = duracion;
        }

        public int getIdServicio() { return idServicio; }
        public String getNombre() { return nombre; }
        public double getPrecio() { return precio; }
        public int getDuracion() { return duracion; }
=======
import org.slf4j.IMarkerFactory;
import java.time.LocalDateTime;

public class CitaDTO {
        private int idCita;
        private String estadoCita;
        private LocalDateTime fechaCita;
        private LocalDateTime fechaSolicitudCita;
        private String clienteEmail;
        private String estilistaNombre;
        private String nombresServicios;
        private double precioTotal;


    public CitaDTO() {
    }

    public CitaDTO(int idCita, String estadoCita, LocalDateTime fechaCita, LocalDateTime fechaSolicitudCita, String clienteEmail, String estilistaNombre, String nombresServicios, double precioTotal) {
        this.idCita = idCita;
        this.estadoCita = estadoCita;
        this.fechaCita = fechaCita;
        this.fechaSolicitudCita = fechaSolicitudCita;
        this.clienteEmail = clienteEmail;
        this.estilistaNombre = estilistaNombre;
        this.nombresServicios = nombresServicios;
        this.precioTotal = precioTotal;
    }

    public CitaDTO(int idCita, String estadoCita, LocalDateTime fechaCita,
                   LocalDateTime fechaSolicitudCita, String clienteEmail, String estilistaNombre, String nombresServicios) {
        this.idCita = idCita;
        this.estadoCita = estadoCita;
        this.fechaCita = fechaCita;
        this.fechaSolicitudCita = fechaSolicitudCita;
        this.clienteEmail = clienteEmail;
        this.estilistaNombre = estilistaNombre;
        this.nombresServicios = nombresServicios;
    }

    public double getPrecioTotal() {
        return precioTotal;
    }

    public void setPrecioTotal(double precioTotal) {
        this.precioTotal = precioTotal;
    }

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

    public LocalDateTime getFechaCita() {
        return fechaCita;
    }

    public void setFechaCita(LocalDateTime fechaCita) {
        this.fechaCita = fechaCita;
    }

    public LocalDateTime getFechaSolicitudCita() {
        return fechaSolicitudCita;
    }

    public void setFechaSolicitudCita(LocalDateTime fechaSolicitudCita) {
        this.fechaSolicitudCita = fechaSolicitudCita;
    }

    public String getClienteEmail() {
        return clienteEmail;
    }

    public void setClienteEmail(String clienteEmail) {
        this.clienteEmail = clienteEmail;
    }

    public String getEstilistaNombre() {
        return estilistaNombre;
    }

    public void setEstilistaNombre(String estilistaNombre) {
        this.estilistaNombre = estilistaNombre;
    }

    public String getNombresServicios() {
        return nombresServicios;
    }

    public void setNombresServicios(String nombresServicios) {
        this.nombresServicios = nombresServicios;
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
    }
}
