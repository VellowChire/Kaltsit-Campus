package com.kwad.components.core.offline.p1016b.p1017a;

import android.os.Bundle;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: renamed from: com.kwad.components.core.offline.b.a.q */
/* JADX INFO: loaded from: classes5.dex */
public final class C13804q {
    public final String acq;
    public final String acr;
    public final int acs;
    public final String act;
    public final String errorMsg;

    private C13804q(String str, String str2, String str3, int i, String str4) {
        this.errorMsg = str;
        this.acq = str2;
        this.acr = str3;
        this.acs = i;
        this.act = str4;
    }

    /* JADX INFO: renamed from: n */
    public static C13804q m64030n(String str, String str2) {
        return new C13804q("", str, str2, 0, "");
    }

    /* JADX INFO: renamed from: a */
    public static C13804q m64029a(Bundle bundle) {
        if (bundle == null) {
            return new C13804q("", "", "", 0, "");
        }
        return new C13804q(bundle.getString("result_key_error_msg", ""), bundle.getString("result_key_order_no", ""), bundle.getString("result_key_merchant_id", ""), bundle.getInt("result_key_original_result_code", 0), bundle.getString("result_key_ext_data", ""));
    }

    public final String toString() {
        return "PayResultData{, errorMsg='" + this.errorMsg + DinamicTokenizer.TokenSQ + ", outOrderNo='" + this.acq + DinamicTokenizer.TokenSQ + ", merchantId='" + this.acr + DinamicTokenizer.TokenSQ + ", originalResultCode=" + this.acs + ", extData='" + this.act + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }
}
