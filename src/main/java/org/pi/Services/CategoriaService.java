package org.pi.Services;
<<<<<<< HEAD

import org.pi.Models.Categoria;
import org.pi.Models.Servicio;
import org.pi.Repositories.CategoriaRepository;
import org.pi.dto.CategoriaDTO;

import java.sql.SQLException;
import java.util.List;
import java.util.stream.Collectors;
=======
import org.pi.Models.Categoria;
import org.pi.Repositories.CategoriaRepository;

import java.sql.SQLException;
import java.util.List;
import java.util.NoSuchElementException;

>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8

public class CategoriaService {
    private final CategoriaRepository categoriaRepository;

<<<<<<< HEAD
    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    private CategoriaDTO toDTO(Categoria categoria) {
        CategoriaDTO dto = new CategoriaDTO();
        dto.setIdCategoria(categoria.getIdCategoria());
        dto.setNombre(categoria.getNombreCategoria());
        dto.setDescripcion(categoria.getDescripcion());
        dto.setActivo(categoria.isActivo());
        return dto;
    }

    public List<CategoriaDTO> findAll() throws SQLException {
        return categoriaRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public CategoriaDTO findById(int id) throws SQLException {
        Categoria categoria = categoriaRepository.findById(id);
        if (categoria == null) {
            return null;
        }
        CategoriaDTO dto = toDTO(categoria);
        List<Servicio> servicios = categoriaRepository.findServiciosByCategoriaId(id);
        List<CategoriaDTO.ServicioSimpleDTO> servicioDTOs = servicios.stream()
                .map(s -> new CategoriaDTO.ServicioSimpleDTO(s.getIdServicio(), s.getNombreServicio(), s.getPrecio()))
                .collect(Collectors.toList());
        dto.setServicios(servicioDTOs);
        return dto;
    }

    public Categoria create(Categoria categoria) throws SQLException {
        return categoriaRepository.save(categoria);
    }

    public boolean update(int id, Categoria categoria) throws SQLException {
        categoria.setIdCategoria(id);
        return categoriaRepository.update(categoria);
    }

    public boolean delete(int id) throws SQLException {
        return categoriaRepository.softDelete(id);
    }
=======
    public CategoriaService(CategoriaRepository cr) {
        this.categoriaRepository = cr;
    }

    public List<Categoria> findAllCategoria() throws SQLException {
        return categoriaRepository.findAllCategoria();
    }
    public Categoria findCategoria(int id) throws SQLException{
        if (id <= 0){
            throw new IllegalArgumentException("La id debe ser mayor a cero");
        }
        Categoria categoria = categoriaRepository.findCategoria(id);
        if (categoria == null){
            throw new NoSuchElementException("La categoria no existe");
        }
        return categoria;
    }

    public int saveCategoria(Categoria categoria) throws SQLException{
        String nombre = categoria.getNombreCategoria();

        List<Categoria> categorias = findAllCategoria();
        boolean existe = categorias.stream().anyMatch(c -> c.getNombreCategoria().equalsIgnoreCase(nombre));

        if (existe){
            throw new IllegalArgumentException("Ya existe una categoria con ese nombre");
        }
        return  categoriaRepository.saveCategoria(categoria);
    }

    public void deleteCategoria(int id) throws SQLException{
        if (id <= 0){
            throw new IllegalArgumentException("La id debe ser mayor a cero");
        }
        Categoria categoria = categoriaRepository.findCategoria(id);
        if (categoria == null){
            throw new NoSuchElementException("No se puede eliminar la categoria. No se encontro la categoria");
        }
        categoriaRepository.deleteCategoria(id);
    }

>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
}
