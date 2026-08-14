package com.alibaba.dingpaas.base;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class DPSGaeaHttpErrorResult implements Serializable {
    private static final long serialVersionUID = -985108760569480083L;
    public String code;
    public String developerMessage;
    public boolean localError;
    public String moreInfo;
    public String reason;
    public String scope;
    public int status;

    public DPSGaeaHttpErrorResult(String str, int i, String str2, String str3, String str4, String str5, boolean z) {
        this.scope = str;
        this.status = i;
        this.code = str2;
        this.reason = str3;
        this.developerMessage = str4;
        this.moreInfo = str5;
        this.localError = z;
    }

    public DPSGaeaHttpErrorResult() {
        this.status = 0;
        this.localError = false;
    }

    public String getScope() {
        return this.scope;
    }

    public int getStatus() {
        return this.status;
    }

    public String getCode() {
        return this.code;
    }

    public String getReason() {
        return this.reason;
    }

    public String getDeveloperMessage() {
        return this.developerMessage;
    }

    public String getMoreInfo() {
        return this.moreInfo;
    }

    public boolean getLocalError() {
        return this.localError;
    }

    public String toString() {
        return "DPSGaeaHttpErrorResult{scope=" + this.scope + SymbolExpUtil.SYMBOL_COMMA + "status=" + this.status + SymbolExpUtil.SYMBOL_COMMA + "code=" + this.code + SymbolExpUtil.SYMBOL_COMMA + "reason=" + this.reason + SymbolExpUtil.SYMBOL_COMMA + "developerMessage=" + this.developerMessage + SymbolExpUtil.SYMBOL_COMMA + "moreInfo=" + this.moreInfo + SymbolExpUtil.SYMBOL_COMMA + "localError=" + this.localError + C3781i.f5608d;
    }
}
