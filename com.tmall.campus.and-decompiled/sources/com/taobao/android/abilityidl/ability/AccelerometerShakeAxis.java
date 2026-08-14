package com.taobao.android.abilityidl.ability;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Accelerometer.kt */
/* JADX INFO: loaded from: classes6.dex */
@Target({ElementType.TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.TYPE_USE})
@kotlin.annotation.Target(allowedTargets = {AnnotationTarget.VALUE_PARAMETER, AnnotationTarget.FIELD, AnnotationTarget.FUNCTION, AnnotationTarget.CLASS, AnnotationTarget.TYPE})
@Retention(RetentionPolicy.SOURCE)
@kotlin.annotation.Retention(AnnotationRetention.SOURCE)
public @interface AccelerometerShakeAxis {

    @NotNull
    public static final String ANY = "ANY";

    @NotNull
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: renamed from: X */
    @NotNull
    public static final String f71180X = "X";

    /* JADX INFO: renamed from: Y */
    @NotNull
    public static final String f71181Y = "Y";

    /* JADX INFO: renamed from: Z */
    @NotNull
    public static final String f71182Z = "Z";

    /* JADX INFO: compiled from: Accelerometer.kt */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String ANY = "ANY";

        /* JADX INFO: renamed from: X */
        @NotNull
        public static final String f71183X = "X";

        /* JADX INFO: renamed from: Y */
        @NotNull
        public static final String f71184Y = "Y";

        /* JADX INFO: renamed from: Z */
        @NotNull
        public static final String f71185Z = "Z";

        private Companion() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Nullable
        public final String cast2Enum(@Nullable String str) {
            if (str != null) {
                int iHashCode = str.hashCode();
                if (iHashCode != 64972) {
                    switch (iHashCode) {
                        case 88:
                            if (str.equals("X")) {
                                return "X";
                            }
                            break;
                        case 89:
                            if (str.equals("Y")) {
                                return "Y";
                            }
                            break;
                        case 90:
                            if (str.equals("Z")) {
                                return "Z";
                            }
                            break;
                    }
                } else if (str.equals("ANY")) {
                    return "ANY";
                }
            }
            return null;
        }
    }
}
