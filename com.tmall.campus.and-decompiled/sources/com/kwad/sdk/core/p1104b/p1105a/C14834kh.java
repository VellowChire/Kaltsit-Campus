package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.webview.jshandler.C14041ah;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import com.taobao.accs.common.Constants;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.kh */
/* JADX INFO: loaded from: classes5.dex */
public final class C14834kh implements InterfaceC14990d<C14041ah.a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67789a((C14041ah.a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67790b((C14041ah.a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67789a(C14041ah.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.SDKVersion = jSONObject.optString("SDKVersion");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(aVar.SDKVersion)) {
            aVar.SDKVersion = "";
        }
        aVar.SDKVersionCode = jSONObject.optInt("SDKVersionCode");
        aVar.sdkApiVersion = jSONObject.optString("sdkApiVersion");
        if (obj.toString().equals(aVar.sdkApiVersion)) {
            aVar.sdkApiVersion = "";
        }
        aVar.sdkApiVersionCode = jSONObject.optInt("sdkApiVersionCode");
        aVar.sdkType = jSONObject.optInt("sdkType");
        aVar.appVersion = jSONObject.optString("appVersion");
        if (obj.toString().equals(aVar.appVersion)) {
            aVar.appVersion = "";
        }
        aVar.appName = jSONObject.optString("appName");
        if (obj.toString().equals(aVar.appName)) {
            aVar.appName = "";
        }
        aVar.appId = jSONObject.optString("appId");
        if (obj.toString().equals(aVar.appId)) {
            aVar.appId = "";
        }
        aVar.aqu = jSONObject.optString("networkType");
        if (obj.toString().equals(aVar.aqu)) {
            aVar.aqu = "";
        }
        aVar.aqv = jSONObject.optString("manufacturer");
        if (obj.toString().equals(aVar.aqv)) {
            aVar.aqv = "";
        }
        aVar.model = jSONObject.optString("model");
        if (obj.toString().equals(aVar.model)) {
            aVar.model = "";
        }
        aVar.f59449Nq = jSONObject.optString("deviceBrand");
        if (obj.toString().equals(aVar.f59449Nq)) {
            aVar.f59449Nq = "";
        }
        aVar.aqw = jSONObject.optInt(Constants.KEY_OS_TYPE);
        aVar.aqx = jSONObject.optString("systemVersion");
        if (obj.toString().equals(aVar.aqx)) {
            aVar.aqx = "";
        }
        aVar.aqy = jSONObject.optInt("osApi");
        aVar.aqz = jSONObject.optString("language");
        if (obj.toString().equals(aVar.aqz)) {
            aVar.aqz = "";
        }
        aVar.f59452Un = jSONObject.optString("locale");
        if (obj.toString().equals(aVar.f59452Un)) {
            aVar.f59452Un = "";
        }
        aVar.f59451Sq = jSONObject.optInt("screenWidth");
        aVar.f59450Sp = jSONObject.optInt("screenHeight");
        aVar.aqA = jSONObject.optInt("statusBarHeight");
        aVar.aqB = jSONObject.optInt("titleBarHeight");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67790b(C14041ah.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = aVar.SDKVersion;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "SDKVersion", aVar.SDKVersion);
        }
        int i = aVar.SDKVersionCode;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "SDKVersionCode", i);
        }
        String str2 = aVar.sdkApiVersion;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "sdkApiVersion", aVar.sdkApiVersion);
        }
        int i2 = aVar.sdkApiVersionCode;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "sdkApiVersionCode", i2);
        }
        int i3 = aVar.sdkType;
        if (i3 != 0) {
            C15548ac.putValue(jSONObject, "sdkType", i3);
        }
        String str3 = aVar.appVersion;
        if (str3 != null && !str3.equals("")) {
            C15548ac.putValue(jSONObject, "appVersion", aVar.appVersion);
        }
        String str4 = aVar.appName;
        if (str4 != null && !str4.equals("")) {
            C15548ac.putValue(jSONObject, "appName", aVar.appName);
        }
        String str5 = aVar.appId;
        if (str5 != null && !str5.equals("")) {
            C15548ac.putValue(jSONObject, "appId", aVar.appId);
        }
        String str6 = aVar.aqu;
        if (str6 != null && !str6.equals("")) {
            C15548ac.putValue(jSONObject, "networkType", aVar.aqu);
        }
        String str7 = aVar.aqv;
        if (str7 != null && !str7.equals("")) {
            C15548ac.putValue(jSONObject, "manufacturer", aVar.aqv);
        }
        String str8 = aVar.model;
        if (str8 != null && !str8.equals("")) {
            C15548ac.putValue(jSONObject, "model", aVar.model);
        }
        String str9 = aVar.f59449Nq;
        if (str9 != null && !str9.equals("")) {
            C15548ac.putValue(jSONObject, "deviceBrand", aVar.f59449Nq);
        }
        int i4 = aVar.aqw;
        if (i4 != 0) {
            C15548ac.putValue(jSONObject, Constants.KEY_OS_TYPE, i4);
        }
        String str10 = aVar.aqx;
        if (str10 != null && !str10.equals("")) {
            C15548ac.putValue(jSONObject, "systemVersion", aVar.aqx);
        }
        int i5 = aVar.aqy;
        if (i5 != 0) {
            C15548ac.putValue(jSONObject, "osApi", i5);
        }
        String str11 = aVar.aqz;
        if (str11 != null && !str11.equals("")) {
            C15548ac.putValue(jSONObject, "language", aVar.aqz);
        }
        String str12 = aVar.f59452Un;
        if (str12 != null && !str12.equals("")) {
            C15548ac.putValue(jSONObject, "locale", aVar.f59452Un);
        }
        int i6 = aVar.f59451Sq;
        if (i6 != 0) {
            C15548ac.putValue(jSONObject, "screenWidth", i6);
        }
        int i7 = aVar.f59450Sp;
        if (i7 != 0) {
            C15548ac.putValue(jSONObject, "screenHeight", i7);
        }
        int i8 = aVar.aqA;
        if (i8 != 0) {
            C15548ac.putValue(jSONObject, "statusBarHeight", i8);
        }
        int i9 = aVar.aqB;
        if (i9 != 0) {
            C15548ac.putValue(jSONObject, "titleBarHeight", i9);
        }
        return jSONObject;
    }
}
