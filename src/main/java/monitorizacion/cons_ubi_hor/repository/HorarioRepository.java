package monitorizacion.cons_ubi_hor.repository;

import java.time.Instant;

import org.springframework.data.jpa.repository.JpaRepository;
import monitorizacion.cons_ubi_hor.entity.HorarioEntity;
import java.util.List;

public interface HorarioRepository extends JpaRepository<HorarioEntity, Long> {
    List<HorarioEntity> findByIdVehiculo(String idVehiculo);

    List<HorarioEntity> findByIdVehiculoAndTimestampBetween(
            String idVehiculo,
            Instant inicio,
            Instant fin
    );
}
