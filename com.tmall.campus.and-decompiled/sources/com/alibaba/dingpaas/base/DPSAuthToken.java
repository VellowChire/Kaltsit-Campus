package com.alibaba.dingpaas.base;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class DPSAuthToken implements Serializable {
    private static final long serialVersionUID = 1291971559805740902L;
    public String accessToken;
    public String refreshToken;

    public DPSAuthToken(String str, String str2) {
        this.accessToken = str;
        this.refreshToken = str2;
    }

    public DPSAuthToken() {
    }

    public String getAccessToken() {
        return this.accessToken;
    }

    public String getRefreshToken() {
        return this.refreshToken;
    }

    public String toString() {
        return "DPSAuthToken{accessToken=" + this.accessToken + SymbolExpUtil.SYMBOL_COMMA + "refreshToken=" + this.refreshToken + C3781i.f5608d;
    }
}
