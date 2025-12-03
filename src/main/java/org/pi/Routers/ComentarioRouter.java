package org.pi.Routers;

import io.javalin.Javalin;
<<<<<<< HEAD
import org.pi.Config.IRouter;
import org.pi.Controllers.ComentarioController;

public class ComentarioRouter implements IRouter {
    private final ComentarioController comentarioController;

    public ComentarioRouter(ComentarioController controller) {
        this.comentarioController = controller;
    }

    @Override
    public void register(Javalin app) {
        app.get("/api/comentarios", comentarioController::getAll);
        app.post("/api/comentarios", comentarioController::create);
        app.get("/api/comentarios/{id}", comentarioController::getById);
        app.put("/api/comentarios/{id}", comentarioController::update);
        app.delete("/api/comentarios/{id}", comentarioController::delete);
        app.get("/api/comentarios/cliente/{idCliente}", comentarioController::getByCliente);
=======
import org.pi.Controllers.ComentarioController;

public class ComentarioRouter {
    private final ComentarioController comentarioController;

    public ComentarioRouter(ComentarioController comentarioController) {
        this.comentarioController = comentarioController;
    }

    public void register(Javalin app){
        app.get("/comentarios",comentarioController::findALL);
        app.post("/comentarios",comentarioController::saveComentario);
        app.delete("/comentarios/{id}",comentarioController::deleteComentario);
        app.get("/comentarios/clientes/{id}",comentarioController::HistorialComen);
        app.get("/comentarios/fecha",comentarioController::find8comen);//muestra los ultimos 8 comentarios
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
    }
}
