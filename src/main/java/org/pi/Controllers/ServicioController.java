package org.pi.Controllers;

<<<<<<< HEAD
import io.javalin.http.Context;
import org.pi.Models.Servicio;
import org.pi.Services.ServicioService;
import org.pi.dto.ServicioDTO;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
=======

import io.javalin.http.Context;
import org.pi.Models.Servicio;
import org.pi.Services.ServicioService;

import java.sql.SQLException;
import java.util.List;
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8

public class ServicioController {
    private final ServicioService servicioService;

    public ServicioController(ServicioService servicioService) {
        this.servicioService = servicioService;
    }

<<<<<<< HEAD
    public void getAll(Context ctx) {
        try {
            String categoria = ctx.queryParam("categoria");
            Boolean activo = ctx.queryParamAsClass("activo", Boolean.class).getOrDefault(null);
            
            List<ServicioDTO> servicios = servicioService.findAll(categoria, activo);
            successResponse(ctx, 200, "Servicios recuperados", servicios);
        } catch (SQLException e) {
            errorResponse(ctx, 500, "Error de base de datos: " + e.getMessage());
        }
    }

    public void getById(Context ctx) {
        try {
            int id = Integer.parseInt(ctx.pathParam("id"));
            ServicioDTO servicio = servicioService.findById(id);
            if (servicio == null) {
                errorResponse(ctx, 404, "Servicio no encontrado.");
                return;
            }
            successResponse(ctx, 200, "Servicio encontrado", servicio);
        } catch (NumberFormatException e) {
            errorResponse(ctx, 400, "ID de servicio inválido.");
        } catch (SQLException e) {
            errorResponse(ctx, 500, "Error de base de datos: " + e.getMessage());
        }
    }

    public void create(Context ctx) {
        try {
            Servicio servicio = ctx.bodyAsClass(Servicio.class);

            if (servicio.getNombreServicio() == null || servicio.getPrecio() <= 0 || servicio.getDuracionMinutos() <= 0) {
                errorResponse(ctx, 400, "Nombre, precio y duración son obligatorios.");
                return;
            }

            Servicio servicioCreado = servicioService.create(servicio);
            
            Map<String, Object> data = new HashMap<>();
            data.put("idServicio", servicioCreado.getIdServicio());
            data.put("nombre", servicioCreado.getNombreServicio());
            data.put("precio", servicioCreado.getPrecio());
            data.put("duracion", servicioCreado.getDuracionMinutos());

            successResponse(ctx, 201, "Servicio creado exitosamente", data);
        } catch (SQLException e) {
            errorResponse(ctx, 500, "Error de base de datos: " + e.getMessage());
        } catch (Exception e) {
            errorResponse(ctx, 400, "Datos de solicitud inválidos: " + e.getMessage());
        }
    }

    public void update(Context ctx) {
        try {
            int id = Integer.parseInt(ctx.pathParam("id"));
            Servicio servicio = ctx.bodyAsClass(Servicio.class);
            
            if (servicioService.findById(id) == null) {
                errorResponse(ctx, 404, "Servicio no encontrado para actualizar.");
                return;
            }

            if (servicioService.update(id, servicio)) {
                successResponse(ctx, 200, "Servicio actualizado exitosamente", null);
            } else {
                errorResponse(ctx, 500, "No se pudo actualizar el servicio.");
            }
        } catch (NumberFormatException e) {
            errorResponse(ctx, 400, "ID de servicio inválido.");
        } catch (SQLException e) {
            errorResponse(ctx, 500, "Error de base de datos: " + e.getMessage());
        } catch (Exception e) {
            errorResponse(ctx, 400, "Datos de solicitud inválidos: " + e.getMessage());
        }
    }

    public void delete(Context ctx) {
        try {
            int id = Integer.parseInt(ctx.pathParam("id"));
            if (servicioService.findById(id) == null) {
                errorResponse(ctx, 404, "Servicio no encontrado para eliminar.");
                return;
            }
            if (servicioService.delete(id)) {
                successResponse(ctx, 200, "Servicio eliminado exitosamente", null);
            } else {
                errorResponse(ctx, 500, "No se pudo eliminar el servicio.");
            }
        } catch (NumberFormatException e) {
            errorResponse(ctx, 400, "ID de servicio inválido.");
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
    public void findAll(Context ctx) {
        try {
            List<Servicio> servicios = servicioService.findAllServicios();
            ctx.json(servicios);
        } catch (SQLException e) {
            ctx.status(500).result("Error al obtener servicios: " + e.getMessage());
        }
    }

    public void findNombresServicios(Context ctx){
        try{
            List<Servicio> servicios = servicioService.findNombresServicios();
            ctx.status(200).json(servicios);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void findByCategoria(Context ctx){
        try {
            int id = Integer.parseInt(ctx.pathParam("id"));
            List<Servicio> servicios = servicioService.findByCategoria(id);
            ctx.status(200).json(servicios);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void findById(Context ctx) {
        try {
            int id = Integer.parseInt(ctx.pathParam("id"));
            Servicio servicio = servicioService.findServicio(id);
            ctx.json(servicio);
        } catch (IllegalArgumentException e) {
            ctx.status(400).result(e.getMessage());
        } catch (SQLException e) {
            ctx.status(500).result("Error al buscar el servicio: " + e.getMessage());
        }
    }

    public void saveServicio(Context ctx) {
        try {
            Servicio servicio = ctx.bodyAsClass(Servicio.class);
            int idGenerado = servicioService.saveServicio(servicio);
            ctx.status(201).result("Servicio creado con ID: " + idGenerado);
        } catch (IllegalArgumentException e) {
            ctx.status(400).result(e.getMessage());
        } catch (SQLException e) {
            ctx.status(500).result("Error al crear el servicio: " + e.getMessage());
        }
    }

    public void updateServicio(Context ctx) {
        try {
            int id = Integer.parseInt(ctx.pathParam("id"));
            Servicio servicio = ctx.bodyAsClass(Servicio.class);
            servicioService.updateServicio(id, servicio);
            ctx.status(200).result("Servicio actualizado correctamente");
        } catch (IllegalArgumentException e) {
            ctx.status(400).result(e.getMessage());
        } catch (SQLException e) {
            ctx.status(500).result("Error al actualizar el servicio: " + e.getMessage());
        }
    }

    public void deleteServicio(Context ctx) {
        try {
            int id = Integer.parseInt(ctx.pathParam("id"));
            servicioService.deleteServicio(id);
            ctx.status(200).result("Servicio eliminado correctamente");
        } catch (IllegalArgumentException e) {
            ctx.status(400).result(e.getMessage());
        } catch (SQLException e) {
            ctx.status(500).result("Error al eliminar el servicio: " + e.getMessage());
        }
    }
}

>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
