package org.pi.Routers;

import io.javalin.Javalin;
<<<<<<< HEAD
import org.pi.Config.IRouter;
import org.pi.Controllers.HorarioController;

public class HorarioRouter implements IRouter {
    private final HorarioController horarioController;

    public HorarioRouter(HorarioController controller) {
        this.horarioController = controller;
    }

    @Override
    public void register(Javalin app) {
        app.get("/api/horarios", horarioController::getAll);
        app.post("/api/horarios", horarioController::create);
        app.get("/api/horarios/{id}", horarioController::getById);
        app.put("/api/horarios/{id}", horarioController::update);
        app.delete("/api/horarios/{id}", horarioController::delete);
=======
import org.pi.Controllers.HorarioController;

public class HorarioRouter {
    private final HorarioController horarioController;

    public HorarioRouter(HorarioController horarioController) {
        this.horarioController = horarioController;
    }

    public void register(Javalin app){
        app.get("/horarios",horarioController::findAll);
        app.post("/horarios",horarioController::saveHorario);
        app.delete("/horarios/{id}",horarioController::deleteHorario);
        app.patch("/horarios",horarioController::updateHorario);
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
    }
}
