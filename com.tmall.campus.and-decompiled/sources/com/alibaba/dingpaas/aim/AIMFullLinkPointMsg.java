package com.alibaba.dingpaas.aim;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.util.ArrayList;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMFullLinkPointMsg {
    public AIMFullLinkPointBase basePoint;
    public ArrayList<AIMTraceMsgInfo> msgInfos;

    public AIMFullLinkPointMsg(AIMFullLinkPointBase aIMFullLinkPointBase, ArrayList<AIMTraceMsgInfo> arrayList) {
        this.basePoint = aIMFullLinkPointBase;
        this.msgInfos = arrayList;
    }

    public AIMFullLinkPointMsg() {
    }

    public AIMFullLinkPointBase getBasePoint() {
        return this.basePoint;
    }

    public ArrayList<AIMTraceMsgInfo> getMsgInfos() {
        return this.msgInfos;
    }

    public String toString() {
        return "AIMFullLinkPointMsg{basePoint=" + this.basePoint + SymbolExpUtil.SYMBOL_COMMA + "msgInfos=" + this.msgInfos + C3781i.f5608d;
    }
}
