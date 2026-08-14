package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.crash.online.monitor.p1144a.C15291b;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.ew */
/* JADX INFO: loaded from: classes5.dex */
public final class C14687ew implements InterfaceC14990d<C15291b> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67501a((C15291b) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67502b((C15291b) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67501a(C15291b c15291b, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c15291b.appId = jSONObject.optString("appId");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(c15291b.appId)) {
            c15291b.appId = "";
        }
        c15291b.bfw = jSONObject.optString("pluginListenerName");
        if (obj.toString().equals(c15291b.bfw)) {
            c15291b.bfw = "";
        }
        c15291b.bfx = jSONObject.optString("reportMethodName");
        if (obj.toString().equals(c15291b.bfx)) {
            c15291b.bfx = "";
        }
        c15291b.bfy = jSONObject.optString("otherProxyClassName");
        if (obj.toString().equals(c15291b.bfy)) {
            c15291b.bfy = "";
        }
        c15291b.bfz = jSONObject.optString("otherFieldName");
        if (obj.toString().equals(c15291b.bfz)) {
            c15291b.bfz = "";
        }
        c15291b.bfA = jSONObject.optString("otherLevelFieldName");
        if (obj.toString().equals(c15291b.bfA)) {
            c15291b.bfA = "";
        }
        c15291b.bfB = jSONObject.optString("blockTag");
        if (obj.toString().equals(c15291b.bfB)) {
            c15291b.bfB = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67502b(C15291b c15291b, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = c15291b.appId;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "appId", c15291b.appId);
        }
        String str2 = c15291b.bfw;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "pluginListenerName", c15291b.bfw);
        }
        String str3 = c15291b.bfx;
        if (str3 != null && !str3.equals("")) {
            C15548ac.putValue(jSONObject, "reportMethodName", c15291b.bfx);
        }
        String str4 = c15291b.bfy;
        if (str4 != null && !str4.equals("")) {
            C15548ac.putValue(jSONObject, "otherProxyClassName", c15291b.bfy);
        }
        String str5 = c15291b.bfz;
        if (str5 != null && !str5.equals("")) {
            C15548ac.putValue(jSONObject, "otherFieldName", c15291b.bfz);
        }
        String str6 = c15291b.bfA;
        if (str6 != null && !str6.equals("")) {
            C15548ac.putValue(jSONObject, "otherLevelFieldName", c15291b.bfA);
        }
        String str7 = c15291b.bfB;
        if (str7 != null && !str7.equals("")) {
            C15548ac.putValue(jSONObject, "blockTag", c15291b.bfB);
        }
        return jSONObject;
    }
}
