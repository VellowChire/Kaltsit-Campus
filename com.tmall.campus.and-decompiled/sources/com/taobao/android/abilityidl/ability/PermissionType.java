package com.taobao.android.abilityidl.ability;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Permission.kt */
/* JADX INFO: loaded from: classes6.dex */
@Target({ElementType.TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.TYPE_USE})
@kotlin.annotation.Target(allowedTargets = {AnnotationTarget.VALUE_PARAMETER, AnnotationTarget.FIELD, AnnotationTarget.FUNCTION, AnnotationTarget.CLASS, AnnotationTarget.TYPE})
@Retention(RetentionPolicy.SOURCE)
@kotlin.annotation.Retention(AnnotationRetention.SOURCE)
public @interface PermissionType {

    @NotNull
    public static final String ACCESS_FINE_LOCATION = "ACCESS_FINE_LOCATION";

    @NotNull
    public static final Companion Companion = Companion.$$INSTANCE;

    @NotNull
    public static final String NFC = "NFC";

    @NotNull
    public static final String READ_EXTERNAL_STORAGE = "READ_EXTERNAL_STORAGE";

    @NotNull
    public static final String RECORD_AUDIO = "RECORD_AUDIO";

    @NotNull
    public static final String WRITE_CALENDAR = "WRITE_CALENDAR";

    /* JADX INFO: compiled from: Permission.kt */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String ACCESS_FINE_LOCATION = "ACCESS_FINE_LOCATION";

        @NotNull
        public static final String NFC = "NFC";

        @NotNull
        public static final String READ_EXTERNAL_STORAGE = "READ_EXTERNAL_STORAGE";

        @NotNull
        public static final String RECORD_AUDIO = "RECORD_AUDIO";

        @NotNull
        public static final String WRITE_CALENDAR = "WRITE_CALENDAR";

        private Companion() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Nullable
        public final String cast2Enum(@Nullable String str) {
            if (str != null) {
                switch (str.hashCode()) {
                    case 77195:
                        if (str.equals("NFC")) {
                            return "NFC";
                        }
                        break;
                    case 303398256:
                        if (str.equals("READ_EXTERNAL_STORAGE")) {
                            return "READ_EXTERNAL_STORAGE";
                        }
                        break;
                    case 766697727:
                        if (str.equals("ACCESS_FINE_LOCATION")) {
                            return "ACCESS_FINE_LOCATION";
                        }
                        break;
                    case 910164926:
                        if (str.equals("WRITE_CALENDAR")) {
                            return "WRITE_CALENDAR";
                        }
                        break;
                    case 1107437128:
                        if (str.equals("RECORD_AUDIO")) {
                            return "RECORD_AUDIO";
                        }
                        break;
                }
            }
            return null;
        }
    }
}
