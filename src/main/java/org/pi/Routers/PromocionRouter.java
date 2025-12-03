package org.pi.Routers;

import io.javalin.Javalin;
<<<<<<< HEAD
import org.pi.Config.IRouter;
import org.pi.Controllers.PromocionController;

public class PromocionRouter implements IRouter {
    private final PromocionController promocionController;

    public PromocionRouter(PromocionController controller) {
        this.promocionController = controller;
    }

    @Override
    public void register(Javalin app) {
        app.get("/api/promociones", promocionController::getAll);
        app.post("/api/promociones", promocionController::create);
        app.get("/api/promociones/{id}", promocionController::getById);
        app.put("/api/promociones/{id}", promocionController::update);
        app.delete("/api/promociones/{id}", promocionController::delete);
        
        app.get("/api/promociones/{id}/servicios", promocionController::getServiciosFromPromocion);
        app.post("/api/promociones/{id}/servicios", promocionController::addServicioToPromocion);
    }
=======
import org.pi.Controllers.PromocionController;

public class PromocionRouter {
    private final PromocionController promocionController;

    public PromocionRouter(PromocionController promocionController) {
        this.promocionController = promocionController;
    }

    public void register(Javalin app){
        app.get("/promociones",promocionController::findAll);
        app.get("/promociones/{id}",promocionController::findById);
        app.post("/promociones",promocionController::savePromocion);
        app.delete("/promociones/{id}",promocionController::deletePromocion);
        app.patch("/promociones",promocionController::updatePromocion);
        app.post("/promociones/{id}/servicios",promocionController::saveServicio);
        app.get("/promociones/{id}/servicios",promocionController::getServicios);
    }

>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
}
