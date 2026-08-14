package com.kwad.sdk.commercial;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alipay.sdk.p048m.p069k.C3719b;
import com.kwad.components.offline.api.BuildConfig;
import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15548ac;
import com.kwad.sdk.utils.C15600bz;
import com.kwai.adclient.kscommerciallogger.model.C15676d;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.commercial.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C14487f extends C15131a {
    public String aJS;
    public String aJT;
    public JSONObject aJU;
    public double aJV;
    public String maxVersion;
    public String minVersion;
    public String tag;
    public String type;
    public int category = -1;
    public double aJW = 0.0d;
    public int aJX = 1;

    @Override // com.kwad.sdk.core.response.p1125a.C15131a, com.kwad.sdk.core.InterfaceC14555b
    public final JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        C15548ac.putValue(jSONObject, "category", this.category);
        C15548ac.putValue(jSONObject, "min_version", this.minVersion);
        C15548ac.putValue(jSONObject, "max_version", this.maxVersion);
        C15548ac.putValue(jSONObject, "tag", this.tag);
        C15548ac.putValue(jSONObject, C3719b.f5131l, this.aJS);
        C15548ac.putValue(jSONObject, "subBiz", this.aJT);
        C15548ac.putValue(jSONObject, "type", this.type);
        C15548ac.putValue(jSONObject, "custom_dimension", this.aJU);
        C15548ac.putValue(jSONObject, "ratio", this.aJV);
        C15548ac.putValue(jSONObject, "convert", this.aJW);
        C15548ac.putValue(jSONObject, "device_mode", this.aJX);
        return jSONObject;
    }

    @Override // com.kwad.sdk.core.response.p1125a.C15131a, com.kwad.sdk.core.InterfaceC14555b
    public final void parseJson(@Nullable JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.category = jSONObject.optInt("category", 0);
        this.minVersion = jSONObject.optString("min_version");
        this.maxVersion = jSONObject.optString("max_version");
        this.tag = jSONObject.optString("tag");
        this.aJS = jSONObject.optString(C3719b.f5131l);
        this.aJT = jSONObject.optString("subBiz");
        this.type = jSONObject.optString("type");
        this.aJU = jSONObject.optJSONObject("custom_dimension");
        this.aJV = jSONObject.optDouble("ratio", 0.0d);
        this.aJW = jSONObject.optDouble("convert", 0.0d);
        this.aJX = jSONObject.optInt("device_mode", 1);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m66928e(@Nullable C14480d c14480d) {
        if (c14480d == null) {
            return false;
        }
        try {
            if (!m66926dq(c14480d.category)) {
                C14994c.m68247d("KCLRefineReport", "isMatch category not match " + c14480d.category + " to " + this.category);
                return false;
            }
            String str = this.minVersion;
            if (str != null && !str.isEmpty() && !C15600bz.m71285aE(BuildConfig.VERSION_NAME, this.minVersion)) {
                C14994c.m68247d("KCLRefineReport", "isMatch minVersion not match 5.4.10.2 to " + this.minVersion);
                return false;
            }
            String str2 = this.maxVersion;
            if (str2 != null && !str2.isEmpty() && C15600bz.m71285aE(BuildConfig.VERSION_NAME, this.maxVersion)) {
                C14994c.m68247d("KCLRefineReport", "isMatch maxVersion not match 5.4.10.2 to " + this.maxVersion);
                return false;
            }
            String str3 = this.tag;
            if (str3 != null && !str3.isEmpty() && !this.tag.equals(c14480d.tag)) {
                C14994c.m68247d("KCLRefineReport", "isMatch tag not match " + c14480d.tag + " to " + this.tag);
                return false;
            }
            String str4 = this.aJS;
            if (str4 != null && !str4.isEmpty() && !this.aJS.equals(c14480d.aJP.value)) {
                C14994c.m68247d("KCLRefineReport", "isMatch biz not match " + c14480d.aJP.value + " to " + this.aJS);
                return false;
            }
            String str5 = this.aJT;
            if (str5 != null && !str5.isEmpty() && !this.aJT.equals(c14480d.aJQ.value)) {
                C14994c.m68247d("KCLRefineReport", "isMatch subBiz not match " + c14480d.aJQ.value + " to " + this.aJT);
                return false;
            }
            String str6 = this.type;
            if (str6 != null && !str6.isEmpty()) {
                C15676d c15676d = c14480d.aJR;
                if (c15676d == null) {
                    return false;
                }
                if (!this.type.equals(c15676d.getValue())) {
                    C14994c.m68247d("KCLRefineReport", "isMatch type not match " + c14480d.aJR.getValue() + " to " + this.type);
                    return false;
                }
            }
            if (m66927f(c14480d)) {
                return true;
            }
            C14994c.m68247d("KCLRefineReport", "isMatchForMsg not match " + c14480d.msg + " to " + this.aJU);
            return false;
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
            return false;
        }
    }

    /* JADX INFO: renamed from: f */
    private boolean m66927f(C14480d c14480d) {
        if (c14480d == null || c14480d.msg == null) {
            return false;
        }
        JSONObject jSONObject = this.aJU;
        if (jSONObject == null) {
            return true;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = c14480d.msg.opt(next);
            if (objOpt == null || !objOpt.equals(this.aJU.opt(next))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: dq */
    private boolean m66926dq(String str) {
        if (str == null) {
            return false;
        }
        int i = this.category;
        if (i == 0) {
            return str.equals(ILoggerReporter.Category.APM_LOG);
        }
        if (i != 1) {
            return false;
        }
        return str.equals(ILoggerReporter.Category.ERROR_LOG);
    }

    @Override // com.kwad.sdk.core.response.p1125a.C15131a
    @NonNull
    public final String toString() {
        return "KCEventRatioRule{category=" + this.category + ", minVersion='" + this.minVersion + DinamicTokenizer.TokenSQ + ", maxVersion='" + this.maxVersion + DinamicTokenizer.TokenSQ + ", tag='" + this.tag + DinamicTokenizer.TokenSQ + ", biz='" + this.aJS + DinamicTokenizer.TokenSQ + ", subBiz='" + this.aJT + DinamicTokenizer.TokenSQ + ", type='" + this.type + DinamicTokenizer.TokenSQ + ", customDimension=" + this.aJU + ", ratio=" + this.aJV + ", convert=" + this.aJW + ", device_mode=" + this.aJX + DinamicTokenizer.TokenRBR;
    }
}
