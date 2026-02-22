package monitorizacion.cons_ubi_hor.repository;

import java.time.Instant;

import monitorizacion.cons_ubi_hor.entity.UbicacionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;


public interface UbicacionRepository extends JpaRepository<UbicacionEntity, Long> {
    List<UbicacionEntity> findByIdVehiculo(String idVehiculo);

    List<UbicacionEntity> findByIdVehiculoAndTimestampBetween(
            String idVehiculo,
            Instant inicio,
            Instant fin
    );
}
