package com.taobao.android.abilityidl.ability;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: TinyApp.kt */
/* JADX INFO: loaded from: classes6.dex */
@Target({ElementType.TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.TYPE_USE})
@kotlin.annotation.Target(allowedTargets = {AnnotationTarget.VALUE_PARAMETER, AnnotationTarget.FIELD, AnnotationTarget.FUNCTION, AnnotationTarget.CLASS, AnnotationTarget.TYPE})
@Retention(RetentionPolicy.SOURCE)
@kotlin.annotation.Retention(AnnotationRetention.SOURCE)
public @interface TinyAppError {

    @NotNull
    public static final String ALREADY_SHOW = "ALREADY_SHOW";

    @NotNull
    public static final String BEYOND_FATIGUE = "BEYOND_FATIGUE";

    @NotNull
    public static final Companion Companion = Companion.$$INSTANCE;

    @NotNull
    public static final String FORBID_ADD_TO_HOME_PAGE = "FORBID_ADD_TO_HOME_PAGE";

    @NotNull
    public static final String SHORT_STAY = "SHORT_STAY";

    @NotNull
    public static final String TINY_APP_SERVER_FORBID_SHOW = "TINY_APP_SERVER_FORBID_SHOW";

    /* JADX INFO: compiled from: TinyApp.kt */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String ALREADY_SHOW = "ALREADY_SHOW";

        @NotNull
        public static final String BEYOND_FATIGUE = "BEYOND_FATIGUE";

        @NotNull
        public static final String FORBID_ADD_TO_HOME_PAGE = "FORBID_ADD_TO_HOME_PAGE";

        @NotNull
        public static final String SHORT_STAY = "SHORT_STAY";

        @NotNull
        public static final String TINY_APP_SERVER_FORBID_SHOW = "TINY_APP_SERVER_FORBID_SHOW";

        private Companion() {
        }
    }
}
