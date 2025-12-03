package org.pi.Routers;

import io.javalin.Javalin;
<<<<<<< HEAD
import org.pi.Config.IRouter;
import org.pi.Controllers.EmpleadoController;

public class EmpleadoRouter implements IRouter {
    private final EmpleadoController empleadoController;

    public EmpleadoRouter(EmpleadoController controller) {
        this.empleadoController = controller;
    }

    @Override
    public void register(Javalin app) {
        app.get("/api/empleados", empleadoController::getAll);
        app.post("/api/empleados", empleadoController::create);
        app.get("/api/empleados/{id}", empleadoController::getById);
        app.put("/api/empleados/{id}", empleadoController::update);
        app.delete("/api/empleados/{id}", empleadoController::delete);
    }
}
=======
import org.pi.Controllers.EmpleadoController;

public class EmpleadoRouter {
    private final EmpleadoController empleadoController;

    public EmpleadoRouter(EmpleadoController empleadoController) {
        this.empleadoController = empleadoController;
    }

    public void register(Javalin app){
        app.get("/empleados/rol/{id}",empleadoController::findAll);
        app.get("/empleados/{id}",empleadoController::findById);
}
}

>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
