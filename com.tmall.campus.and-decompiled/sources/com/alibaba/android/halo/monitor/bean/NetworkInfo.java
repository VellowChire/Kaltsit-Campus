package com.alibaba.android.halo.monitor.bean;

/* JADX INFO: loaded from: classes2.dex */
public class NetworkInfo {
    public String apiName;
    public String currentNetworkType;
    public String sessionId;
    public String traceId;

    public NetworkInfo(String str, String str2, String str3) {
        this.currentNetworkType = str;
        this.apiName = str2;
        this.sessionId = str3;
    }

    public String getCurrentNetworkType() {
        return this.currentNetworkType;
    }

    public String getTraceId() {
        return this.traceId;
    }

    public void setTraceId(String str) {
        this.traceId = str;
    }
}
