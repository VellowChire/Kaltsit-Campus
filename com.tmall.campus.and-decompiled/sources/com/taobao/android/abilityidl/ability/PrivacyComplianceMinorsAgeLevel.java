package com.taobao.android.abilityidl.ability;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: PrivacyCompliance.kt */
/* JADX INFO: loaded from: classes6.dex */
@Target({ElementType.TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.TYPE_USE})
@kotlin.annotation.Target(allowedTargets = {AnnotationTarget.VALUE_PARAMETER, AnnotationTarget.FIELD, AnnotationTarget.FUNCTION, AnnotationTarget.CLASS, AnnotationTarget.TYPE})
@Retention(RetentionPolicy.SOURCE)
@kotlin.annotation.Retention(AnnotationRetention.SOURCE)
public @interface PrivacyComplianceMinorsAgeLevel {

    @NotNull
    public static final Companion Companion = Companion.$$INSTANCE;

    @NotNull
    public static final String NONE = "NONE";

    @NotNull
    public static final String SYSTEM_ERROR = "SYSTEM_ERROR";

    /* JADX INFO: renamed from: V1 */
    @NotNull
    public static final String f71197V1 = "V1";

    /* JADX INFO: renamed from: V2 */
    @NotNull
    public static final String f71198V2 = "V2";

    /* JADX INFO: renamed from: V3 */
    @NotNull
    public static final String f71199V3 = "V3";

    /* JADX INFO: renamed from: V4 */
    @NotNull
    public static final String f71200V4 = "V4";

    /* JADX INFO: renamed from: V5 */
    @NotNull
    public static final String f71201V5 = "V5";

    /* JADX INFO: compiled from: PrivacyCompliance.kt */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String NONE = "NONE";

        @NotNull
        public static final String SYSTEM_ERROR = "SYSTEM_ERROR";

        /* JADX INFO: renamed from: V1 */
        @NotNull
        public static final String f71202V1 = "V1";

        /* JADX INFO: renamed from: V2 */
        @NotNull
        public static final String f71203V2 = "V2";

        /* JADX INFO: renamed from: V3 */
        @NotNull
        public static final String f71204V3 = "V3";

        /* JADX INFO: renamed from: V4 */
        @NotNull
        public static final String f71205V4 = "V4";

        /* JADX INFO: renamed from: V5 */
        @NotNull
        public static final String f71206V5 = "V5";

        private Companion() {
        }
    }
}
