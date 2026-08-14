package com.kwad.sdk.api.loader;

import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.api.loader.a */
/* JADX INFO: loaded from: classes5.dex */
final class C14408a {

    /* JADX INFO: renamed from: com.kwad.sdk.api.loader.a$a */
    public static class a {
        int aHC;
        String aHD;
        transient File aHE;
        long interval;
        String md5;
        String sdkVersion;

        public final String toString() {
            return "Data{dynamicType=" + this.aHC + ", dynamicUrl='" + this.aHD + DinamicTokenizer.TokenSQ + ", md5='" + this.md5 + DinamicTokenizer.TokenSQ + ", interval=" + this.interval + ", sdkVersion='" + this.sdkVersion + DinamicTokenizer.TokenSQ + ", downloadFile=" + this.aHE + DinamicTokenizer.TokenRBR;
        }

        public final void parseJson(JSONObject jSONObject) {
            if (jSONObject == null) {
                return;
            }
            this.aHC = jSONObject.optInt("dynamicType");
            this.aHD = jSONObject.optString("dynamicUrl");
            this.md5 = jSONObject.optString("md5");
            this.interval = jSONObject.optLong("interval");
            this.sdkVersion = jSONObject.optString("sdkVersion");
        }

        /* JADX INFO: renamed from: HA */
        public final boolean m66434HA() {
            return this.aHC == 1;
        }

        /* JADX INFO: renamed from: HB */
        public final boolean m66435HB() {
            return this.aHC == -1;
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.api.loader.a$b */
    public static class b {
        a aHF;
        String errorMsg;
        long result;

        public final void parseJson(JSONObject jSONObject) {
            this.result = jSONObject.optLong("result");
            this.errorMsg = jSONObject.optString(MediationConstant.KEY_ERROR_MSG);
            a aVar = new a();
            this.aHF = aVar;
            aVar.parseJson(jSONObject.optJSONObject("data"));
        }

        public final String toString() {
            return "UpdateData{result=" + this.result + ", errorMsg='" + this.errorMsg + DinamicTokenizer.TokenSQ + ", data=" + this.aHF + DinamicTokenizer.TokenRBR;
        }

        public final boolean isLegal() {
            return this.result == 1 && this.aHF != null;
        }
    }
}
