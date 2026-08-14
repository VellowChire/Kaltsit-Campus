package com.kwad.sdk.commercial;

import androidx.annotation.NonNull;
import com.kwad.sdk.commercial.p1090c.AbstractC14472a;
import com.kwai.adclient.kscommerciallogger.model.BusinessType;
import com.kwai.adclient.kscommerciallogger.model.C15676d;
import com.kwai.adclient.kscommerciallogger.model.SubBusinessType;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.commercial.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C14480d {
    public double aJM = 0.01d;
    public double aJN = 1.0d;
    public double aJO = 0.001d;
    public BusinessType aJP = BusinessType.OTHER;
    public SubBusinessType aJQ = SubBusinessType.OTHER;
    public C15676d aJR;
    public String category;
    public String eventId;
    public JSONObject msg;
    public String primaryKey;
    public String tag;

    private C14480d() {
    }

    /* JADX INFO: renamed from: In */
    public static C14480d m66884In() {
        return new C14480d();
    }

    /* JADX INFO: renamed from: g */
    public final C14480d m66892g(double d) {
        this.aJM = d;
        return this;
    }

    /* JADX INFO: renamed from: h */
    public final C14480d m66893h(double d) {
        this.aJN = d;
        return this;
    }

    /* JADX INFO: renamed from: i */
    public final C14480d m66894i(double d) {
        this.aJO = 0.001d;
        return this;
    }

    /* JADX INFO: renamed from: do */
    public final C14480d m66890do(String str) {
        this.category = str;
        return this;
    }

    /* JADX INFO: renamed from: Q */
    public final C14480d m66886Q(String str, String str2) {
        this.eventId = str;
        this.primaryKey = str2;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final C14480d m66889b(BusinessType businessType) {
        this.aJP = businessType;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public final C14480d m66887a(SubBusinessType subBusinessType) {
        this.aJQ = subBusinessType;
        return this;
    }

    /* JADX INFO: renamed from: dp */
    public final C14480d m66891dp(String str) {
        this.tag = str;
        return this;
    }

    @Deprecated
    /* JADX INFO: renamed from: i */
    public final C14480d m66895i(JSONObject jSONObject) {
        this.msg = jSONObject;
        return this;
    }

    /* JADX INFO: renamed from: A */
    public final C14480d m66885A(AbstractC14472a abstractC14472a) {
        this.msg = abstractC14472a.toJson();
        return this;
    }

    /* JADX INFO: renamed from: a */
    public final C14480d m66888a(C15676d c15676d) {
        this.aJR = c15676d;
        return this;
    }

    @NonNull
    public final String toString() {
        return "ReportItem{category='" + this.category + DinamicTokenizer.TokenSQ + ", eventId='" + this.eventId + DinamicTokenizer.TokenSQ + ", bizType='" + this.aJP + DinamicTokenizer.TokenSQ + ", primaryKey='" + this.primaryKey + DinamicTokenizer.TokenSQ + ", msg=" + this.msg + DinamicTokenizer.TokenRBR;
    }
}
