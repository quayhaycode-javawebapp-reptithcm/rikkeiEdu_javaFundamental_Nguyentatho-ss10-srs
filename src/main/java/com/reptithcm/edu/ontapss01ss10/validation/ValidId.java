package com.reptithcm.edu.ontapss01ss10.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = IdValidate.class)
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidId {
    String message() default "Id phai bac buoc bat dau bang: id_";
    Class <?>[] groups() default{};
    Class<? extends Payload>[] payload() default {};
}

