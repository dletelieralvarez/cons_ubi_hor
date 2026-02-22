package monitorizacion.cons_ubi_hor.dto;
import java.time.LocalDate;
import java.util.List;

public record ResumenResponse (
    LocalDate fecha,
    String idVehiculo,
    List<String> lugaresVisitados,
    List<EventoHorarioDto> horarios
){}
