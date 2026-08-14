package com.alibaba.dingpaas.base;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import java.util.HashMap;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class DPSRpcRequestHeader implements Serializable {
    private static final long serialVersionUID = -6423263335934411195L;
    public DPSRpcDataType dataType;
    public boolean enableRetry;
    public HashMap<String, String> kvParams;
    public boolean noNeedAuth;
    public long timeoutMs;

    public DPSRpcRequestHeader(DPSRpcDataType dPSRpcDataType, boolean z, long j, boolean z2, HashMap<String, String> map) {
        this.dataType = DPSRpcDataType.DT_MSGPACK;
        this.enableRetry = false;
        this.timeoutMs = 40000L;
        this.noNeedAuth = false;
        if (dPSRpcDataType != null) {
            this.dataType = dPSRpcDataType;
        }
        this.enableRetry = z;
        this.timeoutMs = j;
        this.noNeedAuth = z2;
        this.kvParams = map;
    }

    public DPSRpcRequestHeader() {
        this.dataType = DPSRpcDataType.DT_MSGPACK;
        this.enableRetry = false;
        this.timeoutMs = 40000L;
        this.noNeedAuth = false;
    }

    public DPSRpcDataType getDataType() {
        return this.dataType;
    }

    public boolean getEnableRetry() {
        return this.enableRetry;
    }

    public long getTimeoutMs() {
        return this.timeoutMs;
    }

    public boolean getNoNeedAuth() {
        return this.noNeedAuth;
    }

    public HashMap<String, String> getKvParams() {
        return this.kvParams;
    }

    public String toString() {
        return "DPSRpcRequestHeader{dataType=" + this.dataType + SymbolExpUtil.SYMBOL_COMMA + "enableRetry=" + this.enableRetry + SymbolExpUtil.SYMBOL_COMMA + "timeoutMs=" + this.timeoutMs + SymbolExpUtil.SYMBOL_COMMA + "noNeedAuth=" + this.noNeedAuth + SymbolExpUtil.SYMBOL_COMMA + "kvParams=" + this.kvParams + C3781i.f5608d;
    }
}
