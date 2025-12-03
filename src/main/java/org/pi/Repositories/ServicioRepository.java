package org.pi.Repositories;

import org.pi.Config.DBconfig;
import org.pi.Models.Servicio;
<<<<<<< HEAD
import org.pi.dto.ServicioDTO;
=======
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ServicioRepository {

<<<<<<< HEAD
    private ServicioDTO mapResultSetToServicioDTO(ResultSet rs) throws SQLException {
        ServicioDTO dto = new ServicioDTO();
        dto.setIdServicio(rs.getInt("id_servicio"));
        dto.setNombre(rs.getString("nombre_servicio"));
        dto.setDescripcion(rs.getString("descripcion"));
        dto.setPrecio(rs.getDouble("precio"));
        dto.setDuracion(rs.getInt("duracion_minutos"));
        dto.setActivo(rs.getBoolean("activo"));
        dto.setImagenURL(rs.getString("imagen")); // Mapeo añadido

        // Estos campos pueden no estar en todas las consultas
        if (hasColumn(rs, "nombre_categoria")) {
            dto.setCategoria(rs.getString("nombre_categoria"));
        }
        if (hasColumn(rs, "valoracion_promedio")) {
            dto.setValoracionPromedio(rs.getDouble("valoracion_promedio"));
        }
        if (hasColumn(rs, "total_valoraciones")) {
            dto.setTotalValoraciones(rs.getInt("total_valoraciones"));
        }
        return dto;
    }

    public List<ServicioDTO> findAll(String categoria, Boolean activo) throws SQLException {
        List<ServicioDTO> servicios = new ArrayList<>();
        
        StringBuilder sql = new StringBuilder(
            "SELECT s.*, c.nombre_categoria " +
            "FROM servicio s " +
            "JOIN categoria c ON s.id_categoria = c.id_categoria " +
            "WHERE 1=1 "
        );

        List<Object> params = new ArrayList<>();
        if (categoria != null && !categoria.isEmpty()) {
            sql.append("AND c.nombre_categoria = ? ");
            params.add(categoria);
        }
        if (activo != null) {
            sql.append("AND s.activo = ? ");
            params.add(activo);
        }

        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql.toString())) {
            
            for (int i = 0; i < params.size(); i++) {
                stmt.setObject(i + 1, params.get(i));
            }

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    servicios.add(mapResultSetToServicioDTO(rs));
=======
    // Mostrar todos (ADMIN)
    public List<Servicio> findAll() throws SQLException {
        List<Servicio> servicios = new ArrayList<>();
        String sql = "SELECT * FROM servicio";
        try (
                Connection conn = DBconfig.getDataSource().getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery();
        ) {
            while (rs.next()) {
                int idServicio = rs.getInt("id_servicio");
                String imagen = rs.getString("imagen");
                String nombreServicio = rs.getString("nombre_servicio");
                int duracionMinutos = rs.getInt("duracion_minutos");
                double precio = rs.getDouble("precio");
                String descripcion = rs.getString("descripcion");
                int categoriaId = rs.getInt("id_categoria");

                // CORRECCIÓN: Manejo seguro de nulos para evitar Error 500
                int formularioId = rs.getInt("id_formulario");
                if (rs.wasNull()) {
                    formularioId = 0; // Asignar 0 si es nulo
                }

                Servicio servicio = new Servicio(idServicio, imagen, nombreServicio, duracionMinutos, precio, descripcion, categoriaId, formularioId);
                servicios.add(servicio);
            }
        }
        return servicios;
    }

    // Mostrar uno
    public Servicio find(int id) throws SQLException {
        Servicio servicio = null;
        // CORRECCIÓN: SELECT * para traer todos los datos necesarios
        String sql = "SELECT * FROM servicio WHERE id_servicio = ?";
        try (
                Connection conn = DBconfig.getDataSource().getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    String imagen = rs.getString("imagen");
                    String nombreServicio = rs.getString("nombre_servicio");
                    int duracionMinutos = rs.getInt("duracion_minutos");
                    double precio = rs.getDouble("precio");
                    String descripcion = rs.getString("descripcion");
                    int categoriaId = rs.getInt("id_categoria");

                    int formularioId = rs.getInt("id_formulario");
                    if (rs.wasNull()) formularioId = 0;

                    servicio = new Servicio(id, imagen, nombreServicio, duracionMinutos, precio, descripcion, categoriaId, formularioId);
                }
            }
        }
        return servicio;
    }

    // Mostrar los nombres de los servicios
    public List<Servicio> findNombresServicios() throws SQLException {
        List<Servicio> servicios = new ArrayList<>();
        String sql = "SELECT nombre_servicio FROM servicio ";
        try (
                Connection conn = DBconfig.getDataSource().getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery();
        ) {
            while (rs.next()) {
                String nombreServicio = rs.getString("nombre_servicio");
                Servicio servicio = new Servicio(nombreServicio);
                servicios.add(servicio);
            }
        }
        return servicios;
    }

    // Mostrar todos por categoría
    public List<Servicio> findByCategoria(int idCategoria) throws SQLException {
        List<Servicio> servicios = new ArrayList<>();
        String sql = "SELECT * FROM servicio WHERE id_categoria = ?";
        try (
                Connection conn = DBconfig.getDataSource().getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {
            stmt.setInt(1, idCategoria);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    int idServicio = rs.getInt("id_servicio");
                    String imagen = rs.getString("imagen");
                    String nombreServicio = rs.getString("nombre_servicio");
                    int duracionMinutos = rs.getInt("duracion_minutos");
                    double precio = rs.getDouble("precio");
                    String descripcion = rs.getString("descripcion");

                    int formularioId = rs.getInt("id_formulario");
                    if (rs.wasNull()) formularioId = 0;

                    Servicio servicio = new Servicio(idServicio, imagen, nombreServicio, duracionMinutos, precio, descripcion, idCategoria, formularioId);
                    servicios.add(servicio);
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
                }
            }
        }
        return servicios;
    }

<<<<<<< HEAD
    public ServicioDTO findById(int id) throws SQLException {
        String sql = "SELECT s.*, c.nombre_categoria, " +
                     "COALESCE(AVG(v.puntuacion), 0) AS valoracion_promedio, " +
                     "COUNT(v.id_valoracion) AS total_valoraciones " +
                     "FROM servicio s " +
                     "JOIN categoria c ON s.id_categoria = c.id_categoria " +
                     "LEFT JOIN valoracion v ON s.id_servicio = v.id_servicio " +
                     "WHERE s.id_servicio = ? " +
                     "GROUP BY s.id_servicio, c.nombre_categoria";

        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToServicioDTO(rs);
                }
            }
        }
        return null;
    }

    public Servicio save(Servicio servicio) throws SQLException {
        String sql = "INSERT INTO servicio(nombre_servicio, descripcion, precio, duracion_minutos, id_categoria, activo, imagen) VALUES(?,?,?,?,?,?,?)";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, servicio.getNombreServicio());
            stmt.setString(2, servicio.getDescripcion());
            stmt.setDouble(3, servicio.getPrecio());
            stmt.setInt(4, servicio.getDuracionMinutos());
            stmt.setInt(5, servicio.getIdCategoria());
            stmt.setBoolean(6, servicio.isActivo());
            stmt.setString(7, servicio.getImagenURL());

            if (stmt.executeUpdate() > 0) {
                try (ResultSet rs = stmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        servicio.setIdServicio(rs.getInt(1));
                        return servicio;
                    }
                }
            }
            throw new SQLException("No se pudo guardar el servicio.");
        }
    }

    public boolean update(Servicio servicio) throws SQLException {
        String sql = "UPDATE servicio SET nombre_servicio = ?, descripcion = ?, precio = ?, duracion_minutos = ?, id_categoria = ?, activo = ?, imagen = ? WHERE id_servicio = ?";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, servicio.getNombreServicio());
            stmt.setString(2, servicio.getDescripcion());
            stmt.setDouble(3, servicio.getPrecio());
            stmt.setInt(4, servicio.getDuracionMinutos());
            stmt.setInt(5, servicio.getIdCategoria());
            stmt.setBoolean(6, servicio.isActivo());
            stmt.setString(7, servicio.getImagenURL());
            stmt.setInt(8, servicio.getIdServicio());
            return stmt.executeUpdate() > 0;
        }
    }

    public boolean softDelete(int id) throws SQLException {
        String sql = "UPDATE servicio SET activo = FALSE WHERE id_servicio = ?";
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
    }
}
=======
    public int save(Servicio servicio) throws SQLException {
        String sql = "INSERT INTO servicio(imagen, nombre_servicio, duracion_minutos, precio, descripcion, id_categoria, id_formulario) VALUES(?, ?, ?, ?, ?, ?, ?)";
        try (
                Connection conn = DBconfig.getDataSource().getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        ) {
            stmt.setString(1, servicio.getImagenURL());
            stmt.setString(2, servicio.getNombreServicio());
            stmt.setInt(3, servicio.getDuracionMinutos());
            stmt.setDouble(4, servicio.getPrecio());
            stmt.setString(5, servicio.getDescripcion());
            stmt.setInt(6, servicio.getIdCategoria());

            if (servicio.getIdFormulario() <= 0) {
                stmt.setNull(7, Types.INTEGER);
            } else {
                stmt.setInt(7, servicio.getIdFormulario());
            }

            int filasAfectadas = stmt.executeUpdate();
            if (filasAfectadas == 0) {
                throw new SQLException("La insercion de servicio falló");
            }
            try (ResultSet claves = stmt.getGeneratedKeys()) {
                if (claves.next()) {
                    return claves.getInt(1);
                } else {
                    throw new SQLException("No se encontró id generado para servicio");
                }
            }
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM servicio WHERE id_servicio = ?";
        try (
                Connection conn = DBconfig.getDataSource().getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
        ) {
            stmt.setInt(1, id);
            int filasAfectadas = stmt.executeUpdate();
            if (filasAfectadas == 0) {
                System.out.println("No se encontró el servicio con id: " + id);
            } else {
                System.out.println("Eliminación exitosa del servicio");
            }
        }
    }

    public void update(Servicio servicio) throws SQLException {
        String sql = "UPDATE servicio SET imagen = ?, nombre_servicio = ?, duracion_minutos = ?, precio = ?, descripcion = ?, id_categoria = ?, id_formulario = ? WHERE id_servicio = ?";
        try (
                Connection conn = DBconfig.getDataSource().getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
        ) {
            stmt.setString(1, servicio.getImagenURL());
            stmt.setString(2, servicio.getNombreServicio());
            stmt.setInt(3, servicio.getDuracionMinutos());
            stmt.setDouble(4, servicio.getPrecio());
            stmt.setString(5, servicio.getDescripcion());
            stmt.setInt(6, servicio.getIdCategoria());

            if (servicio.getIdFormulario() <= 0 ) {
                stmt.setNull(7, Types.INTEGER);
            } else {
                stmt.setInt(7, servicio.getIdFormulario());
            }

            stmt.setInt(8, servicio.getIdServicio());
            int filasAfectadas = stmt.executeUpdate();
            if (filasAfectadas == 0) {
                System.out.println("No se encontró el servicio con id: " + servicio.getIdServicio());
            } else {
                System.out.println("Se actualizó el servicio con éxito");
            }
        }
    }
}
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
