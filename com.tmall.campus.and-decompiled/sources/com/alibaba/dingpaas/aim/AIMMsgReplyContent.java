package com.alibaba.dingpaas.aim;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMMsgReplyContent implements Serializable {
    private static final long serialVersionUID = 3052653664656328714L;
    public AIMMsgReference referenceMsg;
    public AIMMsgInnerReplyContent replyContent;

    public AIMMsgReplyContent(AIMMsgReference aIMMsgReference, AIMMsgInnerReplyContent aIMMsgInnerReplyContent) {
        this.referenceMsg = aIMMsgReference;
        this.replyContent = aIMMsgInnerReplyContent;
    }

    public AIMMsgReplyContent() {
    }

    public AIMMsgReference getReferenceMsg() {
        return this.referenceMsg;
    }

    public AIMMsgInnerReplyContent getReplyContent() {
        return this.replyContent;
    }

    public String toString() {
        return "AIMMsgReplyContent{referenceMsg=" + this.referenceMsg + SymbolExpUtil.SYMBOL_COMMA + "replyContent=" + this.replyContent + C3781i.f5608d;
    }
}
