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
public @interface PermissionError {

    @NotNull
    public static final Companion Companion = Companion.$$INSTANCE;

    @NotNull
    public static final String PERMISSIONS_EMPTY = "PERMISSIONS_EMPTY";

    @NotNull
    public static final String PERMISSIONS_GROUP_ERROR = "PERMISSIONS_GROUP_ERROR";

    @NotNull
    public static final String PERMISSIONS_INVALID = "PERMISSIONS_INVALID";

    @NotNull
    public static final String PRIVACY_ID_INVALID = "PRIVACY_ID_INVALID";

    @NotNull
    public static final String UNKNOWN_BIZ_ERROR = "UNKNOWN_BIZ_ERROR";

    @NotNull
    public static final String UNKNOWN_SYSTEM_ERROR = "UNKNOWN_SYSTEM_ERROR";

    /* JADX INFO: compiled from: Permission.kt */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String PERMISSIONS_EMPTY = "PERMISSIONS_EMPTY";

        @NotNull
        public static final String PERMISSIONS_GROUP_ERROR = "PERMISSIONS_GROUP_ERROR";

        @NotNull
        public static final String PERMISSIONS_INVALID = "PERMISSIONS_INVALID";

        @NotNull
        public static final String PRIVACY_ID_INVALID = "PRIVACY_ID_INVALID";

        @NotNull
        public static final String UNKNOWN_BIZ_ERROR = "UNKNOWN_BIZ_ERROR";

        @NotNull
        public static final String UNKNOWN_SYSTEM_ERROR = "UNKNOWN_SYSTEM_ERROR";

        private Companion() {
        }
    }
}
