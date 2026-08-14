package com.alibaba.dingpaas.base;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class DPSSyncData implements Serializable {
    private static final long serialVersionUID = -5140664992717792812L;
    public byte[] binaryData;
    public int bizType;
    public String data;
    public boolean isOffline;
    public int objectType;
    public String serveId;

    public DPSSyncData(int i, String str, byte[] bArr, int i2, String str2, boolean z) {
        this.objectType = i;
        this.data = str;
        this.binaryData = bArr;
        this.bizType = i2;
        this.serveId = str2;
        this.isOffline = z;
    }

    public DPSSyncData() {
        this.objectType = -1;
        this.bizType = -1;
        this.isOffline = false;
    }

    public int getObjectType() {
        return this.objectType;
    }

    public String getData() {
        return this.data;
    }

    public byte[] getBinaryData() {
        return this.binaryData;
    }

    public int getBizType() {
        return this.bizType;
    }

    public String getServeId() {
        return this.serveId;
    }

    public boolean getIsOffline() {
        return this.isOffline;
    }

    public String toString() {
        return "DPSSyncData{objectType=" + this.objectType + SymbolExpUtil.SYMBOL_COMMA + "data=" + this.data + SymbolExpUtil.SYMBOL_COMMA + "binaryData=" + this.binaryData + SymbolExpUtil.SYMBOL_COMMA + "bizType=" + this.bizType + SymbolExpUtil.SYMBOL_COMMA + "serveId=" + this.serveId + SymbolExpUtil.SYMBOL_COMMA + "isOffline=" + this.isOffline + C3781i.f5608d;
    }
}
