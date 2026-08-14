package com.alibaba.dingpaas.aim;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMMsgBizUpdateInfo implements Serializable {
    private static final long serialVersionUID = 99842092098319435L;
    public AIMMsgBizInfo bizInfo;
    public String cid;
    public String localid;
    public AIMMsgUpdateMode updateMode;

    public AIMMsgBizUpdateInfo(String str, String str2, AIMMsgUpdateMode aIMMsgUpdateMode, AIMMsgBizInfo aIMMsgBizInfo) {
        this.updateMode = AIMMsgUpdateMode.UPDATE_ALL;
        this.cid = str;
        this.localid = str2;
        if (aIMMsgUpdateMode != null) {
            this.updateMode = aIMMsgUpdateMode;
        }
        this.bizInfo = aIMMsgBizInfo;
    }

    public AIMMsgBizUpdateInfo() {
        this.updateMode = AIMMsgUpdateMode.UPDATE_ALL;
    }

    public String getCid() {
        return this.cid;
    }

    public String getLocalid() {
        return this.localid;
    }

    public AIMMsgUpdateMode getUpdateMode() {
        return this.updateMode;
    }

    public AIMMsgBizInfo getBizInfo() {
        return this.bizInfo;
    }

    public String toString() {
        return "AIMMsgBizUpdateInfo{cid=" + this.cid + SymbolExpUtil.SYMBOL_COMMA + "localid=" + this.localid + SymbolExpUtil.SYMBOL_COMMA + "updateMode=" + this.updateMode + SymbolExpUtil.SYMBOL_COMMA + "bizInfo=" + this.bizInfo + C3781i.f5608d;
    }
}
