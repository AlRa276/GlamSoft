package org.pi.Routers;

import io.javalin.Javalin;
<<<<<<< HEAD
import org.pi.Config.IRouter;
import org.pi.Controllers.RolController;

public class RolRouter implements IRouter {
    private final RolController rolController;

    public RolRouter(RolController controller) {
        this.rolController = controller;
    }

    @Override
    public void register(Javalin app) {
        app.get("/api/roles", rolController::getAll);
        app.post("/api/roles", rolController::create);
        app.get("/api/roles/{id}", rolController::getById);
        app.put("/api/roles/{id}", rolController::update);
        app.delete("/api/roles/{id}", rolController::delete);
=======
import org.pi.Controllers.RolController;

public class RolRouter {
    private final RolController rolController;

    public RolRouter(RolController RolController) {
        this.rolController = RolController;
    }

    public void register(Javalin app){
        app.get("/roles",rolController::findAll);
        app.get("/roles/{id}",rolController::findById);
        app.post("/roles",rolController::saveRol);
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
    }
}
