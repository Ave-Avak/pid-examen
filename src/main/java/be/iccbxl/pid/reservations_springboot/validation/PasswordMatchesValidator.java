package be.iccbxl.pid.reservations_springboot.validation;

import be.iccbxl.pid.reservations_springboot.dto.UserRegistrationDto;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PasswordMatchesValidator implements ConstraintValidator<PasswordMatches, UserRegistrationDto> {

    @Override
    public boolean isValid(UserRegistrationDto dto, ConstraintValidatorContext context) {
        String pwd = dto.getPassword();
        String confirm = dto.getConfirmPassword();
System.out.println("Passe: "+pwd);
System.out.println("Confirm: "+confirm);
        if ((pwd == null || pwd.isBlank()) && (confirm == null || confirm.isBlank())) {
            return true;
        }
        if (pwd == null) return false;
        return pwd.equals(confirm);
    }
}
