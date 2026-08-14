package com.alibaba.dingpaas.aim;

import com.alibaba.dingpaas.base.DPSUserId;
import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import java.util.HashMap;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMMsgRecallFeature implements Serializable {
    private static final long serialVersionUID = 6968115520736781278L;
    public String code;
    public HashMap<String, String> extension;
    public AIMMsgRecallType operatorType;
    public DPSUserId operatorUid;

    public AIMMsgRecallFeature(AIMMsgRecallType aIMMsgRecallType, String str, DPSUserId dPSUserId, HashMap<String, String> map) {
        this.operatorType = AIMMsgRecallType.RECALL_TYPE_UNKNOWN;
        if (aIMMsgRecallType != null) {
            this.operatorType = aIMMsgRecallType;
        }
        this.code = str;
        this.operatorUid = dPSUserId;
        this.extension = map;
    }

    public AIMMsgRecallFeature() {
        this.operatorType = AIMMsgRecallType.RECALL_TYPE_UNKNOWN;
    }

    public AIMMsgRecallType getOperatorType() {
        return this.operatorType;
    }

    public String getCode() {
        return this.code;
    }

    public DPSUserId getOperatorUid() {
        return this.operatorUid;
    }

    public HashMap<String, String> getExtension() {
        return this.extension;
    }

    public String toString() {
        return "AIMMsgRecallFeature{operatorType=" + this.operatorType + SymbolExpUtil.SYMBOL_COMMA + "code=" + this.code + SymbolExpUtil.SYMBOL_COMMA + "operatorUid=" + this.operatorUid + SymbolExpUtil.SYMBOL_COMMA + "extension=" + this.extension + C3781i.f5608d;
    }
}
