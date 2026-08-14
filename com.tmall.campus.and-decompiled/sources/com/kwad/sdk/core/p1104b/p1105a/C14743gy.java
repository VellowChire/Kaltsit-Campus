package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.p890ad.p930j.C13215b;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.gy */
/* JADX INFO: loaded from: classes5.dex */
public final class C14743gy implements InterfaceC14990d<C13215b.a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67607a((C13215b.a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67608b((C13215b.a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67607a(C13215b.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.f56175Np = jSONObject.optString("device_model");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(aVar.f56175Np)) {
            aVar.f56175Np = "";
        }
        aVar.f56176Nq = jSONObject.optString("device_brand");
        if (obj.toString().equals(aVar.f56176Nq)) {
            aVar.f56176Nq = "";
        }
        aVar.f56177Nr = jSONObject.optString("os_version");
        if (obj.toString().equals(aVar.f56177Nr)) {
            aVar.f56177Nr = "";
        }
        aVar.f56178Ns = jSONObject.optString("rom_name");
        if (obj.toString().equals(aVar.f56178Ns)) {
            aVar.f56178Ns = "";
        }
        aVar.f56179Nt = jSONObject.optString("device_id");
        if (obj.toString().equals(aVar.f56179Nt)) {
            aVar.f56179Nt = "";
        }
        aVar.status = jSONObject.optInt("status");
        aVar.f56180Nu = jSONObject.optString("install_check_record");
        if (obj.toString().equals(aVar.f56180Nu)) {
            aVar.f56180Nu = "";
        }
        aVar.f56181Nv = jSONObject.optString("local_installer_pkgs");
        if (obj.toString().equals(aVar.f56181Nv)) {
            aVar.f56181Nv = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67608b(C13215b.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = aVar.f56175Np;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "device_model", aVar.f56175Np);
        }
        String str2 = aVar.f56176Nq;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "device_brand", aVar.f56176Nq);
        }
        String str3 = aVar.f56177Nr;
        if (str3 != null && !str3.equals("")) {
            C15548ac.putValue(jSONObject, "os_version", aVar.f56177Nr);
        }
        String str4 = aVar.f56178Ns;
        if (str4 != null && !str4.equals("")) {
            C15548ac.putValue(jSONObject, "rom_name", aVar.f56178Ns);
        }
        String str5 = aVar.f56179Nt;
        if (str5 != null && !str5.equals("")) {
            C15548ac.putValue(jSONObject, "device_id", aVar.f56179Nt);
        }
        int i = aVar.status;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "status", i);
        }
        String str6 = aVar.f56180Nu;
        if (str6 != null && !str6.equals("")) {
            C15548ac.putValue(jSONObject, "install_check_record", aVar.f56180Nu);
        }
        String str7 = aVar.f56181Nv;
        if (str7 != null && !str7.equals("")) {
            C15548ac.putValue(jSONObject, "local_installer_pkgs", aVar.f56181Nv);
        }
        return jSONObject;
    }
}
