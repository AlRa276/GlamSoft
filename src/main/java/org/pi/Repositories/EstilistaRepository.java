package org.pi.Repositories;

import org.pi.Config.DBconfig;
<<<<<<< HEAD
import org.pi.Models.Estilista;
import org.pi.dto.EstilistaDTO;
import org.pi.dto.HorarioDTO;

import java.sql.*;
=======
import org.pi.Models.*;
import org.pi.dto.EstilistaDTO;

import java.sql.*;
import java.time.LocalTime;
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
import java.util.ArrayList;
import java.util.List;

public class EstilistaRepository {

<<<<<<< HEAD
    public List<EstilistaDTO> findAll() throws SQLException {
        List<EstilistaDTO> estilistas = new ArrayList<>();
        String sql = "SELECT " +
                "e.id_empleado, e.nombre, e.puesto AS especialidad, e.telefono, u.email, e.activo, " +
                "COALESCE(AVG(v.puntuacion), 0) AS valoracion_promedio, " +
                "COUNT(DISTINCT v.id_valoracion) AS total_valoraciones " +
                "FROM empleado e " +
                "JOIN usuario u ON e.id_usuario = u.id_usuario " +
                "LEFT JOIN cita c ON e.id_empleado = c.id_estilista " +
                "LEFT JOIN valoracion v ON c.id_cita = v.id_cita " +
                "WHERE u.id_rol = 2 AND e.activo = TRUE " + // Rol Estilista = 2
                "GROUP BY e.id_empleado, e.nombre, e.puesto, e.telefono, u.email, e.activo";

        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                EstilistaDTO dto = new EstilistaDTO();
                dto.setIdEstilista(rs.getInt("id_empleado"));
                dto.setNombre(rs.getString("nombre"));
                dto.setEspecialidad(rs.getString("especialidad"));
                dto.setTelefono(rs.getString("telefono"));
                dto.setEmail(rs.getString("email"));
                dto.setActivo(rs.getBoolean("activo"));
                dto.setValoracionPromedio(rs.getDouble("valoracion_promedio"));
                dto.setTotalValoraciones(rs.getInt("total_valoraciones"));
=======
    public List<EstilistaDTO> findAllEstilistas() throws SQLException {
        List<EstilistaDTO> estilistas = new ArrayList<>();

        String sql = "SELECT "
                + "    e.id_empleado, "
                + "    e.nombre, "
                + "    e.telefono, "
                + "    u.email AS email_usuario, "
                + "    GROUP_CONCAT(DISTINCT s.nombre_servicio SEPARATOR ', ') AS nombres_servicios, "
                + "    GROUP_CONCAT(DISTINCT CONCAT(h.dia_semana, ' ', TIME_FORMAT(h.hora_inicio, '%H:%i'), '-', TIME_FORMAT(h.hora_fin, '%H:%i')) SEPARATOR '; ') AS horarios_completos "
                + "FROM empleado e "
                + "JOIN usuario u ON e.id_usuario = u.id_usuario "
                + "LEFT JOIN estilista_servicio es ON e.id_empleado = es.id_estilista "
                + "LEFT JOIN servicio s ON es.id_servicio = s.id_servicio "
                + "LEFT JOIN estilista_horario eh ON e.id_empleado = eh.id_estilista "
                + "LEFT JOIN horario h ON eh.id_horario = h.id_horario "
                + "GROUP BY e.id_empleado, e.nombre, e.telefono, u.email "
                + "ORDER BY e.nombre";

        try (
                Connection conn = DBconfig.getDataSource().getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()
        ) {
            while (rs.next()) {
                EstilistaDTO dto = new EstilistaDTO();
                dto.setIdEmpleado(rs.getInt("id_empleado"));
                dto.setNombre(rs.getString("nombre"));
                dto.setTelefono(rs.getString("telefono"));
                dto.setEmailUsuario(rs.getString("email_usuario"));
                dto.setServicios(rs.getString("nombres_servicios"));
                dto.setHorarios(rs.getString("horarios_completos"));
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
                estilistas.add(dto);
            }
        }
        return estilistas;
    }

<<<<<<< HEAD
    public EstilistaDTO findById(int id) throws SQLException {
        EstilistaDTO dto = null;
        String sql = "SELECT " +
                "e.id_empleado, e.nombre, e.puesto AS especialidad, e.telefono, u.email, e.activo, " +
                "COALESCE(AVG(v.puntuacion), 0) AS valoracion_promedio " +
                "FROM empleado e " +
                "JOIN usuario u ON e.id_usuario = u.id_usuario " +
                "LEFT JOIN cita c ON e.id_empleado = c.id_estilista " +
                "LEFT JOIN valoracion v ON c.id_cita = v.id_cita " +
                "WHERE e.id_empleado = ? AND u.id_rol = 2 " +
                "GROUP BY e.id_empleado";

        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
=======
    public EstilistaDTO findEstilistaById(int id) throws SQLException {
        EstilistaDTO dto = null;
        String sql = "SELECT "
                + "    e.id_empleado, "
                + "    e.nombre, "
                + "    e.telefono, "
                + "    u.email AS email_usuario, "
                + "    GROUP_CONCAT(DISTINCT s.nombre_servicio SEPARATOR ', ') AS nombres_servicios, "
                + "    GROUP_CONCAT(DISTINCT CONCAT(h.dia_semana, ' ', TIME_FORMAT(h.hora_inicio, '%H:%i'), '-', TIME_FORMAT(h.hora_fin, '%H:%i')) SEPARATOR '; ') AS horarios_completos "
                + "FROM empleado e "
                + "JOIN usuario u ON e.id_usuario = u.id_usuario "
                + "LEFT JOIN estilista_servicio es ON e.id_empleado = es.id_estilista "
                + "LEFT JOIN servicio s ON es.id_servicio = s.id_servicio "
                + "LEFT JOIN estilista_horario eh ON e.id_empleado = eh.id_estilista "
                + "LEFT JOIN horario h ON eh.id_horario = h.id_horario "
                + "WHERE e.id_empleado = ? "
                + "GROUP BY e.id_empleado, e.nombre, e.telefono, u.email";

        try (
                Connection conn = DBconfig.getDataSource().getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    dto = new EstilistaDTO();
<<<<<<< HEAD
                    dto.setIdEstilista(rs.getInt("id_empleado"));
                    dto.setNombre(rs.getString("nombre"));
                    dto.setEspecialidad(rs.getString("especialidad"));
                    dto.setTelefono(rs.getString("telefono"));
                    dto.setEmail(rs.getString("email"));
                    dto.setActivo(rs.getBoolean("activo"));
                    dto.setValoracionPromedio(rs.getDouble("valoracion_promedio"));
                    dto.setHorarios(findHorariosForEstilista(id, conn));
=======
                    dto.setIdEmpleado(rs.getInt("id_empleado"));
                    dto.setNombre(rs.getString("nombre"));
                    dto.setTelefono(rs.getString("telefono"));
                    dto.setEmailUsuario(rs.getString("email_usuario"));
                    dto.setServicios(rs.getString("nombres_servicios"));
                    dto.setHorarios(rs.getString("horarios_completos"));
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
                }
            }
        }
        return dto;
    }

<<<<<<< HEAD
    private List<HorarioDTO> findHorariosForEstilista(int idEstilista, Connection conn) throws SQLException {
        List<HorarioDTO> horarios = new ArrayList<>();
        String sql = "SELECT h.dia_semana, h.hora_inicio, h.hora_fin " +
                     "FROM estilista_horario eh " +
                     "JOIN horario h ON eh.id_horario = h.id_horario " +
                     "WHERE eh.id_estilista = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idEstilista);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    horarios.add(new HorarioDTO(
                        rs.getString("dia_semana"),
                        rs.getTime("hora_inicio").toLocalTime(),
                        rs.getTime("hora_fin").toLocalTime()
                    ));
=======
    public List<Horario> findHorarios(int idEstilista) throws SQLException {
        List<Horario> horarios = new ArrayList<>();
        String sql = "SELECT h.id_horario, h.dia_semana, h.hora_inicio, h.hora_fin " +
                "FROM empleado e INNER JOIN estilista_horario eh ON e.id_empleado = eh.id_estilista " +
                "INNER JOIN horario h ON eh.id_horario = h.id_horario " +
                "WHERE e.id_empleado = ? ";
        try (
                Connection conn = DBconfig.getDataSource().getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
        ) {
            stmt.setInt(1, idEstilista);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    int idHorario = rs.getInt("id_horario");
                    String diaSemana = rs.getString("dia_semana");
                    Time horaI = rs.getTime("hora_inicio");
                    LocalTime horaInicio = horaI.toLocalTime();
                    Time horaF = rs.getTime("hora_fin");
                    LocalTime horaFin = horaF.toLocalTime();
                    Horario horario1 = new Horario(idHorario, horaInicio, horaFin, diaSemana);
                    horarios.add(horario1);
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
                }
            }
        }
        return horarios;
    }

<<<<<<< HEAD
    public Estilista save(Estilista estilista) throws SQLException {
        String sqlUsuario = "INSERT INTO usuario (nombre, email, telefono, password, id_rol) VALUES (?, ?, ?, ?, ?)";
        String sqlEmpleado = "INSERT INTO empleado (id_usuario, nombre, telefono, imagen_perfil, puesto) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBconfig.getDataSource().getConnection()) {
            try {
                conn.setAutoCommit(false);
                
                try (PreparedStatement stmtUsuario = conn.prepareStatement(sqlUsuario, Statement.RETURN_GENERATED_KEYS)) {
                    stmtUsuario.setString(1, estilista.getNombre());
                    stmtUsuario.setString(2, estilista.getEmail());
                    stmtUsuario.setString(3, estilista.getTelefono());
                    stmtUsuario.setString(4, estilista.getPassword());
                    stmtUsuario.setInt(5, 2); // Rol Estilista
                    stmtUsuario.executeUpdate();
                    try (ResultSet rs = stmtUsuario.getGeneratedKeys()) {
                        if (rs.next()) estilista.setIdUsuario(rs.getInt(1));
                        else throw new SQLException("No se generó id_usuario");
                    }
                }

                try (PreparedStatement stmtEmpleado = conn.prepareStatement(sqlEmpleado, Statement.RETURN_GENERATED_KEYS)) {
                    stmtEmpleado.setInt(1, estilista.getIdUsuario());
                    stmtEmpleado.setString(2, estilista.getNombre());
                    stmtEmpleado.setString(3, estilista.getTelefono());
                    stmtEmpleado.setString(4, estilista.getImagenPerfil());
                    stmtEmpleado.setString(5, estilista.getPuesto());
                    stmtEmpleado.executeUpdate();
                    try (ResultSet rs = stmtEmpleado.getGeneratedKeys()) {
                        if (rs.next()) estilista.setIdEmpleado(rs.getInt(1));
                    }
                }
                
                conn.commit();
                return estilista;
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        }
    }

    public boolean update(Estilista estilista) throws SQLException {
        String sql = "UPDATE empleado SET nombre = ?, telefono = ?, imagen_perfil = ?, puesto = ? WHERE id_empleado = ?";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, estilista.getNombre());
            stmt.setString(2, estilista.getTelefono());
            stmt.setString(3, estilista.getImagenPerfil());
            stmt.setString(4, estilista.getPuesto());
            stmt.setInt(5, estilista.getIdEmpleado());
            return stmt.executeUpdate() > 0;
        }
    }

    public boolean hasCitas(int idEstilista) throws SQLException {
        String sql = "SELECT 1 FROM cita WHERE id_estilista = ? AND estado_cita IN ('PENDIENTE', 'CONFIRMADA') LIMIT 1";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idEstilista);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        }
    }

    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM empleado WHERE id_empleado = ?";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        }
    }

    public List<EstilistaDTO> findEstilistasByServicio(int idServicio) throws SQLException {
        List<EstilistaDTO> estilistas = new ArrayList<>();
        String sql = "SELECT e.id_empleado, e.nombre, e.puesto AS especialidad, u.email, e.activo " +
                     "FROM empleado e " +
                     "JOIN usuario u ON e.id_usuario = u.id_usuario " +
                     "JOIN estilista_servicio es ON e.id_empleado = es.id_estilista " +
                     "WHERE es.id_servicio = ? AND e.activo = TRUE AND u.id_rol = 2";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idServicio);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    EstilistaDTO dto = new EstilistaDTO();
                    dto.setIdEstilista(rs.getInt("id_empleado"));
                    dto.setNombre(rs.getString("nombre"));
                    dto.setEspecialidad(rs.getString("especialidad"));
                    dto.setEmail(rs.getString("email"));
                    dto.setActivo(rs.getBoolean("activo"));
                    estilistas.add(dto);
                }
=======
    public List<Servicio> findServicios(int idEstilista) throws SQLException {
        List<Servicio> servicios = new ArrayList<>();
        String sql = " SELECT s.id_servicio, s.nombre_servicio, s.descripcion " +
                "FROM empleado e INNER JOIN estilista_servicio es ON e.id_empleado = es.id_estilista " +
                "INNER JOIN servicio s ON es.id_servicio = s.id_servicio " +
                "WHERE e.id_empleado = ?";
        try (
                Connection conn = DBconfig.getDataSource().getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
        ) {
            stmt.setInt(1, idEstilista);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    int idServicio = rs.getInt("id_servicio");
                    String nombreServicio = rs.getString("nombre_servicio");
                    String descripcion = rs.getString("descripcion");
                    Servicio servicio = new Servicio(idServicio, nombreServicio, descripcion);
                    servicios.add(servicio);
                }
            }
        }
        return servicios;
    }

    // Lista de estilistas disponibles para un servicio en una fecha/hora específica
    public List<Estilista> findEstilistasServicios(int idServicio, Cita fechaCita) throws SQLException {
        List<Estilista> estilistas = new ArrayList<>();

        // Se usa WEEKDAY: 0=Lunes, 1=Martes, ..., 6=Domingo
        String sql = "SELECT DISTINCT e.nombre, e.imagen_perfil " +
                "FROM empleado e " +
                "JOIN estilista_servicio es ON e.id_empleado = es.id_estilista " +
                "JOIN servicio s ON es.id_servicio = s.id_servicio " +
                "JOIN estilista_horario eh ON e.id_empleado = eh.id_estilista " +
                "JOIN horario h ON eh.id_horario = h.id_horario " +
                "WHERE s.id_servicio = ? " +
                "  AND h.dia_semana = ELT(WEEKDAY(?) + 1, 'Lunes', 'Martes', 'Miercoles', 'Jueves', 'Viernes', 'Sabado', 'Domingo') " +
                "  AND TIME(?) BETWEEN h.hora_inicio AND h.hora_fin";

        try (
                Connection conn = DBconfig.getDataSource().getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
        ) {
            stmt.setInt(1, idServicio);
            // Timestamp completo para WEEKDAY
            stmt.setTimestamp(2, Timestamp.valueOf(fechaCita.getFechaCita()));
            // Timestamp completo para TIME() extraction
            stmt.setTimestamp(3, Timestamp.valueOf(fechaCita.getFechaCita()));

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Estilista estilista = new Estilista();
                estilista.setNombre(rs.getString("nombre"));
                estilista.setImagenPerfil(rs.getString("imagen_perfil"));
                estilistas.add(estilista);
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
            }
        }
        return estilistas;
    }
<<<<<<< HEAD
    // ✅ NUEVO: Asignar un servicio al estilista
    public boolean asignarServicio(int idEstilista, int idServicio) throws SQLException {
        String sql = "INSERT INTO estilista_servicio (id_estilista, id_servicio) VALUES (?, ?)";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idEstilista);
            stmt.setInt(2, idServicio);
            // Si ya existe la relación, el catch lo ignorará
            return stmt.executeUpdate() > 0;
        } catch (SQLIntegrityConstraintViolationException e) {
            return true; // Ya estaba asignado, contamos como éxito
        }
    }

    // ✅ NUEVO: Asignar un horario (Busca si existe el horario, si no lo crea, y luego vincula)
    public boolean asignarHorario(int idEstilista, String dia, String inicio, String fin) throws SQLException {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        int idHorario = 0;

        try {
            conn = DBconfig.getDataSource().getConnection();

            // 1. Verificar si el horario ya existe en la tabla 'horario'
            String sqlCheck = "SELECT id_horario FROM horario WHERE dia_semana = ? AND hora_inicio = ? AND hora_fin = ?";
            stmt = conn.prepareStatement(sqlCheck);
            stmt.setString(1, dia);
            stmt.setString(2, inicio);
            stmt.setString(3, fin);
            rs = stmt.executeQuery();

            if (rs.next()) {
                idHorario = rs.getInt("id_horario");
            } else {
                // 2. Si no existe, crearlo
                // Cerramos recursos previos
                rs.close();
                stmt.close();

                String sqlInsert = "INSERT INTO horario (dia_semana, hora_inicio, hora_fin) VALUES (?, ?, ?)";
                stmt = conn.prepareStatement(sqlInsert, Statement.RETURN_GENERATED_KEYS);
                stmt.setString(1, dia);
                stmt.setString(2, inicio);
                stmt.setString(3, fin);
                stmt.executeUpdate();

                rs = stmt.getGeneratedKeys();
                if (rs.next()) {
                    idHorario = rs.getInt(1);
                }
            }

            // 3. Vincular en tabla intermedia 'estilista_horario'
            if (idHorario > 0) {
                // Cerramos resources previos
                stmt.close();

                String sqlLink = "INSERT INTO estilista_horario (id_estilista, id_horario) VALUES (?, ?)";
                stmt = conn.prepareStatement(sqlLink);
                stmt.setInt(1, idEstilista);
                stmt.setInt(2, idHorario);
                return stmt.executeUpdate() > 0;
            }
            return false;

        } catch (SQLIntegrityConstraintViolationException e) {
            return true; // Ya estaba asignado
        } finally {
            if (rs != null) rs.close();
            if (stmt != null) stmt.close();
            if (conn != null) conn.close();
        }
    }
}
=======

    public void saveHorarios(Estilista estilista) throws SQLException {
        String sql = "INSERT INTO estilista_horario(id_estilista, id_horario) VALUES (?,?)";
        try (
                Connection conn = DBconfig.getDataSource().getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
        ) {
            stmt.setInt(1, estilista.getIdEmpleado());
            stmt.setInt(2, estilista.getIdHorario());
            int filasAfectadas = stmt.executeUpdate();
            if (filasAfectadas == 0) {
                throw new SQLException("La insercion fallo");
            }
        }
    }

    public void saveServicios(Estilista relacion) throws SQLException {
        String sql = "INSERT INTO estilista_servicio(id_estilista, id_servicio) VALUES(?,?)";
        try (
                Connection conn = DBconfig.getDataSource().getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
        ) {
            stmt.setInt(1, relacion.getIdEmpleado());
            stmt.setInt(2, relacion.getIdServicio());
            int filasAfectadas = stmt.executeUpdate();
            if (filasAfectadas == 0) {
                throw new SQLException("La insercion fallo");
            }
        }
    }
}
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
