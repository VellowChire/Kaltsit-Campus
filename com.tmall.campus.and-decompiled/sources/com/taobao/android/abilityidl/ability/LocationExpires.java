package com.taobao.android.abilityidl.ability;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Location.kt */
/* JADX INFO: loaded from: classes6.dex */
@Target({ElementType.TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.TYPE_USE})
@kotlin.annotation.Target(allowedTargets = {AnnotationTarget.VALUE_PARAMETER, AnnotationTarget.FIELD, AnnotationTarget.FUNCTION, AnnotationTarget.CLASS, AnnotationTarget.TYPE})
@Retention(RetentionPolicy.SOURCE)
@kotlin.annotation.Retention(AnnotationRetention.SOURCE)
public @interface LocationExpires {

    @NotNull
    public static final Companion Companion = Companion.$$INSTANCE;

    @NotNull
    public static final String FIR_MIN = "FIR_MIN";

    @NotNull
    public static final String FOR_MIN = "FOR_MIN";

    @NotNull
    public static final String HALF_DAY = "HALF_DAY";

    @NotNull
    public static final String HALF_HOUR = "HALF_HOUR";

    @NotNull
    public static final String NO_CACHE = "NO_CACHE";

    @NotNull
    public static final String ONE_DAY = "ONE_DAY";

    @NotNull
    public static final String ONE_HOUR = "ONE_HOUR";

    @NotNull
    public static final String ONE_MIN = "ONE_MIN";

    @NotNull
    public static final String SEC_MIN = "SEC_MIN";

    @NotNull
    public static final String THR_MIN = "THR_MIN";

    @NotNull
    public static final String TWO_HOUR = "TWO_HOUR";

    /* JADX INFO: compiled from: Location.kt */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String FIR_MIN = "FIR_MIN";

        @NotNull
        public static final String FOR_MIN = "FOR_MIN";

        @NotNull
        public static final String HALF_DAY = "HALF_DAY";

        @NotNull
        public static final String HALF_HOUR = "HALF_HOUR";

        @NotNull
        public static final String NO_CACHE = "NO_CACHE";

        @NotNull
        public static final String ONE_DAY = "ONE_DAY";

        @NotNull
        public static final String ONE_HOUR = "ONE_HOUR";

        @NotNull
        public static final String ONE_MIN = "ONE_MIN";

        @NotNull
        public static final String SEC_MIN = "SEC_MIN";

        @NotNull
        public static final String THR_MIN = "THR_MIN";

        @NotNull
        public static final String TWO_HOUR = "TWO_HOUR";

        private Companion() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Nullable
        public final String cast2Enum(@Nullable String str) {
            if (str != null) {
                switch (str.hashCode()) {
                    case -1672717289:
                        if (str.equals("TWO_HOUR")) {
                            return "TWO_HOUR";
                        }
                        break;
                    case -1617752220:
                        if (str.equals("NO_CACHE")) {
                            return "NO_CACHE";
                        }
                        break;
                    case -1606411996:
                        if (str.equals("SEC_MIN")) {
                            return "SEC_MIN";
                        }
                        break;
                    case -1480724419:
                        if (str.equals("ONE_HOUR")) {
                            return "ONE_HOUR";
                        }
                        break;
                    case -619168047:
                        if (str.equals("THR_MIN")) {
                            return "THR_MIN";
                        }
                        break;
                    case -601958909:
                        if (str.equals("ONE_DAY")) {
                            return "ONE_DAY";
                        }
                        break;
                    case -601950023:
                        if (str.equals("ONE_MIN")) {
                            return "ONE_MIN";
                        }
                        break;
                    case -130688542:
                        if (str.equals("FIR_MIN")) {
                            return "FIR_MIN";
                        }
                        break;
                    case 41086364:
                        if (str.equals("FOR_MIN")) {
                            return "FOR_MIN";
                        }
                        break;
                    case 729849200:
                        if (str.equals("HALF_DAY")) {
                            return "HALF_DAY";
                        }
                        break;
                    case 1150621296:
                        if (str.equals("HALF_HOUR")) {
                            return "HALF_HOUR";
                        }
                        break;
                }
            }
            return null;
        }
    }
}
