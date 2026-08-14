package com.alibaba.dingpaas.aim;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMMsgContentFilter implements Serializable {
    private static final long serialVersionUID = 2757903873889908490L;
    public int contentType;
    public String customContentType;

    public AIMMsgContentFilter(int i, String str) {
        this.contentType = i;
        this.customContentType = str;
    }

    public AIMMsgContentFilter() {
        this.contentType = -1;
    }

    public int getContentType() {
        return this.contentType;
    }

    public String getCustomContentType() {
        return this.customContentType;
    }

    public String toString() {
        return "AIMMsgContentFilter{contentType=" + this.contentType + SymbolExpUtil.SYMBOL_COMMA + "customContentType=" + this.customContentType + C3781i.f5608d;
    }
}
