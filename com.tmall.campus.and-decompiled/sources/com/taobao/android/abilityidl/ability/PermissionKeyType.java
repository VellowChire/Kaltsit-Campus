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
public @interface PermissionKeyType {

    @NotNull
    public static final String ACTIVITY_MOTION = "ACTIVITY_MOTION";

    @NotNull
    public static final String COARSE_LOCATION = "COARSE_LOCATION";

    @NotNull
    public static final Companion Companion = Companion.$$INSTANCE;

    @NotNull
    public static final String DAILY_ACTIVITIES = "DAILY_ACTIVITIES";

    @NotNull
    public static final String FINE_LOCATION = "FINE_LOCATION";

    @NotNull
    public static final String READ_AUDIO = "READ_AUDIO";

    @NotNull
    public static final String READ_CALENDAR = "READ_CALENDAR";

    @NotNull
    public static final String READ_CONTACTS = "READ_CONTACTS";

    @NotNull
    public static final String READ_IMAGES = "READ_IMAGES";

    @NotNull
    public static final String READ_PASTEBOARD = "READ_PASTEBOARD";

    @NotNull
    public static final String READ_VIDEO = "READ_VIDEO";

    @NotNull
    public static final String RECORD_AUDIO = "RECORD_AUDIO";

    @NotNull
    public static final String TAKE_CAMERA = "TAKE_CAMERA";

    @NotNull
    public static final String WRITE_AUDIO = "WRITE_AUDIO";

    @NotNull
    public static final String WRITE_CALENDAR = "WRITE_CALENDAR";

    @NotNull
    public static final String WRITE_CONTACTS = "WRITE_CONTACTS";

    @NotNull
    public static final String WRITE_IMAGES = "WRITE_IMAGES";

    @NotNull
    public static final String WRITE_VIDEO = "WRITE_VIDEO";

    /* JADX INFO: compiled from: Permission.kt */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String ACTIVITY_MOTION = "ACTIVITY_MOTION";

        @NotNull
        public static final String COARSE_LOCATION = "COARSE_LOCATION";

        @NotNull
        public static final String DAILY_ACTIVITIES = "DAILY_ACTIVITIES";

        @NotNull
        public static final String FINE_LOCATION = "FINE_LOCATION";

        @NotNull
        public static final String READ_AUDIO = "READ_AUDIO";

        @NotNull
        public static final String READ_CALENDAR = "READ_CALENDAR";

        @NotNull
        public static final String READ_CONTACTS = "READ_CONTACTS";

        @NotNull
        public static final String READ_IMAGES = "READ_IMAGES";

        @NotNull
        public static final String READ_PASTEBOARD = "READ_PASTEBOARD";

        @NotNull
        public static final String READ_VIDEO = "READ_VIDEO";

        @NotNull
        public static final String RECORD_AUDIO = "RECORD_AUDIO";

        @NotNull
        public static final String TAKE_CAMERA = "TAKE_CAMERA";

        @NotNull
        public static final String WRITE_AUDIO = "WRITE_AUDIO";

        @NotNull
        public static final String WRITE_CALENDAR = "WRITE_CALENDAR";

        @NotNull
        public static final String WRITE_CONTACTS = "WRITE_CONTACTS";

        @NotNull
        public static final String WRITE_IMAGES = "WRITE_IMAGES";

        @NotNull
        public static final String WRITE_VIDEO = "WRITE_VIDEO";

        private Companion() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Nullable
        public final String cast2Enum(@Nullable String str) {
            if (str != null) {
                switch (str.hashCode()) {
                    case -1072386312:
                        if (str.equals("WRITE_IMAGES")) {
                            return "WRITE_IMAGES";
                        }
                        break;
                    case -392540863:
                        if (str.equals("READ_IMAGES")) {
                            return "READ_IMAGES";
                        }
                        break;
                    case -46133530:
                        if (str.equals("ACTIVITY_MOTION")) {
                            return "ACTIVITY_MOTION";
                        }
                        break;
                    case 22403397:
                        if (str.equals("COARSE_LOCATION")) {
                            return "COARSE_LOCATION";
                        }
                        break;
                    case 63449724:
                        if (str.equals("READ_PASTEBOARD")) {
                            return "READ_PASTEBOARD";
                        }
                        break;
                    case 512449334:
                        if (str.equals("WRITE_AUDIO")) {
                            return "WRITE_AUDIO";
                        }
                        break;
                    case 521038035:
                        if (str.equals("WRITE_CONTACTS")) {
                            return "WRITE_CONTACTS";
                        }
                        break;
                    case 531485659:
                        if (str.equals("WRITE_VIDEO")) {
                            return "WRITE_VIDEO";
                        }
                        break;
                    case 910164926:
                        if (str.equals("WRITE_CALENDAR")) {
                            return "WRITE_CALENDAR";
                        }
                        break;
                    case 1017485532:
                        if (str.equals("READ_CONTACTS")) {
                            return "READ_CONTACTS";
                        }
                        break;
                    case 1107437128:
                        if (str.equals("RECORD_AUDIO")) {
                            return "RECORD_AUDIO";
                        }
                        break;
                    case 1146135706:
                        if (str.equals("FINE_LOCATION")) {
                            return "FINE_LOCATION";
                        }
                        break;
                    case 1227116493:
                        if (str.equals("READ_AUDIO")) {
                            return "READ_AUDIO";
                        }
                        break;
                    case 1246152818:
                        if (str.equals("READ_VIDEO")) {
                            return "READ_VIDEO";
                        }
                        break;
                    case 1406612423:
                        if (str.equals("READ_CALENDAR")) {
                            return "READ_CALENDAR";
                        }
                        break;
                    case 1760211421:
                        if (str.equals("TAKE_CAMERA")) {
                            return "TAKE_CAMERA";
                        }
                        break;
                    case 2000638451:
                        if (str.equals("DAILY_ACTIVITIES")) {
                            return "DAILY_ACTIVITIES";
                        }
                        break;
                }
            }
            return null;
        }
    }
}
