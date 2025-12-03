package org.pi.Repositories;
<<<<<<< HEAD

import org.pi.Config.DBconfig;
=======
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
import org.pi.Models.Rol;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RolRepository {

<<<<<<< HEAD
    private Rol mapResultSetToRol(ResultSet rs) throws SQLException {
        Rol rol = new Rol();
        rol.setIdRol(rs.getInt("id_rol"));
        rol.setNombreRol(rs.getString("nombre_rol"));
        rol.setDescripcion(rs.getString("descripcion"));
        rol.setActivo(rs.getBoolean("activo"));
        return rol;
    }

    public List<Rol> findAll() throws SQLException {
        List<Rol> roles = new ArrayList<>();
        String sql = "SELECT * FROM rol WHERE activo = TRUE";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                roles.add(mapResultSetToRol(rs));
            }
        }
        return roles;
    }

    public Rol findById(int id) throws SQLException {
        String sql = "SELECT * FROM rol WHERE id_rol = ? AND activo = TRUE";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToRol(rs);
                }
            }
        }
        return null;
    }

    public Rol save(Rol rol) throws SQLException {
        String sql = "INSERT INTO rol(nombre_rol, descripcion, activo) VALUES(?,?,?)";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, rol.getNombreRol());
            stmt.setString(2, rol.getDescripcion());
            stmt.setBoolean(3, rol.isActivo());
            
            if (stmt.executeUpdate() > 0) {
                try (ResultSet rs = stmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        rol.setIdRol(rs.getInt(1));
                        return rol;
                    }
                }
            }
            throw new SQLException("No se pudo guardar el rol.");
        }
    }

    public boolean update(Rol rol) throws SQLException {
        String sql = "UPDATE rol SET nombre_rol = ?, descripcion = ? WHERE id_rol = ?";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, rol.getNombreRol());
            stmt.setString(2, rol.getDescripcion());
            stmt.setInt(3, rol.getIdRol());
            return stmt.executeUpdate() > 0;
        }
    }

    public boolean softDelete(int id) throws SQLException {
        String sql = "UPDATE rol SET activo = FALSE WHERE id_rol = ?";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
=======
    public List<Rol> findAllRol() throws SQLException{
        List<Rol> roles = new ArrayList<>();
        String sql = "SELECT * FROM rol";
        try (
                Connection conn = org.pi.Config.DBconfig.getDataSource().getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()
        ){
            while (rs.next()){
            int idRol = rs.getInt("id_rol");
            String nombreRol = rs.getString("nombre_rol");
            Rol rol = new Rol(idRol,nombreRol);
            roles.add(rol);
            }
        }
        return  roles;
    }

    public Rol findRol(int idRol) throws SQLException{
        Rol rol = null;
        String sql = "SELECT * FROM rol WHERE id_rol = ?";
        try (
                Connection conn = org.pi.Config.DBconfig.getDataSource().getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
        ){
            stmt.setInt(1,idRol);
            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()){
                    String nombreRol = rs.getString("nombre_rol");
                    rol = new Rol(idRol, nombreRol);
                }
            }
            return rol;
        }

    }

    public int saveRol(Rol rol) throws  SQLException {
        String sql = "INSERT INTO rol (nombre_rol)" + "VALUES(?)";
        try (
                Connection conn = org.pi.Config.DBconfig.getDataSource().getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        ) {
            stmt.setString(1, rol.getNombreRol());
            int filasAfectadas = stmt.executeUpdate();
            if (filasAfectadas == 0) {
                throw new SQLException("La insercion fallo");
            }
            //encontrar id
            try (ResultSet claves = stmt.getGeneratedKeys()) {
                if (claves.next()) {
                    int id = claves.getInt(1);
                    return id;
                } else {
                    throw new SQLException("No se encontro id");
                }
            }
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
        }
    }
}
