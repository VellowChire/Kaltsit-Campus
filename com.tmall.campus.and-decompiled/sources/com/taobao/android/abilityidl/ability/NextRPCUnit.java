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
public @interface NextRPCUnit {

    @NotNull
    public static final Companion Companion = Companion.$$INSTANCE;

    @NotNull
    public static final String UNIT_GUIDE = "UNIT_GUIDE";

    @NotNull
    public static final String UNIT_TRADE = "UNIT_TRADE";

    /* JADX INFO: compiled from: NextRPC.kt */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String UNIT_GUIDE = "UNIT_GUIDE";

        @NotNull
        public static final String UNIT_TRADE = "UNIT_TRADE";

        private Companion() {
        }

        @Nullable
        public final String cast2Enum(@Nullable String str) {
            if (str != null) {
                int iHashCode = str.hashCode();
                if (iHashCode != -366328735) {
                    if (iHashCode == -354420023 && str.equals("UNIT_TRADE")) {
                        return "UNIT_TRADE";
                    }
                } else if (str.equals("UNIT_GUIDE")) {
                    return "UNIT_GUIDE";
                }
            }
            return null;
        }
    }
}
