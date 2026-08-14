package com.alibaba.dingpaas.aim;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMMsgBizInfo implements Serializable {
    private static final long serialVersionUID = -2070582339594290782L;
    public String bizTag;
    public String bizText;

    public AIMMsgBizInfo(String str, String str2) {
        this.bizTag = str;
        this.bizText = str2;
    }

    public AIMMsgBizInfo() {
    }

    public String getBizTag() {
        return this.bizTag;
    }

    public String getBizText() {
        return this.bizText;
    }

    public String toString() {
        return "AIMMsgBizInfo{bizTag=" + this.bizTag + SymbolExpUtil.SYMBOL_COMMA + "bizText=" + this.bizText + C3781i.f5608d;
    }
}
