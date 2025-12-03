package org.pi.Services;

<<<<<<< HEAD
import org.pi.Models.Horario;
import org.pi.Repositories.HorarioRepository;
import org.pi.dto.HorarioDTO;

import java.sql.SQLException;
=======

import org.pi.Models.Horario;
import org.pi.Repositories.HorarioRepository;

import java.sql.SQLException;
import java.time.LocalTime;
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
import java.util.List;

public class HorarioService {

    private final HorarioRepository horarioRepository;

    public HorarioService(HorarioRepository horarioRepository) {
        this.horarioRepository = horarioRepository;
    }

<<<<<<< HEAD
    public List<HorarioDTO> findAll() throws SQLException {
        return horarioRepository.findAll();
    }

    public HorarioDTO findById(int id) throws SQLException {
        return horarioRepository.findById(id);
    }

    public Horario create(Horario horario, int idEstilista) throws SQLException {
        if (idEstilista <= 0) {
            throw new IllegalArgumentException("Se requiere un ID de estilista válido.");
        }
        return horarioRepository.save(horario, idEstilista);
    }

    public boolean update(int id, Horario horario) throws SQLException {
        horario.setIdHorario(id);
        return horarioRepository.update(horario);
    }

    public boolean delete(int id) throws SQLException {
        return horarioRepository.softDelete(id);
    }
}
=======
    public List<Horario> findAll() throws SQLException {
        return horarioRepository.findAll();
    }


    public int save(Horario horario) throws SQLException {
        // Validaciones
        if (horario.getHoraInicio() == null || horario.getHoraFin() == null) {
            throw new IllegalArgumentException("Las horas de inicio y fin no pueden ser nulas.");
        }
        if (horario.getHoraFin().isBefore(horario.getHoraInicio())) {
            throw new IllegalArgumentException("La hora de fin no puede ser anterior a la de inicio.");
        }
        if (horario.getDiaSemana() == null || horario.getDiaSemana().isBlank()) {
            throw new IllegalArgumentException("El día de la semana es obligatorio.");
        }

        return horarioRepository.save(horario);
    }


    public void delete(int id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("El ID debe ser mayor a cero.");
        }
        horarioRepository.delete(id);
    }


    public void update(Horario horario) throws SQLException {
        if (horario.getIdHorario() <= 0) {
            throw new IllegalArgumentException("El ID del horario es inválido.");
        }
        if (horario.getHoraInicio() == null || horario.getHoraFin() == null) {
            throw new IllegalArgumentException("Las horas de inicio y fin no pueden ser nulas.");
        }
        if (horario.getHoraFin().isBefore(horario.getHoraInicio())) {
            throw new IllegalArgumentException("La hora de fin no puede ser anterior a la de inicio.");
        }
        if (horario.getDiaSemana() == null || horario.getDiaSemana().isBlank()) {
            throw new IllegalArgumentException("El día de la semana es obligatorio.");
        }

        horarioRepository.update(horario);
    }
}

>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
