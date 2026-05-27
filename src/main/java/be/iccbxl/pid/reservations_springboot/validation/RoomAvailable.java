package be.iccbxl.pid.reservations_springboot.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = RoomAvailableValidator.class)
@Documented
public @interface RoomAvailable {
    String message() default "Cette salle est déjà occupée à cette date et heure.";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
