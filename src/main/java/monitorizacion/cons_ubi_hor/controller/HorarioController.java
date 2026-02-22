package monitorizacion.cons_ubi_hor.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import monitorizacion.cons_ubi_hor.entity.HorarioEntity;
import monitorizacion.cons_ubi_hor.repository.HorarioRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/horarios")
public class HorarioController {
    private final HorarioRepository horarioRepository;

    public HorarioController(HorarioRepository horarioRepository) {
        this.horarioRepository = horarioRepository;
    }

    @GetMapping
    public List<HorarioEntity> obtenerPorVehiculo(
            @RequestParam String vehiculoId) {

        return horarioRepository.findByIdVehiculo(vehiculoId);
    }
}
