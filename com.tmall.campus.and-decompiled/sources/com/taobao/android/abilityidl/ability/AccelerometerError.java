package com.taobao.android.abilityidl.ability;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: Accelerometer.kt */
/* JADX INFO: loaded from: classes6.dex */
@Target({ElementType.TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.TYPE_USE})
@kotlin.annotation.Target(allowedTargets = {AnnotationTarget.VALUE_PARAMETER, AnnotationTarget.FIELD, AnnotationTarget.FUNCTION, AnnotationTarget.CLASS, AnnotationTarget.TYPE})
@Retention(RetentionPolicy.SOURCE)
@kotlin.annotation.Retention(AnnotationRetention.SOURCE)
public @interface AccelerometerError {

    @NotNull
    public static final String ACCELEROMETER_DETECT_ERR = "ACCELEROMETER_DETECT_ERR";

    @NotNull
    public static final String ACCELEROMETER_NOT_AVAILABLE = "ACCELEROMETER_NOT_AVAILABLE";

    @NotNull
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: Accelerometer.kt */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String ACCELEROMETER_DETECT_ERR = "ACCELEROMETER_DETECT_ERR";

        @NotNull
        public static final String ACCELEROMETER_NOT_AVAILABLE = "ACCELEROMETER_NOT_AVAILABLE";

        private Companion() {
        }
    }
}
