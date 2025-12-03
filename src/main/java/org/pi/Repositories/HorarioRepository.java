package org.pi.Repositories;
<<<<<<< HEAD

import org.pi.Config.DBconfig;
import org.pi.Models.Horario;
import org.pi.dto.HorarioDTO;
=======
import org.pi.Config.DBconfig;
import org.pi.Models.Horario;
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8

import java.sql.*;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class HorarioRepository {
<<<<<<< HEAD

    private HorarioDTO mapResultSetToDTO(ResultSet rs) throws SQLException {
        HorarioDTO dto = new HorarioDTO();
        dto.setIdHorario(rs.getInt("id_horario"));
        dto.setDia(rs.getString("dia_semana"));
        dto.setHoraInicio(rs.getTime("hora_inicio").toLocalTime());
        dto.setHoraFin(rs.getTime("hora_fin").toLocalTime());

        if (hasColumn(rs, "id_estilista")) {
            HorarioDTO.EstilistaDTO estilista = new HorarioDTO.EstilistaDTO();
            estilista.setIdEstilista(rs.getInt("id_estilista"));
            estilista.setNombre(rs.getString("nombre_estilista"));
            dto.setEstilista(estilista);
        }
        return dto;
    }

    public List<HorarioDTO> findAll() throws SQLException {
        List<HorarioDTO> horarios = new ArrayList<>();
        String sql = "SELECT h.*, e.id_empleado as id_estilista, e.nombre as nombre_estilista " +
                     "FROM horario h " +
                     "LEFT JOIN estilista_horario eh ON h.id_horario = eh.id_horario " +
                     "LEFT JOIN empleado e ON eh.id_estilista = e.id_empleado " +
                     "WHERE h.activo = TRUE";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                horarios.add(mapResultSetToDTO(rs));
=======
    //ver todos los horarios
    public List<Horario> findAll()throws SQLException{
        List<Horario> horarios = new ArrayList<>();
        String sql = "SELECT * FROM horario";
        try(
                Connection conn = DBconfig.getDataSource().getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery();
                ){
            while(rs.next()){
                Time inicio = rs.getTime("hora_inicio");
                LocalTime horaInicio = inicio.toLocalTime();
                Time fin = rs.getTime("hora_fin");
                LocalTime horaFin = fin.toLocalTime();
                String diaSemana = rs.getString("dia_semana");
                Horario horario = new Horario(horaInicio, horaFin, diaSemana);
                horarios.add(horario);
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
            }
        }
        return horarios;
    }
<<<<<<< HEAD

    public HorarioDTO findById(int id) throws SQLException {
        String sql = "SELECT h.*, e.id_empleado as id_estilista, e.nombre as nombre_estilista " +
                     "FROM horario h " +
                     "LEFT JOIN estilista_horario eh ON h.id_horario = eh.id_horario " +
                     "LEFT JOIN empleado e ON eh.id_estilista = e.id_empleado " +
                     "WHERE h.id_horario = ? AND h.activo = TRUE";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToDTO(rs);
                }
            }
        }
        return null;
    }

    public Horario save(Horario horario, int idEstilista) throws SQLException {
        String sqlHorario = "INSERT INTO horario(dia_semana, hora_inicio, hora_fin) VALUES(?,?,?)";
        String sqlRelacion = "INSERT INTO estilista_horario(id_estilista, id_horario) VALUES(?,?)";

        try (Connection conn = DBconfig.getDataSource().getConnection()) {
            try {
                conn.setAutoCommit(false);

                // 1. Crear Horario
                try (PreparedStatement stmtHorario = conn.prepareStatement(sqlHorario, Statement.RETURN_GENERATED_KEYS)) {
                    stmtHorario.setString(1, horario.getDiaSemana());
                    stmtHorario.setTime(2, Time.valueOf(horario.getHoraInicio()));
                    stmtHorario.setTime(3, Time.valueOf(horario.getHoraFin()));
                    if (stmtHorario.executeUpdate() > 0) {
                        try (ResultSet rs = stmtHorario.getGeneratedKeys()) {
                            if (rs.next()) horario.setIdHorario(rs.getInt(1));
                        }
                    } else {
                        throw new SQLException("No se pudo guardar el horario.");
                    }
                }

                // 2. Crear Relación
                try (PreparedStatement stmtRelacion = conn.prepareStatement(sqlRelacion)) {
                    stmtRelacion.setInt(1, idEstilista);
                    stmtRelacion.setInt(2, horario.getIdHorario());
                    stmtRelacion.executeUpdate();
                }

                conn.commit();
                return horario;
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        }
    }

    public boolean update(Horario horario) throws SQLException {
        String sql = "UPDATE horario SET hora_inicio = ?, hora_fin = ? WHERE id_horario = ?";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setTime(1, Time.valueOf(horario.getHoraInicio()));
            stmt.setTime(2, Time.valueOf(horario.getHoraFin()));
            stmt.setInt(3, horario.getIdHorario());
            return stmt.executeUpdate() > 0;
        }
    }

    public boolean softDelete(int id) throws SQLException {
        String sql = "UPDATE horario SET activo = FALSE WHERE id_horario = ?";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        }
    }
    
    private boolean hasColumn(ResultSet rs, String columnName) throws SQLException {
        ResultSetMetaData rsmd = rs.getMetaData();
        int columns = rsmd.getColumnCount();
        for (int x = 1; x <= columns; x++) {
            if (columnName.equalsIgnoreCase(rsmd.getColumnName(x))) {
                return true;
            }
        }
        return false;
=======
    //crear
    public int save(Horario horario)throws SQLException{
        String sql = "INSERT INTO horario(hora_inicio, hora_fin, dia_semana) VALUES(?,?,?)";
        try(
                Connection conn = DBconfig.getDataSource().getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
                ){
            LocalTime horaInicio = horario.getHoraInicio();
            stmt.setTime(1,(horaInicio!=null)? Time.valueOf(horaInicio) : null);
            LocalTime horaFin = horario.getHoraFin();
            stmt.setTime(2,(horaFin!=null)? Time.valueOf(horaFin):null);
            stmt.setString(3, horario.getDiaSemana());
            int filasAfectadas = stmt.executeUpdate();
            //verificacion
            if (filasAfectadas == 0){
                System.out.println("falla en la insercion");
            }else {
                System.out.println("creacion exitosa");
            }
            try(ResultSet claves = stmt.getGeneratedKeys()){
                if(claves.next()){
                    int id = claves.getInt(1);
                    return id;
                } else {
                    throw new SQLException("No se encontro id");
                }
            }
        }
    }
    public void delete(int id)throws SQLException{
        String sql = "DELETE FROM horario WHERE id_horario = ?";
        try (
                Connection conn = DBconfig.getDataSource().getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ){
            stmt.setInt(1, id);
            int filasAfectadas = stmt.executeUpdate();
            //verificacion
            if (filasAfectadas == 0){
                System.out.println("No se encontro el id");
            }else {
                System.out.println("eliminacion exitosa");
            }
        }
    }
    public void update(Horario horario)throws SQLException{
        String sql = "UPDATE horario SET hora_inicio = ?, hora_fin = ?, dia_semana = ? WHERE id_horario = ?";
        try(
                Connection conn = DBconfig.getDataSource().getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ){
            LocalTime horaInicio = horario.getHoraInicio();
            stmt.setTime(1,Time.valueOf(horaInicio));
            LocalTime horaFin = horario.getHoraFin();
            stmt.setTime(2, Time.valueOf(horaFin));
            stmt.setString(3, horario.getDiaSemana());
            int filasAfectadas = stmt.executeUpdate();
            //verificacion
            if (filasAfectadas == 0){
                System.out.println("No se encontro el id");
            }else {
                System.out.println("actualizacion exitosa");
            }

        }
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
    }
}
