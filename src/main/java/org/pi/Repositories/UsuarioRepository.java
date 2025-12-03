package org.pi.Repositories;

<<<<<<< HEAD
import org.pi.Config.DBconfig;
import org.pi.Models.Usuario;

import java.sql.*;
=======
import org.pi.Models.Usuario;
import org.pi.Models.Empleado;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
import java.util.ArrayList;
import java.util.List;

public class UsuarioRepository {

<<<<<<< HEAD
    private Usuario mapResultSetToUsuario(ResultSet rs) throws SQLException {
        return new Usuario(
                rs.getInt("id_usuario"),
                rs.getString("nombre"),
                rs.getString("email"),
                rs.getString("telefono"),
                rs.getString("password"),
                rs.getInt("id_rol"),
                rs.getBoolean("activo")
        );
    }

    public List<Integer> findAdminAndEstilistaIds(int idEstilista) throws SQLException {
        List<Integer> ids = new ArrayList<>();
        String sql = "SELECT id_usuario FROM usuario WHERE id_rol = 1 " + // Admins
                     "UNION " +
                     "SELECT id_usuario FROM empleado WHERE id_empleado = ?"; // Estilista
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idEstilista);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    ids.add(rs.getInt("id_usuario"));
                }
            }
        }
        return ids;
    }

    public Usuario findUserById(int id) throws SQLException {
        String sql = "SELECT * FROM usuario WHERE id_usuario = ?";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToUsuario(rs);
                }
            }
        }
        return null;
    }

    public Usuario findUserByEmail(String email) throws SQLException {
        String sql = "SELECT * FROM usuario WHERE email = ?";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, email);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToUsuario(rs);
                }
            }
        }
        return null;
    }

    public Usuario findUserByTelefono(String telefono) throws SQLException {
        String sql = "SELECT * FROM usuario WHERE telefono = ?";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, telefono);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToUsuario(rs);
                }
            }
        }
        return null;
    }

    public Usuario saveUser(Usuario usuario) throws SQLException {
        String sql = "INSERT INTO usuario(nombre, email, telefono, password, id_rol) VALUES(?,?,?,?,?)";

        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet claves = null;

        try {
            conn = DBconfig.getDataSource().getConnection();
            conn.setAutoCommit(false);

            stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            stmt.setString(1, usuario.getNombre());
            stmt.setString(2, usuario.getEmail());
            stmt.setString(3, usuario.getTelefono());
            stmt.setString(4, usuario.getPassword());
            stmt.setInt(5, usuario.getIdRol());

            int filasAfectadas = stmt.executeUpdate();
            if (filasAfectadas == 0) {
                throw new SQLException("No se pudo insertar el registro de usuario.");
            }

            claves = stmt.getGeneratedKeys();
            if (claves.next()) {
                usuario.setIdUsuario(claves.getInt(1));
            } else {
                throw new SQLException("No se encontró el ID generado para el usuario.");
            }

            conn.commit();
            return usuario;

        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            throw e;
        } finally {
            if (claves != null) try { claves.close(); } catch (SQLException e) { e.printStackTrace(); }
            if (stmt != null) try { stmt.close(); } catch (SQLException e) { e.printStackTrace(); }
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) { e.printStackTrace(); }
=======
    // Para Login (Buscar por email para verificar pass)
    public Usuario findByUser(Usuario usuario) throws SQLException {
        String sql = "SELECT * FROM usuario WHERE email = ?";
        Usuario user = null;
        try (
                Connection conn = org.pi.Config.DBconfig.getDataSource().getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
        ) {
            stmt.setString(1, usuario.getEmail());
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                user = new Usuario();
                user.setIdUsuario(rs.getInt("id_usuario"));
                user.setEmail(rs.getString("email"));
                user.setPassword(rs.getString("password"));
                user.setIdRol(rs.getInt("id_rol"));
            }
        }
        return user;
    }

    // CRUD: Leer Todos
    public List<Usuario> findAll() throws SQLException {
        List<Usuario> usuarios = new ArrayList<>();
        String sql = "SELECT * FROM usuario";
        try (
                Connection conn = org.pi.Config.DBconfig.getDataSource().getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery();
        ) {
            while (rs.next()) {
                Usuario user = new Usuario();
                user.setIdUsuario(rs.getInt("id_usuario"));
                user.setEmail(rs.getString("email"));
                user.setPassword(rs.getString("password"));
                user.setIdRol(rs.getInt("id_rol"));
                usuarios.add(user);
            }
        }
        return usuarios;
    }

    // CRUD: Leer Uno por ID (MODIFICADO)
    public Usuario findById(int id) throws SQLException {
        Usuario usuario = null;
        String sql = "SELECT * FROM usuario WHERE id_usuario = ?";
        try (
                Connection conn = org.pi.Config.DBconfig.getDataSource().getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
        ) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    usuario = new Usuario();
                    usuario.setIdUsuario(rs.getInt("id_usuario"));
                    usuario.setEmail(rs.getString("email"));
                    usuario.setPassword(rs.getString("password"));
                    usuario.setIdRol(rs.getInt("id_rol"));
                }
            }
        }
        return usuario;
    }

    // CRUD: Crear
    public int saveUser(Usuario usuario) throws SQLException {
        String sql = "INSERT INTO usuario(email, password, id_rol) VALUES(?,?,?)";
        try (
                Connection conn = org.pi.Config.DBconfig.getDataSource().getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        ) {
            stmt.setString(1, usuario.getEmail());
            stmt.setString(2, usuario.getPassword());
            stmt.setInt(3, usuario.getIdRol());
            int filasAfectadas = stmt.executeUpdate();

            if (filasAfectadas == 0) {
                throw new SQLException("No se pudo insertar el registro");
            }

            try (ResultSet claves = stmt.getGeneratedKeys()) {
                if (claves.next()) {
                    return claves.getInt(1);
                } else {
                    throw new SQLException("No se encontro id");
                }
            }
        }
    }

    // CRUD: Crear Empleado Completo
    public int saveEmpleadoCompleto(Empleado empleado) throws SQLException {
        String sqlUsuario = "INSERT INTO usuario (email, password, id_rol) VALUES (?, ?, ?)";
        String sqlEmpleado = "INSERT INTO empleado (nombre, telefono, imagen_perfil, id_usuario) VALUES (?, ?, ?, ?)";

        Connection conn = null;
        try {
            conn = org.pi.Config.DBconfig.getDataSource().getConnection();
            conn.setAutoCommit(false);

            int idUsuario;
            try (PreparedStatement stmt = conn.prepareStatement(sqlUsuario, Statement.RETURN_GENERATED_KEYS)) {
                stmt.setString(1, empleado.getEmail());
                stmt.setString(2, empleado.getPassword());
                stmt.setInt(3, empleado.getIdRol());
                stmt.executeUpdate();

                try (ResultSet rs = stmt.getGeneratedKeys()) {
                    if (!rs.next()) throw new SQLException("No se generó id_usuario");
                    idUsuario = rs.getInt(1);
                }
            }

            try (PreparedStatement stmt2 = conn.prepareStatement(sqlEmpleado)) {
                stmt2.setString(1, empleado.getNombre());
                stmt2.setString(2, empleado.getTelefono());
                stmt2.setString(3, empleado.getImagenPerfil());
                stmt2.setInt(4, idUsuario);
                stmt2.executeUpdate();
            }

            conn.commit();
            return idUsuario;

        } catch (SQLException e) {
            if (conn != null) conn.rollback();
            throw e;
        } finally {
            if (conn != null) {
                conn.setAutoCommit(true);
                conn.close();
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
            }
        }
    }

<<<<<<< HEAD
    public boolean updateUser(Usuario usuario) throws SQLException {
        // ✅ CORRECCIÓN: Se agregó "password = ?" a la consulta SQL
        String sql = "UPDATE usuario SET nombre = ?, email = ?, telefono = ?, password = ?, id_rol = ? WHERE id_usuario = ?";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, usuario.getNombre());
            stmt.setString(2, usuario.getEmail());
            stmt.setString(3, usuario.getTelefono());
            stmt.setString(4, usuario.getPassword()); // ✅ Se envía la contraseña
            stmt.setInt(5, usuario.getIdRol());
            stmt.setInt(6, usuario.getIdUsuario());
            return stmt.executeUpdate() > 0;
        }
    }

    public boolean softDeleteUser(int id) throws SQLException {
        String sql = "UPDATE usuario SET activo = FALSE WHERE id_usuario = ?";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        }
    }
}
=======
    // CRUD: Eliminar
    public void deleteUser(int id) throws SQLException {
        String sql = "DELETE FROM usuario WHERE id_usuario = ?";
        try (
                Connection conn = org.pi.Config.DBconfig.getDataSource().getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
        ) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    // CRUD: Actualizar Usuario
    public void updateUser(Usuario usuario) throws SQLException {
        String sql = "UPDATE usuario SET email = ?, password = ? WHERE id_usuario = ?";
        try (
                Connection conn = org.pi.Config.DBconfig.getDataSource().getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
        ) {
            stmt.setString(1, usuario.getEmail());
            stmt.setString(2, usuario.getPassword());
            stmt.setInt(3, usuario.getIdUsuario());
            stmt.executeUpdate();
        }
    }

    // CRUD: Actualizar Empleado Completo
    public void updateEmpleado(Usuario usuario, Empleado empleado) throws SQLException {
        String sqlUsuario = "UPDATE usuario SET email = ?, password = ? WHERE id_usuario = ?";
        String sqlEmpleado = "UPDATE empleado SET nombre = ?, telefono = ?, imagen_perfil = ? WHERE id_empleado = ?";

        Connection conn = null;
        try {
            conn = org.pi.Config.DBconfig.getDataSource().getConnection();
            conn.setAutoCommit(false);

            try (PreparedStatement stmt = conn.prepareStatement(sqlUsuario)) {
                stmt.setString(1, usuario.getEmail());
                stmt.setString(2, usuario.getPassword());
                stmt.setInt(3, usuario.getIdUsuario());
                stmt.executeUpdate();
            }

            try (PreparedStatement stmt2 = conn.prepareStatement(sqlEmpleado)) {
                stmt2.setString(1, empleado.getNombre());
                stmt2.setString(2, empleado.getTelefono());
                stmt2.setString(3, empleado.getImagenPerfil());
                stmt2.setInt(4, empleado.getIdEmpleado());
                stmt2.executeUpdate();
            }

            conn.commit();
        } catch (SQLException e) {
            if (conn != null) conn.rollback();
            throw e;
        } finally {
            if (conn != null) {
                conn.setAutoCommit(true);
                conn.close();
            }
        }
    }
}
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
