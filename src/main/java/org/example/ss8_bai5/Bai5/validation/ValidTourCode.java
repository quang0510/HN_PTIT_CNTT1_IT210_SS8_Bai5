package org.example.ss8_bai5.bai5.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = TourCodeValidator.class)
public @interface ValidTourCode {
    String message() default "Mã tour phải bắt đầu bằng VN_ hoặc INT_ và theo sau là 5 chữ số";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
