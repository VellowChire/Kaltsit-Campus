package com.alibaba.dingpaas.aim;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMGroupSetOwner implements Serializable {
    private static final long serialVersionUID = -842631821870498711L;
    public String cid;
    public String operatorNick;
    public AIMGroupUserInfo owner;

    public AIMGroupSetOwner(String str, String str2, AIMGroupUserInfo aIMGroupUserInfo) {
        this.operatorNick = str;
        this.cid = str2;
        this.owner = aIMGroupUserInfo;
    }

    public AIMGroupSetOwner() {
    }

    public String getOperatorNick() {
        return this.operatorNick;
    }

    public String getCid() {
        return this.cid;
    }

    public AIMGroupUserInfo getOwner() {
        return this.owner;
    }

    public String toString() {
        return "AIMGroupSetOwner{operatorNick=" + this.operatorNick + SymbolExpUtil.SYMBOL_COMMA + "cid=" + this.cid + SymbolExpUtil.SYMBOL_COMMA + "owner=" + this.owner + C3781i.f5608d;
    }
}
