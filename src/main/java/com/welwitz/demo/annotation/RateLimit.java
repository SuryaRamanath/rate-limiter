package com.welwitz.demo.annotation;

import java.lang.annotation.*;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface RateLimit {

    int limit() default 10;

    int window() default 60;

    String key() default "IP";
}