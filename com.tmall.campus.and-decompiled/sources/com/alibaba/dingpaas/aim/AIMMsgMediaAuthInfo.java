package com.alibaba.dingpaas.aim;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMMsgMediaAuthInfo implements Serializable {
    private static final long serialVersionUID = -786229484041132297L;
    public String cid;
    public String mid;

    public AIMMsgMediaAuthInfo(String str, String str2) {
        this.cid = str;
        this.mid = str2;
    }

    public AIMMsgMediaAuthInfo() {
    }

    public String getCid() {
        return this.cid;
    }

    public String getMid() {
        return this.mid;
    }

    public String toString() {
        return "AIMMsgMediaAuthInfo{cid=" + this.cid + SymbolExpUtil.SYMBOL_COMMA + "mid=" + this.mid + C3781i.f5608d;
    }
}
