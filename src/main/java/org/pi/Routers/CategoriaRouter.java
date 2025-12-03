package org.pi.Routers;
<<<<<<< HEAD

import io.javalin.Javalin;
import org.pi.Config.IRouter;
import org.pi.Controllers.CategoriaController;

public class CategoriaRouter implements IRouter {
    private final CategoriaController categoriaController;

    public CategoriaRouter(CategoriaController controller) {
        this.categoriaController = controller;
    }

    @Override
    public void register(Javalin app) {
        app.get("/api/categorias", categoriaController::getAll);
        app.post("/api/categorias", categoriaController::create);
        app.get("/api/categorias/{id}", categoriaController::getById);
        app.put("/api/categorias/{id}", categoriaController::update);
        app.delete("/api/categorias/{id}", categoriaController::delete);
=======
import io.javalin.Javalin;
import org.pi.Controllers.CategoriaController;

public class CategoriaRouter {
    private final CategoriaController categoriaController;

    public CategoriaRouter(CategoriaController categoriaController) {
        this.categoriaController = categoriaController;
    }

    public void register(Javalin app){
        app.get("/categorias",categoriaController::findAllCategoria);
        app.get("/categorias/{id}",categoriaController::findCategoria);
        app.post("/categorias",categoriaController::saveCategoria);
        app.delete("/categorias/{id}",categoriaController::deleteCategoria);
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
    }
}
