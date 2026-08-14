package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.pfmonitor.model.C13906f;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.kr */
/* JADX INFO: loaded from: classes5.dex */
public final class C14844kr implements InterfaceC14990d<C13906f> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67809a((C13906f) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67810b((C13906f) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67809a(C13906f c13906f, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c13906f.aim = jSONObject.optString("pathName");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(c13906f.aim)) {
            c13906f.aim = "";
        }
        c13906f.fileName = jSONObject.optString("fileName");
        if (obj.toString().equals(c13906f.fileName)) {
            c13906f.fileName = "";
        }
        c13906f.aiz = jSONObject.optString("absPath");
        if (obj.toString().equals(c13906f.aiz)) {
            c13906f.aiz = "";
        }
        c13906f.aiA = jSONObject.optLong("diskSize");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67810b(C13906f c13906f, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = c13906f.aim;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "pathName", c13906f.aim);
        }
        String str2 = c13906f.fileName;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "fileName", c13906f.fileName);
        }
        String str3 = c13906f.aiz;
        if (str3 != null && !str3.equals("")) {
            C15548ac.putValue(jSONObject, "absPath", c13906f.aiz);
        }
        long j = c13906f.aiA;
        if (j != 0) {
            C15548ac.putValue(jSONObject, "diskSize", j);
        }
        return jSONObject;
    }
}
