package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.core.response.model.AdCouponReceiveParam;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.core.response.model.AdProductInfo;
import com.kwad.sdk.core.response.model.AdStyleInfo;
import com.kwad.sdk.utils.C15548ac;
import java.util.ArrayList;
import org.android.agoo.common.AgooConstants;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.y */
/* JADX INFO: loaded from: classes5.dex */
public final class C14958y implements InterfaceC14990d<AdInfo> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m68037a((AdInfo) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m68038b((AdInfo) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m68037a(AdInfo adInfo, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        AdInfo.AdBaseInfo adBaseInfo = new AdInfo.AdBaseInfo();
        adInfo.adBaseInfo = adBaseInfo;
        adBaseInfo.parseJson(jSONObject.optJSONObject("adBaseInfo"));
        AdInfo.AdvertiserInfo advertiserInfo = new AdInfo.AdvertiserInfo();
        adInfo.advertiserInfo = advertiserInfo;
        advertiserInfo.parseJson(jSONObject.optJSONObject("advertiserInfo"));
        AdInfo.AdConversionInfo adConversionInfo = new AdInfo.AdConversionInfo();
        adInfo.adConversionInfo = adConversionInfo;
        adConversionInfo.parseJson(jSONObject.optJSONObject("adConversionInfo"));
        AdInfo.AdMaterialInfo adMaterialInfo = new AdInfo.AdMaterialInfo();
        adInfo.adMaterialInfo = adMaterialInfo;
        adMaterialInfo.parseJson(jSONObject.optJSONObject("adMaterialInfo"));
        adInfo.adTrackInfoList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("adTrackInfo");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                AdInfo.AdTrackInfo adTrackInfo = new AdInfo.AdTrackInfo();
                adTrackInfo.parseJson(jSONArrayOptJSONArray.optJSONObject(i));
                adInfo.adTrackInfoList.add(adTrackInfo);
            }
        }
        AdInfo.DownloadSafeInfo downloadSafeInfo = new AdInfo.DownloadSafeInfo();
        adInfo.downloadSafeInfo = downloadSafeInfo;
        downloadSafeInfo.parseJson(jSONObject.optJSONObject("downloadSafeInfo"));
        AdInfo.UnDownloadConf unDownloadConf = new AdInfo.UnDownloadConf();
        adInfo.unDownloadConf = unDownloadConf;
        unDownloadConf.parseJson(jSONObject.optJSONObject("unDownloadConf"));
        AdCouponReceiveParam adCouponReceiveParam = new AdCouponReceiveParam();
        adInfo.adCouponReceiveParam = adCouponReceiveParam;
        adCouponReceiveParam.parseJson(jSONObject.optJSONObject("adCouponReceiveParam"));
        adInfo.status = jSONObject.optInt("status");
        adInfo.progress = jSONObject.optInt("progress");
        adInfo.soFarBytes = jSONObject.optLong("soFarBytes");
        adInfo.totalBytes = jSONObject.optLong("totalBytes");
        adInfo.downloadFilePath = jSONObject.optString("downloadFilePath");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(adInfo.downloadFilePath)) {
            adInfo.downloadFilePath = "";
        }
        adInfo.downloadId = jSONObject.optString("downloadId");
        if (obj.toString().equals(adInfo.downloadId)) {
            adInfo.downloadId = "";
        }
        adInfo.mStartDownloadTime = jSONObject.optLong("mStartDownloadTime");
        adInfo.isAllowVideoAutoPlay = jSONObject.optBoolean("isAllowVideoAutoPlay");
        adInfo.convertCount = jSONObject.optInt("convertCount");
        adInfo.ksUaPattern = jSONObject.optBoolean("ksUaPattern");
        adInfo.unionMark = jSONObject.optBoolean("unionMark");
        AdInfo.AdPreloadInfo adPreloadInfo = new AdInfo.AdPreloadInfo();
        adInfo.adPreloadInfo = adPreloadInfo;
        adPreloadInfo.parseJson(jSONObject.optJSONObject("adPreloadInfo"));
        AdInfo.AdSplashInfo adSplashInfo = new AdInfo.AdSplashInfo();
        adInfo.adSplashInfo = adSplashInfo;
        adSplashInfo.parseJson(jSONObject.optJSONObject("adSplashInfo"));
        AdInfo.AdBannerInfo adBannerInfo = new AdInfo.AdBannerInfo();
        adInfo.adBannerInfo = adBannerInfo;
        adBannerInfo.parseJson(jSONObject.optJSONObject("adBannerInfo"));
        AdInfo.AdDrawInfo adDrawInfo = new AdInfo.AdDrawInfo();
        adInfo.adDrawInfo = adDrawInfo;
        adDrawInfo.parseJson(jSONObject.optJSONObject("adDrawInfo"));
        AdStyleInfo adStyleInfo = new AdStyleInfo();
        adInfo.adStyleInfo = adStyleInfo;
        adStyleInfo.parseJson(jSONObject.optJSONObject("adStyleInfo"));
        AdStyleInfo adStyleInfo2 = new AdStyleInfo();
        adInfo.adStyleInfo2 = adStyleInfo2;
        adStyleInfo2.parseJson(jSONObject.optJSONObject("adStyleInfo2"));
        AdInfo.AdAggregateInfo adAggregateInfo = new AdInfo.AdAggregateInfo();
        adInfo.adAggregateInfo = adAggregateInfo;
        adAggregateInfo.parseJson(jSONObject.optJSONObject("adAggregateInfo"));
        AdInfo.AdRewardInfo adRewardInfo = new AdInfo.AdRewardInfo();
        adInfo.adRewardInfo = adRewardInfo;
        adRewardInfo.parseJson(jSONObject.optJSONObject("adRewardInfo"));
        adInfo.serverExt = jSONObject.optString("serverExt");
        if (obj.toString().equals(adInfo.serverExt)) {
            adInfo.serverExt = "";
        }
        AdInfo.AdStyleConfInfo adStyleConfInfo = new AdInfo.AdStyleConfInfo();
        adInfo.adStyleConfInfo = adStyleConfInfo;
        adStyleConfInfo.parseJson(jSONObject.optJSONObject("adStyleConfInfo"));
        AdInfo.FullScreenVideoInfo fullScreenVideoInfo = new AdInfo.FullScreenVideoInfo();
        adInfo.fullScreenVideoInfo = fullScreenVideoInfo;
        fullScreenVideoInfo.parseJson(jSONObject.optJSONObject("fullScreenVideoInfo"));
        AdInfo.AdFeedInfo adFeedInfo = new AdInfo.AdFeedInfo();
        adInfo.adFeedInfo = adFeedInfo;
        adFeedInfo.parseJson(jSONObject.optJSONObject("adFeedInfo"));
        AdInfo.AdInsertScreenInfo adInsertScreenInfo = new AdInfo.AdInsertScreenInfo();
        adInfo.adInsertScreenInfo = adInsertScreenInfo;
        adInsertScreenInfo.parseJson(jSONObject.optJSONObject("adInsertScreenInfo"));
        AdProductInfo adProductInfo = new AdProductInfo();
        adInfo.adProductInfo = adProductInfo;
        adProductInfo.parseJson(jSONObject.optJSONObject("adProductInfo"));
        adInfo.ocpcActionType = jSONObject.optInt("ocpcActionType");
        AdMatrixInfo adMatrixInfo = new AdMatrixInfo();
        adInfo.adMatrixInfo = adMatrixInfo;
        adMatrixInfo.parseJson(jSONObject.optJSONObject("adMatrixInfo"));
        adInfo.trace = jSONObject.optString(AgooConstants.MESSAGE_TRACE);
        if (obj.toString().equals(adInfo.trace)) {
            adInfo.trace = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m68038b(AdInfo adInfo, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        C15548ac.m70816a(jSONObject, "adBaseInfo", adInfo.adBaseInfo);
        C15548ac.m70816a(jSONObject, "advertiserInfo", adInfo.advertiserInfo);
        C15548ac.m70816a(jSONObject, "adConversionInfo", adInfo.adConversionInfo);
        C15548ac.m70816a(jSONObject, "adMaterialInfo", adInfo.adMaterialInfo);
        C15548ac.putValue(jSONObject, "adTrackInfo", adInfo.adTrackInfoList);
        C15548ac.m70816a(jSONObject, "downloadSafeInfo", adInfo.downloadSafeInfo);
        C15548ac.m70816a(jSONObject, "unDownloadConf", adInfo.unDownloadConf);
        C15548ac.m70816a(jSONObject, "adCouponReceiveParam", adInfo.adCouponReceiveParam);
        int i = adInfo.status;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "status", i);
        }
        int i2 = adInfo.progress;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "progress", i2);
        }
        long j = adInfo.soFarBytes;
        if (j != 0) {
            C15548ac.putValue(jSONObject, "soFarBytes", j);
        }
        long j2 = adInfo.totalBytes;
        if (j2 != 0) {
            C15548ac.putValue(jSONObject, "totalBytes", j2);
        }
        String str = adInfo.downloadFilePath;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "downloadFilePath", adInfo.downloadFilePath);
        }
        String str2 = adInfo.downloadId;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "downloadId", adInfo.downloadId);
        }
        long j3 = adInfo.mStartDownloadTime;
        if (j3 != 0) {
            C15548ac.putValue(jSONObject, "mStartDownloadTime", j3);
        }
        boolean z = adInfo.isAllowVideoAutoPlay;
        if (z) {
            C15548ac.putValue(jSONObject, "isAllowVideoAutoPlay", z);
        }
        int i3 = adInfo.convertCount;
        if (i3 != 0) {
            C15548ac.putValue(jSONObject, "convertCount", i3);
        }
        boolean z2 = adInfo.ksUaPattern;
        if (z2) {
            C15548ac.putValue(jSONObject, "ksUaPattern", z2);
        }
        boolean z3 = adInfo.unionMark;
        if (z3) {
            C15548ac.putValue(jSONObject, "unionMark", z3);
        }
        C15548ac.m70816a(jSONObject, "adPreloadInfo", adInfo.adPreloadInfo);
        C15548ac.m70816a(jSONObject, "adSplashInfo", adInfo.adSplashInfo);
        C15548ac.m70816a(jSONObject, "adBannerInfo", adInfo.adBannerInfo);
        C15548ac.m70816a(jSONObject, "adDrawInfo", adInfo.adDrawInfo);
        C15548ac.m70816a(jSONObject, "adStyleInfo", adInfo.adStyleInfo);
        C15548ac.m70816a(jSONObject, "adStyleInfo2", adInfo.adStyleInfo2);
        C15548ac.m70816a(jSONObject, "adAggregateInfo", adInfo.adAggregateInfo);
        C15548ac.m70816a(jSONObject, "adRewardInfo", adInfo.adRewardInfo);
        String str3 = adInfo.serverExt;
        if (str3 != null && !str3.equals("")) {
            C15548ac.putValue(jSONObject, "serverExt", adInfo.serverExt);
        }
        C15548ac.m70816a(jSONObject, "adStyleConfInfo", adInfo.adStyleConfInfo);
        C15548ac.m70816a(jSONObject, "fullScreenVideoInfo", adInfo.fullScreenVideoInfo);
        C15548ac.m70816a(jSONObject, "adFeedInfo", adInfo.adFeedInfo);
        C15548ac.m70816a(jSONObject, "adInsertScreenInfo", adInfo.adInsertScreenInfo);
        C15548ac.m70816a(jSONObject, "adProductInfo", adInfo.adProductInfo);
        int i4 = adInfo.ocpcActionType;
        if (i4 != 0) {
            C15548ac.putValue(jSONObject, "ocpcActionType", i4);
        }
        C15548ac.m70816a(jSONObject, "adMatrixInfo", adInfo.adMatrixInfo);
        String str4 = adInfo.trace;
        if (str4 != null && !str4.equals("")) {
            C15548ac.putValue(jSONObject, AgooConstants.MESSAGE_TRACE, adInfo.trace);
        }
        return jSONObject;
    }
}
