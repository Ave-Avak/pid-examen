package be.iccbxl.pid.reservations_springboot.validation;

import org.springframework.beans.factory.annotation.Autowired;

import be.iccbxl.pid.reservations_springboot.dto.RepresentationDto;
import be.iccbxl.pid.reservations_springboot.repository.RepresentationRepository;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class RoomAvailableValidator implements ConstraintValidator<RoomAvailable, RepresentationDto> {

    @Autowired
    private RepresentationRepository representationRepository;

    @Override
    public boolean isValid(RepresentationDto dto, ConstraintValidatorContext context) {
        if (dto.getRoomId() == null || dto.getSchedule() == null) {
            return true;
        }

        if (representationRepository == null) {
            return true;
        }
        return !representationRepository.existsByRoomIdAndSchedule(dto.getRoomId(), dto.getSchedule());
    }
}
