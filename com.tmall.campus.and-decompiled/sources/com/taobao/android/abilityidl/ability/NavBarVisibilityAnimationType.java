package com.taobao.android.abilityidl.ability;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NavBar.kt */
/* JADX INFO: loaded from: classes6.dex */
@Target({ElementType.TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.TYPE_USE})
@kotlin.annotation.Target(allowedTargets = {AnnotationTarget.VALUE_PARAMETER, AnnotationTarget.FIELD, AnnotationTarget.FUNCTION, AnnotationTarget.CLASS, AnnotationTarget.TYPE})
@Retention(RetentionPolicy.SOURCE)
@kotlin.annotation.Retention(AnnotationRetention.SOURCE)
public @interface NavBarVisibilityAnimationType {

    @NotNull
    public static final String ALPHA = "ALPHA";

    @NotNull
    public static final Companion Companion = Companion.$$INSTANCE;

    @NotNull
    public static final String OTHER = "OTHER";

    @NotNull
    public static final String TRANLSATE = "TRANLSATE";

    /* JADX INFO: compiled from: NavBar.kt */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String ALPHA = "ALPHA";

        @NotNull
        public static final String OTHER = "OTHER";

        @NotNull
        public static final String TRANLSATE = "TRANLSATE";

        private Companion() {
        }

        @Nullable
        public final String cast2Enum(@Nullable String str) {
            if (str != null) {
                int iHashCode = str.hashCode();
                if (iHashCode != -461796544) {
                    if (iHashCode == 62372158) {
                        if (str.equals("ALPHA")) {
                            return "ALPHA";
                        }
                    } else if (iHashCode == 75532016 && str.equals("OTHER")) {
                        return "OTHER";
                    }
                } else if (str.equals("TRANLSATE")) {
                    return "TRANLSATE";
                }
            }
            return null;
        }
    }
}
