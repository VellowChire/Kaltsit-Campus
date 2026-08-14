package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.core.request.model.C15125b;
import com.kwad.sdk.utils.C15548ac;
import com.taobao.accs.common.Constants;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.dy */
/* JADX INFO: loaded from: classes5.dex */
public final class C14662dy implements InterfaceC14990d<C15125b> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67451a((C15125b) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67452b((C15125b) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67451a(C15125b c15125b, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c15125b.aQZ = jSONObject.optString("imei");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(c15125b.aQZ)) {
            c15125b.aQZ = "";
        }
        c15125b.aWR = jSONObject.optString("imei1");
        if (obj.toString().equals(c15125b.aWR)) {
            c15125b.aWR = "";
        }
        c15125b.aWS = jSONObject.optString("imei2");
        if (obj.toString().equals(c15125b.aWS)) {
            c15125b.aWS = "";
        }
        c15125b.aWT = jSONObject.optString("meid");
        if (obj.toString().equals(c15125b.aWT)) {
            c15125b.aWT = "";
        }
        c15125b.aRa = jSONObject.optString("oaid");
        if (obj.toString().equals(c15125b.aRa)) {
            c15125b.aRa = "";
        }
        c15125b.aWU = jSONObject.optString("appMkt");
        if (obj.toString().equals(c15125b.aWU)) {
            c15125b.aWU = "";
        }
        c15125b.aWV = jSONObject.optString("appMktParam");
        if (obj.toString().equals(c15125b.aWV)) {
            c15125b.aWV = "";
        }
        c15125b.f59637Ns = jSONObject.optString("romName");
        if (obj.toString().equals(c15125b.f59637Ns)) {
            c15125b.f59637Ns = "";
        }
        c15125b.aqw = jSONObject.optInt(Constants.KEY_OS_TYPE);
        c15125b.aqy = jSONObject.optInt("osApi");
        c15125b.f59636Nr = jSONObject.optString("osVersion");
        if (obj.toString().equals(c15125b.f59636Nr)) {
            c15125b.f59636Nr = "";
        }
        c15125b.aqz = jSONObject.optString("language");
        if (obj.toString().equals(c15125b.aqz)) {
            c15125b.aqz = "";
        }
        c15125b.f59640Sq = jSONObject.optInt("screenWidth");
        c15125b.f59639Sp = jSONObject.optInt("screenHeight");
        c15125b.aWW = jSONObject.optInt("deviceWidth");
        c15125b.aWX = jSONObject.optInt("deviceHeight");
        c15125b.aWY = jSONObject.optString("androidId");
        if (obj.toString().equals(c15125b.aWY)) {
            c15125b.aWY = "";
        }
        c15125b.f59638Nt = jSONObject.optString("deviceId");
        if (obj.toString().equals(c15125b.f59638Nt)) {
            c15125b.f59638Nt = "";
        }
        c15125b.aWZ = jSONObject.optString("deviceVendor");
        if (obj.toString().equals(c15125b.aWZ)) {
            c15125b.aWZ = "";
        }
        c15125b.apb = jSONObject.optInt("platform");
        c15125b.f59634Np = jSONObject.optString("deviceModel");
        if (obj.toString().equals(c15125b.f59634Np)) {
            c15125b.f59634Np = "";
        }
        c15125b.f59635Nq = jSONObject.optString("deviceBrand");
        if (obj.toString().equals(c15125b.f59635Nq)) {
            c15125b.f59635Nq = "";
        }
        c15125b.aXa = jSONObject.optString("deviceSig");
        if (obj.toString().equals(c15125b.aXa)) {
            c15125b.aXa = "";
        }
        c15125b.aXb = jSONObject.optString("eGid");
        if (obj.toString().equals(c15125b.aXb)) {
            c15125b.aXb = "";
        }
        c15125b.aXc = jSONObject.optJSONArray("appPackageName");
        c15125b.aXd = jSONObject.optString("uaidToken");
        if (obj.toString().equals(c15125b.aXd)) {
            c15125b.aXd = "";
        }
        c15125b.uaid = jSONObject.optString("uaid");
        if (obj.toString().equals(c15125b.uaid)) {
            c15125b.uaid = "";
        }
        c15125b.aXe = jSONObject.optString("arch");
        if (obj.toString().equals(c15125b.aXe)) {
            c15125b.aXe = "";
        }
        c15125b.aXf = jSONObject.optInt("screenDirection");
        c15125b.aXg = jSONObject.optString("kwaiVersionName");
        if (obj.toString().equals(c15125b.aXg)) {
            c15125b.aXg = "";
        }
        c15125b.aXh = jSONObject.optString("kwaiNebulaVersionName");
        if (obj.toString().equals(c15125b.aXh)) {
            c15125b.aXh = "";
        }
        c15125b.aXi = jSONObject.optString("wechatVersionName");
        if (obj.toString().equals(c15125b.aXi)) {
            c15125b.aXi = "";
        }
        c15125b.aXj = jSONObject.optLong("sourceFlag");
        c15125b.aXk = jSONObject.optString("systemBootTime");
        if (obj.toString().equals(c15125b.aXk)) {
            c15125b.aXk = "";
        }
        c15125b.aXl = jSONObject.optString("systemUpdateTime");
        if (obj.toString().equals(c15125b.aXl)) {
            c15125b.aXl = "";
        }
        c15125b.aXm = jSONObject.optInt("probeBatch");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67452b(C15125b c15125b, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = c15125b.aQZ;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "imei", c15125b.aQZ);
        }
        String str2 = c15125b.aWR;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "imei1", c15125b.aWR);
        }
        String str3 = c15125b.aWS;
        if (str3 != null && !str3.equals("")) {
            C15548ac.putValue(jSONObject, "imei2", c15125b.aWS);
        }
        String str4 = c15125b.aWT;
        if (str4 != null && !str4.equals("")) {
            C15548ac.putValue(jSONObject, "meid", c15125b.aWT);
        }
        String str5 = c15125b.aRa;
        if (str5 != null && !str5.equals("")) {
            C15548ac.putValue(jSONObject, "oaid", c15125b.aRa);
        }
        String str6 = c15125b.aWU;
        if (str6 != null && !str6.equals("")) {
            C15548ac.putValue(jSONObject, "appMkt", c15125b.aWU);
        }
        String str7 = c15125b.aWV;
        if (str7 != null && !str7.equals("")) {
            C15548ac.putValue(jSONObject, "appMktParam", c15125b.aWV);
        }
        String str8 = c15125b.f59637Ns;
        if (str8 != null && !str8.equals("")) {
            C15548ac.putValue(jSONObject, "romName", c15125b.f59637Ns);
        }
        int i = c15125b.aqw;
        if (i != 0) {
            C15548ac.putValue(jSONObject, Constants.KEY_OS_TYPE, i);
        }
        int i2 = c15125b.aqy;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "osApi", i2);
        }
        String str9 = c15125b.f59636Nr;
        if (str9 != null && !str9.equals("")) {
            C15548ac.putValue(jSONObject, "osVersion", c15125b.f59636Nr);
        }
        String str10 = c15125b.aqz;
        if (str10 != null && !str10.equals("")) {
            C15548ac.putValue(jSONObject, "language", c15125b.aqz);
        }
        int i3 = c15125b.f59640Sq;
        if (i3 != 0) {
            C15548ac.putValue(jSONObject, "screenWidth", i3);
        }
        int i4 = c15125b.f59639Sp;
        if (i4 != 0) {
            C15548ac.putValue(jSONObject, "screenHeight", i4);
        }
        int i5 = c15125b.aWW;
        if (i5 != 0) {
            C15548ac.putValue(jSONObject, "deviceWidth", i5);
        }
        int i6 = c15125b.aWX;
        if (i6 != 0) {
            C15548ac.putValue(jSONObject, "deviceHeight", i6);
        }
        String str11 = c15125b.aWY;
        if (str11 != null && !str11.equals("")) {
            C15548ac.putValue(jSONObject, "androidId", c15125b.aWY);
        }
        String str12 = c15125b.f59638Nt;
        if (str12 != null && !str12.equals("")) {
            C15548ac.putValue(jSONObject, "deviceId", c15125b.f59638Nt);
        }
        String str13 = c15125b.aWZ;
        if (str13 != null && !str13.equals("")) {
            C15548ac.putValue(jSONObject, "deviceVendor", c15125b.aWZ);
        }
        int i7 = c15125b.apb;
        if (i7 != 0) {
            C15548ac.putValue(jSONObject, "platform", i7);
        }
        String str14 = c15125b.f59634Np;
        if (str14 != null && !str14.equals("")) {
            C15548ac.putValue(jSONObject, "deviceModel", c15125b.f59634Np);
        }
        String str15 = c15125b.f59635Nq;
        if (str15 != null && !str15.equals("")) {
            C15548ac.putValue(jSONObject, "deviceBrand", c15125b.f59635Nq);
        }
        String str16 = c15125b.aXa;
        if (str16 != null && !str16.equals("")) {
            C15548ac.putValue(jSONObject, "deviceSig", c15125b.aXa);
        }
        String str17 = c15125b.aXb;
        if (str17 != null && !str17.equals("")) {
            C15548ac.putValue(jSONObject, "eGid", c15125b.aXb);
        }
        C15548ac.putValue(jSONObject, "appPackageName", c15125b.aXc);
        String str18 = c15125b.aXd;
        if (str18 != null && !str18.equals("")) {
            C15548ac.putValue(jSONObject, "uaidToken", c15125b.aXd);
        }
        String str19 = c15125b.uaid;
        if (str19 != null && !str19.equals("")) {
            C15548ac.putValue(jSONObject, "uaid", c15125b.uaid);
        }
        String str20 = c15125b.aXe;
        if (str20 != null && !str20.equals("")) {
            C15548ac.putValue(jSONObject, "arch", c15125b.aXe);
        }
        int i8 = c15125b.aXf;
        if (i8 != 0) {
            C15548ac.putValue(jSONObject, "screenDirection", i8);
        }
        String str21 = c15125b.aXg;
        if (str21 != null && !str21.equals("")) {
            C15548ac.putValue(jSONObject, "kwaiVersionName", c15125b.aXg);
        }
        String str22 = c15125b.aXh;
        if (str22 != null && !str22.equals("")) {
            C15548ac.putValue(jSONObject, "kwaiNebulaVersionName", c15125b.aXh);
        }
        String str23 = c15125b.aXi;
        if (str23 != null && !str23.equals("")) {
            C15548ac.putValue(jSONObject, "wechatVersionName", c15125b.aXi);
        }
        long j = c15125b.aXj;
        if (j != 0) {
            C15548ac.putValue(jSONObject, "sourceFlag", j);
        }
        String str24 = c15125b.aXk;
        if (str24 != null && !str24.equals("")) {
            C15548ac.putValue(jSONObject, "systemBootTime", c15125b.aXk);
        }
        String str25 = c15125b.aXl;
        if (str25 != null && !str25.equals("")) {
            C15548ac.putValue(jSONObject, "systemUpdateTime", c15125b.aXl);
        }
        int i9 = c15125b.aXm;
        if (i9 != 0) {
            C15548ac.putValue(jSONObject, "probeBatch", i9);
        }
        return jSONObject;
    }
}
