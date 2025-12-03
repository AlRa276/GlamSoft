package org.pi.Controllers;

import io.javalin.http.Context;
<<<<<<< HEAD
import org.pi.Services.PreguntaService;
import org.pi.dto.PreguntaFormularioDTO;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PreguntaController {
=======
import org.pi.Models.Pregunta;
import org.pi.Services.PreguntaService;

import java.sql.SQLException;
import java.util.*;

public class PreguntaController {

>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
    private final PreguntaService preguntaService;

    public PreguntaController(PreguntaService preguntaService) {
        this.preguntaService = preguntaService;
    }

<<<<<<< HEAD
    public void getPreguntasByServicio(Context ctx) {
        try {
            int idServicio = Integer.parseInt(ctx.pathParam("idServicio"));
            List<PreguntaFormularioDTO> preguntas = preguntaService.getPreguntasByServicio(idServicio);
            successResponse(ctx, 200, "Preguntas del servicio recuperadas", preguntas);
        } catch (NumberFormatException e) {
            errorResponse(ctx, 400, "ID de servicio inválido.");
        } catch (SQLException e) {
            errorResponse(ctx, 500, "Error de base de datos: " + e.getMessage());
        }
    }

    public void create(Context ctx) {
        try {
            PreguntaFormularioDTO dto = ctx.bodyAsClass(PreguntaFormularioDTO.class);
            preguntaService.create(dto);
            successResponse(ctx, 201, "Pregunta creada exitosamente", null);
        } catch (Exception e) {
            errorResponse(ctx, 400, "Datos de solicitud inválidos: " + e.getMessage());
        }
    }

    public void update(Context ctx) {
        try {
            int id = Integer.parseInt(ctx.pathParam("id"));
            PreguntaFormularioDTO dto = ctx.bodyAsClass(PreguntaFormularioDTO.class);
            if (preguntaService.update(id, dto)) {
                successResponse(ctx, 200, "Pregunta actualizada exitosamente", null);
            } else {
                errorResponse(ctx, 404, "Pregunta no encontrada.");
            }
        } catch (Exception e) {
            errorResponse(ctx, 400, "Datos de solicitud inválidos: " + e.getMessage());
        }
    }

    public void delete(Context ctx) {
        try {
            int id = Integer.parseInt(ctx.pathParam("id"));
            if (preguntaService.delete(id)) {
                successResponse(ctx, 200, "Pregunta eliminada exitosamente", null);
            } else {
                errorResponse(ctx, 404, "Pregunta no encontrada.");
            }
        } catch (Exception e) {
            errorResponse(ctx, 500, "Error al eliminar la pregunta: " + e.getMessage());
        }
    }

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
    public void findPreFormulario(Context ctx){
        try{
            int id = Integer.parseInt(ctx.pathParam("id"));
            List<Pregunta> preguntas = preguntaService.findPreFormulario(id);
            ctx.status(200).json(preguntas);
        } catch (SQLException e) {
            ctx.status(500).result("Error al obtener las preguntas: " + e.getMessage());
        }
    }
    public void findFormularioServicio(Context ctx) {
        try{
            int id = Integer.parseInt(ctx.pathParam("id"));
            List<Pregunta> preguntas = preguntaService.findFormularioServicio(id);
            ctx.status(200).json(preguntas);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public void findAll(Context ctx) {
        try {
            List<Pregunta> preguntas = preguntaService.findAll();
            ctx.status(200).json(preguntas);
        } catch (SQLException e) {
            ctx.status(500).result("Error al obtener las preguntas: " + e.getMessage());
        }
    }

    public void findById(Context ctx) {
        try {
            int id = Integer.parseInt(ctx.pathParam("id"));
            Pregunta pregunta = preguntaService.find(id);
            ctx.status(200).json(pregunta);
        } catch (NumberFormatException e) {
            ctx.status(400).result("El ID debe ser un número válido.");
        } catch (IllegalArgumentException e) {
            ctx.status(400).result(e.getMessage());
        } catch (SQLException e) {
            ctx.status(500).result("Error en la base de datos: " + e.getMessage());
        } catch (Exception e) {
            ctx.status(404).result(e.getMessage());
        }
    }

    public void savePregunta(Context ctx) {
        try {
            Pregunta pregunta = ctx.bodyAsClass(Pregunta.class);
            int idGenerado = preguntaService.save(pregunta);
            ctx.status(201).result("Pregunta creada con ID: " + idGenerado);
        } catch (IllegalArgumentException e) {
            ctx.status(400).result("Error de validación: " + e.getMessage());
        } catch (SQLException e) {
            ctx.status(500).result("Error al guardar la pregunta: " + e.getMessage());
        }
    }

    public void updatePregunta(Context ctx) {
        try {
            int id = Integer.parseInt(ctx.pathParam("id"));
            Pregunta pregunta = ctx.bodyAsClass(Pregunta.class);
            pregunta.setIdPregunta(id);
            preguntaService.update(pregunta);
            ctx.status(200).result("Pregunta actualizada correctamente.");
        } catch (NumberFormatException e) {
        ctx.status(400).result("El ID debe ser un número válido." + e.getMessage());
        } catch (IllegalArgumentException e) {
      
        ctx.status(400).result("Error de validacion: " + e.getMessage());
        } catch (NoSuchElementException e) {
        ctx.status(404).result("Error: " + e.getMessage());
         } catch (SQLException e) {
        ctx.status(500).result("Error en la base de datos: " + e.getMessage());
        } catch (Exception e) {
        ctx.status(500).result("Error interno del servidor: " + e.getMessage());
        }
    }

    public void deletePregunta(Context ctx) {
        try {
            int id = Integer.parseInt(ctx.pathParam("id"));
            preguntaService.delete(id);
            ctx.status(200).result("Pregunta eliminada correctamente.");
        } catch (NumberFormatException e) {
            ctx.status(400).result("El ID debe ser un número válido.");
        } catch (IllegalArgumentException e) {
            ctx.status(400).result(e.getMessage());
        } catch (SQLException e) {
            ctx.status(500).result("Error al eliminar la pregunta: " + e.getMessage());
        } catch (Exception e) {
            ctx.status(404).result(e.getMessage());
        }
    }
}

>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
