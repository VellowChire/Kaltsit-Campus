package com.alibaba.dingpaas.base;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import java.util.HashMap;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class DPSRpcDataTypeMap implements Serializable {
    private static final long serialVersionUID = 3021541846541968702L;
    public DPSRpcDataType dataType;
    public boolean enableRetry;
    public HashMap<String, String> kvParams;
    public long timeoutMs;

    public DPSRpcDataTypeMap(DPSRpcDataType dPSRpcDataType, boolean z, long j, HashMap<String, String> map) {
        this.dataType = DPSRpcDataType.DT_MSGPACK;
        this.enableRetry = false;
        this.timeoutMs = 40000L;
        if (dPSRpcDataType != null) {
            this.dataType = dPSRpcDataType;
        }
        this.enableRetry = z;
        this.timeoutMs = j;
        this.kvParams = map;
    }

    public DPSRpcDataTypeMap() {
        this.dataType = DPSRpcDataType.DT_MSGPACK;
        this.enableRetry = false;
        this.timeoutMs = 40000L;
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

    public HashMap<String, String> getKvParams() {
        return this.kvParams;
    }

    public String toString() {
        return "DPSRpcDataTypeMap{dataType=" + this.dataType + SymbolExpUtil.SYMBOL_COMMA + "enableRetry=" + this.enableRetry + SymbolExpUtil.SYMBOL_COMMA + "timeoutMs=" + this.timeoutMs + SymbolExpUtil.SYMBOL_COMMA + "kvParams=" + this.kvParams + C3781i.f5608d;
    }
}
