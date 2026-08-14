package com.taobao.android.abilityidl.ability;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NextRPC.kt */
/* JADX INFO: loaded from: classes6.dex */
@Target({ElementType.TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.TYPE_USE})
@kotlin.annotation.Target(allowedTargets = {AnnotationTarget.VALUE_PARAMETER, AnnotationTarget.FIELD, AnnotationTarget.FUNCTION, AnnotationTarget.CLASS, AnnotationTarget.TYPE})
@Retention(RetentionPolicy.SOURCE)
@kotlin.annotation.Retention(AnnotationRetention.SOURCE)
public @interface NextRPCSessionOption {

    @NotNull
    public static final String AUTO_LOGIN_AND_MANUAL_LOGIN = "AUTO_LOGIN_AND_MANUAL_LOGIN";

    @NotNull
    public static final String AUTO_LOGIN_ONLY = "AUTO_LOGIN_ONLY";

    @NotNull
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: NextRPC.kt */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String AUTO_LOGIN_AND_MANUAL_LOGIN = "AUTO_LOGIN_AND_MANUAL_LOGIN";

        @NotNull
        public static final String AUTO_LOGIN_ONLY = "AUTO_LOGIN_ONLY";

        private Companion() {
        }

        @Nullable
        public final String cast2Enum(@Nullable String str) {
            if (str != null) {
                int iHashCode = str.hashCode();
                if (iHashCode != 206721502) {
                    if (iHashCode == 1770548082 && str.equals("AUTO_LOGIN_ONLY")) {
                        return "AUTO_LOGIN_ONLY";
                    }
                } else if (str.equals("AUTO_LOGIN_AND_MANUAL_LOGIN")) {
                    return "AUTO_LOGIN_AND_MANUAL_LOGIN";
                }
            }
            return null;
        }
    }
}
