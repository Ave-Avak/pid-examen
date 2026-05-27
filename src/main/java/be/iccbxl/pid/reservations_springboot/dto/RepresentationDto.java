package be.iccbxl.pid.reservations_springboot.dto;

import java.time.LocalDateTime;

import org.springframework.format.annotation.DateTimeFormat;

import be.iccbxl.pid.reservations_springboot.validation.RoomAvailable;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@RoomAvailable
public class RepresentationDto {

    @NotNull(message = "Veuillez choisir un spectacle.")
    private Long showId;

    @NotNull(message = "Veuillez choisir une salle.")
    private Long roomId;

    @NotNull(message = "Veuillez indiquer la date et l'heure.")
    @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    private LocalDateTime schedule;
}
