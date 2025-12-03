package org.pi.Repositories;
<<<<<<< HEAD

import org.pi.Config.DBconfig;
import org.pi.Models.Categoria;
import org.pi.Models.Servicio;
=======
import org.pi.Models.Categoria;
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CategoriaRepository {

<<<<<<< HEAD
    private Categoria mapResultSetToCategoria(ResultSet rs) throws SQLException {
        Categoria categoria = new Categoria();
        categoria.setIdCategoria(rs.getInt("id_categoria"));
        categoria.setNombreCategoria(rs.getString("nombre_categoria"));
        categoria.setDescripcion(rs.getString("descripcion"));
        categoria.setActivo(rs.getBoolean("activo"));
        return categoria;
    }

    public List<Categoria> findAll() throws SQLException {
        List<Categoria> categorias = new ArrayList<>();
        String sql = "SELECT * FROM categoria WHERE activo = TRUE";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                categorias.add(mapResultSetToCategoria(rs));
=======
    public List<Categoria> findAllCategoria() throws SQLException {
        List<Categoria> categorias = new ArrayList<>();
        String sql = "SELECT * FROM categoria";
        try (
                Connection conn = org.pi.Config.DBconfig.getDataSource().getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()
        ) {
            while(rs.next()){
                int id = rs.getInt("id_categoria");
                String nombre = rs.getString("nombre_categoria");
                Categoria cat = new Categoria(id, nombre);
                categorias.add(cat);
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
            }
        }
        return categorias;
    }
<<<<<<< HEAD

    public Categoria findById(int id) throws SQLException {
        String sql = "SELECT * FROM categoria WHERE id_categoria = ? AND activo = TRUE";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToCategoria(rs);
                }
            }
        }
        return null;
    }

    public List<Servicio> findServiciosByCategoriaId(int idCategoria) throws SQLException {
        List<Servicio> servicios = new ArrayList<>();
        String sql = "SELECT id_servicio, nombre_servicio, precio FROM servicio WHERE id_categoria = ? AND activo = TRUE";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idCategoria);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Servicio servicio = new Servicio();
                    servicio.setIdServicio(rs.getInt("id_servicio"));
                    servicio.setNombreServicio(rs.getString("nombre_servicio"));
                    servicio.setPrecio(rs.getDouble("precio"));
                    servicios.add(servicio);
                }
            }
        }
        return servicios;
    }

    public Categoria save(Categoria categoria) throws SQLException {
        String sql = "INSERT INTO categoria(nombre_categoria, descripcion, activo) VALUES(?,?,?)";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, categoria.getNombreCategoria());
            stmt.setString(2, categoria.getDescripcion());
            stmt.setBoolean(3, categoria.isActivo());
            
            if (stmt.executeUpdate() > 0) {
                try (ResultSet rs = stmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        categoria.setIdCategoria(rs.getInt(1));
                        return categoria;
                    }
                }
            }
            throw new SQLException("No se pudo guardar la categoría.");
        }
    }

    public boolean update(Categoria categoria) throws SQLException {
        String sql = "UPDATE categoria SET nombre_categoria = ?, descripcion = ? WHERE id_categoria = ?";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, categoria.getNombreCategoria());
            stmt.setString(2, categoria.getDescripcion());
            stmt.setInt(3, categoria.getIdCategoria());
            return stmt.executeUpdate() > 0;
        }
    }

    public boolean softDelete(int id) throws SQLException {
        String sql = "UPDATE categoria SET activo = FALSE WHERE id_categoria = ?";
        try (Connection conn = DBconfig.getDataSource().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        }
    }
}
=======
    public Categoria findCategoria(int id) throws SQLException {
        Categoria categoria = null;
        String sql = "SELECT nombre_categoria FROM categoria WHERE id_categoria = ?";
        try (
                Connection conn = org.pi.Config.DBconfig.getDataSource().getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()){
                    String nombre = rs.getString("nombre_categoria");
                    categoria = new Categoria(nombre);
                }
            }
        }
        return categoria;
    }

    public int saveCategoria(Categoria categoria) throws  SQLException {
        String sql = "INSERT INTO categoria(nombre_categoria) VALUES(?)";
        try(
                Connection conn = org.pi.Config.DBconfig.getDataSource().getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        )  {
        stmt.setString(1,categoria.getNombreCategoria());
        //verificacion
        int filasAfectadas = stmt.executeUpdate();
        if (filasAfectadas == 0){
            throw new SQLException("La insercion fallo");
        }
        //encontrar id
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

    public void deleteCategoria(int id) throws SQLException{
        String sql = "DELETE FROM categoria WHERE id_categoria = ?";
        try(
                Connection conn = org.pi.Config.DBconfig.getDataSource().getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ) {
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

}
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
