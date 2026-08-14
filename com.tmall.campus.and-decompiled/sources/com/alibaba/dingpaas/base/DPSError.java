package com.alibaba.dingpaas.base;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class DPSError implements Serializable {
    private static final long serialVersionUID = -7250847809804909013L;
    public int code;
    public String developerMessage;
    public DPSErrDomain domain;
    public String extraInfo;
    public String reason;
    public String scope;

    public DPSError(DPSErrDomain dPSErrDomain, int i, String str, String str2, String str3, String str4) {
        this.domain = DPSErrDomain.DPS_ERR_DOMAIN_CLIENT;
        this.code = 0;
        if (dPSErrDomain != null) {
            this.domain = dPSErrDomain;
        }
        this.code = i;
        this.developerMessage = str;
        this.reason = str2;
        this.extraInfo = str3;
        this.scope = str4;
    }

    public DPSError() {
        this.domain = DPSErrDomain.DPS_ERR_DOMAIN_CLIENT;
        this.code = 0;
    }

    public DPSErrDomain getDomain() {
        return this.domain;
    }

    public int getCode() {
        return this.code;
    }

    public String getDeveloperMessage() {
        return this.developerMessage;
    }

    public String getReason() {
        return this.reason;
    }

    public String getExtraInfo() {
        return this.extraInfo;
    }

    public String getScope() {
        return this.scope;
    }

    public String toString() {
        return "DPSError{domain=" + this.domain + SymbolExpUtil.SYMBOL_COMMA + "code=" + this.code + SymbolExpUtil.SYMBOL_COMMA + "developerMessage=" + this.developerMessage + SymbolExpUtil.SYMBOL_COMMA + "reason=" + this.reason + SymbolExpUtil.SYMBOL_COMMA + "extraInfo=" + this.extraInfo + SymbolExpUtil.SYMBOL_COMMA + "scope=" + this.scope + C3781i.f5608d;
    }
}
