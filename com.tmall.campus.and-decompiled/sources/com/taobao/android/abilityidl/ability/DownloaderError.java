package com.taobao.android.abilityidl.ability;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: Downloader.kt */
/* JADX INFO: loaded from: classes6.dex */
@Target({ElementType.TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.TYPE_USE})
@kotlin.annotation.Target(allowedTargets = {AnnotationTarget.VALUE_PARAMETER, AnnotationTarget.FIELD, AnnotationTarget.FUNCTION, AnnotationTarget.CLASS, AnnotationTarget.TYPE})
@Retention(RetentionPolicy.SOURCE)
@kotlin.annotation.Retention(AnnotationRetention.SOURCE)
public @interface DownloaderError {

    @NotNull
    public static final Companion Companion = Companion.$$INSTANCE;

    @NotNull
    public static final String FILE_MD5_ERROR = "FILE_MD5_ERROR";

    @NotNull
    public static final String FILE_SIZE_ERROR = "FILE_SIZE_ERROR";

    @NotNull
    public static final String NETWORK_ERROR = "NETWORK_ERROR";

    @NotNull
    public static final String OUT_OF_SPACE = "OUT_OF_SPACE";

    @NotNull
    public static final String SINGLE_FILE_OUT_OF_SPACE = "SINGLE_FILE_OUT_OF_SPACE";

    /* JADX INFO: compiled from: Downloader.kt */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String FILE_MD5_ERROR = "FILE_MD5_ERROR";

        @NotNull
        public static final String FILE_SIZE_ERROR = "FILE_SIZE_ERROR";

        @NotNull
        public static final String NETWORK_ERROR = "NETWORK_ERROR";

        @NotNull
        public static final String OUT_OF_SPACE = "OUT_OF_SPACE";

        @NotNull
        public static final String SINGLE_FILE_OUT_OF_SPACE = "SINGLE_FILE_OUT_OF_SPACE";

        private Companion() {
        }
    }
}
