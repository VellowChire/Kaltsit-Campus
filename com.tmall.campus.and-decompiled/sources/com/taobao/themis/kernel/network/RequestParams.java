package com.taobao.themis.kernel.network;

import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: RequestParams.kt */
/* JADX INFO: loaded from: classes7.dex */
public abstract class RequestParams implements Serializable {

    @JvmField
    @Nullable
    public String accountSite;

    @JvmField
    @Nullable
    public String api;

    @Nullable
    private final String appId;

    @JvmField
    @Nullable
    public Map<String, String> headers;

    @JvmField
    @NotNull
    public String method = "GET";

    @JvmField
    public boolean needLogin;

    @JvmField
    @Nullable
    public String oriUrl;

    @JvmField
    @Nullable
    public String traceId;

    @JvmField
    @Nullable
    public String version;

    @Nullable
    public abstract Map<String, Object> toMap();

    public RequestParams(@Nullable String str) {
        this.appId = str;
    }

    @Nullable
    public final String getAppId() {
        return this.appId;
    }
}
