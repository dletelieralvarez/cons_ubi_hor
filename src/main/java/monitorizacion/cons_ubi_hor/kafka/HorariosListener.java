package monitorizacion.cons_ubi_hor.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import monitorizacion.cons_ubi_hor.entity.HorarioEntity;
import monitorizacion.cons_ubi_hor.model.HorarioActualizado;
import monitorizacion.cons_ubi_hor.repository.HorarioRepository;

@Component
public class HorariosListener {
    private final HorarioRepository horarioRepository;

    public HorariosListener(HorarioRepository horarioRepository) {
        this.horarioRepository = horarioRepository;
    }

    @KafkaListener(topics = "${app.topic.horarios}", containerFactory = "horariosKafkaListenerFactory")
    public void consumirHorario(HorarioActualizado horario) {
        //log para revisar que se recibe el mensaje correctamente
        System.out.println("Horarios Recibido: " + horario);

        HorarioEntity entity = new HorarioEntity(
                horario.idVehiculo(),
                horario.evento(),
                horario.detalle(),
                horario.timestamp()
        );

        horarioRepository.save(entity);

        System.out.println("Horarios Guardado en Oracle: idVehiculo=" + entity.getIdVehiculo());
    }
}
