package com.taobao.themis.kernel.logger;

import com.alibaba.fastjson.JSONObject;
import com.taobao.themis.kernel.basic.TMSAdapter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IRemoteLoggerAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
public interface IRemoteLoggerAdapter extends TMSAdapter {
    void criticalError(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @NotNull String str5, @NotNull String str6, @Nullable JSONObject jSONObject);

    /* JADX INFO: renamed from: d */
    void m78612d(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable JSONObject jSONObject);

    /* JADX INFO: renamed from: e */
    void m78613e(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable JSONObject jSONObject);

    /* JADX INFO: renamed from: i */
    void m78614i(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable JSONObject jSONObject);
}
