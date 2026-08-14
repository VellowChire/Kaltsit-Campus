package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.p1162m.p1164b.p1165a.C15444b;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.fp */
/* JADX INFO: loaded from: classes5.dex */
public final class C14707fp implements InterfaceC14990d<C15444b> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67535a((C15444b) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67536b((C15444b) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67535a(C15444b c15444b, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c15444b.key = jSONObject.optString("key");
        if (JSONObject.NULL.toString().equals(c15444b.key)) {
            c15444b.key = "";
        }
        c15444b.value = jSONObject.optInt("value");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67536b(C15444b c15444b, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = c15444b.key;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "key", c15444b.key);
        }
        int i = c15444b.value;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "value", i);
        }
        return jSONObject;
    }
}
