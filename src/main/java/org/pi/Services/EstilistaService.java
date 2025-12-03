package org.pi.Services;
<<<<<<< HEAD

import org.pi.Models.Estilista;
=======
import org.pi.Models.Cita;
import org.pi.Models.Estilista;
import org.pi.Models.Horario;
import org.pi.Models.Servicio;
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
import org.pi.Repositories.EstilistaRepository;
import org.pi.dto.EstilistaDTO;

import java.sql.SQLException;
import java.util.List;
<<<<<<< HEAD
=======
import java.util.NoSuchElementException;
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8

public class EstilistaService {
    private final EstilistaRepository estilistaRepository;

    public EstilistaService(EstilistaRepository estilistaRepository) {
        this.estilistaRepository = estilistaRepository;
    }

<<<<<<< HEAD
    public List<EstilistaDTO> findAll() throws SQLException {
        return estilistaRepository.findAll();
    }

    public EstilistaDTO findById(int id) throws SQLException {
        return estilistaRepository.findById(id);
    }

    public Estilista create(Estilista estilista) throws SQLException {
        return estilistaRepository.save(estilista);
    }

    public boolean update(int id, Estilista estilista) throws SQLException {
        estilista.setIdEmpleado(id);
        return estilistaRepository.update(estilista);
    }

    public boolean delete(int id) throws SQLException, IllegalStateException {
        // Regla de negocio: No eliminar si tiene citas pendientes o confirmadas.
        if (estilistaRepository.hasCitas(id)) {
            throw new IllegalStateException("No se puede eliminar el estilista porque tiene citas activas.");
        }
        return estilistaRepository.delete(id);
    }

    public List<EstilistaDTO> getEstilistasByServicio(int idServicio) throws SQLException {
        return estilistaRepository.findEstilistasByServicio(idServicio);
    }
    // ✅ NUEVO
    public boolean createServicio(int idEstilista, int idServicio) throws SQLException {
        return estilistaRepository.asignarServicio(idEstilista, idServicio);
    }

    // ✅ NUEVO
    public boolean createHorario(int idEstilista, String dia, String inicio, String fin) throws SQLException {
        return estilistaRepository.asignarHorario(idEstilista, dia, inicio, fin);
    }
}
=======

    public List<EstilistaDTO> findAllEstilistas() throws SQLException {
        return estilistaRepository.findAllEstilistas();
    }

    public List<Estilista> findEstilistaServicio(int idServicio, Cita fecha)throws SQLException{
        return estilistaRepository.findEstilistasServicios(idServicio, fecha);
    }

    public EstilistaDTO findEstilistaById(int id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("El ID del estilista debe ser mayor a cero");
        }

        EstilistaDTO estilista = estilistaRepository.findEstilistaById(id);
        if (estilista == null) {
            throw new NoSuchElementException("No se encontró el estilista con el ID especificado");
        }
        return estilista;
    }

    public List<Horario> findHorarios(int idEstilista) throws SQLException {
        if (idEstilista <= 0) {
            throw new IllegalArgumentException("El ID del estilista debe ser mayor a cero");
        }

        List<Horario> horarios = estilistaRepository.findHorarios(idEstilista);
        if (horarios.isEmpty()) {
            throw new NoSuchElementException("El estilista no tiene horarios asignados");
        }

        return horarios;
    }

    public List<Servicio> findServicios(int idEstilista) throws SQLException {
        if (idEstilista <= 0) {
            throw new IllegalArgumentException("El ID del estilista debe ser mayor a cero");
        }

        List<Servicio> servicios = estilistaRepository.findServicios(idEstilista);
        if (servicios.isEmpty()) {
            throw new NoSuchElementException("El estilista no tiene servicios asignados");
        }

        return servicios;
    }

    public void saveHorario(Estilista estilista) throws SQLException {
        if (estilista.getIdEmpleado() <= 0) {
            throw new IllegalArgumentException("El ID del estilista debe ser mayor a cero");
        }
        if (estilista.getIdHorario() <= 0) {
            throw new IllegalArgumentException("El ID del horario debe ser mayor a cero");
        }

        // Evitar asignación duplicada
        List<Horario> horariosExistentes = estilistaRepository.findHorarios(estilista.getIdEmpleado());
        boolean yaAsignado = horariosExistentes.stream()
                .anyMatch(h -> h.getIdHorario() == estilista.getIdHorario());

        if (yaAsignado) {
            throw new IllegalArgumentException("El horario ya está asignado a este estilista");
        }

        estilistaRepository.saveHorarios(estilista);
    }

    public void saveServicio(Estilista estilista) throws SQLException {
        if (estilista.getIdEmpleado() <= 0) {
            throw new IllegalArgumentException("El ID del estilista debe ser mayor a cero");
        }
        if (estilista.getIdServicio() <= 0) {
            throw new IllegalArgumentException("El ID del servicio debe ser mayor a cero");
        }

        // Evitar asignación duplicada
        List<Servicio> serviciosExistentes = estilistaRepository.findServicios(estilista.getIdEmpleado());
        boolean yaAsignado = serviciosExistentes.stream()
                .anyMatch(s -> s.getIdServicio() == estilista.getIdServicio());

        if (yaAsignado) {
            throw new IllegalArgumentException("El servicio ya está asignado a este estilista");
        }

        estilistaRepository.saveServicios(estilista);
    }
}

>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
