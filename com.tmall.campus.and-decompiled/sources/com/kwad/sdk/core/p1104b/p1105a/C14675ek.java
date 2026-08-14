package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.p890ad.draw.p901a.C13064b;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.ek */
/* JADX INFO: loaded from: classes5.dex */
public final class C14675ek implements InterfaceC14990d<C13064b> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67477a((C13064b) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67478b((C13064b) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67477a(C13064b c13064b, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c13064b.status = jSONObject.optInt("status");
        c13064b.methodName = jSONObject.optString("method_name");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(c13064b.methodName)) {
            c13064b.methodName = "";
        }
        c13064b.materialType = jSONObject.optInt("material_type");
        c13064b.materialUrl = jSONObject.optString("material_url");
        if (obj.toString().equals(c13064b.materialUrl)) {
            c13064b.materialUrl = "";
        }
        c13064b.adNum = jSONObject.optInt("ad_num");
        c13064b.loadTime = jSONObject.optLong("load_ad_duration_ms");
        c13064b.renderTime = jSONObject.optLong("render_duration_ms");
        c13064b.f55092cQ = jSONObject.optLong("request_ad_duration_ms");
        c13064b.renderType = jSONObject.optInt("render_type");
        c13064b.f55091cP = jSONObject.optInt("expect_render_type");
        c13064b.adStyle = jSONObject.optInt("ad_style");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67478b(C13064b c13064b, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = c13064b.status;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "status", i);
        }
        String str = c13064b.methodName;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "method_name", c13064b.methodName);
        }
        int i2 = c13064b.materialType;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "material_type", i2);
        }
        String str2 = c13064b.materialUrl;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "material_url", c13064b.materialUrl);
        }
        int i3 = c13064b.adNum;
        if (i3 != 0) {
            C15548ac.putValue(jSONObject, "ad_num", i3);
        }
        long j = c13064b.loadTime;
        if (j != 0) {
            C15548ac.putValue(jSONObject, "load_ad_duration_ms", j);
        }
        long j2 = c13064b.renderTime;
        if (j2 != 0) {
            C15548ac.putValue(jSONObject, "render_duration_ms", j2);
        }
        long j3 = c13064b.f55092cQ;
        if (j3 != 0) {
            C15548ac.putValue(jSONObject, "request_ad_duration_ms", j3);
        }
        int i4 = c13064b.renderType;
        if (i4 != 0) {
            C15548ac.putValue(jSONObject, "render_type", i4);
        }
        int i5 = c13064b.f55091cP;
        if (i5 != 0) {
            C15548ac.putValue(jSONObject, "expect_render_type", i5);
        }
        int i6 = c13064b.adStyle;
        if (i6 != 0) {
            C15548ac.putValue(jSONObject, "ad_style", i6);
        }
        return jSONObject;
    }
}
