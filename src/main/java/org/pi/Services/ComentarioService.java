package org.pi.Services;

import org.pi.Models.Comentario;
import org.pi.Repositories.ComentarioRepository;
<<<<<<< HEAD
import org.pi.dto.ComentarioDTO;

import java.sql.SQLException;
import java.util.List;
=======

import java.sql.SQLException;
import java.util.List;
import java.util.NoSuchElementException;
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8

public class ComentarioService {
    private final ComentarioRepository comentarioRepository;

    public ComentarioService(ComentarioRepository comentarioRepository) {
        this.comentarioRepository = comentarioRepository;
    }

<<<<<<< HEAD
    public List<ComentarioDTO> findAll() throws SQLException {
        return comentarioRepository.findAll();
    }

    public ComentarioDTO findById(int id) throws SQLException {
        return comentarioRepository.findById(id);
    }


    public List<ComentarioDTO> findByCliente(int idCliente) throws SQLException {
        return comentarioRepository.findByCliente(idCliente);
    }

    public Comentario create(Comentario comentario) throws SQLException {
        return comentarioRepository.save(comentario);
    }

    public boolean update(int id, Comentario comentario) throws SQLException {
        comentario.setIdComentario(id);
        return comentarioRepository.update(comentario);
    }

    public boolean delete(int id) throws SQLException {
        return comentarioRepository.softDelete(id);
    }
=======
    public List<Comentario> HistorialComen(int idClient)throws SQLException{
        return comentarioRepository.findComenClien(idClient);
    }
    public List<Comentario> find8Comen()throws SQLException{
        return comentarioRepository.find8Comen();
    }

    public List<Comentario> findAllC()throws SQLException{
        return comentarioRepository.findAll();
    }


    public int saveC(Comentario comentario)throws SQLException{
        String texto = comentario.getComentario();
        if (texto != null){
            return comentarioRepository.save(comentario);
        }
       return 0;
    }

    public void deleteC(int id)throws SQLException{
        if (id <= 0){
            throw new IllegalArgumentException("La id debe ser mayor a cero");
        }
        Comentario existe = comentarioRepository.findById(id);
        if (existe == null){
            throw new NoSuchElementException("No se puede eliminar: comentario inexistente");
        }
        comentarioRepository.delete(id);
    }


>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
}
