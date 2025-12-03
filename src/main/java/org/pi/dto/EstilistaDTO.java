package org.pi.dto;

<<<<<<< HEAD
import java.util.List;

public class EstilistaDTO {
    private int idEstilista;
    private String nombre;
    private String especialidad;
    private String telefono;
    private String email;
    private boolean activo;
    private double valoracionPromedio;
    private int totalValoraciones;
    private List<HorarioDTO> horarios;

    // Getters y Setters
    public int getIdEstilista() { return idEstilista; }
    public void setIdEstilista(int idEstilista) { this.idEstilista = idEstilista; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }
    public double getValoracionPromedio() { return valoracionPromedio; }
    public void setValoracionPromedio(double valoracionPromedio) { this.valoracionPromedio = valoracionPromedio; }
    public int getTotalValoraciones() { return totalValoraciones; }
    public void setTotalValoraciones(int totalValoraciones) { this.totalValoraciones = totalValoraciones; }
    public List<HorarioDTO> getHorarios() { return horarios; }
    public void setHorarios(List<HorarioDTO> horarios) { this.horarios = horarios; }
=======
public class EstilistaDTO {
        private int idEmpleado;
        private String nombre;
        private String telefono;
        private String emailUsuario;
        private String horarios;
        private String servicios;

        // ... Constructor, Getters y Setters


    public EstilistaDTO() {
    }

    public EstilistaDTO(int idEmpleado, String nombre, String telefono, String emailUsuario, String horarios, String servicios) {
        this.idEmpleado = idEmpleado;
        this.nombre = nombre;
        this.telefono = telefono;
        this.emailUsuario = emailUsuario;
        this.horarios = horarios;
        this.servicios = servicios;
    }

    public int getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(int idEmpleado) {
        this.idEmpleado = idEmpleado;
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

    public String getEmailUsuario() {
        return emailUsuario;
    }

    public void setEmailUsuario(String emailUsuario) {
        this.emailUsuario = emailUsuario;
    }

    public String getHorarios() {
        return horarios;
    }

    public void setHorarios(String horarios) {
        this.horarios = horarios;
    }

    public String getServicios() {
        return servicios;
    }

    public void setServicios(String servicios) {
        this.servicios = servicios;
    }
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
}
