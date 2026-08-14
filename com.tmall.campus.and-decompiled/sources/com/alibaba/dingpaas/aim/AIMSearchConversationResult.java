package com.alibaba.dingpaas.aim;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import java.util.ArrayList;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMSearchConversationResult implements Serializable {
    private static final long serialVersionUID = 5685407940633367348L;
    public AIMConversation conversation;
    public AIMMessage firstMessage;
    public ArrayList<AIMSearchHighlightRange> ranges;

    public AIMSearchConversationResult(AIMConversation aIMConversation, AIMMessage aIMMessage, ArrayList<AIMSearchHighlightRange> arrayList) {
        this.conversation = aIMConversation;
        this.firstMessage = aIMMessage;
        this.ranges = arrayList;
    }

    public AIMSearchConversationResult() {
    }

    public AIMConversation getConversation() {
        return this.conversation;
    }

    public AIMMessage getFirstMessage() {
        return this.firstMessage;
    }

    public ArrayList<AIMSearchHighlightRange> getRanges() {
        return this.ranges;
    }

    public String toString() {
        return "AIMSearchConversationResult{conversation=" + this.conversation + SymbolExpUtil.SYMBOL_COMMA + "firstMessage=" + this.firstMessage + SymbolExpUtil.SYMBOL_COMMA + "ranges=" + this.ranges + C3781i.f5608d;
    }
}
