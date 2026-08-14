package com.alibaba.dingpaas.aim;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import java.util.ArrayList;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMSearchChatResult implements Serializable {
    private static final long serialVersionUID = 6581211062623079970L;
    public AIMMessage message;
    public ArrayList<AIMSearchHighlightRange> ranges;

    public AIMSearchChatResult(AIMMessage aIMMessage, ArrayList<AIMSearchHighlightRange> arrayList) {
        this.message = aIMMessage;
        this.ranges = arrayList;
    }

    public AIMSearchChatResult() {
    }

    public AIMMessage getMessage() {
        return this.message;
    }

    public ArrayList<AIMSearchHighlightRange> getRanges() {
        return this.ranges;
    }

    public String toString() {
        return "AIMSearchChatResult{message=" + this.message + SymbolExpUtil.SYMBOL_COMMA + "ranges=" + this.ranges + C3781i.f5608d;
    }
}
