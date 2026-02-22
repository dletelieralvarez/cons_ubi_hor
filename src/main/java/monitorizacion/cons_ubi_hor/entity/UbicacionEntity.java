package monitorizacion.cons_ubi_hor.entity;

import java.time.Instant;
import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Table(name = "ubicaciones")
public class UbicacionEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ID_VEHICULO")
    private String idVehiculo;

    @Column(name = "LAT")
    private Double lat;

    @Column(name = "LON")
    private Double lon;

    @Column(name = "TS")  
    private Instant timestamp;

    public UbicacionEntity() {}

    public UbicacionEntity(String idVehiculo, double lat, double lon, Instant timestamp) {
        this.idVehiculo = idVehiculo;
        this.lat = lat;
        this.lon = lon;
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

    public double getLat() {
        return lat;
    }

    public void setLat(double lat) {
        this.lat = lat;
    }

    public double getLon() {
        return lon;
    }

    public void setLon(double lon) {
        this.lon = lon;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Instant timestamp) {
        this.timestamp = timestamp;
    }
}
