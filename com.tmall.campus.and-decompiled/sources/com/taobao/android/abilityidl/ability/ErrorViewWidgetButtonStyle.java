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
public @interface ErrorViewWidgetButtonStyle {

    @NotNull
    public static final String BUTTON_STYLE_ALL = "BUTTON_STYLE_ALL";

    @NotNull
    public static final String BUTTON_STYLE_FEEDBACK = "BUTTON_STYLE_FEEDBACK";

    @NotNull
    public static final String BUTTON_STYLE_NONE = "BUTTON_STYLE_NONE";

    @NotNull
    public static final String BUTTON_STYLE_NORMAL_ACTION = "BUTTON_STYLE_NORMAL_ACTION";

    @NotNull
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: ErrorViewWidget.kt */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String BUTTON_STYLE_ALL = "BUTTON_STYLE_ALL";

        @NotNull
        public static final String BUTTON_STYLE_FEEDBACK = "BUTTON_STYLE_FEEDBACK";

        @NotNull
        public static final String BUTTON_STYLE_NONE = "BUTTON_STYLE_NONE";

        @NotNull
        public static final String BUTTON_STYLE_NORMAL_ACTION = "BUTTON_STYLE_NORMAL_ACTION";

        private Companion() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Nullable
        public final String cast2Enum(@Nullable String str) {
            if (str != null) {
                switch (str.hashCode()) {
                    case -1536117677:
                        if (str.equals("BUTTON_STYLE_NONE")) {
                            return "BUTTON_STYLE_NONE";
                        }
                        break;
                    case -1221345837:
                        if (str.equals("BUTTON_STYLE_NORMAL_ACTION")) {
                            return "BUTTON_STYLE_NORMAL_ACTION";
                        }
                        break;
                    case -742301434:
                        if (str.equals("BUTTON_STYLE_ALL")) {
                            return "BUTTON_STYLE_ALL";
                        }
                        break;
                    case 2050351904:
                        if (str.equals("BUTTON_STYLE_FEEDBACK")) {
                            return "BUTTON_STYLE_FEEDBACK";
                        }
                        break;
                }
            }
            return null;
        }
    }
}
