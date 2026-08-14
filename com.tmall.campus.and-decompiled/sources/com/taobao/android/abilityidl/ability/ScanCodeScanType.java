package com.taobao.android.abilityidl.ability;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ScanCode.kt */
/* JADX INFO: loaded from: classes6.dex */
@Target({ElementType.TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.TYPE_USE})
@kotlin.annotation.Target(allowedTargets = {AnnotationTarget.VALUE_PARAMETER, AnnotationTarget.FIELD, AnnotationTarget.FUNCTION, AnnotationTarget.CLASS, AnnotationTarget.TYPE})
@Retention(RetentionPolicy.SOURCE)
@kotlin.annotation.Retention(AnnotationRetention.SOURCE)
public @interface ScanCodeScanType {

    @NotNull
    public static final String ALL = "ALL";

    @NotNull
    public static final String BARCODE = "BARCODE";

    @NotNull
    public static final Companion Companion = Companion.$$INSTANCE;

    @NotNull
    public static final String QRCODE = "QRCODE";

    /* JADX INFO: compiled from: ScanCode.kt */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String ALL = "ALL";

        @NotNull
        public static final String BARCODE = "BARCODE";

        @NotNull
        public static final String QRCODE = "QRCODE";

        private Companion() {
        }

        @Nullable
        public final String cast2Enum(@Nullable String str) {
            if (str != null) {
                int iHashCode = str.hashCode();
                if (iHashCode != -1898203250) {
                    if (iHashCode != 64897) {
                        if (iHashCode == 384398432 && str.equals("BARCODE")) {
                            return "BARCODE";
                        }
                    } else if (str.equals("ALL")) {
                        return "ALL";
                    }
                } else if (str.equals("QRCODE")) {
                    return "QRCODE";
                }
            }
            return null;
        }
    }
}
