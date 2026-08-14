package com.alibaba.dingpaas.base;

import com.alipay.sdk.p048m.p087u.C3781i;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class DPSGaeaHttpResponse {
    public String code;
    public DPSGaeaHttpHeader header;
    public byte[] payload;
    public String reason;
    public int status;
    public DPSGaeaHttpHeader trailer;

    public DPSGaeaHttpResponse(String str, int i, String str2, byte[] bArr, DPSGaeaHttpHeader dPSGaeaHttpHeader, DPSGaeaHttpHeader dPSGaeaHttpHeader2) {
        this.code = str;
        this.status = i;
        this.reason = str2;
        this.payload = bArr;
        this.header = dPSGaeaHttpHeader;
        this.trailer = dPSGaeaHttpHeader2;
    }

    public DPSGaeaHttpResponse() {
        this.status = 0;
    }

    public String getCode() {
        return this.code;
    }

    public int getStatus() {
        return this.status;
    }

    public String getReason() {
        return this.reason;
    }

    public byte[] getPayload() {
        return this.payload;
    }

    public DPSGaeaHttpHeader getHeader() {
        return this.header;
    }

    public DPSGaeaHttpHeader getTrailer() {
        return this.trailer;
    }

    public String toString() {
        return "DPSGaeaHttpResponse{code=" + this.code + SymbolExpUtil.SYMBOL_COMMA + "status=" + this.status + SymbolExpUtil.SYMBOL_COMMA + "reason=" + this.reason + SymbolExpUtil.SYMBOL_COMMA + "payload=" + this.payload + SymbolExpUtil.SYMBOL_COMMA + "header=" + this.header + SymbolExpUtil.SYMBOL_COMMA + "trailer=" + this.trailer + C3781i.f5608d;
    }
}
