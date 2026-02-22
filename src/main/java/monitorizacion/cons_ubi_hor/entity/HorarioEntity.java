package monitorizacion.cons_ubi_hor.entity;

import java.time.Instant;
import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Table(name = "horarios")
public class HorarioEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ID_VEHICULO")
    private String idVehiculo;

    @Column(name = "EVENTO")
    private String evento;

    @Column(name = "DETALLE")
    private String detalle;

    @Column(name = "TS")   // 🔥 IMPORTANTE
    private Instant timestamp;

    public HorarioEntity() {}

    public HorarioEntity(String idVehiculo, String evento, String detalle, Instant timestamp) {
        this.idVehiculo = idVehiculo;
        this.evento = evento;
        this.detalle = detalle;
        this.timestamp = timestamp;
    }

    public Long getId() {
        return id;
    }

    public String getIdVehiculo() {
        return idVehiculo;
    }

    public void setIdVehiculo(String idVehiculo) {
        this.idVehiculo = idVehiculo;
    }

    public String getEvento() {
        return evento;
    }

    public void setEvento(String evento) {
        this.evento = evento;
    }

    public String getDetalle() {
        return detalle;
    }

    public void setDetalle(String detalle) {
        this.detalle = detalle;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Instant timestamp) {
        this.timestamp = timestamp;
    }
}
