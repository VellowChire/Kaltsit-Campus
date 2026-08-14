package com.smartdigimkt.p1292a5;

import com.smartdigimkt.p1323f1.AbstractC17852f;
import com.smartdigimkt.p1355k3.C18147b;
import com.smartdigimkt.p1442y4.AbstractC19250n;
import com.smartdigimkt.sdk.api.SDMAdConst;
import com.smartdigimkt.sdk.api.format.SDMAdEcpmInfo;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: renamed from: com.smartdigimkt.a5.i */
/* JADX INFO: loaded from: classes6.dex */
public final class C17499i implements SDMAdEcpmInfo {

    /* JADX INFO: renamed from: a */
    public final C18147b f65038a;

    public C17499i(AbstractC17852f abstractC17852f) {
        this.f65038a = abstractC17852f != null ? abstractC17852f.f66036k : null;
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMAdEcpmInfo
    public final double getEcpm(SDMAdConst.CURRENCY currency) {
        C18147b c18147b;
        if (currency == null || (c18147b = this.f65038a) == null) {
            return 0.0d;
        }
        return AbstractC19250n.m78347a(c18147b.f67435c, SDMAdConst.CURRENCY.USD, currency);
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMAdEcpmInfo
    public final int getSecretId() {
        C18147b c18147b = this.f65038a;
        if (c18147b != null) {
            return c18147b.f67453I;
        }
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SDMAdEcpmInfo{ecpm(USD)=");
        SDMAdConst.CURRENCY currency = SDMAdConst.CURRENCY.USD;
        sb.append(getEcpm(currency));
        sb.append(", ecpmEncInfo(USD)=");
        sb.append(getEncEcpmInfo(currency));
        sb.append(", ecpm(RMB)=");
        SDMAdConst.CURRENCY currency2 = SDMAdConst.CURRENCY.RMB;
        sb.append(getEcpm(currency2));
        sb.append(", ecpmEncInfo(RMB)=");
        sb.append(getEncEcpmInfo(currency2));
        sb.append(", secretId=");
        sb.append(getSecretId());
        sb.append(DinamicTokenizer.TokenRBR);
        return sb.toString();
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMAdEcpmInfo
    public final String getEncEcpmInfo(SDMAdConst.CURRENCY currency) {
        String str;
        C18147b c18147b = this.f65038a;
        if (c18147b == null) {
            str = "";
        } else if (currency == SDMAdConst.CURRENCY.USD) {
            str = c18147b.f67452H;
        } else if (currency == SDMAdConst.CURRENCY.RMB) {
            str = c18147b.f67454J;
        } else {
            str = "The currency(" + currency + ") is not supported.";
        }
        return str != null ? str : "";
    }
}
