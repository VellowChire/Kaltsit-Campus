package com.taobao.android.abilityidl.ability;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ErrorViewWidget.kt */
/* JADX INFO: loaded from: classes6.dex */
@Target({ElementType.TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.TYPE_USE})
@kotlin.annotation.Target(allowedTargets = {AnnotationTarget.VALUE_PARAMETER, AnnotationTarget.FIELD, AnnotationTarget.FUNCTION, AnnotationTarget.CLASS, AnnotationTarget.TYPE})
@Retention(RetentionPolicy.SOURCE)
@kotlin.annotation.Retention(AnnotationRetention.SOURCE)
public @interface ErrorViewWidgetUserInterfaceStyle {

    @NotNull
    public static final Companion Companion = Companion.$$INSTANCE;

    @NotNull
    public static final String DARK = "DARK";

    @NotNull
    public static final String LIGHT = "LIGHT";

    @NotNull
    public static final String UNSPECIFIED = "UNSPECIFIED";

    /* JADX INFO: compiled from: ErrorViewWidget.kt */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String DARK = "DARK";

        @NotNull
        public static final String LIGHT = "LIGHT";

        @NotNull
        public static final String UNSPECIFIED = "UNSPECIFIED";

        private Companion() {
        }

        @Nullable
        public final String cast2Enum(@Nullable String str) {
            if (str != null) {
                int iHashCode = str.hashCode();
                if (iHashCode != 2090870) {
                    if (iHashCode != 72432886) {
                        if (iHashCode == 526786327 && str.equals("UNSPECIFIED")) {
                            return "UNSPECIFIED";
                        }
                    } else if (str.equals("LIGHT")) {
                        return "LIGHT";
                    }
                } else if (str.equals("DARK")) {
                    return "DARK";
                }
            }
            return null;
        }
    }
}
