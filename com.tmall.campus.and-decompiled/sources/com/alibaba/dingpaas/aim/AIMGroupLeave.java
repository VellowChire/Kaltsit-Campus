package com.alibaba.dingpaas.aim;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMGroupLeave implements Serializable {
    private static final long serialVersionUID = -3687030329365474423L;
    public String cid;
    public String operatorNick;

    public AIMGroupLeave(String str, String str2) {
        this.operatorNick = str;
        this.cid = str2;
    }

    public AIMGroupLeave() {
    }

    public String getOperatorNick() {
        return this.operatorNick;
    }

    public String getCid() {
        return this.cid;
    }

    public String toString() {
        return "AIMGroupLeave{operatorNick=" + this.operatorNick + SymbolExpUtil.SYMBOL_COMMA + "cid=" + this.cid + C3781i.f5608d;
    }
}
