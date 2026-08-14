package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.p890ad.p894c.p897c.C13046b;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.bz */
/* JADX INFO: loaded from: classes5.dex */
public final class C14609bz implements InterfaceC14990d<C13046b> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67356a((C13046b) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67357b((C13046b) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67356a(C13046b c13046b, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c13046b.status = jSONObject.optInt("status");
        c13046b.materialType = jSONObject.optInt("material_type");
        c13046b.materialUrl = jSONObject.optString("material_url");
        if (JSONObject.NULL.toString().equals(c13046b.materialUrl)) {
            c13046b.materialUrl = "";
        }
        c13046b.adNum = jSONObject.optInt("ad_num");
        c13046b.loadTime = jSONObject.optLong("load_ad_duration_ms");
        c13046b.renderTime = jSONObject.optLong("render_duration_ms");
        c13046b.f55013cQ = jSONObject.optLong("request_ad_duration_ms");
        c13046b.f55014cR = jSONObject.optInt("is_retry_request");
        c13046b.renderType = jSONObject.optInt("render_type");
        c13046b.f55012cP = jSONObject.optInt("expect_render_type");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67357b(C13046b c13046b, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = c13046b.status;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "status", i);
        }
        int i2 = c13046b.materialType;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "material_type", i2);
        }
        String str = c13046b.materialUrl;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "material_url", c13046b.materialUrl);
        }
        int i3 = c13046b.adNum;
        if (i3 != 0) {
            C15548ac.putValue(jSONObject, "ad_num", i3);
        }
        long j = c13046b.loadTime;
        if (j != 0) {
            C15548ac.putValue(jSONObject, "load_ad_duration_ms", j);
        }
        long j2 = c13046b.renderTime;
        if (j2 != 0) {
            C15548ac.putValue(jSONObject, "render_duration_ms", j2);
        }
        long j3 = c13046b.f55013cQ;
        if (j3 != 0) {
            C15548ac.putValue(jSONObject, "request_ad_duration_ms", j3);
        }
        int i4 = c13046b.f55014cR;
        if (i4 != 0) {
            C15548ac.putValue(jSONObject, "is_retry_request", i4);
        }
        int i5 = c13046b.renderType;
        if (i5 != 0) {
            C15548ac.putValue(jSONObject, "render_type", i5);
        }
        int i6 = c13046b.f55012cP;
        if (i6 != 0) {
            C15548ac.putValue(jSONObject, "expect_render_type", i6);
        }
        return jSONObject;
    }
}
