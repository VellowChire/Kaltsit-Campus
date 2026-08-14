package com.kwad.sdk.core.adlog.p1101a;

import androidx.annotation.NonNull;
import com.kwad.sdk.core.adlog.p1103c.C14553a;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.adlog.a.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C14544a {
    public JSONObject aLM;
    public C14553a aLN;
    public long aLO;
    public int aLP;
    public String aLQ;
    public int retryCount;
    public String url;

    /* JADX INFO: renamed from: IU */
    public static C14544a m67058IU() {
        return new C14544a();
    }

    /* JADX INFO: renamed from: dW */
    public final C14544a m67062dW(String str) {
        this.url = str;
        return this;
    }

    /* JADX INFO: renamed from: j */
    public final C14544a m67064j(JSONObject jSONObject) {
        this.aLM = jSONObject;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final C14544a m67060c(C14553a c14553a) {
        this.aLN = c14553a;
        return this;
    }

    /* JADX INFO: renamed from: ay */
    public final C14544a m67059ay(long j) {
        this.aLO = j;
        return this;
    }

    /* JADX INFO: renamed from: dJ */
    public final C14544a m67061dJ(int i) {
        this.aLP = i;
        return this;
    }

    /* JADX INFO: renamed from: dX */
    public final C14544a m67063dX(String str) {
        this.aLQ = str;
        return this;
    }

    @NonNull
    public final String toString() {
        return "AdLogCache {actionType=" + this.aLN.aKI + ", retryCount=" + this.retryCount + ", retryErrorCode=" + this.aLP + ", retryErrorMsg=" + this.aLQ + DinamicTokenizer.TokenRBR;
    }
}
