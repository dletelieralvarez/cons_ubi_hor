package monitorizacion.cons_ubi_hor.dto;

import java.time.Instant;

public record EventoHorarioDto (
    String evento,
    String detalle,
    Instant timestamp
){}
