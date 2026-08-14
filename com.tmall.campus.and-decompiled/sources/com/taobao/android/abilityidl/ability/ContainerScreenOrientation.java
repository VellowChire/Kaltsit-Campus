package com.taobao.android.abilityidl.ability;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Container.kt */
/* JADX INFO: loaded from: classes6.dex */
@Target({ElementType.TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.TYPE_USE})
@kotlin.annotation.Target(allowedTargets = {AnnotationTarget.VALUE_PARAMETER, AnnotationTarget.FIELD, AnnotationTarget.FUNCTION, AnnotationTarget.CLASS, AnnotationTarget.TYPE})
@Retention(RetentionPolicy.SOURCE)
@kotlin.annotation.Retention(AnnotationRetention.SOURCE)
public @interface ContainerScreenOrientation {

    @NotNull
    public static final Companion Companion = Companion.$$INSTANCE;

    @NotNull
    public static final String landscape = "landscape";

    @NotNull
    public static final String portrait = "portrait";

    @NotNull
    public static final String unknown = "unknown";

    @NotNull
    public static final String unspecified = "unspecified";

    /* JADX INFO: compiled from: Container.kt */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String landscape = "landscape";

        @NotNull
        public static final String portrait = "portrait";

        @NotNull
        public static final String unknown = "unknown";

        @NotNull
        public static final String unspecified = "unspecified";

        private Companion() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Nullable
        public final String cast2Enum(@Nullable String str) {
            if (str != null) {
                switch (str.hashCode()) {
                    case -1626174665:
                        if (str.equals("unspecified")) {
                            return "unspecified";
                        }
                        break;
                    case -284840886:
                        if (str.equals("unknown")) {
                            return "unknown";
                        }
                        break;
                    case 729267099:
                        if (str.equals("portrait")) {
                            return "portrait";
                        }
                        break;
                    case 1430647483:
                        if (str.equals("landscape")) {
                            return "landscape";
                        }
                        break;
                }
            }
            return null;
        }
    }
}
