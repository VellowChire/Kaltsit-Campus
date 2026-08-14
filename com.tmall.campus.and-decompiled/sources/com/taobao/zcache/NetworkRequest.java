package com.taobao.zcache;

import java.util.HashMap;

/* JADX INFO: loaded from: classes7.dex */
public class NetworkRequest {
    public final String bizId;
    public final HashMap<String, String> header;
    public final int timeout;
    public final String traceId;
    public final String url;

    public NetworkRequest(String str, int i, HashMap<String, String> map, String str2, String str3) {
        this.url = str;
        this.timeout = i;
        this.header = map;
        this.traceId = str2;
        this.bizId = str3;
    }

    public String getUrl() {
        return this.url;
    }

    public int getTimeout() {
        return this.timeout;
    }

    public HashMap<String, String> getHeader() {
        return this.header;
    }

    public String getTraceId() {
        return this.traceId;
    }

    public String getBizId() {
        return this.bizId;
    }
}
