package com.taobao.android.abilityidl.ability;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Localization.kt */
/* JADX INFO: loaded from: classes6.dex */
@Target({ElementType.TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.TYPE_USE})
@kotlin.annotation.Target(allowedTargets = {AnnotationTarget.VALUE_PARAMETER, AnnotationTarget.FIELD, AnnotationTarget.FUNCTION, AnnotationTarget.CLASS, AnnotationTarget.TYPE})
@Retention(RetentionPolicy.SOURCE)
@kotlin.annotation.Retention(AnnotationRetention.SOURCE)
public @interface LocalizationLanguage {

    @NotNull
    public static final Companion Companion = Companion.$$INSTANCE;

    @NotNull
    public static final String en_US = "en_US";

    @NotNull
    public static final String zh_CN = "zh_CN";

    /* JADX INFO: compiled from: Localization.kt */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String en_US = "en_US";

        @NotNull
        public static final String zh_CN = "zh_CN";

        private Companion() {
        }

        @Nullable
        public final String cast2Enum(@Nullable String str) {
            if (str != null) {
                int iHashCode = str.hashCode();
                if (iHashCode != 96646644) {
                    if (iHashCode == 115861276 && str.equals("zh_CN")) {
                        return "zh_CN";
                    }
                } else if (str.equals("en_US")) {
                    return "en_US";
                }
            }
            return null;
        }
    }
}
