package org.pi.Routers;
<<<<<<< HEAD

import io.javalin.Javalin;
import org.pi.Config.IRouter;
import org.pi.Controllers.EstilistaController;

public class EstilistaRouter implements IRouter {
    private final EstilistaController estilistaController;

    public EstilistaRouter(EstilistaController controller) {
        this.estilistaController = controller;
    }

    @Override
    public void register(Javalin app) {
        app.get("/api/estilistas", estilistaController::getAll);
        app.post("/api/estilistas", estilistaController::create);
        app.get("/api/estilistas/{id}", estilistaController::getById);
        app.put("/api/estilistas/{id}", estilistaController::update);
        app.delete("/api/estilistas/{id}", estilistaController::delete);
        
        // Ruta GET para encontrar estilistas por servicio (estándar)
        app.get("/api/estilistas/servicios/{idServicio}", estilistaController::getEstilistasByServicio);
        
        // Ruta POST para encontrar estilistas por servicio (legado/alternativa)
        app.post("/api/estilistas/servicio/{idServicio}", estilistaController::getEstilistasByServicio);
        app.post("/api/estilistas/servicios", estilistaController::createServicio);
        app.post("/api/estilistas/horarios", estilistaController::createHorario);

    }
}
=======
import io.javalin.Javalin;
import org.pi.Controllers.EstilistaController;

public class EstilistaRouter {
    private final EstilistaController estilistaController;

    public EstilistaRouter(EstilistaController estilistaController) {
        this.estilistaController = estilistaController;
    }

   public void register(Javalin app){
        app.get("/estilistas",estilistaController::findAll);
        app.get("/estilistas/{id}",estilistaController::findById);
        app.get("/estilistas/{id}/horarios",estilistaController::findHorarios);
        app.get("/estilistas/{id}/servicios",estilistaController::findServicios);
        app.post("/estilistas/horarios",estilistaController::saveHorario);
        app.post("/estilistas/servicios",estilistaController::saveServicios);
        
        // La ruta original:
        app.get("/estilistas/servicios/{id}",estilistaController::fidnEstilistaServicio);
        
        // AÑADIR ESTA LÍNEA PARA SOLUCIONAR EL 404 CON EL POST:
        app.post("/estilistas/servicios/{id}",estilistaController::fidnEstilistaServicio);
}
}
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
