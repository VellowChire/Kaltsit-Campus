package com.kwad.sdk.core.p1104b.p1105a;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.kwad.components.core.webview.jshandler.C14054au;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import com.vivo.push.PushClientConstants;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.bm */
/* JADX INFO: loaded from: classes5.dex */
public final class C14596bm implements InterfaceC14990d<C14054au.b> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67330a((C14054au.b) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67331b((C14054au.b) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67330a(C14054au.b bVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        bVar.appName = jSONObject.optString("appName");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(bVar.appName)) {
            bVar.appName = "";
        }
        bVar.pkgName = jSONObject.optString(PushClientConstants.TAG_PKG_NAME);
        if (obj.toString().equals(bVar.pkgName)) {
            bVar.pkgName = "";
        }
        bVar.version = jSONObject.optString("version");
        if (obj.toString().equals(bVar.version)) {
            bVar.version = "";
        }
        bVar.versionCode = jSONObject.optInt("versionCode");
        bVar.aro = jSONObject.optLong("appSize");
        bVar.md5 = jSONObject.optString("md5");
        if (obj.toString().equals(bVar.md5)) {
            bVar.md5 = "";
        }
        bVar.url = jSONObject.optString("url");
        if (obj.toString().equals(bVar.url)) {
            bVar.url = "";
        }
        bVar.icon = jSONObject.optString(RemoteMessageConst.Notification.ICON);
        if (obj.toString().equals(bVar.icon)) {
            bVar.icon = "";
        }
        bVar.f59464tU = jSONObject.optString("desc");
        if (obj.toString().equals(bVar.f59464tU)) {
            bVar.f59464tU = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67331b(C14054au.b bVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = bVar.appName;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "appName", bVar.appName);
        }
        String str2 = bVar.pkgName;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, PushClientConstants.TAG_PKG_NAME, bVar.pkgName);
        }
        String str3 = bVar.version;
        if (str3 != null && !str3.equals("")) {
            C15548ac.putValue(jSONObject, "version", bVar.version);
        }
        int i = bVar.versionCode;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "versionCode", i);
        }
        long j = bVar.aro;
        if (j != 0) {
            C15548ac.putValue(jSONObject, "appSize", j);
        }
        String str4 = bVar.md5;
        if (str4 != null && !str4.equals("")) {
            C15548ac.putValue(jSONObject, "md5", bVar.md5);
        }
        String str5 = bVar.url;
        if (str5 != null && !str5.equals("")) {
            C15548ac.putValue(jSONObject, "url", bVar.url);
        }
        String str6 = bVar.icon;
        if (str6 != null && !str6.equals("")) {
            C15548ac.putValue(jSONObject, RemoteMessageConst.Notification.ICON, bVar.icon);
        }
        String str7 = bVar.f59464tU;
        if (str7 != null && !str7.equals("")) {
            C15548ac.putValue(jSONObject, "desc", bVar.f59464tU);
        }
        return jSONObject;
    }
}
