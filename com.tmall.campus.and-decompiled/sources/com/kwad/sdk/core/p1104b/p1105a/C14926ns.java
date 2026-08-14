package com.kwad.sdk.core.p1104b.p1105a;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.kwad.components.core.webview.jshandler.C14043aj;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import com.vivo.push.PushClientConstants;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.ns */
/* JADX INFO: loaded from: classes5.dex */
public final class C14926ns implements InterfaceC14990d<C14043aj.a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67973a((C14043aj.a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67974b((C14043aj.a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67973a(C14043aj.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.type = jSONObject.optInt("type");
        aVar.appName = jSONObject.optString("appName");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(aVar.appName)) {
            aVar.appName = "";
        }
        aVar.pkgName = jSONObject.optString(PushClientConstants.TAG_PKG_NAME);
        if (obj.toString().equals(aVar.pkgName)) {
            aVar.pkgName = "";
        }
        aVar.version = jSONObject.optString("version");
        if (obj.toString().equals(aVar.version)) {
            aVar.version = "";
        }
        aVar.versionCode = jSONObject.optInt("versionCode");
        aVar.aqE = jSONObject.optInt("appSize");
        aVar.md5 = jSONObject.optString("md5");
        if (obj.toString().equals(aVar.md5)) {
            aVar.md5 = "";
        }
        aVar.url = jSONObject.optString("url");
        if (obj.toString().equals(aVar.url)) {
            aVar.url = "";
        }
        aVar.aqF = jSONObject.optString("appLink");
        if (obj.toString().equals(aVar.aqF)) {
            aVar.aqF = "";
        }
        aVar.icon = jSONObject.optString(RemoteMessageConst.Notification.ICON);
        if (obj.toString().equals(aVar.icon)) {
            aVar.icon = "";
        }
        aVar.f59453tU = jSONObject.optString("desc");
        if (obj.toString().equals(aVar.f59453tU)) {
            aVar.f59453tU = "";
        }
        aVar.appId = jSONObject.optString("appId");
        if (obj.toString().equals(aVar.appId)) {
            aVar.appId = "";
        }
        aVar.aqG = jSONObject.optString("marketUri");
        if (obj.toString().equals(aVar.aqG)) {
            aVar.aqG = "";
        }
        aVar.aqH = jSONObject.optBoolean("disableLandingPageDeepLink");
        aVar.aqI = jSONObject.optBoolean("isLandscapeSupported");
        aVar.aqJ = jSONObject.optBoolean("isFromLive");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67974b(C14043aj.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = aVar.type;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "type", i);
        }
        String str = aVar.appName;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "appName", aVar.appName);
        }
        String str2 = aVar.pkgName;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, PushClientConstants.TAG_PKG_NAME, aVar.pkgName);
        }
        String str3 = aVar.version;
        if (str3 != null && !str3.equals("")) {
            C15548ac.putValue(jSONObject, "version", aVar.version);
        }
        int i2 = aVar.versionCode;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "versionCode", i2);
        }
        int i3 = aVar.aqE;
        if (i3 != 0) {
            C15548ac.putValue(jSONObject, "appSize", i3);
        }
        String str4 = aVar.md5;
        if (str4 != null && !str4.equals("")) {
            C15548ac.putValue(jSONObject, "md5", aVar.md5);
        }
        String str5 = aVar.url;
        if (str5 != null && !str5.equals("")) {
            C15548ac.putValue(jSONObject, "url", aVar.url);
        }
        String str6 = aVar.aqF;
        if (str6 != null && !str6.equals("")) {
            C15548ac.putValue(jSONObject, "appLink", aVar.aqF);
        }
        String str7 = aVar.icon;
        if (str7 != null && !str7.equals("")) {
            C15548ac.putValue(jSONObject, RemoteMessageConst.Notification.ICON, aVar.icon);
        }
        String str8 = aVar.f59453tU;
        if (str8 != null && !str8.equals("")) {
            C15548ac.putValue(jSONObject, "desc", aVar.f59453tU);
        }
        String str9 = aVar.appId;
        if (str9 != null && !str9.equals("")) {
            C15548ac.putValue(jSONObject, "appId", aVar.appId);
        }
        String str10 = aVar.aqG;
        if (str10 != null && !str10.equals("")) {
            C15548ac.putValue(jSONObject, "marketUri", aVar.aqG);
        }
        boolean z = aVar.aqH;
        if (z) {
            C15548ac.putValue(jSONObject, "disableLandingPageDeepLink", z);
        }
        boolean z2 = aVar.aqI;
        if (z2) {
            C15548ac.putValue(jSONObject, "isLandscapeSupported", z2);
        }
        boolean z3 = aVar.aqJ;
        if (z3) {
            C15548ac.putValue(jSONObject, "isFromLive", z3);
        }
        return jSONObject;
    }
}
