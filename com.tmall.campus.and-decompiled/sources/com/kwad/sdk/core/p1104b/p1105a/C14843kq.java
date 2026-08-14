package com.kwad.sdk.core.p1104b.p1105a;

import com.anythink.network.p221ks.KSATConst;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.core.report.C15116n;
import com.kwad.sdk.core.scene.URLPackage;
import com.kwad.sdk.utils.C15548ac;
import com.taobao.android.riverlogger.inspector.ChannelProtocol;
import org.android.agoo.common.AgooConstants;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.kq */
/* JADX INFO: loaded from: classes5.dex */
public final class C14843kq implements InterfaceC14990d<C15116n> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67807a((C15116n) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67808b((C15116n) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67807a(C15116n c15116n, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c15116n.timestamp = jSONObject.optLong("timestamp");
        c15116n.sessionId = jSONObject.optString(ChannelProtocol.SessionId);
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(c15116n.sessionId)) {
            c15116n.sessionId = "";
        }
        c15116n.f59631OT = jSONObject.optLong("seq");
        c15116n.aVs = jSONObject.optLong("listId");
        c15116n.actionType = jSONObject.optLong("actionType");
        c15116n.f59632QY = jSONObject.optString("payload");
        if (obj.toString().equals(c15116n.f59632QY)) {
            c15116n.f59632QY = "";
        }
        c15116n.llsid = jSONObject.optLong(KSATConst.KS_LLS_ID);
        c15116n.aVt = jSONObject.optJSONObject("extra");
        c15116n.aVu = jSONObject.optJSONObject("impAdExtra");
        c15116n.posId = jSONObject.optLong("posId");
        c15116n.contentType = jSONObject.optInt("contentType");
        c15116n.realShowType = jSONObject.optInt("realShowType");
        c15116n.photoId = jSONObject.optLong("photoId");
        c15116n.position = jSONObject.optLong("position");
        c15116n.aVv = jSONObject.optLong("serverPosition");
        c15116n.aVw = jSONObject.optLong("photoDuration");
        c15116n.aVx = jSONObject.optLong("effectivePlayDuration");
        c15116n.apv = jSONObject.optLong("playDuration");
        c15116n.blockDuration = jSONObject.optLong("blockDuration");
        c15116n.aVy = jSONObject.optLong("intervalDuration");
        c15116n.aVz = jSONObject.optLong("allIntervalDuration");
        c15116n.aVA = jSONObject.optLong("flowSdk");
        c15116n.aVB = jSONObject.optLong("blockTimes");
        c15116n.contentSourceType = jSONObject.optInt("contentSourceType", new Integer("0").intValue());
        c15116n.aMA = jSONObject.optInt("adAggPageSource");
        c15116n.entryPageSource = jSONObject.optString("entryPageSource");
        if (obj.toString().equals(c15116n.entryPageSource)) {
            c15116n.entryPageSource = "";
        }
        URLPackage uRLPackage = new URLPackage();
        c15116n.urlPackage = uRLPackage;
        uRLPackage.parseJson(jSONObject.optJSONObject("urlPackage"));
        URLPackage uRLPackage2 = new URLPackage();
        c15116n.aVC = uRLPackage2;
        uRLPackage2.parseJson(jSONObject.optJSONObject("referURLPackage"));
        c15116n.authorId = jSONObject.optLong(URLPackage.KEY_AUTHOR_ID);
        c15116n.aVD = jSONObject.optString("photoSize");
        if (obj.toString().equals(c15116n.aVD)) {
            c15116n.aVD = "";
        }
        c15116n.aVE = jSONObject.optJSONArray("appInstalled");
        c15116n.aVF = jSONObject.optJSONArray("appUninstalled");
        C15116n.a aVar = new C15116n.a();
        c15116n.aVG = aVar;
        aVar.parseJson(jSONObject.optJSONObject("clientExt"));
        c15116n.aVH = jSONObject.optInt("playerType");
        c15116n.aVI = jSONObject.optInt("uiType");
        c15116n.aVJ = jSONObject.optInt("isLeftSlipStatus", new Integer("0").intValue());
        c15116n.aqR = jSONObject.optInt("refreshType");
        c15116n.aVK = jSONObject.optInt("photoResponseType", new Integer("0").intValue());
        c15116n.aVL = jSONObject.optString("failUrl");
        if (obj.toString().equals(c15116n.aVL)) {
            c15116n.aVL = "";
        }
        c15116n.errorMsg = jSONObject.optString(MediationConstant.KEY_ERROR_MSG);
        if (obj.toString().equals(c15116n.errorMsg)) {
            c15116n.errorMsg = "";
        }
        c15116n.errorCode = jSONObject.optInt("errorCode", new Integer("0").intValue());
        c15116n.creativeId = jSONObject.optLong("creativeId");
        c15116n.aVO = jSONObject.optString("cacheFailedReason");
        if (obj.toString().equals(c15116n.aVO)) {
            c15116n.aVO = "";
        }
        c15116n.aVP = jSONObject.optJSONObject("appExt");
        c15116n.aVQ = jSONObject.optJSONArray("appRunningInfoList");
        c15116n.downloadDuration = jSONObject.optLong("downloadDuration");
        c15116n.pageType = jSONObject.optInt("pageType", new Integer("0").intValue());
        c15116n.aVR = jSONObject.optInt("speedLimitStatus");
        c15116n.aVS = jSONObject.optInt("speedLimitThreshold");
        c15116n.aVT = jSONObject.optInt("currentRealDownloadSpeed");
        c15116n.aVV = jSONObject.optJSONArray("sdkPlatform");
        c15116n.aVW = jSONObject.optBoolean("isKsUnion");
        c15116n.aVX = jSONObject.optString("trackMethodName");
        if (obj.toString().equals(c15116n.aVX)) {
            c15116n.aVX = "";
        }
        c15116n.aVY = jSONObject.optInt("viewModeType", new Integer("0").intValue());
        c15116n.clickTime = jSONObject.optLong("clickTime");
        c15116n.aWa = jSONObject.optLong("frameRenderTime");
        c15116n.aWb = jSONObject.optInt("playerEnterAction");
        c15116n.aWc = jSONObject.optString("requestUrl");
        if (obj.toString().equals(c15116n.aWc)) {
            c15116n.aWc = "";
        }
        c15116n.aWd = jSONObject.optLong("requestTotalTime");
        c15116n.aWe = jSONObject.optLong("requestResponseTime");
        c15116n.aWf = jSONObject.optLong("requestParseDataTime");
        c15116n.aWg = jSONObject.optLong("requestCallbackTime");
        c15116n.aWh = jSONObject.optString("requestFailReason");
        if (obj.toString().equals(c15116n.aWh)) {
            c15116n.aWh = "";
        }
        c15116n.ajo = jSONObject.optString("pageName");
        if (obj.toString().equals(c15116n.ajo)) {
            c15116n.ajo = "";
        }
        c15116n.ajw = jSONObject.optLong("pageCreateTime");
        c15116n.ajx = jSONObject.optLong("pageResumeTime");
        c15116n.aWi = jSONObject.optInt("trackUrlType");
        c15116n.aWj = jSONObject.optJSONArray("trackUrlList");
        c15116n.ajv = jSONObject.optLong("pageLaunchTime");
        c15116n.aWm = jSONObject.optJSONArray("appAuthorityInfoList");
        c15116n.aWn = jSONObject.optString("tkVersion");
        if (obj.toString().equals(c15116n.aWn)) {
            c15116n.aWn = "";
        }
        c15116n.aWo = jSONObject.optString("jsVersion");
        if (obj.toString().equals(c15116n.aWo)) {
            c15116n.aWo = "";
        }
        c15116n.aWp = jSONObject.optString("jsFileName");
        if (obj.toString().equals(c15116n.aWp)) {
            c15116n.aWp = "";
        }
        c15116n.aWq = jSONObject.optString("jsErrorMsg");
        if (obj.toString().equals(c15116n.aWq)) {
            c15116n.aWq = "";
        }
        c15116n.aWr = jSONObject.optString("jsConfig");
        if (obj.toString().equals(c15116n.aWr)) {
            c15116n.aWr = "";
        }
        c15116n.aWs = jSONObject.optInt("adBizType");
        c15116n.aWt = jSONObject.optString("customKey");
        if (obj.toString().equals(c15116n.aWt)) {
            c15116n.aWt = "";
        }
        c15116n.aWu = jSONObject.optString("customValue");
        if (obj.toString().equals(c15116n.aWu)) {
            c15116n.aWu = "";
        }
        c15116n.trace = jSONObject.optString(AgooConstants.MESSAGE_TRACE);
        if (obj.toString().equals(c15116n.trace)) {
            c15116n.trace = "";
        }
        c15116n.aWv = jSONObject.optInt("filterCode");
        c15116n.aWw = jSONObject.optInt("sdkVersionCode");
        c15116n.sdkVersion = jSONObject.optString("sdkVersion");
        if (obj.toString().equals(c15116n.sdkVersion)) {
            c15116n.sdkVersion = "";
        }
        c15116n.aWx = jSONObject.optString("adSdkVersion");
        if (obj.toString().equals(c15116n.aWx)) {
            c15116n.aWx = "";
        }
        c15116n.sdkApiVersion = jSONObject.optString("sdkApiVersion");
        if (obj.toString().equals(c15116n.sdkApiVersion)) {
            c15116n.sdkApiVersion = "";
        }
        c15116n.sdkType = jSONObject.optInt("sdkType");
        c15116n.aWy = jSONObject.optLong("appUseDuration");
        c15116n.aWz = jSONObject.optLong("appStartType");
        c15116n.aRP = jSONObject.optLong("sequenceNumber");
        c15116n.f59629OQ = jSONObject.optString("appColdStart");
        if (obj.toString().equals(c15116n.f59629OQ)) {
            c15116n.f59629OQ = "";
        }
        c15116n.f59630OR = jSONObject.optString("appStart");
        if (obj.toString().equals(c15116n.f59630OR)) {
            c15116n.f59630OR = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67808b(C15116n c15116n, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        long j = c15116n.timestamp;
        if (j != 0) {
            C15548ac.putValue(jSONObject, "timestamp", j);
        }
        String str = c15116n.sessionId;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, ChannelProtocol.SessionId, c15116n.sessionId);
        }
        long j2 = c15116n.f59631OT;
        if (j2 != 0) {
            C15548ac.putValue(jSONObject, "seq", j2);
        }
        long j3 = c15116n.aVs;
        if (j3 != 0) {
            C15548ac.putValue(jSONObject, "listId", j3);
        }
        long j4 = c15116n.actionType;
        if (j4 != 0) {
            C15548ac.putValue(jSONObject, "actionType", j4);
        }
        String str2 = c15116n.f59632QY;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "payload", c15116n.f59632QY);
        }
        long j5 = c15116n.llsid;
        if (j5 != 0) {
            C15548ac.putValue(jSONObject, KSATConst.KS_LLS_ID, j5);
        }
        C15548ac.putValue(jSONObject, "extra", c15116n.aVt);
        C15548ac.putValue(jSONObject, "impAdExtra", c15116n.aVu);
        long j6 = c15116n.posId;
        if (j6 != 0) {
            C15548ac.putValue(jSONObject, "posId", j6);
        }
        int i = c15116n.contentType;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "contentType", i);
        }
        int i2 = c15116n.realShowType;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "realShowType", i2);
        }
        long j7 = c15116n.photoId;
        if (j7 != 0) {
            C15548ac.putValue(jSONObject, "photoId", j7);
        }
        long j8 = c15116n.position;
        if (j8 != 0) {
            C15548ac.putValue(jSONObject, "position", j8);
        }
        long j9 = c15116n.aVv;
        if (j9 != 0) {
            C15548ac.putValue(jSONObject, "serverPosition", j9);
        }
        long j10 = c15116n.aVw;
        if (j10 != 0) {
            C15548ac.putValue(jSONObject, "photoDuration", j10);
        }
        long j11 = c15116n.aVx;
        if (j11 != 0) {
            C15548ac.putValue(jSONObject, "effectivePlayDuration", j11);
        }
        long j12 = c15116n.apv;
        if (j12 != 0) {
            C15548ac.putValue(jSONObject, "playDuration", j12);
        }
        long j13 = c15116n.blockDuration;
        if (j13 != 0) {
            C15548ac.putValue(jSONObject, "blockDuration", j13);
        }
        long j14 = c15116n.aVy;
        if (j14 != 0) {
            C15548ac.putValue(jSONObject, "intervalDuration", j14);
        }
        long j15 = c15116n.aVz;
        if (j15 != 0) {
            C15548ac.putValue(jSONObject, "allIntervalDuration", j15);
        }
        long j16 = c15116n.aVA;
        if (j16 != 0) {
            C15548ac.putValue(jSONObject, "flowSdk", j16);
        }
        long j17 = c15116n.aVB;
        if (j17 != 0) {
            C15548ac.putValue(jSONObject, "blockTimes", j17);
        }
        C15548ac.putValue(jSONObject, "contentSourceType", c15116n.contentSourceType);
        int i3 = c15116n.aMA;
        if (i3 != 0) {
            C15548ac.putValue(jSONObject, "adAggPageSource", i3);
        }
        String str3 = c15116n.entryPageSource;
        if (str3 != null && !str3.equals("")) {
            C15548ac.putValue(jSONObject, "entryPageSource", c15116n.entryPageSource);
        }
        C15548ac.m70816a(jSONObject, "urlPackage", c15116n.urlPackage);
        C15548ac.m70816a(jSONObject, "referURLPackage", c15116n.aVC);
        long j18 = c15116n.authorId;
        if (j18 != 0) {
            C15548ac.putValue(jSONObject, URLPackage.KEY_AUTHOR_ID, j18);
        }
        String str4 = c15116n.aVD;
        if (str4 != null && !str4.equals("")) {
            C15548ac.putValue(jSONObject, "photoSize", c15116n.aVD);
        }
        C15548ac.putValue(jSONObject, "appInstalled", c15116n.aVE);
        C15548ac.putValue(jSONObject, "appUninstalled", c15116n.aVF);
        C15548ac.m70816a(jSONObject, "clientExt", c15116n.aVG);
        int i4 = c15116n.aVH;
        if (i4 != 0) {
            C15548ac.putValue(jSONObject, "playerType", i4);
        }
        int i5 = c15116n.aVI;
        if (i5 != 0) {
            C15548ac.putValue(jSONObject, "uiType", i5);
        }
        C15548ac.putValue(jSONObject, "isLeftSlipStatus", c15116n.aVJ);
        int i6 = c15116n.aqR;
        if (i6 != 0) {
            C15548ac.putValue(jSONObject, "refreshType", i6);
        }
        C15548ac.putValue(jSONObject, "photoResponseType", c15116n.aVK);
        String str5 = c15116n.aVL;
        if (str5 != null && !str5.equals("")) {
            C15548ac.putValue(jSONObject, "failUrl", c15116n.aVL);
        }
        String str6 = c15116n.errorMsg;
        if (str6 != null && !str6.equals("")) {
            C15548ac.putValue(jSONObject, MediationConstant.KEY_ERROR_MSG, c15116n.errorMsg);
        }
        C15548ac.putValue(jSONObject, "errorCode", c15116n.errorCode);
        long j19 = c15116n.creativeId;
        if (j19 != 0) {
            C15548ac.putValue(jSONObject, "creativeId", j19);
        }
        String str7 = c15116n.aVO;
        if (str7 != null && !str7.equals("")) {
            C15548ac.putValue(jSONObject, "cacheFailedReason", c15116n.aVO);
        }
        C15548ac.putValue(jSONObject, "appExt", c15116n.aVP);
        C15548ac.putValue(jSONObject, "appRunningInfoList", c15116n.aVQ);
        long j20 = c15116n.downloadDuration;
        if (j20 != 0) {
            C15548ac.putValue(jSONObject, "downloadDuration", j20);
        }
        C15548ac.putValue(jSONObject, "pageType", c15116n.pageType);
        int i7 = c15116n.aVR;
        if (i7 != 0) {
            C15548ac.putValue(jSONObject, "speedLimitStatus", i7);
        }
        int i8 = c15116n.aVS;
        if (i8 != 0) {
            C15548ac.putValue(jSONObject, "speedLimitThreshold", i8);
        }
        int i9 = c15116n.aVT;
        if (i9 != 0) {
            C15548ac.putValue(jSONObject, "currentRealDownloadSpeed", i9);
        }
        C15548ac.putValue(jSONObject, "sdkPlatform", c15116n.aVV);
        boolean z = c15116n.aVW;
        if (z) {
            C15548ac.putValue(jSONObject, "isKsUnion", z);
        }
        String str8 = c15116n.aVX;
        if (str8 != null && !str8.equals("")) {
            C15548ac.putValue(jSONObject, "trackMethodName", c15116n.aVX);
        }
        C15548ac.putValue(jSONObject, "viewModeType", c15116n.aVY);
        long j21 = c15116n.clickTime;
        if (j21 != 0) {
            C15548ac.putValue(jSONObject, "clickTime", j21);
        }
        long j22 = c15116n.aWa;
        if (j22 != 0) {
            C15548ac.putValue(jSONObject, "frameRenderTime", j22);
        }
        int i10 = c15116n.aWb;
        if (i10 != 0) {
            C15548ac.putValue(jSONObject, "playerEnterAction", i10);
        }
        String str9 = c15116n.aWc;
        if (str9 != null && !str9.equals("")) {
            C15548ac.putValue(jSONObject, "requestUrl", c15116n.aWc);
        }
        long j23 = c15116n.aWd;
        if (j23 != 0) {
            C15548ac.putValue(jSONObject, "requestTotalTime", j23);
        }
        long j24 = c15116n.aWe;
        if (j24 != 0) {
            C15548ac.putValue(jSONObject, "requestResponseTime", j24);
        }
        long j25 = c15116n.aWf;
        if (j25 != 0) {
            C15548ac.putValue(jSONObject, "requestParseDataTime", j25);
        }
        long j26 = c15116n.aWg;
        if (j26 != 0) {
            C15548ac.putValue(jSONObject, "requestCallbackTime", j26);
        }
        String str10 = c15116n.aWh;
        if (str10 != null && !str10.equals("")) {
            C15548ac.putValue(jSONObject, "requestFailReason", c15116n.aWh);
        }
        String str11 = c15116n.ajo;
        if (str11 != null && !str11.equals("")) {
            C15548ac.putValue(jSONObject, "pageName", c15116n.ajo);
        }
        long j27 = c15116n.ajw;
        if (j27 != 0) {
            C15548ac.putValue(jSONObject, "pageCreateTime", j27);
        }
        long j28 = c15116n.ajx;
        if (j28 != 0) {
            C15548ac.putValue(jSONObject, "pageResumeTime", j28);
        }
        int i11 = c15116n.aWi;
        if (i11 != 0) {
            C15548ac.putValue(jSONObject, "trackUrlType", i11);
        }
        C15548ac.putValue(jSONObject, "trackUrlList", c15116n.aWj);
        long j29 = c15116n.ajv;
        if (j29 != 0) {
            C15548ac.putValue(jSONObject, "pageLaunchTime", j29);
        }
        C15548ac.putValue(jSONObject, "appAuthorityInfoList", c15116n.aWm);
        String str12 = c15116n.aWn;
        if (str12 != null && !str12.equals("")) {
            C15548ac.putValue(jSONObject, "tkVersion", c15116n.aWn);
        }
        String str13 = c15116n.aWo;
        if (str13 != null && !str13.equals("")) {
            C15548ac.putValue(jSONObject, "jsVersion", c15116n.aWo);
        }
        String str14 = c15116n.aWp;
        if (str14 != null && !str14.equals("")) {
            C15548ac.putValue(jSONObject, "jsFileName", c15116n.aWp);
        }
        String str15 = c15116n.aWq;
        if (str15 != null && !str15.equals("")) {
            C15548ac.putValue(jSONObject, "jsErrorMsg", c15116n.aWq);
        }
        String str16 = c15116n.aWr;
        if (str16 != null && !str16.equals("")) {
            C15548ac.putValue(jSONObject, "jsConfig", c15116n.aWr);
        }
        int i12 = c15116n.aWs;
        if (i12 != 0) {
            C15548ac.putValue(jSONObject, "adBizType", i12);
        }
        String str17 = c15116n.aWt;
        if (str17 != null && !str17.equals("")) {
            C15548ac.putValue(jSONObject, "customKey", c15116n.aWt);
        }
        String str18 = c15116n.aWu;
        if (str18 != null && !str18.equals("")) {
            C15548ac.putValue(jSONObject, "customValue", c15116n.aWu);
        }
        String str19 = c15116n.trace;
        if (str19 != null && !str19.equals("")) {
            C15548ac.putValue(jSONObject, AgooConstants.MESSAGE_TRACE, c15116n.trace);
        }
        int i13 = c15116n.aWv;
        if (i13 != 0) {
            C15548ac.putValue(jSONObject, "filterCode", i13);
        }
        int i14 = c15116n.aWw;
        if (i14 != 0) {
            C15548ac.putValue(jSONObject, "sdkVersionCode", i14);
        }
        String str20 = c15116n.sdkVersion;
        if (str20 != null && !str20.equals("")) {
            C15548ac.putValue(jSONObject, "sdkVersion", c15116n.sdkVersion);
        }
        String str21 = c15116n.aWx;
        if (str21 != null && !str21.equals("")) {
            C15548ac.putValue(jSONObject, "adSdkVersion", c15116n.aWx);
        }
        String str22 = c15116n.sdkApiVersion;
        if (str22 != null && !str22.equals("")) {
            C15548ac.putValue(jSONObject, "sdkApiVersion", c15116n.sdkApiVersion);
        }
        int i15 = c15116n.sdkType;
        if (i15 != 0) {
            C15548ac.putValue(jSONObject, "sdkType", i15);
        }
        long j30 = c15116n.aWy;
        if (j30 != 0) {
            C15548ac.putValue(jSONObject, "appUseDuration", j30);
        }
        long j31 = c15116n.aWz;
        if (j31 != 0) {
            C15548ac.putValue(jSONObject, "appStartType", j31);
        }
        long j32 = c15116n.aRP;
        if (j32 != 0) {
            C15548ac.putValue(jSONObject, "sequenceNumber", j32);
        }
        String str23 = c15116n.f59629OQ;
        if (str23 != null && !str23.equals("")) {
            C15548ac.putValue(jSONObject, "appColdStart", c15116n.f59629OQ);
        }
        String str24 = c15116n.f59630OR;
        if (str24 != null && !str24.equals("")) {
            C15548ac.putValue(jSONObject, "appStart", c15116n.f59630OR);
        }
        return jSONObject;
    }
}
