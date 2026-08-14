package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.innerEc.live.p996f.C13707b;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.lu */
/* JADX INFO: loaded from: classes5.dex */
public final class C14874lu implements InterfaceC14990d<C13707b> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67869a((C13707b) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67870b((C13707b) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67869a(C13707b c13707b, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c13707b.f59155Xv = jSONObject.optString("areaCode");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(c13707b.f59155Xv)) {
            c13707b.f59155Xv = "";
        }
        c13707b.f59156Xw = jSONObject.optLong("pendantResourceId");
        c13707b.f59157Xx = jSONObject.optString("pendantCode");
        if (obj.toString().equals(c13707b.f59157Xx)) {
            c13707b.f59157Xx = "";
        }
        c13707b.action = jSONObject.optInt("action");
        c13707b.f59158Xy = jSONObject.optString("eventData");
        if (obj.toString().equals(c13707b.f59158Xy)) {
            c13707b.f59158Xy = "";
        }
        c13707b.f59148XA = jSONObject.optBoolean("needServerProcess");
        c13707b.f59149XB = jSONObject.optBoolean("needBusinessHandle");
        c13707b.f59150XC = jSONObject.optString("callbackApi");
        if (obj.toString().equals(c13707b.f59150XC)) {
            c13707b.f59150XC = "";
        }
        c13707b.f59151XD = jSONObject.optBoolean("needRandomCall");
        c13707b.f59152XE = jSONObject.optLong("randomRangeMillis");
        c13707b.f59153XF = jSONObject.optBoolean("needSignalFallback");
        c13707b.f59154XG = jSONObject.optString("callbackPath");
        if (obj.toString().equals(c13707b.f59154XG)) {
            c13707b.f59154XG = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67870b(C13707b c13707b, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = c13707b.f59155Xv;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "areaCode", c13707b.f59155Xv);
        }
        long j = c13707b.f59156Xw;
        if (j != 0) {
            C15548ac.putValue(jSONObject, "pendantResourceId", j);
        }
        String str2 = c13707b.f59157Xx;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "pendantCode", c13707b.f59157Xx);
        }
        int i = c13707b.action;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "action", i);
        }
        String str3 = c13707b.f59158Xy;
        if (str3 != null && !str3.equals("")) {
            C15548ac.putValue(jSONObject, "eventData", c13707b.f59158Xy);
        }
        boolean z = c13707b.f59148XA;
        if (z) {
            C15548ac.putValue(jSONObject, "needServerProcess", z);
        }
        boolean z2 = c13707b.f59149XB;
        if (z2) {
            C15548ac.putValue(jSONObject, "needBusinessHandle", z2);
        }
        String str4 = c13707b.f59150XC;
        if (str4 != null && !str4.equals("")) {
            C15548ac.putValue(jSONObject, "callbackApi", c13707b.f59150XC);
        }
        boolean z3 = c13707b.f59151XD;
        if (z3) {
            C15548ac.putValue(jSONObject, "needRandomCall", z3);
        }
        long j2 = c13707b.f59152XE;
        if (j2 != 0) {
            C15548ac.putValue(jSONObject, "randomRangeMillis", j2);
        }
        boolean z4 = c13707b.f59153XF;
        if (z4) {
            C15548ac.putValue(jSONObject, "needSignalFallback", z4);
        }
        String str5 = c13707b.f59154XG;
        if (str5 != null && !str5.equals("")) {
            C15548ac.putValue(jSONObject, "callbackPath", c13707b.f59154XG);
        }
        return jSONObject;
    }
}
