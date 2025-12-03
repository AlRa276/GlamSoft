package org.pi.Routers;

import io.javalin.Javalin;
<<<<<<< HEAD
import org.pi.Config.IRouter;
import org.pi.Controllers.FormularioController;

public class FormularioRouter implements IRouter {
    private final FormularioController formularioController;

    public FormularioRouter(FormularioController controller) {
        this.formularioController = controller;
    }

    @Override
    public void register(Javalin app) {
        app.get("/api/formularios", formularioController::getAll);
        app.post("/api/formularios", formularioController::create);
        app.get("/api/formularios/{id}", formularioController::getById);
        app.put("/api/formularios/{id}", formularioController::update);
        app.delete("/api/formularios/{id}", formularioController::delete);
=======
import org.pi.Controllers.FormularioController;

public class FormularioRouter {
    private final FormularioController formularioController;

    public FormularioRouter(FormularioController formularioController) {
        this.formularioController = formularioController;
    }

    public void register(Javalin app){
        app.get("/formularios",formularioController::findAll);
        app.get("/formularios/{id}",formularioController::findById);
        app.post("/formularios",formularioController::save);
        app.delete("/formularios/{id}",formularioController::deleteFormulario);
        app.patch("/formularios/{id}",formularioController::updateFormulario);
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
    }
}
