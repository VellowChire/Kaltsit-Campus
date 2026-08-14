package com.taobao.android.abilityidl.ability;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Container.kt */
/* JADX INFO: loaded from: classes6.dex */
@Target({ElementType.TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.TYPE_USE})
@kotlin.annotation.Target(allowedTargets = {AnnotationTarget.VALUE_PARAMETER, AnnotationTarget.FIELD, AnnotationTarget.FUNCTION, AnnotationTarget.CLASS, AnnotationTarget.TYPE})
@Retention(RetentionPolicy.SOURCE)
@kotlin.annotation.Retention(AnnotationRetention.SOURCE)
public @interface ContainerRendererMode {

    @NotNull
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: renamed from: dx */
    @NotNull
    public static final String f71188dx = "dx";

    @NotNull
    public static final String fcanvas = "fcanvas";

    @NotNull
    public static final String web = "web";

    @NotNull
    public static final String weex = "weex";

    /* JADX INFO: compiled from: Container.kt */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        /* JADX INFO: renamed from: dx */
        @NotNull
        public static final String f71189dx = "dx";

        @NotNull
        public static final String fcanvas = "fcanvas";

        @NotNull
        public static final String web = "web";

        @NotNull
        public static final String weex = "weex";

        private Companion() {
        }

        @Nullable
        public final String cast2Enum(@Nullable String str) {
            if (str != null) {
                int iHashCode = str.hashCode();
                if (iHashCode != -1036644034) {
                    if (iHashCode != 3220) {
                        if (iHashCode == 117588) {
                            if (str.equals("web")) {
                                return "web";
                            }
                        } else if (iHashCode == 3645441 && str.equals("weex")) {
                            return "weex";
                        }
                    } else if (str.equals("dx")) {
                        return "dx";
                    }
                } else if (str.equals("fcanvas")) {
                    return "fcanvas";
                }
            }
            return null;
        }
    }
}
