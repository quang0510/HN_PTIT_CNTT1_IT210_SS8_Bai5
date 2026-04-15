package org.example.ss8_bai5.bai5.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;


@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = PriceValidator.class)
public @interface ValidPrice {
    String message() default "Giá trẻ em phải nhỏ hơn hoặc bằng giá người lớn";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}