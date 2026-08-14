package com.tmall.ighw.wireless.task.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface Task {
    long delay() default 0;

    boolean keyJob() default false;

    String name() default "";

    int priority() default 0;

    String procNamePattern() default "";
}
