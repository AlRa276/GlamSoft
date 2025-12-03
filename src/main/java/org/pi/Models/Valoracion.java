package org.pi.Models;

<<<<<<< HEAD
import java.math.BigDecimal;

public class Valoracion {
    private int idValoracion;
    private BigDecimal puntuacion;
    private String comentario;
=======
public class Valoracion {
    private int idValoracion;
    private double puntuacion;
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
    private int idCita;
    private int  idCliente;
    private int idServicio;

    public Valoracion() {
    }

<<<<<<< HEAD
    public Valoracion(int idValoracion, BigDecimal puntuacion, String comentario, int idCita, int idCliente, int idServicio) {
        this.idValoracion = idValoracion;
        this.puntuacion = puntuacion;
        this.comentario = comentario;
=======
    public Valoracion(int idValoracion, double puntuacion, int idCita, int idCliente, int idServicio) {
        this.idValoracion = idValoracion;
        this.puntuacion = puntuacion;
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
        this.idCita = idCita;
        this.idCliente = idCliente;
        this.idServicio = idServicio;
    }

    public int getIdValoracion() {
        return idValoracion;
    }

    public void setIdValoracion(int idValoracion) {
        this.idValoracion = idValoracion;
    }

<<<<<<< HEAD
    public BigDecimal getPuntuacion() {
        return puntuacion;
    }

    public void setPuntuacion(BigDecimal puntuacion) {
        this.puntuacion = puntuacion;
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

=======
    public double getPuntuacion() {
        return puntuacion;
    }

    public void setPuntuacion(double puntuacion) {
        this.puntuacion = puntuacion;
    }

>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
    public int getIdCita() {
        return idCita;
    }

    public void setIdCita(int idCita) {
        this.idCita = idCita;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public int getIdServicio() {
        return idServicio;
    }

    public void setIdServicio(int idServicio) {
        this.idServicio = idServicio;
    }
}
