package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.webview.jshandler.C14027a;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.an */
/* JADX INFO: loaded from: classes5.dex */
public final class C14570an implements InterfaceC14990d<C14027a.a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67278a((C14027a.a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67279b((C14027a.a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67278a(C14027a.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.f59432PC = jSONObject.optString("creativeId");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(aVar.f59432PC)) {
            aVar.f59432PC = "";
        }
        aVar.aps = jSONObject.optString("targetMethod");
        if (obj.toString().equals(aVar.aps)) {
            aVar.aps = "";
        }
        aVar.apt = jSONObject.optString("methodParams");
        if (obj.toString().equals(aVar.apt)) {
            aVar.apt = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67279b(C14027a.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = aVar.f59432PC;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "creativeId", aVar.f59432PC);
        }
        String str2 = aVar.aps;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "targetMethod", aVar.aps);
        }
        String str3 = aVar.apt;
        if (str3 != null && !str3.equals("")) {
            C15548ac.putValue(jSONObject, "methodParams", aVar.apt);
        }
        return jSONObject;
    }
}
