package com.alibaba.dingpaas.aim;

import com.alibaba.dingpaas.base.DPSUserId;
import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMGroupMemberUpdateNick implements Serializable {
    private static final long serialVersionUID = -468385579029856630L;
    public String cid;
    public String nick;
    public String operatorNick;
    public DPSUserId uid;

    public AIMGroupMemberUpdateNick(String str, String str2, DPSUserId dPSUserId, String str3) {
        this.operatorNick = str;
        this.cid = str2;
        this.uid = dPSUserId;
        this.nick = str3;
    }

    public AIMGroupMemberUpdateNick() {
    }

    public String getOperatorNick() {
        return this.operatorNick;
    }

    public String getCid() {
        return this.cid;
    }

    public DPSUserId getUid() {
        return this.uid;
    }

    public String getNick() {
        return this.nick;
    }

    public String toString() {
        return "AIMGroupMemberUpdateNick{operatorNick=" + this.operatorNick + SymbolExpUtil.SYMBOL_COMMA + "cid=" + this.cid + SymbolExpUtil.SYMBOL_COMMA + "uid=" + this.uid + SymbolExpUtil.SYMBOL_COMMA + "nick=" + this.nick + C3781i.f5608d;
    }
}
