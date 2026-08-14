package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.core.webview.p1139d.C15248a;
import com.kwad.sdk.utils.C15548ac;
import com.taobao.accs.common.Constants;
import com.taobao.login4android.biz.alipaysso.AlipayConstant;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.ga */
/* JADX INFO: loaded from: classes5.dex */
public final class C14719ga implements InterfaceC14990d<C15248a.a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67559a((C15248a.a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67560b((C15248a.a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67559a(C15248a.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.SDKVersion = jSONObject.optString("SDKVersion");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(aVar.SDKVersion)) {
            aVar.SDKVersion = "";
        }
        aVar.SDKVersionCode = jSONObject.optInt("SDKVersionCode");
        aVar.aWn = jSONObject.optString("tkVersion");
        if (obj.toString().equals(aVar.aWn)) {
            aVar.aWn = "";
        }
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
        aVar.bda = jSONObject.optString("globalId");
        if (obj.toString().equals(aVar.bda)) {
            aVar.bda = "";
        }
        aVar.aXb = jSONObject.optString("eGid");
        if (obj.toString().equals(aVar.aXb)) {
            aVar.aXb = "";
        }
        aVar.aXa = jSONObject.optString("deviceSig");
        if (obj.toString().equals(aVar.aXa)) {
            aVar.aXa = "";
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
        aVar.f59660Nq = jSONObject.optString("deviceBrand");
        if (obj.toString().equals(aVar.f59660Nq)) {
            aVar.f59660Nq = "";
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
        aVar.f59663Un = jSONObject.optString("locale");
        if (obj.toString().equals(aVar.f59663Un)) {
            aVar.f59663Un = "";
        }
        aVar.bdb = jSONObject.optString(AlipayConstant.SSO_ALIPAY_UUID_KEY);
        if (obj.toString().equals(aVar.bdb)) {
            aVar.bdb = "";
        }
        aVar.bdc = jSONObject.optBoolean("isDynamic");
        aVar.f59662Sq = jSONObject.optInt("screenWidth");
        aVar.f59661Sp = jSONObject.optInt("screenHeight");
        aVar.aQZ = jSONObject.optString("imei");
        if (obj.toString().equals(aVar.aQZ)) {
            aVar.aQZ = "";
        }
        aVar.aRa = jSONObject.optString("oaid");
        if (obj.toString().equals(aVar.aRa)) {
            aVar.aRa = "";
        }
        aVar.aWY = jSONObject.optString("androidId");
        if (obj.toString().equals(aVar.aWY)) {
            aVar.aWY = "";
        }
        aVar.aXo = jSONObject.optString("mac");
        if (obj.toString().equals(aVar.aXo)) {
            aVar.aXo = "";
        }
        aVar.aqA = jSONObject.optInt("statusBarHeight");
        aVar.aqB = jSONObject.optInt("titleBarHeight");
        aVar.bdd = jSONObject.optString("bridgeVersion");
        if (obj.toString().equals(aVar.bdd)) {
            aVar.bdd = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67560b(C15248a.a aVar, JSONObject jSONObject) {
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
        String str2 = aVar.aWn;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "tkVersion", aVar.aWn);
        }
        String str3 = aVar.sdkApiVersion;
        if (str3 != null && !str3.equals("")) {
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
        String str4 = aVar.appVersion;
        if (str4 != null && !str4.equals("")) {
            C15548ac.putValue(jSONObject, "appVersion", aVar.appVersion);
        }
        String str5 = aVar.appName;
        if (str5 != null && !str5.equals("")) {
            C15548ac.putValue(jSONObject, "appName", aVar.appName);
        }
        String str6 = aVar.appId;
        if (str6 != null && !str6.equals("")) {
            C15548ac.putValue(jSONObject, "appId", aVar.appId);
        }
        String str7 = aVar.bda;
        if (str7 != null && !str7.equals("")) {
            C15548ac.putValue(jSONObject, "globalId", aVar.bda);
        }
        String str8 = aVar.aXb;
        if (str8 != null && !str8.equals("")) {
            C15548ac.putValue(jSONObject, "eGid", aVar.aXb);
        }
        String str9 = aVar.aXa;
        if (str9 != null && !str9.equals("")) {
            C15548ac.putValue(jSONObject, "deviceSig", aVar.aXa);
        }
        String str10 = aVar.aqu;
        if (str10 != null && !str10.equals("")) {
            C15548ac.putValue(jSONObject, "networkType", aVar.aqu);
        }
        String str11 = aVar.aqv;
        if (str11 != null && !str11.equals("")) {
            C15548ac.putValue(jSONObject, "manufacturer", aVar.aqv);
        }
        String str12 = aVar.model;
        if (str12 != null && !str12.equals("")) {
            C15548ac.putValue(jSONObject, "model", aVar.model);
        }
        String str13 = aVar.f59660Nq;
        if (str13 != null && !str13.equals("")) {
            C15548ac.putValue(jSONObject, "deviceBrand", aVar.f59660Nq);
        }
        int i4 = aVar.aqw;
        if (i4 != 0) {
            C15548ac.putValue(jSONObject, Constants.KEY_OS_TYPE, i4);
        }
        String str14 = aVar.aqx;
        if (str14 != null && !str14.equals("")) {
            C15548ac.putValue(jSONObject, "systemVersion", aVar.aqx);
        }
        int i5 = aVar.aqy;
        if (i5 != 0) {
            C15548ac.putValue(jSONObject, "osApi", i5);
        }
        String str15 = aVar.aqz;
        if (str15 != null && !str15.equals("")) {
            C15548ac.putValue(jSONObject, "language", aVar.aqz);
        }
        String str16 = aVar.f59663Un;
        if (str16 != null && !str16.equals("")) {
            C15548ac.putValue(jSONObject, "locale", aVar.f59663Un);
        }
        String str17 = aVar.bdb;
        if (str17 != null && !str17.equals("")) {
            C15548ac.putValue(jSONObject, AlipayConstant.SSO_ALIPAY_UUID_KEY, aVar.bdb);
        }
        boolean z = aVar.bdc;
        if (z) {
            C15548ac.putValue(jSONObject, "isDynamic", z);
        }
        int i6 = aVar.f59662Sq;
        if (i6 != 0) {
            C15548ac.putValue(jSONObject, "screenWidth", i6);
        }
        int i7 = aVar.f59661Sp;
        if (i7 != 0) {
            C15548ac.putValue(jSONObject, "screenHeight", i7);
        }
        String str18 = aVar.aQZ;
        if (str18 != null && !str18.equals("")) {
            C15548ac.putValue(jSONObject, "imei", aVar.aQZ);
        }
        String str19 = aVar.aRa;
        if (str19 != null && !str19.equals("")) {
            C15548ac.putValue(jSONObject, "oaid", aVar.aRa);
        }
        String str20 = aVar.aWY;
        if (str20 != null && !str20.equals("")) {
            C15548ac.putValue(jSONObject, "androidId", aVar.aWY);
        }
        String str21 = aVar.aXo;
        if (str21 != null && !str21.equals("")) {
            C15548ac.putValue(jSONObject, "mac", aVar.aXo);
        }
        int i8 = aVar.aqA;
        if (i8 != 0) {
            C15548ac.putValue(jSONObject, "statusBarHeight", i8);
        }
        int i9 = aVar.aqB;
        if (i9 != 0) {
            C15548ac.putValue(jSONObject, "titleBarHeight", i9);
        }
        String str22 = aVar.bdd;
        if (str22 != null && !str22.equals("")) {
            C15548ac.putValue(jSONObject, "bridgeVersion", aVar.bdd);
        }
        return jSONObject;
    }
}
