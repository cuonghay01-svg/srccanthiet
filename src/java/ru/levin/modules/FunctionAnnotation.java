/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.annotation.Annotation
 *  java.lang.annotation.Retention
 *  java.lang.annotation.RetentionPolicy
 */
package ru.levin.modules;

import java.lang.annotation.Annotation;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import ru.levin.modules.Type;

@Retention(value=RetentionPolicy.RUNTIME)
public @interface FunctionAnnotation {
    public String name();

    public String desc() default "";

    public int key() default 0;

    public Type type();

    public String[] keywords() default {};
}

