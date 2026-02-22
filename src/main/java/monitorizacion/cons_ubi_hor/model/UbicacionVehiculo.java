package monitorizacion.cons_ubi_hor.model;
import java.time.Instant;

public record UbicacionVehiculo (
    String idVehiculo,
    double lat,
    double lon,
    Instant timestamp
){}