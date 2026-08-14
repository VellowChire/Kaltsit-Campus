package com.alibaba.dingpaas.base;

import com.alipay.sdk.p048m.p087u.C3781i;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class DPSGaeaHttpRequest {
    public DPSGaeaHttpHeader header;
    public String method;
    public byte[] payload;
    public String url;

    public DPSGaeaHttpRequest(String str, String str2, byte[] bArr, DPSGaeaHttpHeader dPSGaeaHttpHeader) {
        this.url = str;
        this.method = str2;
        this.payload = bArr;
        this.header = dPSGaeaHttpHeader;
    }

    public DPSGaeaHttpRequest() {
    }

    public String getUrl() {
        return this.url;
    }

    public String getMethod() {
        return this.method;
    }

    public byte[] getPayload() {
        return this.payload;
    }

    public DPSGaeaHttpHeader getHeader() {
        return this.header;
    }

    public String toString() {
        return "DPSGaeaHttpRequest{url=" + this.url + SymbolExpUtil.SYMBOL_COMMA + "method=" + this.method + SymbolExpUtil.SYMBOL_COMMA + "payload=" + this.payload + SymbolExpUtil.SYMBOL_COMMA + "header=" + this.header + C3781i.f5608d;
    }
}
