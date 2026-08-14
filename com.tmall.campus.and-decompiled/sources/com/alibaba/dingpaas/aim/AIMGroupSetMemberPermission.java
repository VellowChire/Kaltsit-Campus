package com.alibaba.dingpaas.aim;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMGroupSetMemberPermission implements Serializable {
    private static final long serialVersionUID = 1899094375331760012L;
    public String cid;
    public AIMGroupPermission memberPermission;
    public String operatorNick;

    public AIMGroupSetMemberPermission(String str, String str2, AIMGroupPermission aIMGroupPermission) {
        this.cid = str;
        this.operatorNick = str2;
        this.memberPermission = aIMGroupPermission;
    }

    public AIMGroupSetMemberPermission() {
    }

    public String getCid() {
        return this.cid;
    }

    public String getOperatorNick() {
        return this.operatorNick;
    }

    public AIMGroupPermission getMemberPermission() {
        return this.memberPermission;
    }

    public String toString() {
        return "AIMGroupSetMemberPermission{cid=" + this.cid + SymbolExpUtil.SYMBOL_COMMA + "operatorNick=" + this.operatorNick + SymbolExpUtil.SYMBOL_COMMA + "memberPermission=" + this.memberPermission + C3781i.f5608d;
    }
}
