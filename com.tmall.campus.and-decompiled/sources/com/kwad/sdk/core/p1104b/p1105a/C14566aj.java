package com.kwad.sdk.core.p1104b.p1105a;

import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.huawei.updatesdk.service.otaupdate.UpdateKey;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.core.adlog.C14543a;
import com.kwad.sdk.core.adlog.p1103c.C14553a;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.C15548ac;
import org.android.agoo.common.AgooConstants;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.aj */
/* JADX INFO: loaded from: classes5.dex */
public final class C14566aj implements InterfaceC14990d<C14553a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67270a((C14553a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67271b((C14553a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67270a(C14553a c14553a, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        AdTemplate adTemplate = new AdTemplate();
        c14553a.adTemplate = adTemplate;
        adTemplate.parseJson(jSONObject.optJSONObject("adTemplate"));
        c14553a.aMe = jSONObject.optJSONObject(AgooConstants.MESSAGE_EXT);
        c14553a.aKI = jSONObject.optInt("adActionType");
        c14553a.aMf = jSONObject.optInt("photoPlaySecond");
        c14553a.aMg = jSONObject.optInt("awardReceiveStage");
        c14553a.f59594nm = jSONObject.optInt("itemClickType");
        c14553a.aMh = jSONObject.optInt("itemCloseType");
        c14553a.aMi = jSONObject.optInt("elementType");
        c14553a.aMj = jSONObject.optString("adRenderArea");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(c14553a.aMj)) {
            c14553a.aMj = "";
        }
        c14553a.aMk = jSONObject.optLong("highestLossPrice");
        c14553a.aMl = jSONObject.optInt("impFailReason");
        c14553a.aMm = jSONObject.optLong("winEcpm");
        c14553a.adnType = jSONObject.optInt("adnType");
        c14553a.adnName = jSONObject.optString(MediationConstant.KEY_ADN_NAME);
        if (obj.toString().equals(c14553a.adnName)) {
            c14553a.adnName = "";
        }
        c14553a.aMn = jSONObject.optString("adnAdvertiser");
        if (obj.toString().equals(c14553a.aMn)) {
            c14553a.aMn = "";
        }
        c14553a.aMo = jSONObject.optString("adnTitle");
        if (obj.toString().equals(c14553a.aMo)) {
            c14553a.aMo = "";
        }
        c14553a.aMp = jSONObject.optString("adnRequestId");
        if (obj.toString().equals(c14553a.aMp)) {
            c14553a.aMp = "";
        }
        c14553a.aMq = jSONObject.optInt("adnShowType");
        c14553a.aMr = jSONObject.optInt("adnClickType");
        c14553a.adnMaterialType = jSONObject.optInt("adnMaterialType");
        c14553a.adnMaterialUrl = jSONObject.optString("adnMaterialUrl");
        if (obj.toString().equals(c14553a.adnMaterialUrl)) {
            c14553a.adnMaterialUrl = "";
        }
        c14553a.aMs = jSONObject.optInt("retainCodeType");
        c14553a.f59592Ra = jSONObject.optInt("photoSizeStyle");
        c14553a.f59589QY = jSONObject.optString("payload");
        if (obj.toString().equals(c14553a.f59589QY)) {
            c14553a.f59589QY = "";
        }
        c14553a.aMt = jSONObject.optInt("deeplinkType");
        c14553a.aMu = jSONObject.optString("deeplinkAppName");
        if (obj.toString().equals(c14553a.aMu)) {
            c14553a.aMu = "";
        }
        c14553a.aMv = jSONObject.optInt("deeplinkFailedReason");
        c14553a.downloadSource = jSONObject.optInt("downloadSource");
        c14553a.aMw = jSONObject.optInt("isPackageChanged");
        c14553a.aMx = jSONObject.optString("installedFrom");
        if (obj.toString().equals(c14553a.aMx)) {
            c14553a.aMx = "";
        }
        c14553a.aMy = jSONObject.optString("downloadFailedReason");
        if (obj.toString().equals(c14553a.aMy)) {
            c14553a.aMy = "";
        }
        c14553a.aMz = jSONObject.optInt("isChangedEndcard");
        c14553a.aMA = jSONObject.optInt("adAggPageSource");
        c14553a.aMB = jSONObject.optString("serverPackageName");
        if (obj.toString().equals(c14553a.aMB)) {
            c14553a.aMB = "";
        }
        c14553a.aMC = jSONObject.optString("installedPackageName");
        if (obj.toString().equals(c14553a.aMC)) {
            c14553a.aMC = "";
        }
        c14553a.aMD = jSONObject.optInt("closeButtonImpressionTime");
        c14553a.aME = jSONObject.optInt("closeButtonClickTime");
        c14553a.aMF = jSONObject.optLong("landingPageLoadedDuration");
        c14553a.f59591RD = jSONObject.optLong("leaveTime");
        c14553a.aMG = jSONObject.optLong("adItemClickBackDuration");
        c14553a.aMH = jSONObject.optInt("appStorePageType");
        c14553a.aMI = jSONObject.optInt("installStatus");
        c14553a.downloadStatus = jSONObject.optInt(UpdateKey.MARKET_DLD_STATUS);
        c14553a.aMJ = jSONObject.optInt("downloadCardType");
        C14543a.a aVar = new C14543a.a();
        c14553a.f59590QZ = aVar;
        aVar.parseJson(jSONObject.optJSONObject("clientExtData"));
        c14553a.ads = jSONObject.optInt("landingPageType");
        c14553a.f59597zV = jSONObject.optLong("playedDuration");
        c14553a.aMK = jSONObject.optInt("playedRate");
        c14553a.aML = jSONObject.optInt("adOrder");
        c14553a.f59588QX = jSONObject.optInt("adInterstitialSource");
        c14553a.f59596np = jSONObject.optDouble("splashShakeAcceleration");
        c14553a.aMM = jSONObject.optString("splashInteractionRotateAngle");
        if (obj.toString().equals(c14553a.aMM)) {
            c14553a.aMM = "";
        }
        c14553a.aMN = jSONObject.optInt("downloadInstallType");
        c14553a.aMO = jSONObject.optInt("businessSceneType");
        c14553a.adxResult = jSONObject.optInt("adxResult");
        c14553a.aMP = jSONObject.optInt("fingerSwipeType");
        c14553a.aMQ = jSONObject.optInt("fingerSwipeDistance");
        c14553a.aMR = jSONObject.optInt("finger_swipe_angle");
        c14553a.f59593Rb = jSONObject.optInt("triggerType");
        c14553a.aMS = jSONObject.optInt("cardCloseType");
        c14553a.aMT = jSONObject.optString("clientPkFailAdInfo");
        if (obj.toString().equals(c14553a.aMT)) {
            c14553a.aMT = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67271b(C14553a c14553a, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        C15548ac.m70816a(jSONObject, "adTemplate", c14553a.adTemplate);
        C15548ac.putValue(jSONObject, AgooConstants.MESSAGE_EXT, c14553a.aMe);
        int i = c14553a.aKI;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "adActionType", i);
        }
        int i2 = c14553a.aMf;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "photoPlaySecond", i2);
        }
        int i3 = c14553a.aMg;
        if (i3 != 0) {
            C15548ac.putValue(jSONObject, "awardReceiveStage", i3);
        }
        int i4 = c14553a.f59594nm;
        if (i4 != 0) {
            C15548ac.putValue(jSONObject, "itemClickType", i4);
        }
        int i5 = c14553a.aMh;
        if (i5 != 0) {
            C15548ac.putValue(jSONObject, "itemCloseType", i5);
        }
        int i6 = c14553a.aMi;
        if (i6 != 0) {
            C15548ac.putValue(jSONObject, "elementType", i6);
        }
        String str = c14553a.aMj;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "adRenderArea", c14553a.aMj);
        }
        long j = c14553a.aMk;
        if (j != 0) {
            C15548ac.putValue(jSONObject, "highestLossPrice", j);
        }
        int i7 = c14553a.aMl;
        if (i7 != 0) {
            C15548ac.putValue(jSONObject, "impFailReason", i7);
        }
        long j2 = c14553a.aMm;
        if (j2 != 0) {
            C15548ac.putValue(jSONObject, "winEcpm", j2);
        }
        int i8 = c14553a.adnType;
        if (i8 != 0) {
            C15548ac.putValue(jSONObject, "adnType", i8);
        }
        String str2 = c14553a.adnName;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, MediationConstant.KEY_ADN_NAME, c14553a.adnName);
        }
        String str3 = c14553a.aMn;
        if (str3 != null && !str3.equals("")) {
            C15548ac.putValue(jSONObject, "adnAdvertiser", c14553a.aMn);
        }
        String str4 = c14553a.aMo;
        if (str4 != null && !str4.equals("")) {
            C15548ac.putValue(jSONObject, "adnTitle", c14553a.aMo);
        }
        String str5 = c14553a.aMp;
        if (str5 != null && !str5.equals("")) {
            C15548ac.putValue(jSONObject, "adnRequestId", c14553a.aMp);
        }
        int i9 = c14553a.aMq;
        if (i9 != 0) {
            C15548ac.putValue(jSONObject, "adnShowType", i9);
        }
        int i10 = c14553a.aMr;
        if (i10 != 0) {
            C15548ac.putValue(jSONObject, "adnClickType", i10);
        }
        int i11 = c14553a.adnMaterialType;
        if (i11 != 0) {
            C15548ac.putValue(jSONObject, "adnMaterialType", i11);
        }
        String str6 = c14553a.adnMaterialUrl;
        if (str6 != null && !str6.equals("")) {
            C15548ac.putValue(jSONObject, "adnMaterialUrl", c14553a.adnMaterialUrl);
        }
        int i12 = c14553a.aMs;
        if (i12 != 0) {
            C15548ac.putValue(jSONObject, "retainCodeType", i12);
        }
        int i13 = c14553a.f59592Ra;
        if (i13 != 0) {
            C15548ac.putValue(jSONObject, "photoSizeStyle", i13);
        }
        String str7 = c14553a.f59589QY;
        if (str7 != null && !str7.equals("")) {
            C15548ac.putValue(jSONObject, "payload", c14553a.f59589QY);
        }
        int i14 = c14553a.aMt;
        if (i14 != 0) {
            C15548ac.putValue(jSONObject, "deeplinkType", i14);
        }
        String str8 = c14553a.aMu;
        if (str8 != null && !str8.equals("")) {
            C15548ac.putValue(jSONObject, "deeplinkAppName", c14553a.aMu);
        }
        int i15 = c14553a.aMv;
        if (i15 != 0) {
            C15548ac.putValue(jSONObject, "deeplinkFailedReason", i15);
        }
        int i16 = c14553a.downloadSource;
        if (i16 != 0) {
            C15548ac.putValue(jSONObject, "downloadSource", i16);
        }
        int i17 = c14553a.aMw;
        if (i17 != 0) {
            C15548ac.putValue(jSONObject, "isPackageChanged", i17);
        }
        String str9 = c14553a.aMx;
        if (str9 != null && !str9.equals("")) {
            C15548ac.putValue(jSONObject, "installedFrom", c14553a.aMx);
        }
        String str10 = c14553a.aMy;
        if (str10 != null && !str10.equals("")) {
            C15548ac.putValue(jSONObject, "downloadFailedReason", c14553a.aMy);
        }
        int i18 = c14553a.aMz;
        if (i18 != 0) {
            C15548ac.putValue(jSONObject, "isChangedEndcard", i18);
        }
        int i19 = c14553a.aMA;
        if (i19 != 0) {
            C15548ac.putValue(jSONObject, "adAggPageSource", i19);
        }
        String str11 = c14553a.aMB;
        if (str11 != null && !str11.equals("")) {
            C15548ac.putValue(jSONObject, "serverPackageName", c14553a.aMB);
        }
        String str12 = c14553a.aMC;
        if (str12 != null && !str12.equals("")) {
            C15548ac.putValue(jSONObject, "installedPackageName", c14553a.aMC);
        }
        int i20 = c14553a.aMD;
        if (i20 != 0) {
            C15548ac.putValue(jSONObject, "closeButtonImpressionTime", i20);
        }
        int i21 = c14553a.aME;
        if (i21 != 0) {
            C15548ac.putValue(jSONObject, "closeButtonClickTime", i21);
        }
        long j3 = c14553a.aMF;
        if (j3 != 0) {
            C15548ac.putValue(jSONObject, "landingPageLoadedDuration", j3);
        }
        long j4 = c14553a.f59591RD;
        if (j4 != 0) {
            C15548ac.putValue(jSONObject, "leaveTime", j4);
        }
        long j5 = c14553a.aMG;
        if (j5 != 0) {
            C15548ac.putValue(jSONObject, "adItemClickBackDuration", j5);
        }
        int i22 = c14553a.aMH;
        if (i22 != 0) {
            C15548ac.putValue(jSONObject, "appStorePageType", i22);
        }
        int i23 = c14553a.aMI;
        if (i23 != 0) {
            C15548ac.putValue(jSONObject, "installStatus", i23);
        }
        int i24 = c14553a.downloadStatus;
        if (i24 != 0) {
            C15548ac.putValue(jSONObject, UpdateKey.MARKET_DLD_STATUS, i24);
        }
        int i25 = c14553a.aMJ;
        if (i25 != 0) {
            C15548ac.putValue(jSONObject, "downloadCardType", i25);
        }
        C15548ac.m70816a(jSONObject, "clientExtData", c14553a.f59590QZ);
        int i26 = c14553a.ads;
        if (i26 != 0) {
            C15548ac.putValue(jSONObject, "landingPageType", i26);
        }
        long j6 = c14553a.f59597zV;
        if (j6 != 0) {
            C15548ac.putValue(jSONObject, "playedDuration", j6);
        }
        int i27 = c14553a.aMK;
        if (i27 != 0) {
            C15548ac.putValue(jSONObject, "playedRate", i27);
        }
        int i28 = c14553a.aML;
        if (i28 != 0) {
            C15548ac.putValue(jSONObject, "adOrder", i28);
        }
        int i29 = c14553a.f59588QX;
        if (i29 != 0) {
            C15548ac.putValue(jSONObject, "adInterstitialSource", i29);
        }
        double d = c14553a.f59596np;
        if (d != 0.0d) {
            C15548ac.putValue(jSONObject, "splashShakeAcceleration", d);
        }
        String str13 = c14553a.aMM;
        if (str13 != null && !str13.equals("")) {
            C15548ac.putValue(jSONObject, "splashInteractionRotateAngle", c14553a.aMM);
        }
        int i30 = c14553a.aMN;
        if (i30 != 0) {
            C15548ac.putValue(jSONObject, "downloadInstallType", i30);
        }
        int i31 = c14553a.aMO;
        if (i31 != 0) {
            C15548ac.putValue(jSONObject, "businessSceneType", i31);
        }
        int i32 = c14553a.adxResult;
        if (i32 != 0) {
            C15548ac.putValue(jSONObject, "adxResult", i32);
        }
        int i33 = c14553a.aMP;
        if (i33 != 0) {
            C15548ac.putValue(jSONObject, "fingerSwipeType", i33);
        }
        int i34 = c14553a.aMQ;
        if (i34 != 0) {
            C15548ac.putValue(jSONObject, "fingerSwipeDistance", i34);
        }
        int i35 = c14553a.aMR;
        if (i35 != 0) {
            C15548ac.putValue(jSONObject, "finger_swipe_angle", i35);
        }
        int i36 = c14553a.f59593Rb;
        if (i36 != 0) {
            C15548ac.putValue(jSONObject, "triggerType", i36);
        }
        int i37 = c14553a.aMS;
        if (i37 != 0) {
            C15548ac.putValue(jSONObject, "cardCloseType", i37);
        }
        String str14 = c14553a.aMT;
        if (str14 != null && !str14.equals("")) {
            C15548ac.putValue(jSONObject, "clientPkFailAdInfo", c14553a.aMT);
        }
        return jSONObject;
    }
}
