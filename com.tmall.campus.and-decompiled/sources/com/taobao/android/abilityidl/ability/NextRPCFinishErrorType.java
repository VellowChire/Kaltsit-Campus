package com.taobao.android.abilityidl.ability;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: NextRPC.kt */
/* JADX INFO: loaded from: classes6.dex */
@Target({ElementType.TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.TYPE_USE})
@kotlin.annotation.Target(allowedTargets = {AnnotationTarget.VALUE_PARAMETER, AnnotationTarget.FIELD, AnnotationTarget.FUNCTION, AnnotationTarget.CLASS, AnnotationTarget.TYPE})
@Retention(RetentionPolicy.SOURCE)
@kotlin.annotation.Retention(AnnotationRetention.SOURCE)
public @interface NextRPCFinishErrorType {

    @NotNull
    public static final String CANCEL = "CANCEL";

    @NotNull
    public static final Companion Companion = Companion.$$INSTANCE;

    @NotNull
    public static final String MTOP_FAILURE = "MTOP_FAILURE";

    @NotNull
    public static final String TIMEOUT = "TIMEOUT";

    /* JADX INFO: compiled from: NextRPC.kt */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String CANCEL = "CANCEL";

        @NotNull
        public static final String MTOP_FAILURE = "MTOP_FAILURE";

        @NotNull
        public static final String TIMEOUT = "TIMEOUT";

        private Companion() {
        }
    }
}
