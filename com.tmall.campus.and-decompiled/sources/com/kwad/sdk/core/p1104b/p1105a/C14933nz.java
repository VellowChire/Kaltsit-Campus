package com.kwad.sdk.core.p1104b.p1105a;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.kwad.components.core.webview.tachikoma.p1044c.C14155y;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.nz */
/* JADX INFO: loaded from: classes5.dex */
public final class C14933nz implements InterfaceC14990d<C14155y> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67987a((C14155y) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67988b((C14155y) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67987a(C14155y c14155y, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c14155y.auA = jSONObject.optString("status");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(c14155y.auA)) {
            c14155y.auA = "";
        }
        c14155y.errorCode = jSONObject.optInt("errorCode");
        c14155y.errorReason = jSONObject.optString(HiAnalyticsConstant.HaKey.BI_KEY_ERRORREASON);
        if (obj.toString().equals(c14155y.errorReason)) {
            c14155y.errorReason = "";
        }
        c14155y.f59496rq = jSONObject.optInt("currentTime");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67988b(C14155y c14155y, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = c14155y.auA;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "status", c14155y.auA);
        }
        int i = c14155y.errorCode;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "errorCode", i);
        }
        String str2 = c14155y.errorReason;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, HiAnalyticsConstant.HaKey.BI_KEY_ERRORREASON, c14155y.errorReason);
        }
        int i2 = c14155y.f59496rq;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "currentTime", i2);
        }
        return jSONObject;
    }
}
