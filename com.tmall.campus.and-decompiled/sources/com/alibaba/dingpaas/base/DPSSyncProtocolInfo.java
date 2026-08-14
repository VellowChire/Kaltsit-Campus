package com.alibaba.dingpaas.base;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class DPSSyncProtocolInfo implements Serializable {
    private static final long serialVersionUID = -962654071420106831L;
    public String bizName;
    public long bizType;
    public DPSSyncProtocolType protocolType;
    public String topic;

    public DPSSyncProtocolInfo(String str, long j, String str2, DPSSyncProtocolType dPSSyncProtocolType) {
        this.bizType = 0L;
        this.protocolType = DPSSyncProtocolType.RELIABLE;
        this.topic = str;
        this.bizType = j;
        this.bizName = str2;
        if (dPSSyncProtocolType != null) {
            this.protocolType = dPSSyncProtocolType;
        }
    }

    public DPSSyncProtocolInfo() {
        this.bizType = 0L;
        this.protocolType = DPSSyncProtocolType.RELIABLE;
    }

    public String getTopic() {
        return this.topic;
    }

    public long getBizType() {
        return this.bizType;
    }

    public String getBizName() {
        return this.bizName;
    }

    public DPSSyncProtocolType getProtocolType() {
        return this.protocolType;
    }

    public String toString() {
        return "DPSSyncProtocolInfo{topic=" + this.topic + SymbolExpUtil.SYMBOL_COMMA + "bizType=" + this.bizType + SymbolExpUtil.SYMBOL_COMMA + "bizName=" + this.bizName + SymbolExpUtil.SYMBOL_COMMA + "protocolType=" + this.protocolType + C3781i.f5608d;
    }
}
