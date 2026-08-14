package com.alibaba.ability.result;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ExecuteResult.kt */
/* JADX INFO: loaded from: classes2.dex */
@Target({ElementType.TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.TYPE_USE})
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0002\b\u0087\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002B\u0000¨\u0006\u0003"}, m86443d2 = {"Lcom/alibaba/ability/result/MegaStatusCode;", "", "Companion", "megability_interface_withMetaRelease"}, m86444k = 1, m86445mv = {1, 4, 1})
@kotlin.annotation.Target(allowedTargets = {AnnotationTarget.VALUE_PARAMETER, AnnotationTarget.FIELD, AnnotationTarget.FUNCTION, AnnotationTarget.CLASS, AnnotationTarget.TYPE})
@Retention(RetentionPolicy.SOURCE)
@kotlin.annotation.Retention(AnnotationRetention.SOURCE)
public @interface MegaStatusCode {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: ExecuteResult.kt */
    @Metadata(m86442d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, m86443d2 = {"Lcom/alibaba/ability/result/MegaStatusCode$Companion;", "", "", "statusCode", "", "statusCode2ErrorCode", "(I)Ljava/lang/String;", "<init>", "()V", "megability_interface_withMetaRelease"}, m86444k = 1, m86445mv = {1, 4, 1})
    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public final String statusCode2ErrorCode(int statusCode) {
            if (statusCode == 499) {
                return "BIZ_EXP";
            }
            if (statusCode != 500) {
                switch (statusCode) {
                    case 100:
                        return "CONTAINER_INSTANCE_NOT_FOUND";
                    case 101:
                        return "CONTAINER_PAGE_NOT_FOUND";
                    case 102:
                        return "CONTAINER_EXTENSION_NOT_FOUND";
                    default:
                        switch (statusCode) {
                            case 198:
                                return "CALL_ON_DESTROYED";
                            case 199:
                                return "MEGA_EXP";
                            case 200:
                                return "CALL_ON_NON_MAIN";
                            case 201:
                                return "CALL_ON_MAIN";
                            default:
                                switch (statusCode) {
                                    case 403:
                                        return "FORBIDDEN";
                                    case 404:
                                        return "ABILITY_NOT_FOUND";
                                    case 405:
                                        return "API_NOT_FOUND";
                                    default:
                                        return "UNKNOWN";
                                }
                        }
                }
            }
            return "PARAMS_INVALID";
        }
    }
}
