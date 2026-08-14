package com.alibaba.dingpaas.base;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class DPSMediaHost implements Serializable {
    private static final long serialVersionUID = 207302552396141284L;
    public String host;
    public DPSMediaHostType type;

    public DPSMediaHost(DPSMediaHostType dPSMediaHostType, String str) {
        this.type = DPSMediaHostType.MEDIA_HOST_TYPE_AUTH;
        if (dPSMediaHostType != null) {
            this.type = dPSMediaHostType;
        }
        this.host = str;
    }

    public DPSMediaHost() {
        this.type = DPSMediaHostType.MEDIA_HOST_TYPE_AUTH;
    }

    public DPSMediaHostType getType() {
        return this.type;
    }

    public String getHost() {
        return this.host;
    }

    public String toString() {
        return "DPSMediaHost{type=" + this.type + SymbolExpUtil.SYMBOL_COMMA + "host=" + this.host + C3781i.f5608d;
    }
}
