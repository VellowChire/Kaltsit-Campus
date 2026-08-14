package com.taobao.themis.kernel.logger;

import com.alibaba.fastjson.JSONObject;
import com.taobao.themis.kernel.manager.TMSAdapterManager;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TMSRemoteLogger.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class TMSRemoteLogger {

    @NotNull
    public static final TMSRemoteLogger INSTANCE = new TMSRemoteLogger();
    public static int sId;

    static {
        m78617i("Themis/Global", "ON_INIT", null, "TMS_Global", new JSONObject());
    }

    @JvmStatic
    /* JADX INFO: renamed from: i */
    public static final void m78617i(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable JSONObject jSONObject) {
        IRemoteLoggerAdapter iRemoteLoggerAdapter = (IRemoteLoggerAdapter) TMSAdapterManager.get(IRemoteLoggerAdapter.class);
        if (iRemoteLoggerAdapter == null) {
            return;
        }
        iRemoteLoggerAdapter.m78614i(str, str2, str4, str3, jSONObject);
    }

    @JvmStatic
    /* JADX INFO: renamed from: d */
    public static final void m78615d(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable JSONObject jSONObject) {
        IRemoteLoggerAdapter iRemoteLoggerAdapter = (IRemoteLoggerAdapter) TMSAdapterManager.get(IRemoteLoggerAdapter.class);
        if (iRemoteLoggerAdapter == null) {
            return;
        }
        iRemoteLoggerAdapter.m78612d(str, str2, str4, str3, jSONObject);
    }

    @JvmStatic
    /* JADX INFO: renamed from: e */
    public static final void m78616e(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable JSONObject jSONObject) {
        IRemoteLoggerAdapter iRemoteLoggerAdapter = (IRemoteLoggerAdapter) TMSAdapterManager.get(IRemoteLoggerAdapter.class);
        if (iRemoteLoggerAdapter == null) {
            return;
        }
        iRemoteLoggerAdapter.m78613e(str, str2, str3, str4, jSONObject);
    }

    @JvmStatic
    public static final void criticalError(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @NotNull String errorCode, @NotNull String errorMsg, @Nullable JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        IRemoteLoggerAdapter iRemoteLoggerAdapter = (IRemoteLoggerAdapter) TMSAdapterManager.get(IRemoteLoggerAdapter.class);
        if (iRemoteLoggerAdapter == null) {
            return;
        }
        iRemoteLoggerAdapter.criticalError(str, str2, str3, str4, errorCode, errorMsg, jSONObject);
    }

    @JvmStatic
    @NotNull
    public static final String generateSubTraceId(@NotNull String baseTraceId) {
        Intrinsics.checkNotNullParameter(baseTraceId, "baseTraceId");
        StringBuilder sb = new StringBuilder();
        sb.append(baseTraceId);
        sb.append('_');
        int i = sId;
        sId = i + 1;
        sb.append(i);
        return sb.toString();
    }
}
