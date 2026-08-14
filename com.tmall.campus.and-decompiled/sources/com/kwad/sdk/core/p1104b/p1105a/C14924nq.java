package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.offline.moitor.C13822d;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.nq */
/* JADX INFO: loaded from: classes5.dex */
public final class C14924nq implements InterfaceC14990d<C13822d> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67969a((C13822d) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67970b((C13822d) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67969a(C13822d c13822d, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c13822d.acX = jSONObject.optString("load_module");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(c13822d.acX)) {
            c13822d.acX = "";
        }
        c13822d.acY = jSONObject.optLong("load_status");
        c13822d.acZ = jSONObject.optLong("load_duration_ms");
        c13822d.adc = jSONObject.optLong("update_duration_ms");
        c13822d.adb = jSONObject.optString("load_source");
        if (obj.toString().equals(c13822d.adb)) {
            c13822d.adb = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67970b(C13822d c13822d, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = c13822d.acX;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "load_module", c13822d.acX);
        }
        long j = c13822d.acY;
        if (j != 0) {
            C15548ac.putValue(jSONObject, "load_status", j);
        }
        long j2 = c13822d.acZ;
        if (j2 != 0) {
            C15548ac.putValue(jSONObject, "load_duration_ms", j2);
        }
        long j3 = c13822d.adc;
        if (j3 != 0) {
            C15548ac.putValue(jSONObject, "update_duration_ms", j3);
        }
        String str2 = c13822d.adb;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "load_source", c13822d.adb);
        }
        return jSONObject;
    }
}
