package org.pi.Config;

import org.pi.Controllers.*;
<<<<<<< HEAD
import org.pi.Repositories.*;
import org.pi.Routers.*;
import org.pi.Services.*;
import org.pi.Controllers.TokenManager;

public class configModule {
    
    public static CategoriaRouter initCategoriaRouter() {
        return new CategoriaRouter(new CategoriaController(new CategoriaService(new CategoriaRepository())));
    }

    public static CitaRouter initCitaRouter() {
        NotificacionRepository notificacionRepository = new NotificacionRepository();
        NotificacionService notificacionService = new NotificacionService(notificacionRepository);
        UsuarioRepository usuarioRepository = new UsuarioRepository();
        CitaRepository citaRepository = new CitaRepository();
        CitaService citaService = new CitaService(citaRepository, notificacionService, usuarioRepository);
        return new CitaRouter(new CitaController(citaService));
    }

    public static ComentarioRouter initComentarioRouter() {
        return new ComentarioRouter(new ComentarioController(new ComentarioService(new ComentarioRepository())));
    }

    public static EmpleadoRouter initEmpleadoRouter() {
        return new EmpleadoRouter(new EmpleadoController(new EmpleadoService(new EmpleadoRepository())));
    }

    public static EstilistaRouter initEstilistaRouter() {
        return new EstilistaRouter(new EstilistaController(new EstilistaService(new EstilistaRepository())));
    }

    public static FormularioRouter initFormularioRouter() {
        return new FormularioRouter(new FormularioController(new FormularioService(new FormularioRepository())));
    }

    public static HorarioRouter initHorarioRouter() {
        return new HorarioRouter(new HorarioController(new HorarioService(new HorarioRepository())));
    }

    public static PortafolioRouter initPortafolioRouter() {
        return new PortafolioRouter(new PortafolioController(new PortafolioService(new PortafolioRepository())));
    }

    public static PreguntaRouter initPreguntaRouter() {
        return new PreguntaRouter(new PreguntaController(new PreguntaService(new PreguntaRepository())));
    }

    public static PromocionRouter initPromocionRouter() {
        return new PromocionRouter(new PromocionController(new PromocionService(new PromocionRepository())));
    }

    public static RolRouter initRolRouter() {
        return new RolRouter(new RolController(new RolService(new RolRepository())));
    }

    public static ServicioRouter initServicioRouter() {
        return new ServicioRouter(new ServicioController(new ServicioService(new ServicioRepository())));
    }

    public static UsuarioRouter initUsuarioRouter() {
        return new UsuarioRouter(new UsuarioController(new UsuarioService(new UsuarioRepository()), new TokenManager()));
    }

    public static ValoracionRouter initValoracionRouter() {
        return new ValoracionRouter(new ValoracionController(new ValoracionService(new ValoracionRepository())));
    }
    
    public static NotificacionRouter initNotificacionRouter() {
        return new NotificacionRouter(new NotificacionController(new NotificacionService(new NotificacionRepository())));
    }
=======
import org.pi.Models.Servicio;
import org.pi.Repositories.*;
import org.pi.Routers.*;
import org.pi.Services.*;


public class configModule {
    public static CategoriaRouter initCategoriaRouter() {
        CategoriaRepository cr = new CategoriaRepository();
        CategoriaService cs = new CategoriaService(cr);
        CategoriaController cc = new CategoriaController(cs);
        CategoriaRouter rc = new CategoriaRouter(cc);
        return rc;
    }

    public static CitaRouter initCitaRouter() {
        CitaRepository cr = new CitaRepository();
        CitaService cs = new CitaService(cr);
        CitaController cc = new CitaController(cs);
        CitaRouter rc = new CitaRouter(cc);
        return rc;
    }


    public static ComentarioRouter initComentarioRouter(){
        ComentarioRepository cr = new ComentarioRepository();
        ComentarioService cs = new ComentarioService(cr);
        ComentarioController cc = new ComentarioController(cs);
        ComentarioRouter rc = new ComentarioRouter(cc);
        return rc;
    }

    public static EmpleadoRouter initEmpleadoRouter(){
        EmpleadoRepository er = new EmpleadoRepository();
        EmpleadoService es = new EmpleadoService(er);
        EmpleadoController ec = new EmpleadoController(es);
        EmpleadoRouter re = new EmpleadoRouter(ec);
        return re;
    }

    public static EstilistaRouter initEstilistaRouter(){
        EstilistaRepository er = new EstilistaRepository();
        EstilistaService es = new EstilistaService(er);
        EstilistaController ec = new EstilistaController(es);
        EstilistaRouter re = new EstilistaRouter(ec);
        return re;
    }

    public static FormularioRouter initFormularioRouter(){
        FormularioRepository fr = new FormularioRepository();
        FormularioService fs = new FormularioService(fr);
        FormularioController fc = new FormularioController(fs);
        FormularioRouter rf = new FormularioRouter(fc);
        return rf;
    }

    public static HorarioRouter initHorarioRouter(){
        HorarioRepository hr = new HorarioRepository();
        HorarioService hs = new HorarioService(hr);
        HorarioController hc = new HorarioController(hs);
        HorarioRouter rh = new HorarioRouter(hc);
        return rh;
    }

    public static PortafolioRouter initPortafolioRouter(){
        PortafolioRepository pr = new PortafolioRepository();
        PortafolioService ps = new PortafolioService(pr);
        PortafolioController pc = new PortafolioController(ps);
        PortafolioRouter rp = new PortafolioRouter(pc);
        return rp;
    }

    public static PreguntaRouter initPreguntaRouter(){
        PreguntaRepository pr = new PreguntaRepository();
        PreguntaService ps = new PreguntaService(pr);
        PreguntaController pc = new PreguntaController(ps);
        PreguntaRouter rp = new PreguntaRouter(pc);
        return rp;
    }

    public static PromocionRouter initPromocionRouter(){
        PromocionRepository pr = new PromocionRepository();
        PromocionService ps = new PromocionService(pr);
        PromocionController pc = new PromocionController(ps);
        PromocionRouter rp = new PromocionRouter(pc);
        return rp;
    }

    public static RolRouter initRolRouter(){
        RolRepository rr = new RolRepository();
        RolService rs = new RolService(rr);
        RolController rc = new RolController(rs);
        RolRouter rou = new RolRouter(rc);
        return rou;
    }


    public static ServicioRouter initServicioRouter(){
        ServicioRepository sr = new ServicioRepository();
        ServicioService ss = new ServicioService(sr);
        ServicioController sc = new ServicioController(ss);
        ServicioRouter rs = new ServicioRouter(sc);
        return rs;
    }

    public static UsuarioRouter initUsuarioRouter(){
        UsuarioRepository ur = new UsuarioRepository();
        UsuarioService us = new UsuarioService(ur);
        TokenManager tk = new TokenManager();
        UsuarioController uc = new UsuarioController(us,tk);
        UsuarioRouter ru = new UsuarioRouter(uc);
        return ru;
    }

    public static ValoracionRouter initValoracionRouter(){
        ValoracionRepository vr = new ValoracionRepository();
        ValoracionService vs = new ValoracionService(vr);
        ValoracionController vc = new ValoracionController(vs);
        ValoracionRouter rv = new ValoracionRouter(vc);
        return rv;
    }

>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
}
