package monitorizacion.cons_ubi_hor.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import monitorizacion.cons_ubi_hor.entity.UbicacionEntity;
import monitorizacion.cons_ubi_hor.model.UbicacionVehiculo;
import monitorizacion.cons_ubi_hor.repository.UbicacionRepository;

@Component
public class UbicacionesListener {
    private final UbicacionRepository ubicacionRepository;

    public UbicacionesListener(UbicacionRepository ubicacionRepository) {
        this.ubicacionRepository = ubicacionRepository;
    }

    @KafkaListener(topics = "${app.topic.ubicaciones}", containerFactory = "ubicacionesKafkaListenerFactory")
    public void consumirUbicacion(UbicacionVehiculo ubicacion) {
        //log para revisar que se recibe el mensaje correctamente
        System.out.println("Ubicaciones Recibido: " + ubicacion);

        UbicacionEntity entity = new UbicacionEntity(
                ubicacion.idVehiculo(),
                ubicacion.lat(),
                ubicacion.lon(),
                ubicacion.timestamp()
        );

        ubicacionRepository.save(entity);

        System.out.println("Ubicaciones Guardado en Oracle: idVehiculo=" + entity.getIdVehiculo());
    }
}
