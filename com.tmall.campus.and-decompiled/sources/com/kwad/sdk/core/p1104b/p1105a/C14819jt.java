package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.p1152h.p1153a.C15351b;
import com.kwad.sdk.utils.C15548ac;
import com.taobao.android.weex_framework.util.AtomString;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.jt */
/* JADX INFO: loaded from: classes5.dex */
public final class C14819jt implements InterfaceC14990d<C15351b> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67759a((C15351b) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67760b((C15351b) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67759a(C15351b c15351b, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c15351b.bgG = jSONObject.optString("packageId");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(c15351b.bgG)) {
            c15351b.bgG = "";
        }
        c15351b.bgH = jSONObject.optString("zipFileName");
        if (obj.toString().equals(c15351b.bgH)) {
            c15351b.bgH = "";
        }
        c15351b.bgI = jSONObject.optString("zipPath");
        if (obj.toString().equals(c15351b.bgI)) {
            c15351b.bgI = "";
        }
        c15351b.packageUrl = jSONObject.optString("packageUrl");
        if (obj.toString().equals(c15351b.packageUrl)) {
            c15351b.packageUrl = "";
        }
        c15351b.version = jSONObject.optString("version");
        if (obj.toString().equals(c15351b.version)) {
            c15351b.version = "";
        }
        c15351b.aEX = jSONObject.optString("checksum");
        if (obj.toString().equals(c15351b.aEX)) {
            c15351b.aEX = "";
        }
        c15351b.loadType = jSONObject.optInt("loadType");
        c15351b.packageType = jSONObject.optInt("packageType");
        c15351b.bgK = jSONObject.optBoolean(AtomString.ATOM_public);
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67760b(C15351b c15351b, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = c15351b.bgG;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "packageId", c15351b.bgG);
        }
        String str2 = c15351b.bgH;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "zipFileName", c15351b.bgH);
        }
        String str3 = c15351b.bgI;
        if (str3 != null && !str3.equals("")) {
            C15548ac.putValue(jSONObject, "zipPath", c15351b.bgI);
        }
        String str4 = c15351b.packageUrl;
        if (str4 != null && !str4.equals("")) {
            C15548ac.putValue(jSONObject, "packageUrl", c15351b.packageUrl);
        }
        String str5 = c15351b.version;
        if (str5 != null && !str5.equals("")) {
            C15548ac.putValue(jSONObject, "version", c15351b.version);
        }
        String str6 = c15351b.aEX;
        if (str6 != null && !str6.equals("")) {
            C15548ac.putValue(jSONObject, "checksum", c15351b.aEX);
        }
        int i = c15351b.loadType;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "loadType", i);
        }
        int i2 = c15351b.packageType;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "packageType", i2);
        }
        boolean z = c15351b.bgK;
        if (z) {
            C15548ac.putValue(jSONObject, AtomString.ATOM_public, z);
        }
        return jSONObject;
    }
}
