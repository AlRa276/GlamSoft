package org.pi.Routers;

import io.javalin.Javalin;
<<<<<<< HEAD
import org.pi.Config.IRouter;
import org.pi.Controllers.PortafolioController;

public class PortafolioRouter implements IRouter {
    private final PortafolioController portafolioController;

    public PortafolioRouter(PortafolioController controller) {
        this.portafolioController = controller;
    }

    @Override
    public void register(Javalin app) {
        app.get("/api/portafolio", portafolioController::getAll);
        app.post("/api/portafolio", portafolioController::create);
        app.get("/api/portafolio/{id}", portafolioController::getById);
        app.put("/api/portafolio/{id}", portafolioController::update);
        app.delete("/api/portafolio/{id}", portafolioController::delete);
=======
import org.pi.Controllers.PortafolioController;

public class PortafolioRouter {
    private final PortafolioController portafolioController;

    public PortafolioRouter(PortafolioController portafolioController) {
        this.portafolioController = portafolioController;
    }

    public void register(Javalin app){
        app.get("/imagenes",portafolioController::findAll);
        app.get("/imagenes/inicio",portafolioController::find4);
        app.post("/imagenes",portafolioController::savePortafolio);
        app.delete("/imagenes/{id}",portafolioController::deletePortafolio);
        app.patch("/imagenes",portafolioController::updatePortafolio);
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
    }
}
