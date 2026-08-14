package com.taobao.android.abilityidl.ability;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: Accs.kt */
/* JADX INFO: loaded from: classes6.dex */
@Target({ElementType.TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.TYPE_USE})
@kotlin.annotation.Target(allowedTargets = {AnnotationTarget.VALUE_PARAMETER, AnnotationTarget.FIELD, AnnotationTarget.FUNCTION, AnnotationTarget.CLASS, AnnotationTarget.TYPE})
@Retention(RetentionPolicy.SOURCE)
@kotlin.annotation.Retention(AnnotationRetention.SOURCE)
public @interface AccsError {

    @NotNull
    public static final Companion Companion = Companion.$$INSTANCE;

    @NotNull
    public static final String DATA_EMPTY_ERR = "DATA_EMPTY_ERR";

    @NotNull
    public static final String INNER_ERR = "INNER_ERR";

    @NotNull
    public static final String LISTENERKEY_EMPTY_ERR = "LISTENERKEY_EMPTY_ERR";

    @NotNull
    public static final String SERVICEID_EMPTY_ERR = "SERVICEID_EMPTY_ERR";

    /* JADX INFO: compiled from: Accs.kt */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String DATA_EMPTY_ERR = "DATA_EMPTY_ERR";

        @NotNull
        public static final String INNER_ERR = "INNER_ERR";

        @NotNull
        public static final String LISTENERKEY_EMPTY_ERR = "LISTENERKEY_EMPTY_ERR";

        @NotNull
        public static final String SERVICEID_EMPTY_ERR = "SERVICEID_EMPTY_ERR";

        private Companion() {
        }
    }
}
