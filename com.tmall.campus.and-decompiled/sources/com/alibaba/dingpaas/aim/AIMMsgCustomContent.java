package com.alibaba.dingpaas.aim;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMMsgCustomContent implements Serializable {
    private static final long serialVersionUID = -2211244513483980714L;
    public byte[] binaryData;
    public String degrade;
    public String summary;
    public String title;
    public int type;

    public AIMMsgCustomContent(int i, byte[] bArr, String str, String str2, String str3) {
        this.type = i;
        this.binaryData = bArr;
        this.title = str;
        this.summary = str2;
        this.degrade = str3;
    }

    public AIMMsgCustomContent() {
        this.type = 0;
    }

    public int getType() {
        return this.type;
    }

    public byte[] getBinaryData() {
        return this.binaryData;
    }

    public String getTitle() {
        return this.title;
    }

    public String getSummary() {
        return this.summary;
    }

    public String getDegrade() {
        return this.degrade;
    }

    public String toString() {
        return "AIMMsgCustomContent{type=" + this.type + SymbolExpUtil.SYMBOL_COMMA + "binaryData=" + this.binaryData + SymbolExpUtil.SYMBOL_COMMA + "title=" + this.title + SymbolExpUtil.SYMBOL_COMMA + "summary=" + this.summary + SymbolExpUtil.SYMBOL_COMMA + "degrade=" + this.degrade + C3781i.f5608d;
    }
}
