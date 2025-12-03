package org.pi.Services;
<<<<<<< HEAD

import org.pi.Models.Promocion;
import org.pi.Models.Servicio;
import org.pi.Repositories.PromocionRepository;
import org.pi.dto.PromocionDTO;
import org.pi.dto.ServicioPromocionDTO;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;
=======
import org.pi.Models.Promocion;
import org.pi.Models.Servicio;
import org.pi.Repositories.PromocionRepository;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8

public class PromocionService {
    private final PromocionRepository promocionRepository;

    public PromocionService(PromocionRepository promocionRepository) {
        this.promocionRepository = promocionRepository;
    }

<<<<<<< HEAD
    private PromocionDTO toDTO(Promocion promo) {
        PromocionDTO dto = new PromocionDTO();
        dto.setIdPromocion(promo.getIdPromocion());
        dto.setNombre(promo.getNombrePromocion());
        // El campo 'descripcion' no existe en el modelo Promocion.java
        dto.setPorcentajeDescuento(BigDecimal.valueOf(promo.getDescuento()));
        dto.setFechaInicio(promo.getFechaInicio());
        dto.setFechaFin(promo.getFechaFin());
        
        LocalDate hoy = LocalDate.now();
        boolean enRango = !hoy.isBefore(promo.getFechaInicio()) && !hoy.isAfter(promo.getFechaFin());
        // El campo 'activo' no existe en el modelo Promocion.java, asumimos que si está en rango, está activa
        dto.setActiva(enRango);
        
        return dto;
    }

    public List<PromocionDTO> findAll() throws SQLException {
        return promocionRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public PromocionDTO findById(int id) throws SQLException {
        Promocion promo = promocionRepository.findById(id);
        if (promo == null) return null;

        PromocionDTO dto = toDTO(promo);
        dto.setServicios(getServiciosConDescuento(id, BigDecimal.valueOf(promo.getDescuento())));
        return dto;
    }

    public Promocion create(Promocion promo) throws SQLException {
        return promocionRepository.save(promo);
    }

    public boolean update(int id, Promocion promo) throws SQLException {
        promo.setIdPromocion(id);
        return promocionRepository.update(promo);
    }

    public boolean delete(int id) throws SQLException {
        return promocionRepository.delete(id);
    }

    public boolean addServicioToPromocion(int idPromocion, int idServicio) throws SQLException {
        return promocionRepository.addServicioToPromocion(idPromocion, idServicio);
    }

    public List<ServicioPromocionDTO> getServiciosConDescuento(int idPromocion, BigDecimal descuento) throws SQLException {
        List<Servicio> servicios = promocionRepository.findServiciosByPromocionId(idPromocion);
        BigDecimal cien = new BigDecimal("100");
        BigDecimal factorDescuento = cien.subtract(descuento).divide(cien, 2, RoundingMode.HALF_UP);

        return servicios.stream().map(s -> {
            ServicioPromocionDTO dto = new ServicioPromocionDTO();
            dto.setIdServicio(s.getIdServicio());
            dto.setNombre(s.getNombreServicio());
            dto.setPrecioOriginal(BigDecimal.valueOf(s.getPrecio()));
            dto.setDescuento(descuento);
            dto.setPrecioConDescuento(dto.getPrecioOriginal().multiply(factorDescuento).setScale(2, RoundingMode.HALF_UP));
            return dto;
        }).collect(Collectors.toList());
    }
}
=======
    public List<Promocion> findAll() throws SQLException {
        return promocionRepository.findAll();
    }


    public Promocion findById(int id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("El ID de la promoción debe ser mayor a cero");
        }

        Promocion promocion = promocionRepository.find(id);
        if (promocion == null) {
            throw new NoSuchElementException("No se encontró la promoción con el ID especificado");
        }
        return promocion;
    }


    public int save(Promocion promocion) throws SQLException {
        validarPromocion(promocion);
        return promocionRepository.save(promocion);
    }

    public void update(Promocion promocion) throws SQLException {
        if (promocion.getIdPromocion() <= 0) {
            throw new IllegalArgumentException("El ID de la promoción debe ser válido para actualizar");
        }
        validarPromocion(promocion);
        promocionRepository.update(promocion);
    }

    public void delete(int id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("El ID de la promoción debe ser mayor a cero");
        }
        promocionRepository.delete(id);
    }

    public List<Servicio> findServicios(int idPromocion) throws SQLException {
        if (idPromocion <= 0) {
            throw new IllegalArgumentException("El ID de la promoción debe ser mayor a cero");
        }

        List<Servicio> servicios = promocionRepository.findServicios(idPromocion);
        if (servicios.isEmpty()) {
            throw new NoSuchElementException("La promoción no tiene servicios asignados");
        }

        return servicios;
    }

    public void saveServicio(Promocion promocion) throws SQLException {
        if (promocion.getIdPromocion() <= 0) {
            throw new IllegalArgumentException("El ID de la promoción debe ser mayor a cero");
        }
        if (promocion.getIdServicio() <= 0) {
            throw new IllegalArgumentException("El ID del servicio debe ser mayor a cero");
        }

        // Evitar duplicados
        List<Servicio> serviciosExistentes = promocionRepository.findServicios(promocion.getIdPromocion());
        boolean yaAsignado = serviciosExistentes.stream()
                .anyMatch(s -> s.getIdServicio() == promocion.getIdServicio());

        if (yaAsignado) {
            throw new IllegalArgumentException("El servicio ya está asignado a esta promoción");
        }

        promocionRepository.saveServicios(promocion);
    }


    //Validación interna de campos de promoción
    private void validarPromocion(Promocion p) {
        if (p.getNombrePromocion() == null || p.getNombrePromocion().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la promoción es obligatorio");
        }
        if (p.getTipoDescuento() == null || p.getTipoDescuento().trim().isEmpty()) {
            throw new IllegalArgumentException("El tipo de descuento es obligatorio");
        }
        if (p.getDescuento() <= 0) {
            throw new IllegalArgumentException("El valor del descuento debe ser mayor a cero");
        }
        if (p.getFechaInicio() == null || p.getFechaFin() == null) {
            throw new IllegalArgumentException("Las fechas de inicio y fin son obligatorias");
        }
        if (p.getFechaFin().isBefore(p.getFechaInicio())) {
            throw new IllegalArgumentException("La fecha de fin no puede ser anterior a la de inicio");
        }
        if (p.getFechaFin().isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("La promoción no puede tener una fecha de fin en el pasado");
        }
    }
}

>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
