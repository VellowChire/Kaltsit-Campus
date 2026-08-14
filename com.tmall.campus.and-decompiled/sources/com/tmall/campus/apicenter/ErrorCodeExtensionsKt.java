package com.tmall.campus.apicenter;

import android.content.Context;
import com.tmall.campus.apicenter.bean.ErrorCode;
import com.tmall.campus.utils.AppInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ErrorCodeExtensions.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0002\u001a\n\u0010\u0005\u001a\u00020\u0006*\u00020\u0002\u001a\n\u0010\u0007\u001a\u00020\u0006*\u00020\u0002¨\u0006\b"}, m86443d2 = {"enableRetry", "", "Lcom/tmall/campus/apicenter/bean/ErrorCode;", "getErrorIcon", "", "getErrorMsg", "", "getErrorTip", "campus_apicenter_release"}, m86444k = 2, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class ErrorCodeExtensionsKt {

    /* JADX INFO: compiled from: ErrorCodeExtensions.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ErrorCode.values().length];
            try {
                iArr[ErrorCode.NO_NETWORK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ErrorCode.TIMEOUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final int getErrorIcon(@NotNull ErrorCode errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "<this>");
        int i = WhenMappings.$EnumSwitchMapping$0[errorCode.ordinal()];
        if (i == 1) {
            return R$drawable.ic_no_network;
        }
        if (i == 2) {
            return R$drawable.ic_network_timeout;
        }
        return R$drawable.ic_common_error;
    }

    @NotNull
    public static final String getErrorMsg(@NotNull ErrorCode errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "<this>");
        Context appContext = AppInfo.getAppContext();
        int i = WhenMappings.$EnumSwitchMapping$0[errorCode.ordinal()];
        if (i == 1) {
            String string = appContext.getResources().getString(R$string.error_network_lost_tip);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (i == 2) {
            String string2 = appContext.getResources().getString(R$string.error_network_timeout_tip);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        String string3 = appContext.getResources().getString(R$string.common_error_tip);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        return string3;
    }

    @NotNull
    public static final String getErrorTip(@NotNull ErrorCode errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "<this>");
        Context appContext = AppInfo.getAppContext();
        int i = WhenMappings.$EnumSwitchMapping$0[errorCode.ordinal()];
        if (i == 1 || i == 2) {
            String string = appContext.getResources().getString(R$string.please_refresh_page);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        String string2 = appContext.getResources().getString(R$string.common_error_tip);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return string2;
    }

    public static final boolean enableRetry(@NotNull ErrorCode errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "<this>");
        return errorCode == ErrorCode.NO_NETWORK || errorCode == ErrorCode.TIMEOUT;
    }
}
