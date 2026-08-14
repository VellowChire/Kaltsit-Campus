package com.alibaba.dingpaas.aim;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMParentConversationInfo implements Serializable {
    private static final long serialVersionUID = -2352269721825641663L;
    public AIMConversation convModel;
    public String parentConvProperty;
    public String parentId;

    public AIMParentConversationInfo(String str, String str2, AIMConversation aIMConversation) {
        this.parentId = str;
        this.parentConvProperty = str2;
        this.convModel = aIMConversation;
    }

    public AIMParentConversationInfo() {
    }

    public String getParentId() {
        return this.parentId;
    }

    public String getParentConvProperty() {
        return this.parentConvProperty;
    }

    public AIMConversation getConvModel() {
        return this.convModel;
    }

    public String toString() {
        return "AIMParentConversationInfo{parentId=" + this.parentId + SymbolExpUtil.SYMBOL_COMMA + "parentConvProperty=" + this.parentConvProperty + SymbolExpUtil.SYMBOL_COMMA + "convModel=" + this.convModel + C3781i.f5608d;
    }
}
