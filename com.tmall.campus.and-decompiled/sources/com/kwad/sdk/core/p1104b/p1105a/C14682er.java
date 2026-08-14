package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.crash.model.C15286b;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.er */
/* JADX INFO: loaded from: classes5.dex */
public final class C14682er implements InterfaceC14990d<C15286b> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67491a((C15286b) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67492b((C15286b) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67491a(C15286b c15286b, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c15286b.beD = jSONObject.optInt("funcSwitch");
        c15286b.beE = jSONObject.optString("minSdkVersion");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(c15286b.beE)) {
            c15286b.beE = "";
        }
        c15286b.beF = jSONObject.optString("maxSdkVersionExclude");
        if (obj.toString().equals(c15286b.beF)) {
            c15286b.beF = "";
        }
        c15286b.sdkType = jSONObject.optInt("sdkType");
        c15286b.beG = jSONObject.optString("md5V7");
        if (obj.toString().equals(c15286b.beG)) {
            c15286b.beG = "";
        }
        c15286b.beH = jSONObject.optString("md5V8");
        if (obj.toString().equals(c15286b.beH)) {
            c15286b.beH = "";
        }
        c15286b.version = jSONObject.optString("version");
        if (obj.toString().equals(c15286b.version)) {
            c15286b.version = "";
        }
        c15286b.beI = jSONObject.optString("v7Url");
        if (obj.toString().equals(c15286b.beI)) {
            c15286b.beI = "";
        }
        c15286b.beJ = jSONObject.optString("v8Url");
        if (obj.toString().equals(c15286b.beJ)) {
            c15286b.beJ = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67492b(C15286b c15286b, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = c15286b.beD;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "funcSwitch", i);
        }
        String str = c15286b.beE;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "minSdkVersion", c15286b.beE);
        }
        String str2 = c15286b.beF;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "maxSdkVersionExclude", c15286b.beF);
        }
        int i2 = c15286b.sdkType;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "sdkType", i2);
        }
        String str3 = c15286b.beG;
        if (str3 != null && !str3.equals("")) {
            C15548ac.putValue(jSONObject, "md5V7", c15286b.beG);
        }
        String str4 = c15286b.beH;
        if (str4 != null && !str4.equals("")) {
            C15548ac.putValue(jSONObject, "md5V8", c15286b.beH);
        }
        String str5 = c15286b.version;
        if (str5 != null && !str5.equals("")) {
            C15548ac.putValue(jSONObject, "version", c15286b.version);
        }
        String str6 = c15286b.beI;
        if (str6 != null && !str6.equals("")) {
            C15548ac.putValue(jSONObject, "v7Url", c15286b.beI);
        }
        String str7 = c15286b.beJ;
        if (str7 != null && !str7.equals("")) {
            C15548ac.putValue(jSONObject, "v8Url", c15286b.beJ);
        }
        return jSONObject;
    }
}
