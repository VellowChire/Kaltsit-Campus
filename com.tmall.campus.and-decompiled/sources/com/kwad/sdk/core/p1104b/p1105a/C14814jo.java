package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.offline.moitor.C13820b;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.jo */
/* JADX INFO: loaded from: classes5.dex */
public final class C14814jo implements InterfaceC14990d<C13820b> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67749a((C13820b) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67750b((C13820b) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67749a(C13820b c13820b, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c13820b.acX = jSONObject.optString("load_module");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(c13820b.acX)) {
            c13820b.acX = "";
        }
        c13820b.acY = jSONObject.optLong("load_status");
        c13820b.acZ = jSONObject.optLong("load_duration_ms");
        c13820b.ada = jSONObject.optLong("thread_core_size", new Long("0").longValue());
        c13820b.adb = jSONObject.optString("load_source");
        if (obj.toString().equals(c13820b.adb)) {
            c13820b.adb = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67750b(C13820b c13820b, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = c13820b.acX;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "load_module", c13820b.acX);
        }
        long j = c13820b.acY;
        if (j != 0) {
            C15548ac.putValue(jSONObject, "load_status", j);
        }
        long j2 = c13820b.acZ;
        if (j2 != 0) {
            C15548ac.putValue(jSONObject, "load_duration_ms", j2);
        }
        C15548ac.putValue(jSONObject, "thread_core_size", c13820b.ada);
        String str2 = c13820b.adb;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "load_source", c13820b.adb);
        }
        return jSONObject;
    }
}
