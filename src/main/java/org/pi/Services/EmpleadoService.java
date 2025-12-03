package org.pi.Services;
<<<<<<< HEAD

import org.pi.Models.Empleado;
import org.pi.Repositories.EmpleadoRepository;
import java.sql.SQLException;
import java.util.List;

=======
import org.pi.Models.Empleado;
import org.pi.Repositories.EmpleadoRepository;

import java.sql.SQLException;
import java.util.List;

import java.util.NoSuchElementException;

>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
public class EmpleadoService {
    private final EmpleadoRepository empleadoRepository;

    public EmpleadoService(EmpleadoRepository empleadoRepository) {
        this.empleadoRepository = empleadoRepository;
    }

<<<<<<< HEAD
    // ✅ Obtener todos los empleados
    public List<Empleado> getAll() throws SQLException {
        return empleadoRepository.findAll();
    }

    // ✅ Obtener por ID
    public Empleado getById(int id) throws SQLException {
        return empleadoRepository.findById(id);
    }

    // ✅ Obtener por Rol (Ej: solo estilistas)
    public List<Empleado> getByRol(int idRol) throws SQLException {
        return empleadoRepository.findByRol(idRol);
    }

    // ✅ Crear nuevo empleado
    public Empleado create(Empleado empleado) throws SQLException {
        return empleadoRepository.save(empleado);
    }

    // ✅ Actualizar empleado
    public boolean update(Empleado empleado) throws SQLException {
        return empleadoRepository.update(empleado);
    }

    // ✅ Eliminar empleado
    public boolean delete(int id) throws SQLException {
        return empleadoRepository.delete(id);
    }
    public Empleado findById(int id) throws SQLException {
        return empleadoRepository.findById(id);
    }

}
=======
    public List<Empleado> findAll(int idRol) throws SQLException {
        if (idRol <= 0) {
            throw new IllegalArgumentException("El id del rol debe ser mayor a cero");
        }
        return empleadoRepository.findAll(idRol);
    }


    public Empleado findById(int id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("El id del empleado debe ser mayor a cero");
        }
        Empleado empleado = empleadoRepository.findById(id);
        if (empleado == null) {
            throw new NoSuchElementException("No se encontró el empleado con el id: " + id);
        }
        return empleado;
    }




   

}
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
