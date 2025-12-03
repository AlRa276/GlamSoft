package org.pi.Routers;

import io.javalin.Javalin;
<<<<<<< HEAD
import org.pi.Config.IRouter;
import org.pi.Controllers.CitaController;

public class CitaRouter implements IRouter {
=======
import org.pi.Controllers.CitaController;

public class CitaRouter {
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
    private final CitaController citaController;

    public CitaRouter(CitaController citaController) {
        this.citaController = citaController;
    }

<<<<<<< HEAD
    @Override
    public void register(Javalin app) {
        // --- Flujo de aprobación y gestión de estado ---
        app.get("/api/citas/pendientes", citaController::getCitasPendientes);
        app.put("/api/citas/{id}/aprobar", citaController::aprobarCita);
        app.put("/api/citas/{id}/rechazar", citaController::rechazarCita);
        app.put("/api/citas/{id}/completar", citaController::completarCita);
        app.put("/api/citas/{id}/cancelar", citaController::cancelarCita);

        // --- Rutas CRUD y de consulta ---
        app.get("/api/citas", citaController::getAll);
        app.post("/api/citas", citaController::create);
        app.get("/api/citas/{id}", citaController::getById);
        app.put("/api/citas/{id}", citaController::update); // <-- RUTA AÑADIDA
        
        // --- Rutas de consulta específicas ---
        app.get("/api/citas/cliente/{id}", citaController::getByCliente);
        app.get("/api/citas/estilista/{id}", citaController::getByEstilista);
        
        // --- Rutas de consulta por fecha ---
        app.get("/api/citas/semana/{semana}/{year}", citaController::getByWeek);
        app.get("/api/citas/mes/{mes}/{year}", citaController::getByMonth);
        app.get("/api/citas/year/{year}", citaController::getByYear);
=======
    public void register(Javalin app){
        app.get("/citas/mes",citaController::getCitasPorMes);
        app.get("/citas/semanas",citaController::getCitasPorSemana);
        app.get("/citas/dias",citaController::getCitasPorDia);
        app.get("/citas/clientes/{id}",citaController::getHistorialCliente);
        app.get("/citas",citaController::findALL);
        app.get("/citas/{id}",citaController::findCita);
        app.post("/citas",citaController::saveCita);
        app.delete("/citas/{id}",citaController::deleteCita);
        app.patch("/citas/estado",citaController::statusCita);
        app.patch("/citas/fecha",citaController::fechaCita);

>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
    }
}
