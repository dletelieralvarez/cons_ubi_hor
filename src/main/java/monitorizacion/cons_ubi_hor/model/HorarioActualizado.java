package monitorizacion.cons_ubi_hor.model;
import java.time.Instant;

public record HorarioActualizado (
    String idVehiculo,
    String evento,        
    String detalle,       
    Instant timestamp
){}
