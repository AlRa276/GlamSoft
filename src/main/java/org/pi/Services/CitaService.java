package org.pi.Services;

import org.pi.Models.Cita;
<<<<<<< HEAD
import org.pi.Models.Notificacion;
import org.pi.Repositories.CitaRepository;
import org.pi.Repositories.UsuarioRepository;
import org.pi.dto.CitaDTO;
import org.pi.dto.RespuestaFormularioDTO;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

public class CitaService {

    private final CitaRepository citaRepository;
    private final NotificacionService notificacionService;
    private final UsuarioRepository usuarioRepository;
    private final List<String> ESTADOS_VALIDOS = Arrays.asList("PENDIENTE", "APROBADA", "RECHAZADA", "COMPLETADA", "CANCELADA", "NO_ASISTIO");

    public CitaService(CitaRepository citaRepository, NotificacionService notificacionService, UsuarioRepository usuarioRepository) {
        this.citaRepository = citaRepository;
        this.notificacionService = notificacionService;
        this.usuarioRepository = usuarioRepository;
    }

    public List<CitaDTO> findAll(String estado, String fecha) throws SQLException {
        return citaRepository.findAll(estado, fecha);
    }

    public CitaDTO findById(int id) throws SQLException {
        return citaRepository.findById(id);
    }

    public List<CitaDTO> findByCliente(int idCliente) throws SQLException {
        return citaRepository.findByCliente(idCliente);
    }

    public List<CitaDTO> findByEstilista(int idEstilista) throws SQLException {
        return citaRepository.findByEstilista(idEstilista);
    }

    public List<CitaDTO> getCitasPendientes() throws SQLException {
        return citaRepository.findByEstado("PENDIENTE");
    }

    public List<CitaDTO> findByWeek(int semana, int anio) throws SQLException {
        if (semana < 1 || semana > 53 || anio < 2000) {
            throw new IllegalArgumentException("Semana o año inválido.");
        }
        return citaRepository.findByWeek(semana, anio);
    }

    public List<CitaDTO> findByMonth(int mes, int anio) throws SQLException {
        if (mes < 1 || mes > 12 || anio < 2000) {
            throw new IllegalArgumentException("Mes o año inválido.");
        }
        return citaRepository.findByMonth(mes, anio);
    }

    public List<CitaDTO> findByYear(int anio) throws SQLException {
        if (anio < 2000) {
            throw new IllegalArgumentException("Año inválido.");
        }
        return citaRepository.findByYear(anio);
    }

    public Cita create(Cita cita, List<Integer> servicios, List<RespuestaFormularioDTO> respuestas) throws SQLException, IllegalArgumentException {
        if (cita.getFechaHoraCita().isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("No se puede agendar una cita en el pasado.");
        }
        if (servicios == null || servicios.isEmpty()) {
            throw new IllegalArgumentException("La cita debe tener al menos un servicio.");
        }

        boolean disponible = citaRepository.isEstilistaDisponible(cita.getIdEstilista(), cita.getFechaHoraCita());
        if (!disponible) {
            throw new IllegalArgumentException("El estilista no está disponible en la fecha y hora seleccionadas.");
        }

        cita.setEstadoCita("PENDIENTE");
        Cita citaCreada = citaRepository.save(cita, servicios, respuestas);

        List<Integer> idsParaNotificar = usuarioRepository.findAdminAndEstilistaIds(cita.getIdEstilista());
        for (Integer idUsuario : idsParaNotificar) {
            Notificacion notif = new Notificacion();
            notif.setIdUsuario(idUsuario);
            notif.setTipo("CITA_PENDIENTE");
            notif.setTitulo("Nueva cita pendiente de aprobación");
            notif.setMensaje("El cliente ha solicitado una cita para el " + cita.getFechaHoraCita().toLocalDate());
            notif.setIdCita(citaCreada.getIdCita());
            notificacionService.crearNotificacion(notif);
        }

        return citaCreada;
    }

    public void update(int id, Cita cita) throws SQLException, IllegalArgumentException {
        CitaDTO existente = citaRepository.findById(id);
        if (existente == null) {
            throw new IllegalArgumentException("Cita con ID " + id + " no encontrada.");
        }
        if (cita.getFechaHoraCita().isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("La fecha de la cita no puede ser en el pasado.");
        }

        boolean disponible = citaRepository.isEstilistaDisponible(cita.getIdEstilista(), cita.getFechaHoraCita());
        if (!disponible) {
            throw new IllegalArgumentException("El estilista no está disponible en la nueva fecha y hora seleccionadas.");
        }

        cita.setIdCita(id);
        citaRepository.update(cita);
    }

    public boolean aprobarCita(int idCita, int adminId) throws SQLException {
        CitaDTO cita = citaRepository.findById(idCita);
        if (cita == null) {
            return false;
        }

        boolean success = citaRepository.aprobar(idCita, adminId);
        if (success) {
            Notificacion notif = new Notificacion();
            notif.setIdUsuario(cita.getIdCliente());
            notif.setTipo("CITA_APROBADA");
            notif.setTitulo("¡Cita aprobada!");
            notif.setMensaje("Tu cita para el " + cita.getFechaHoraCita().toLocalDate() + " ha sido aprobada.");
            notif.setIdCita(idCita);
            notificacionService.crearNotificacion(notif);
        }
        return success;
    }

    public boolean rechazarCita(int idCita, String razon) throws SQLException {
        CitaDTO cita = citaRepository.findById(idCita);
        if (cita == null) {
            return false;
        }

        boolean success = citaRepository.rechazar(idCita, razon);
        if (success) {
            Notificacion notif = new Notificacion();
            notif.setIdUsuario(cita.getIdCliente());
            notif.setTipo("CITA_RECHAZADA");
            notif.setTitulo("Cita no aprobada");
            notif.setMensaje("Tu cita no pudo ser aprobada. Razón: " + razon);
            notif.setIdCita(idCita);
            notificacionService.crearNotificacion(notif);
        }
        return success;
    }

    public boolean completarCita(int idCita) throws SQLException {
        CitaDTO cita = citaRepository.findById(idCita);
        if (cita == null) {
            return false;
        }
        boolean success = citaRepository.completar(idCita);
        if (success) {
            Notificacion notif = new Notificacion();
            notif.setIdUsuario(cita.getIdCliente());
            notif.setTipo("CITA_COMPLETADA");
            notif.setTitulo("¡Gracias por tu visita!");
            notif.setMensaje("Tu cita ha sido completada. ¡Esperamos verte pronto!");
            notif.setIdCita(idCita);
            notificacionService.crearNotificacion(notif);
        }
        return success;
    }

    public boolean cancelarCita(int idCita, String razon) throws SQLException {
        CitaDTO cita = citaRepository.findById(idCita);
        if (cita == null) {
            return false;
        }
        boolean success = citaRepository.cancelar(idCita, razon);
        if (success) {
            Notificacion notif = new Notificacion();
            notif.setIdUsuario(cita.getIdCliente());
            notif.setTipo("CITA_CANCELADA");
            notif.setTitulo("Cita cancelada");
            notif.setMensaje("Tu cita ha sido cancelada. Razón: " + razon);
            notif.setIdCita(idCita);
            notificacionService.crearNotificacion(notif);
        }
        return success;
    }

    public boolean delete(int id) throws SQLException {
        return citaRepository.delete(id);
    }
}
=======
import org.pi.Repositories.CitaRepository;
import org.pi.dto.CitaDTO;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.sql.SQLException;
import java.util.List;
import java.util.NoSuchElementException;

public class CitaService {
    private final CitaRepository citaRepository;

    public CitaService(CitaRepository citaRepository) {
        this.citaRepository = citaRepository;
    }

    public List<CitaDTO> citasPorMes(int mes, int anio) throws SQLException {
        return citaRepository.findCitasMes(mes, anio);
    }

    public List<CitaDTO> citasPorSemana(int anio, int semana) throws SQLException {
        return citaRepository.findCitasSemana(anio, semana);
    }

    public List<CitaDTO> citasPorDia(LocalDate fecha) throws SQLException {
        return citaRepository.findCitasDia(fecha);
    }

    public List<CitaDTO> findAllCitas() throws SQLException{
        return citaRepository.findAllCitas();
    }
    public List<CitaDTO> historialClienteCitas(int idCliente) throws SQLException{
        return citaRepository.findCitaCliente(idCliente);
    }
    public CitaDTO findCita(int id) throws SQLException{
        if (id <= 0){
            throw new IllegalArgumentException("La id debe ser mayor a cero");
        }
        CitaDTO cita = citaRepository.findCitaById(id);
        if (cita == null){
            throw new NoSuchElementException("La cita no existe");
        }
        return cita;
    }

    public int saveCita(Cita cita)throws Exception{
        LocalDateTime fechaSolicitud = cita.getFechaSolicitudCita();
        LocalDateTime fechaCita = cita.getFechaCita();
        List<Integer> servicioIds = cita.getServicios();
        //validar fecha
        if (!fechaCita.isAfter(fechaSolicitud)) {
            throw new Exception("La fecha de la cita debe ser despues de la fecha de solicitud.");
        }

        long diferenciaMinutos = Duration.between(fechaSolicitud, fechaCita).toMinutes();

        if (diferenciaMinutos < 30) {
            throw new Exception("La reserva de la cita debe hacerce con media hora de anticipacion");
        }
        if (cita.getServicios() == null || cita.getServicios().isEmpty()) {
            throw new IllegalArgumentException("La cita debe tener al menos un servicio asociado.");
        }
        int duracionTotalMinutos = citaRepository.calcularDuracionTotal(servicioIds);
        LocalDateTime horaFinCita = fechaCita.plusMinutes(duracionTotalMinutos);

        //evitar citas sobrepuesta
        if (citaRepository.existeTraslape(cita.getIdEstilista(), fechaCita, horaFinCita)) {
            throw new IllegalStateException("El estilista no está disponible en el horario seleccionado (Traslape).");
        }

        if (cita.getEstadoCita() == null || cita.getEstadoCita().trim().isEmpty()) {
            cita.setEstadoCita("PENDIENTE");
        }
        return citaRepository.save(cita);
    }

    public void deleteCita(int id) throws SQLException{
        if (id <= 0){
            throw new IllegalArgumentException("La id debe ser mayor a cero");
        }
        CitaDTO cita = citaRepository.findCitaById(id);
        if (cita == null){
            throw new NoSuchElementException("No se puede eliminar la cita no existe");
        }
        citaRepository.delete(id);
    }

    public void StatusCita(Cita cita) throws SQLException{
        if (cita.getIdCita() <= 0){
            throw new IllegalArgumentException("La id debe ser mayor a cero");
        }
        if (!cita.getEstadoCita().equalsIgnoreCase("FINALIZADA")){
            citaRepository.updateStatus(cita);
        }
    }

    public void fechaCita(Cita cita)throws Exception{
        if (cita.getIdCita() <= 0){
            throw new IllegalArgumentException("La id debe ser mayor a cero");
        }
        if (cita.getEstadoCita().equalsIgnoreCase("CANCELADA") || cita.getEstadoCita().equalsIgnoreCase("CONFIRMADA")){
            LocalDateTime fechaSolicitud = cita.getFechaSolicitudCita();
            LocalDateTime fechaCita = cita.getFechaCita();
            if (!fechaCita.isAfter(fechaSolicitud)) {
                throw new Exception("La fecha de la cita debe ser despues de la fecha de solicitud.");
            }
            //falta logica para evitar citas sobrePuestas
            citaRepository.updateFecha(cita);
        }

    }
}
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
