package org.example.ss8_bai5.bai5.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.example.ss8_bai5.bai5.model.TourDto;

public class DateRangeValidator implements ConstraintValidator<ValidDateRange, TourDto> {
    public boolean isValid(TourDto dto, ConstraintValidatorContext context) {
        return dto.getEndDate() != null && dto.getStartDate() != null &&
                dto.getEndDate().isAfter(dto.getStartDate());
    }
}