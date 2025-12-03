package org.pi.Controllers;
<<<<<<< HEAD

import io.javalin.http.Context;
import org.pi.Models.Categoria;
import org.pi.Services.CategoriaService;
import org.pi.dto.CategoriaDTO;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
=======
import io.javalin.http.Context;
import java.util.Map;
import org.pi.Models.Categoria;
import org.pi.Services.CategoriaService;
import java.sql.SQLException;
import java.util.List;
import java.util.NoSuchElementException;
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8

public class CategoriaController {
    private final CategoriaService categoriaService;

<<<<<<< HEAD
    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    public void getAll(Context ctx) {
        try {
            List<CategoriaDTO> categorias = categoriaService.findAll();
            successResponse(ctx, 200, "Categorías recuperadas", categorias);
        } catch (SQLException e) {
            errorResponse(ctx, 500, "Error de base de datos: " + e.getMessage());
        }
    }

    public void getById(Context ctx) {
        try {
            int id = Integer.parseInt(ctx.pathParam("id"));
            CategoriaDTO categoria = categoriaService.findById(id);
            if (categoria == null) {
                errorResponse(ctx, 404, "Categoría no encontrada.");
                return;
            }
            successResponse(ctx, 200, "Categoría encontrada", categoria);
        } catch (NumberFormatException e) {
            errorResponse(ctx, 400, "ID de categoría inválido.");
        } catch (SQLException e) {
            errorResponse(ctx, 500, "Error de base de datos: " + e.getMessage());
        }
    }

    public void create(Context ctx) {
        try {
            Categoria categoria = ctx.bodyAsClass(Categoria.class);
            if (categoria.getNombreCategoria() == null || categoria.getNombreCategoria().trim().isEmpty()) {
                errorResponse(ctx, 400, "El nombre de la categoría es obligatorio.");
                return;
            }
            
            Categoria categoriaCreada = categoriaService.create(categoria);
            
            Map<String, Object> data = new HashMap<>();
            data.put("idCategoria", categoriaCreada.getIdCategoria());
            data.put("nombre", categoriaCreada.getNombreCategoria());

            successResponse(ctx, 201, "Categoría creada exitosamente", data);
        } catch (SQLException e) {
            errorResponse(ctx, 500, "Error de base de datos: " + e.getMessage());
        } catch (Exception e) {
            errorResponse(ctx, 400, "Datos de solicitud inválidos: " + e.getMessage());
        }
    }

    public void update(Context ctx) {
        try {
            int id = Integer.parseInt(ctx.pathParam("id"));
            Categoria categoria = ctx.bodyAsClass(Categoria.class);
            
            if (categoriaService.findById(id) == null) {
                errorResponse(ctx, 404, "Categoría no encontrada para actualizar.");
                return;
            }

            if (categoriaService.update(id, categoria)) {
                successResponse(ctx, 200, "Categoría actualizada exitosamente", null);
            } else {
                errorResponse(ctx, 500, "No se pudo actualizar la categoría.");
            }
        } catch (NumberFormatException e) {
            errorResponse(ctx, 400, "ID de categoría inválido.");
        } catch (SQLException e) {
            errorResponse(ctx, 500, "Error de base de datos: " + e.getMessage());
        } catch (Exception e) {
            errorResponse(ctx, 400, "Datos de solicitud inválidos: " + e.getMessage());
        }
    }

    public void delete(Context ctx) {
        try {
            int id = Integer.parseInt(ctx.pathParam("id"));
            if (categoriaService.findById(id) == null) {
                errorResponse(ctx, 404, "Categoría no encontrada para eliminar.");
                return;
            }
            if (categoriaService.delete(id)) {
                successResponse(ctx, 200, "Categoría eliminada exitosamente", null);
            } else {
                errorResponse(ctx, 500, "No se pudo eliminar la categoría.");
            }
        } catch (NumberFormatException e) {
            errorResponse(ctx, 400, "ID de categoría inválido.");
        } catch (SQLException e) {
            errorResponse(ctx, 500, "Error de base de datos: " + e.getMessage());
        }
    }

    // --- Métodos de ayuda ---

    private void successResponse(Context ctx, int statusCode, String message, Object data) {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "success");
        response.put("message", message);
        if (data != null) {
            response.put("data", data);
        }
        ctx.status(statusCode).json(response);
    }

    private void errorResponse(Context ctx, int statusCode, String message) {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "error");
        response.put("message", message);
        ctx.status(statusCode).json(response);
    }
}
=======
    public CategoriaController(CategoriaService cs) {
        this.categoriaService = cs;
    }

    public void findAllCategoria(Context ctx) {
        try {
            List<Categoria> categorias = categoriaService.findAllCategoria();
            if (categorias == null || categorias.isEmpty()){
                ctx.status(204).result("No se encontraron elementos");
            }else{
                ctx.json(categorias).status(200);
            }
        } catch (Exception e) {
            ctx.status(500).result("Error del sistema");
        }
    }
    public void findCategoria(Context ctx){
        try{
            int id = Integer.parseInt(ctx.pathParam("id"));
            Categoria categoria = categoriaService.findCategoria(id);
            ctx.json(categoria).status(200);

        }catch (SQLException e){
            ctx.status(500).result("Error del sistema");
        }catch (NumberFormatException e){
            ctx.status(400).result("El id debe ser un numero entero");
        }catch (IllegalArgumentException e){
            ctx.status(400).result("id invalido: " + e.getMessage());
        }catch (NoSuchElementException e){
            ctx.status(404).result("No se encontro el elemento");
        }
    }
    public void saveCategoria(Context ctx){
        try{
            Categoria categoria = ctx.bodyAsClass(Categoria.class);
            String nombre = categoria.getNombreCategoria();
            if (nombre == null || nombre.trim().isEmpty()){
                ctx.status(400).result("El nombre de la categoria es obligatorio");
                return;
            }
            int idGenerado = categoriaService.saveCategoria(categoria);
            ctx.status(201).json(Map.of(
                    "success", true,
                    "id_categoria", idGenerado
            ));

        }catch (IllegalArgumentException e) {
            if (e.getMessage().contains("nombre")) {
                ctx.status(409).result("Conflicto: " + e.getMessage());
            } else {
                ctx.status(400).result("ID inválido: " + e.getMessage());
            }
        } catch (SQLException e) {
            ctx.status(500).result("Error del sistema");
        }catch (NoSuchElementException e){
            ctx.status(404).result("No se encontro el elemento");
        } catch (Exception e){
            ctx.status(400).result("Error, " + e.getMessage());
        }
    }
    public void deleteCategoria(Context ctx){
        try {
            int id = Integer.parseInt(ctx.pathParam("id"));
            categoriaService.deleteCategoria(id);
            ctx.status(200);
        } catch (SQLException e){
            ctx.status(500).result("Error del sistema");
        }catch (NumberFormatException e){
            ctx.status(400).result("El id debe ser un numero entero");
        }catch (IllegalArgumentException e){
            ctx.status(400).result("id invalido: " + e.getMessage());
        }catch (NoSuchElementException e){
            ctx.status(404).result("No se encontro el elemento");
        }
    }

  }
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
