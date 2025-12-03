package org.pi.Routers;

import io.javalin.Javalin;
<<<<<<< HEAD
import org.pi.Config.IRouter;
import org.pi.Controllers.PreguntaController;

public class PreguntaRouter implements IRouter {
    private final PreguntaController preguntaController;

    public PreguntaRouter(PreguntaController controller) {
        this.preguntaController = controller;
    }

    @Override
    public void register(Javalin app) {
        app.get("/api/servicios/{idServicio}/preguntas", preguntaController::getPreguntasByServicio);
        app.post("/api/preguntas", preguntaController::create);
        app.put("/api/preguntas/{id}", preguntaController::update);
        app.delete("/api/preguntas/{id}", preguntaController::delete);
    }
=======
import org.pi.Controllers.PreguntaController;

public class PreguntaRouter {
    private final PreguntaController preguntaController;

    public PreguntaRouter(PreguntaController preguntaController) {
        this.preguntaController = preguntaController;
    }
     public void register(Javalin app){
        app.get("/preguntas",preguntaController::findAll);
        app.get("/preguntas/{id}",preguntaController::findById);
        app.get("/preguntas/servicios/{id}",preguntaController::findFormularioServicio);
        app.get("/preguntas/formularios/{id}",preguntaController::findPreFormulario);
        app.post("/preguntas",preguntaController::savePregunta);
        app.delete("/preguntas/{id}",preguntaController::deletePregunta);
        app.patch("/preguntas/{id}",preguntaController::updatePregunta);
     }
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
}
