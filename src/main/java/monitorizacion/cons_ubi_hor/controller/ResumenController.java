package monitorizacion.cons_ubi_hor.controller;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.stream.Collectors;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import monitorizacion.cons_ubi_hor.dto.EventoHorarioDto;
import monitorizacion.cons_ubi_hor.dto.ResumenResponse;
import monitorizacion.cons_ubi_hor.entity.HorarioEntity;
import monitorizacion.cons_ubi_hor.entity.UbicacionEntity;
import monitorizacion.cons_ubi_hor.repository.HorarioRepository;
import monitorizacion.cons_ubi_hor.repository.UbicacionRepository;
import monitorizacion.cons_ubi_hor.util.ZonaUtil;
import org.springframework.web.bind.annotation.*;
import java.util.Comparator;
import java.util.List;

@RestController
@RequestMapping("/resumen")
public class ResumenController {
    private final UbicacionRepository ubicacionRepository;
    private final HorarioRepository horarioRepository;

    public ResumenController(UbicacionRepository ubicacionRepository,
                             HorarioRepository horarioRepository) {
        this.ubicacionRepository = ubicacionRepository;
        this.horarioRepository = horarioRepository;
    }

    @GetMapping
    public ResumenResponse resumenDelDia(
            @RequestParam String fecha,                 
            @RequestParam(required = false) String idVehiculo 
    ) {
        LocalDate localDate = LocalDate.parse(fecha);

        ZoneId zone = ZoneId.of("America/Santiago");
        Instant inicio = localDate.atStartOfDay(zone).toInstant();
        Instant fin = localDate.plusDays(1).atStartOfDay(zone).toInstant();

        // trae las ubicaciones del dia
        List<UbicacionEntity> ubicaciones = (idVehiculo != null && !idVehiculo.isBlank())
                ? ubicacionRepository.findByIdVehiculoAndTimestampBetween(idVehiculo, inicio, fin)
                : ubicacionRepository.findAll().stream()
                    .filter(u -> !u.getTimestamp().isBefore(inicio) && u.getTimestamp().isBefore(fin))
                    .toList();

        //lugares visitados
        List<String> lugares = ubicaciones.stream()
                .map(u -> ZonaUtil.detectarZona(u.getLat(), u.getLon()))
                .distinct()
                .sorted()
                .toList();

        //lista horarios del dia
        List<HorarioEntity> horarios = (idVehiculo != null && !idVehiculo.isBlank())
                ? horarioRepository.findByIdVehiculoAndTimestampBetween(idVehiculo, inicio, fin)
                : horarioRepository.findAll().stream()
                    .filter(h -> !h.getTimestamp().isBefore(inicio) && h.getTimestamp().isBefore(fin))
                    .toList();

        //ordena por timestamp
        List<EventoHorarioDto> horariosDto = horarios.stream()
                .sorted(Comparator.comparing(HorarioEntity::getTimestamp))
                .map(h -> new EventoHorarioDto(h.getEvento(), h.getDetalle(), h.getTimestamp()))
                .collect(Collectors.toList());

        //si no se envia id del vehiculo, colocamos "TODOS", para que el json sea entendible
        String vehiculo = (idVehiculo == null || idVehiculo.isBlank()) ? "TODOS" : idVehiculo;

        return new ResumenResponse(localDate, vehiculo, lugares, horariosDto);
    }
}
