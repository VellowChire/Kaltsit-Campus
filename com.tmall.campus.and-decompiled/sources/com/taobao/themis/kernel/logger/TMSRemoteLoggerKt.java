package com.taobao.themis.kernel.logger;

import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.page.ITMSPage;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: TMSRemoteLogger.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class TMSRemoteLoggerKt {
    @NotNull
    public static final String getLogTraceId(@NotNull TMSInstance tMSInstance) {
        Intrinsics.checkNotNullParameter(tMSInstance, "<this>");
        return Intrinsics.stringPlus("TMS_", tMSInstance.mInstanceId);
    }

    @NotNull
    public static final String getLogTraceId(@NotNull ITMSPage iTMSPage) {
        Intrinsics.checkNotNullParameter(iTMSPage, "<this>");
        return getLogTraceId(iTMSPage.getInstance()) + '_' + ((Object) iTMSPage.getToken());
    }
}
