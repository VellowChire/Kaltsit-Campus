package com.taobao.android.abilityidl.ability;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: MEMKVStorage.kt */
/* JADX INFO: loaded from: classes6.dex */
@Target({ElementType.TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.TYPE_USE})
@kotlin.annotation.Target(allowedTargets = {AnnotationTarget.VALUE_PARAMETER, AnnotationTarget.FIELD, AnnotationTarget.FUNCTION, AnnotationTarget.CLASS, AnnotationTarget.TYPE})
@Retention(RetentionPolicy.SOURCE)
@kotlin.annotation.Retention(AnnotationRetention.SOURCE)
public @interface MEMKVStorageError {

    @NotNull
    public static final Companion Companion = Companion.$$INSTANCE;

    @NotNull
    public static final String DATA_EXPIRED_OR_NOT_EXIST = "DATA_EXPIRED_OR_NOT_EXIST";

    @NotNull
    public static final String INVALIDATED_TTL = "INVALIDATED_TTL";

    @NotNull
    public static final String LRU_OVERSIZE = "LRU_OVERSIZE";

    /* JADX INFO: compiled from: MEMKVStorage.kt */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String DATA_EXPIRED_OR_NOT_EXIST = "DATA_EXPIRED_OR_NOT_EXIST";

        @NotNull
        public static final String INVALIDATED_TTL = "INVALIDATED_TTL";

        @NotNull
        public static final String LRU_OVERSIZE = "LRU_OVERSIZE";

        private Companion() {
        }
    }
}
