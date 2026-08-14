package com.alibaba.dingpaas.aim;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMMsgInnerReplyContent implements Serializable {
    private static final long serialVersionUID = 5046269183712934744L;
    public AIMMsgSimpleContent content;
    public AIMMsgContentType contentType;

    public AIMMsgInnerReplyContent(AIMMsgContentType aIMMsgContentType, AIMMsgSimpleContent aIMMsgSimpleContent) {
        this.contentType = AIMMsgContentType.CONTENT_TYPE_UNKNOW;
        if (aIMMsgContentType != null) {
            this.contentType = aIMMsgContentType;
        }
        this.content = aIMMsgSimpleContent;
    }

    public AIMMsgInnerReplyContent() {
        this.contentType = AIMMsgContentType.CONTENT_TYPE_UNKNOW;
    }

    public AIMMsgContentType getContentType() {
        return this.contentType;
    }

    public AIMMsgSimpleContent getContent() {
        return this.content;
    }

    public String toString() {
        return "AIMMsgInnerReplyContent{contentType=" + this.contentType + SymbolExpUtil.SYMBOL_COMMA + "content=" + this.content + C3781i.f5608d;
    }
}
