package monitorizacion.cons_ubi_hor.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import monitorizacion.cons_ubi_hor.entity.UbicacionEntity;
import monitorizacion.cons_ubi_hor.repository.UbicacionRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/ubicaciones")
public class UbicacionController {
    private final UbicacionRepository ubicacionRepository;

    public UbicacionController(UbicacionRepository ubicacionRepository) {
        this.ubicacionRepository = ubicacionRepository;
    }

    @GetMapping
    public List<UbicacionEntity> obtenerPorVehiculo(
            @RequestParam String vehiculoId) {

        return ubicacionRepository.findByIdVehiculo(vehiculoId);
    }
}
