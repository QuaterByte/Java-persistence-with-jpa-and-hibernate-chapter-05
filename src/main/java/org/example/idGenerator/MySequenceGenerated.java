package org.example.idGenerator;

import org.hibernate.annotations.IdGeneratorType;
import org.hibernate.id.enhanced.SequenceStyleGenerator;


import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@IdGeneratorType(value = SequenceStyleGenerator.class)
@Target(value = {ElementType.FIELD, ElementType.METHOD})
@Retention(value = RetentionPolicy.RUNTIME)
public @interface MySequenceGenerated {


    String name() default "JWPSEQ";
    int initialValue() default 1;
    int increment_size() default 50;


}
