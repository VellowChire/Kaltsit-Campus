package com.alibaba.dingpaas.base;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class DPSUserId implements Serializable {
    private static final long serialVersionUID = -7284978217354499482L;
    public String domain;
    public String uid;

    public DPSUserId(String str, String str2) {
        this.uid = str;
        this.domain = str2;
    }

    public DPSUserId() {
    }

    public String getUid() {
        return this.uid;
    }

    public String getDomain() {
        return this.domain;
    }

    public String toString() {
        return "DPSUserId{uid=" + this.uid + SymbolExpUtil.SYMBOL_COMMA + "domain=" + this.domain + C3781i.f5608d;
    }
}
