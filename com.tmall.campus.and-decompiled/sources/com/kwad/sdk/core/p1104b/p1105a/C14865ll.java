package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.monitor.C15463b;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.ll */
/* JADX INFO: loaded from: classes5.dex */
public final class C14865ll implements InterfaceC14990d<C15463b.b> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67851a((C15463b.b) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67852b((C15463b.b) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67851a(C15463b.b bVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        bVar.bjh = jSONObject.optInt("enable_monitor");
        bVar.bji = jSONObject.optString("c_sc_name");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(bVar.bji)) {
            bVar.bji = "";
        }
        bVar.bjj = jSONObject.optString("c_pcl_name");
        if (obj.toString().equals(bVar.bjj)) {
            bVar.bjj = "";
        }
        bVar.bjk = jSONObject.optString("m_gam_name");
        if (obj.toString().equals(bVar.bjk)) {
            bVar.bjk = "";
        }
        bVar.bjl = jSONObject.optString("m_gsv_name");
        if (obj.toString().equals(bVar.bjl)) {
            bVar.bjl = "";
        }
        bVar.bjm = jSONObject.optString("m_gpv_name");
        if (obj.toString().equals(bVar.bjm)) {
            bVar.bjm = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67852b(C15463b.b bVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = bVar.bjh;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "enable_monitor", i);
        }
        String str = bVar.bji;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "c_sc_name", bVar.bji);
        }
        String str2 = bVar.bjj;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "c_pcl_name", bVar.bjj);
        }
        String str3 = bVar.bjk;
        if (str3 != null && !str3.equals("")) {
            C15548ac.putValue(jSONObject, "m_gam_name", bVar.bjk);
        }
        String str4 = bVar.bjl;
        if (str4 != null && !str4.equals("")) {
            C15548ac.putValue(jSONObject, "m_gsv_name", bVar.bjl);
        }
        String str5 = bVar.bjm;
        if (str5 != null && !str5.equals("")) {
            C15548ac.putValue(jSONObject, "m_gpv_name", bVar.bjm);
        }
        return jSONObject;
    }
}
