package com.alibaba.dingpaas.aim;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMGroupUpdateIcon implements Serializable {
    private static final long serialVersionUID = 5027519935945005822L;
    public String cid;
    public String icon;
    public String operatorNick;

    public AIMGroupUpdateIcon(String str, String str2, String str3) {
        this.operatorNick = str;
        this.cid = str2;
        this.icon = str3;
    }

    public AIMGroupUpdateIcon() {
    }

    public String getOperatorNick() {
        return this.operatorNick;
    }

    public String getCid() {
        return this.cid;
    }

    public String getIcon() {
        return this.icon;
    }

    public String toString() {
        return "AIMGroupUpdateIcon{operatorNick=" + this.operatorNick + SymbolExpUtil.SYMBOL_COMMA + "cid=" + this.cid + SymbolExpUtil.SYMBOL_COMMA + "icon=" + this.icon + C3781i.f5608d;
    }
}
