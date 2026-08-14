package com.taobao.android.abilityidl.ability;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ImagePreview.kt */
/* JADX INFO: loaded from: classes6.dex */
@Target({ElementType.TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.TYPE_USE})
@kotlin.annotation.Target(allowedTargets = {AnnotationTarget.VALUE_PARAMETER, AnnotationTarget.FIELD, AnnotationTarget.FUNCTION, AnnotationTarget.CLASS, AnnotationTarget.TYPE})
@Retention(RetentionPolicy.SOURCE)
@kotlin.annotation.Retention(AnnotationRetention.SOURCE)
public @interface ImagePreviewError {

    @NotNull
    public static final Companion Companion = Companion.$$INSTANCE;

    @NotNull
    public static final String INDEX_OUT_OF_RANGE = "INDEX_OUT_OF_RANGE";

    @NotNull
    public static final String MISS_IMAGE_URL = "MISS_IMAGE_URL";

    @NotNull
    public static final String MISS_VIDEO_PLAYER_CONFIG = "MISS_VIDEO_PLAYER_CONFIG";

    @NotNull
    public static final String MISS_VIDEO_URL = "MISS_VIDEO_URL";

    @NotNull
    public static final String THEMIS_COUNT_GREATER_THAN_ONE = "THEMIS_COUNT_GREATER_THAN_ONE";

    /* JADX INFO: compiled from: ImagePreview.kt */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String INDEX_OUT_OF_RANGE = "INDEX_OUT_OF_RANGE";

        @NotNull
        public static final String MISS_IMAGE_URL = "MISS_IMAGE_URL";

        @NotNull
        public static final String MISS_VIDEO_PLAYER_CONFIG = "MISS_VIDEO_PLAYER_CONFIG";

        @NotNull
        public static final String MISS_VIDEO_URL = "MISS_VIDEO_URL";

        @NotNull
        public static final String THEMIS_COUNT_GREATER_THAN_ONE = "THEMIS_COUNT_GREATER_THAN_ONE";

        private Companion() {
        }
    }
}
