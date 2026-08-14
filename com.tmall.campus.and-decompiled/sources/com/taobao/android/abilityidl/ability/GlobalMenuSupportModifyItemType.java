package com.taobao.android.abilityidl.ability;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: GlobalMenu.kt */
/* JADX INFO: loaded from: classes6.dex */
@Target({ElementType.TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.TYPE_USE})
@kotlin.annotation.Target(allowedTargets = {AnnotationTarget.VALUE_PARAMETER, AnnotationTarget.FIELD, AnnotationTarget.FUNCTION, AnnotationTarget.CLASS, AnnotationTarget.TYPE})
@Retention(RetentionPolicy.SOURCE)
@kotlin.annotation.Retention(AnnotationRetention.SOURCE)
public @interface GlobalMenuSupportModifyItemType {

    @NotNull
    public static final Companion Companion = Companion.$$INSTANCE;

    @NotNull
    public static final String feedback = "feedback";

    @NotNull
    public static final String help = "help";

    @NotNull
    public static final String report = "report";

    /* JADX INFO: compiled from: GlobalMenu.kt */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String feedback = "feedback";

        @NotNull
        public static final String help = "help";

        @NotNull
        public static final String report = "report";

        private Companion() {
        }

        @Nullable
        public final String cast2Enum(@Nullable String str) {
            if (str != null) {
                int iHashCode = str.hashCode();
                if (iHashCode != -934521548) {
                    if (iHashCode == -191501435) {
                        if (str.equals("feedback")) {
                            return "feedback";
                        }
                    } else if (iHashCode == 3198785 && str.equals("help")) {
                        return "help";
                    }
                } else if (str.equals("report")) {
                    return "report";
                }
            }
            return null;
        }
    }
}
