package org.pi.Routers;

import io.javalin.Javalin;
<<<<<<< HEAD
import org.pi.Config.IRouter;
import org.pi.Controllers.UsuarioController;

public class UsuarioRouter implements IRouter {
    private final UsuarioController usuarioController;

    public UsuarioRouter(UsuarioController controller) {
        this.usuarioController = controller;
    }

    @Override
    public void register(Javalin app) {
        // Rutas de autenticación
        app.post("/api/register", usuarioController::register);
        app.post("/api/login", usuarioController::login);

        // Rutas para la gestión de usuarios (CRUD)
        app.get("/api/usuarios/{id}", usuarioController::getById);
        app.put("/api/usuarios/{id}", usuarioController::updateUser);
        app.delete("/api/usuarios/{id}", usuarioController::deleteUser);
        app.get("/api/usuarios/telefono/{telefono}", usuarioController::getByTelefono);

=======
import org.pi.Controllers.UsuarioController;

public class UsuarioRouter {
    private final UsuarioController usuarioController;

    public UsuarioRouter(UsuarioController usuarioController) {
        this.usuarioController = usuarioController;
    }

    public void register(Javalin app){
        // Auth
        app.post("/registrar", usuarioController::registrarUsuario);
        app.post("/login", usuarioController::verificarUsuario);

        // Empleados
        app.post("/empleados", usuarioController::registrarEmpleadoCompleto);
        app.patch("/empleados", usuarioController::updateEmpleadoCompleto);

        // Usuarios (CRUD)
        app.get("/usuarios", usuarioController::findAll);            // Listar todos
        app.get("/usuarios/{id}", usuarioController::findById);      // Buscar por ID (Antes era por email)
        app.delete("/usuarios/{id}", usuarioController::deleteUser); // Eliminar
        app.patch("/usuarios", usuarioController::updateUser);       // Actualizar (requiere JSON con idUsuario)
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
    }
}