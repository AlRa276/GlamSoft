package org.pi.Controllers;
<<<<<<< HEAD

import io.javalin.http.Context;
import org.pi.Models.Usuario;
import org.pi.Services.UsuarioService;
import com.password4j.Password;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;
=======
import io.javalin.http.Context;
import org.pi.Models.Usuario;
import org.pi.Models.Empleado;
import org.pi.Services.UsuarioService;
import com.password4j.Password;
import java.util.Map;
import java.sql.SQLException;
import java.util.List;
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8

public class UsuarioController {
    private final UsuarioService usuarioService;
    private final TokenManager tokenManager;

<<<<<<< HEAD
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}$");

=======
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
    public UsuarioController(UsuarioService usuarioService, TokenManager tokenManager) {
        this.usuarioService = usuarioService;
        this.tokenManager = tokenManager;
    }

<<<<<<< HEAD
    public void register(Context ctx) {
        try {
            Usuario usuario = ctx.bodyAsClass(Usuario.class);

            if (usuario.getNombre() == null || usuario.getTelefono() == null || usuario.getEmail() == null || usuario.getPassword() == null) {
                errorResponse(ctx, 400, "Nombre, teléfono, email y contraseña son obligatorios.");
                return;
            }
            if (!EMAIL_PATTERN.matcher(usuario.getEmail()).matches()) {
                errorResponse(ctx, 400, "El formato del email no es válido.");
                return;
            }
            if (usuario.getPassword().length() < 8) {
                errorResponse(ctx, 400, "La contraseña debe tener al menos 8 caracteres.");
                return;
            }
            if (usuarioService.findUserByEmail(usuario.getEmail()) != null || usuarioService.findUserByTelefono(usuario.getTelefono()) != null) {
                errorResponse(ctx, 409, "El email o teléfono ya están registrados.");
                return;
            }

            usuario.setPassword(Password.hash(usuario.getPassword()).withBcrypt().getResult());

            if (usuario.getIdRol() == 0) {
                usuario.setIdRol(3);
            }

            Usuario usuarioCreado = usuarioService.saveUser(usuario);

            Map<String, Object> data = new HashMap<>();
            data.put("idUsuario", usuarioCreado.getIdUsuario());
            data.put("nombre", usuarioCreado.getNombre());
            data.put("telefono", usuarioCreado.getTelefono());
            data.put("email", usuarioCreado.getEmail());
            data.put("idRol", usuarioCreado.getIdRol());
            data.put("rol", usuarioCreado.getIdRol() == 1 ? "Admin" : (usuarioCreado.getIdRol() == 2 ? "Estilista" : "Cliente"));

            successResponse(ctx, 201, "Usuario registrado exitosamente", data);

        } catch (SQLException e) {
            errorResponse(ctx, 500, "Error de base de datos: " + e.getMessage());
        } catch (Exception e) {
            errorResponse(ctx, 400, "Datos de solicitud inválidos: " + e.getMessage());
        }
    }

    public void login(Context ctx) {
        try {
            Map<String, String> credentials = ctx.bodyAsClass(Map.class);
            String telefono = credentials.get("telefono");
            String email = credentials.get("email");
            String password = credentials.get("password");

            Usuario userFromDB = null;

            if (telefono != null && !telefono.isEmpty()) {
                userFromDB = usuarioService.findUserByTelefono(telefono);
            } else if (email != null && !email.isEmpty()) {
                userFromDB = usuarioService.findUserByEmail(email);
            } else {
                errorResponse(ctx, 400, "Debes ingresar teléfono o email.");
                return;
            }

            if (userFromDB == null) {
                errorResponse(ctx, 404, "Usuario no encontrado.");
                return;
            }

            if (Password.check(password, userFromDB.getPassword()).withBcrypt()) {
                String token = tokenManager.issueToken(String.valueOf(userFromDB.getIdUsuario()));

                Map<String, Object> usuarioData = new HashMap<>();
                usuarioData.put("idUsuario", userFromDB.getIdUsuario());
                usuarioData.put("nombre", userFromDB.getNombre());
                usuarioData.put("telefono", userFromDB.getTelefono());
                usuarioData.put("email", userFromDB.getEmail());
                usuarioData.put("idRol", userFromDB.getIdRol());
                usuarioData.put("rol", userFromDB.getIdRol() == 1 ? "Admin" : (userFromDB.getIdRol() == 2 ? "Estilista" : "Cliente"));

                Map<String, Object> data = new HashMap<>();
                data.put("token", token);
                data.put("usuario", usuarioData);

                successResponse(ctx, 200, "Login exitoso", data);
            } else {
                errorResponse(ctx, 401, "Contraseña incorrecta.");
            }
        } catch (Exception e) {
            e.printStackTrace();
            errorResponse(ctx, 500, "Error interno: " + e.getMessage());
        }
    }

    public void getById(Context ctx) {
        try {
            int id = Integer.parseInt(ctx.pathParam("id"));
            Usuario usuario = usuarioService.findUserById(id);
            if (usuario == null) {
                errorResponse(ctx, 404, "Usuario no encontrado.");
                return;
            }

            Map<String, Object> data = new HashMap<>();
            data.put("idUsuario", usuario.getIdUsuario());
            data.put("nombre", usuario.getNombre());
            data.put("email", usuario.getEmail());
            data.put("telefono", usuario.getTelefono());
            data.put("idRol", usuario.getIdRol());
            data.put("activo", usuario.isActivo());

            successResponse(ctx, 200, "Usuario encontrado", data);
        } catch (Exception e) {
            errorResponse(ctx, 500, "Error: " + e.getMessage());
        }
    }

    public void updateUser(Context ctx) {
        try {
            int id = Integer.parseInt(ctx.pathParam("id"));
            Usuario dataToUpdate = ctx.bodyAsClass(Usuario.class);
            Usuario usuarioExistente = usuarioService.findUserById(id);

            if (usuarioExistente == null) {
                errorResponse(ctx, 404, "Usuario no encontrado.");
                return;
            }

            if (dataToUpdate.getNombre() != null) usuarioExistente.setNombre(dataToUpdate.getNombre());
            if (dataToUpdate.getEmail() != null) usuarioExistente.setEmail(dataToUpdate.getEmail());
            if (dataToUpdate.getTelefono() != null) usuarioExistente.setTelefono(dataToUpdate.getTelefono());

            // ✅ CORRECCIÓN: Actualizar contraseña si se envía
            if (dataToUpdate.getPassword() != null && !dataToUpdate.getPassword().trim().isEmpty()) {
                // Encriptar la nueva contraseña
                String hashedPassword = Password.hash(dataToUpdate.getPassword()).withBcrypt().getResult();
                usuarioExistente.setPassword(hashedPassword);
            }

            if (dataToUpdate.getIdRol() != 0) usuarioExistente.setIdRol(dataToUpdate.getIdRol());

            if (usuarioService.updateUser(usuarioExistente)) {
                successResponse(ctx, 200, "Usuario actualizado", usuarioExistente);
            } else {
                errorResponse(ctx, 500, "Error al actualizar.");
            }
        } catch (Exception e) {
            errorResponse(ctx, 500, "Error: " + e.getMessage());
        }
    }

    public void deleteUser(Context ctx) {
        try {
            int id = Integer.parseInt(ctx.pathParam("id"));
            if (usuarioService.deleteUser(id)) {
                successResponse(ctx, 200, "Usuario eliminado", null);
            } else {
                errorResponse(ctx, 404, "No se pudo eliminar o no existe.");
            }
        } catch (Exception e) {
            errorResponse(ctx, 500, "Error: " + e.getMessage());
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
    // ✅ NUEVO MÉTODO: Buscar por teléfono
    public void getByTelefono(Context ctx) {
        try {
            String telefono = ctx.pathParam("telefono");

            if (telefono == null || telefono.trim().isEmpty()) {
                errorResponse(ctx, 400, "El teléfono es obligatorio.");
                return;
            }

            // Usamos el servicio que ya existe
            Usuario usuario = usuarioService.findUserByTelefono(telefono);

            if (usuario == null) {
                errorResponse(ctx, 404, "Usuario no encontrado.");
                return;
            }

            // Devolvemos solo datos seguros (sin contraseña)
            Map<String, Object> data = new HashMap<>();
            data.put("idUsuario", usuario.getIdUsuario());
            data.put("nombre", usuario.getNombre());
            data.put("email", usuario.getEmail());
            data.put("telefono", usuario.getTelefono());
            data.put("idRol", usuario.getIdRol());

            successResponse(ctx, 200, "Usuario encontrado", data);

        } catch (SQLException e) {
            errorResponse(ctx, 500, "Error de base de datos: " + e.getMessage());
        } catch (Exception e) {
            errorResponse(ctx, 500, "Error interno: " + e.getMessage());
=======
    public void registrarUsuario(Context ctx){
        try{
            Usuario usuario = ctx.bodyAsClass(Usuario.class);
            String passHased = Password.hash(usuario.getPassword()).withBcrypt().getResult();
            usuario.setPassword(passHased);
            int id = usuarioService.saveUser(usuario);
            usuario.setIdUsuario(id);
            String token = tokenManager.issueToken("" + id);
            ctx.status(201).json(Map.of(
                    "userId", usuario.getIdUsuario(),
                    "token", token,
                    "success", true,
                    "message", "Usuario registrado con exito"
            ));
        }catch (SQLException e){
            ctx.status(500).result("Error al registrar el usuario" + e.getMessage());
        }catch (Exception e){
            ctx.status(500).result(e.getMessage());
        }
    }

    public void verificarUsuario(Context ctx){
        Usuario usuario = ctx.bodyAsClass(Usuario.class);
        try{
            Usuario user = usuarioService.findByUser(usuario);
            if (user == null){
                // 404 no encontrado si el email no existe
                ctx.status(404).json(Map.of("error", "Usuario no encontrado"));
                return;
            }
            boolean rs = Password.check(usuario.getPassword(),user.getPassword()).withBcrypt();
            if (rs){
                String token = tokenManager.issueToken(user.getIdUsuario()+"");
                ctx.json(Map.of(
                        "userID",user.getIdUsuario(),
                        "token",token,
                        "success",true,
                        "mensage","Usuario verificado"
                ));
            }  else {
                ctx.status(403).json(Map.of("error", "Credenciales inválidas"));
            }
        } catch (SQLException e) {
            ctx.status(500).json(Map.of(
                    "success", false,
                    "message",e.getMessage()
            ));
        }
    }

    public void registrarEmpleadoCompleto(Context ctx) {
        try {
            Empleado empleado = ctx.bodyAsClass(Empleado.class);
            String hashedPass = Password.hash(empleado.getPassword()).withBcrypt().getResult();
            empleado.setPassword(hashedPass);

            int idUsuario = usuarioService.saveEmpleadoCompleto(empleado);
            empleado.setIdUsuario(idUsuario);
            String token = tokenManager.issueToken("" + idUsuario);

            ctx.status(201).json(Map.of(
                    "success", true,
                    "message", "Empleado registrado con éxito",
                    "idUsuario", idUsuario,
                    "token", token
            ));
        }
        catch (IllegalArgumentException e) {
            ctx.status(400).json(Map.of("success", false, "message", e.getMessage()));
        }
        catch (SQLException e) {
            ctx.status(500).json(Map.of("success", false, "message", "Error BD: " + e.getMessage()));
        }
        catch (Exception e) {
            ctx.status(500).json(Map.of("success", false, "message", e.getMessage()));
        }
    }

    public void updateEmpleadoCompleto(Context ctx) {
        try {
            Empleado empleado = ctx.bodyAsClass(Empleado.class);
            // Hashear password si se envía uno nuevo
            if(empleado.getPassword() != null && !empleado.getPassword().isBlank()){
                String hashedPass = Password.hash(empleado.getPassword()).withBcrypt().getResult();
                empleado.setPassword(hashedPass);
            }

            Usuario usuario = new Usuario(
                    empleado.getIdUsuario(),
                    empleado.getEmail(),
                    empleado.getPassword(),
                    empleado.getIdRol()
            );

            usuarioService.updateEmpleadoCompleto(usuario, empleado);
            ctx.json(Map.of("success", true, "message", "Empleado actualizado correctamente"));

        } catch (IllegalArgumentException e) {
            ctx.status(400).json(Map.of("error", e.getMessage()));
        } catch (SQLException e) {
            ctx.status(500).json(Map.of("error", "Error en base de datos: " + e.getMessage()));
        } catch (Exception e) {
            ctx.status(500).json(Map.of("error", e.getMessage()));
        }
    }

    // NUEVO: Listar todos
    public void findAll(Context ctx) {
        try {
            List<Usuario> usuarios = usuarioService.findAll();
            ctx.json(usuarios);
        } catch (SQLException e) {
            ctx.status(500).result("Error interno: " + e.getMessage());
        }
    }

    // MODIFICADO: Buscar por ID
    public void findById(Context ctx){
        try{
            int id = Integer.parseInt(ctx.pathParam("id"));
            Usuario usuario = usuarioService.findById(id);
            if(usuario != null) {
                ctx.json(usuario);
            } else {
                ctx.status(404).result("No se encontro el usuario");
            }
        }catch (NumberFormatException e){
            ctx.status(400).result("El ID debe ser un número entero");
        }catch (SQLException e){
            ctx.status(500).result("Error interno");
        }
    }

    public void deleteUser(Context ctx){
        try{
            int id = Integer.parseInt(ctx.pathParam("id"));
            usuarioService.deleteUser(id);
            ctx.status(200).result("Se elimino el recurso con exito"); // 200 o 204
        } catch (NumberFormatException e) {
            ctx.status(400).result("ID inválido");
        } catch (SQLException e) {
            ctx.status(500).result("Error interno");
        }
    }

    public void updateUser(Context ctx){
        try{
            Usuario usuario = ctx.bodyAsClass(Usuario.class);
            // Hash password si es necesario
            if(usuario.getPassword() != null && !usuario.getPassword().isBlank()){
                String hashedPass = Password.hash(usuario.getPassword()).withBcrypt().getResult();
                usuario.setPassword(hashedPass);
            }
            usuarioService.updateUser(usuario);
            ctx.status(200).result("Usuario actualizado con exito");
        } catch (Exception e) {
            ctx.status(400).result("Error: " + e.getMessage());
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
        }
    }
}