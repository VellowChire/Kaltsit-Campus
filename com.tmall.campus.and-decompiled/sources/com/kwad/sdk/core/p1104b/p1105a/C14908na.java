package com.kwad.sdk.core.p1104b.p1105a;

import com.byazt.p545nl.PluginConstants;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.core.p1118h.C15045a;
import com.kwad.sdk.utils.C15548ac;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.na */
/* JADX INFO: loaded from: classes5.dex */
public final class C14908na implements InterfaceC14990d<C15045a.a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67937a((C15045a.a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67938b((C15045a.a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67937a(C15045a.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.aYX = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(PluginConstants.KEY_SDK_VERSION);
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                aVar.aYX.add((String) jSONArrayOptJSONArray.opt(i));
            }
        }
        aVar.aYY = jSONObject.optInt("os_version");
        aVar.aYZ = new ArrayList();
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("abi");
        if (jSONArrayOptJSONArray2 != null) {
            for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                aVar.aYZ.add((String) jSONArrayOptJSONArray2.opt(i2));
            }
        }
        aVar.aZa = new ArrayList();
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("brand");
        if (jSONArrayOptJSONArray3 != null) {
            for (int i3 = 0; i3 < jSONArrayOptJSONArray3.length(); i3++) {
                aVar.aZa.add((String) jSONArrayOptJSONArray3.opt(i3));
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67938b(C15045a.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        C15548ac.putValue(jSONObject, PluginConstants.KEY_SDK_VERSION, aVar.aYX);
        int i = aVar.aYY;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "os_version", i);
        }
        C15548ac.putValue(jSONObject, "abi", aVar.aYZ);
        C15548ac.putValue(jSONObject, "brand", aVar.aZa);
        return jSONObject;
    }
}
