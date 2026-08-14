package com.alibaba.dingpaas.aim;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMMsgInnerCombineContent implements Serializable {
    private static final long serialVersionUID = 4855856104119663899L;
    public AIMMsgContentType contentType;
    public AIMMsgReplyContent replyContent;
    public AIMMsgSimpleContent simpleContent;

    public AIMMsgInnerCombineContent(AIMMsgContentType aIMMsgContentType, AIMMsgSimpleContent aIMMsgSimpleContent, AIMMsgReplyContent aIMMsgReplyContent) {
        this.contentType = AIMMsgContentType.CONTENT_TYPE_UNKNOW;
        if (aIMMsgContentType != null) {
            this.contentType = aIMMsgContentType;
        }
        this.simpleContent = aIMMsgSimpleContent;
        this.replyContent = aIMMsgReplyContent;
    }

    public AIMMsgInnerCombineContent() {
        this.contentType = AIMMsgContentType.CONTENT_TYPE_UNKNOW;
    }

    public AIMMsgContentType getContentType() {
        return this.contentType;
    }

    public AIMMsgSimpleContent getSimpleContent() {
        return this.simpleContent;
    }

    public AIMMsgReplyContent getReplyContent() {
        return this.replyContent;
    }

    public String toString() {
        return "AIMMsgInnerCombineContent{contentType=" + this.contentType + SymbolExpUtil.SYMBOL_COMMA + "simpleContent=" + this.simpleContent + SymbolExpUtil.SYMBOL_COMMA + "replyContent=" + this.replyContent + C3781i.f5608d;
    }
}
