package com.taobao.android.abilityidl.ability;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: HTTPRequest.kt */
/* JADX INFO: loaded from: classes6.dex */
@Target({ElementType.TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.TYPE_USE})
@kotlin.annotation.Target(allowedTargets = {AnnotationTarget.VALUE_PARAMETER, AnnotationTarget.FIELD, AnnotationTarget.FUNCTION, AnnotationTarget.CLASS, AnnotationTarget.TYPE})
@Retention(RetentionPolicy.SOURCE)
@kotlin.annotation.Retention(AnnotationRetention.SOURCE)
public @interface HTTPRequestError {

    @NotNull
    public static final Companion Companion = Companion.$$INSTANCE;

    @NotNull
    public static final String DECODE_ERROR = "DECODE_ERROR";

    @NotNull
    public static final String REQUEST_ERROR = "REQUEST_ERROR";

    @NotNull
    public static final String REQUEST_TIMEOUT = "REQUEST_TIMEOUT";

    /* JADX INFO: compiled from: HTTPRequest.kt */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String DECODE_ERROR = "DECODE_ERROR";

        @NotNull
        public static final String REQUEST_ERROR = "REQUEST_ERROR";

        @NotNull
        public static final String REQUEST_TIMEOUT = "REQUEST_TIMEOUT";

        private Companion() {
        }
    }
}
