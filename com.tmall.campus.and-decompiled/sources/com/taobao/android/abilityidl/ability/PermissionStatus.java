package com.taobao.android.abilityidl.ability;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: Permission.kt */
/* JADX INFO: loaded from: classes6.dex */
@Target({ElementType.TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.TYPE_USE})
@kotlin.annotation.Target(allowedTargets = {AnnotationTarget.VALUE_PARAMETER, AnnotationTarget.FIELD, AnnotationTarget.FUNCTION, AnnotationTarget.CLASS, AnnotationTarget.TYPE})
@Retention(RetentionPolicy.SOURCE)
@kotlin.annotation.Retention(AnnotationRetention.SOURCE)
public @interface PermissionStatus {

    @NotNull
    public static final String AUTHORIZED = "AUTHORIZED";

    @NotNull
    public static final String BIZ_DENIED = "BIZ_DENIED";

    @NotNull
    public static final Companion Companion = Companion.$$INSTANCE;

    @NotNull
    public static final String DENIED = "DENIED";

    @NotNull
    public static final String PARTIAL_AUTHORIZED = "PARTIAL_AUTHORIZED";

    @NotNull
    public static final String ROLLBACK = "ROLLBACK";

    @NotNull
    public static final String UNSUPPORTED = "UNSUPPORTED";

    /* JADX INFO: compiled from: Permission.kt */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String AUTHORIZED = "AUTHORIZED";

        @NotNull
        public static final String BIZ_DENIED = "BIZ_DENIED";

        @NotNull
        public static final String DENIED = "DENIED";

        @NotNull
        public static final String PARTIAL_AUTHORIZED = "PARTIAL_AUTHORIZED";

        @NotNull
        public static final String ROLLBACK = "ROLLBACK";

        @NotNull
        public static final String UNSUPPORTED = "UNSUPPORTED";

        private Companion() {
        }
    }
}
