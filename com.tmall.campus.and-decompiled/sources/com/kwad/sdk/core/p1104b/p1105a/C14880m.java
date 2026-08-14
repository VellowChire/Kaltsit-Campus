package com.kwad.sdk.core.p1104b.p1105a;

import com.ali.user.open.core.util.ParamsConstants;
import com.amap.api.maps.model.amap3dmodeltile.AMap3DTileBuildType;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.utils.C15548ac;
import com.taobao.android.weex_framework.MUSAppMonitor;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.m */
/* JADX INFO: loaded from: classes5.dex */
public final class C14880m implements InterfaceC14990d<AdInfo.AdConversionInfo> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67881a((AdInfo.AdConversionInfo) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67882b((AdInfo.AdConversionInfo) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67881a(AdInfo.AdConversionInfo adConversionInfo, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        adConversionInfo.h5Url = jSONObject.optString(ParamsConstants.Key.PARAM_H5URL);
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(adConversionInfo.h5Url)) {
            adConversionInfo.h5Url = "";
        }
        adConversionInfo.h5Type = jSONObject.optInt("h5Type");
        adConversionInfo.deeplinkUrl = jSONObject.optString("deeplinkUrl");
        if (obj.toString().equals(adConversionInfo.deeplinkUrl)) {
            adConversionInfo.deeplinkUrl = "";
        }
        adConversionInfo.deeplinkConf = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("deeplinkConf");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                AdInfo.AdConversionInfo.DeeplinkItemInfo deeplinkItemInfo = new AdInfo.AdConversionInfo.DeeplinkItemInfo();
                deeplinkItemInfo.parseJson(jSONArrayOptJSONArray.optJSONObject(i));
                adConversionInfo.deeplinkConf.add(deeplinkItemInfo);
            }
        }
        adConversionInfo.deeplinkExtra = jSONObject.optString("deeplinkExtra");
        Object obj2 = JSONObject.NULL;
        if (obj2.toString().equals(adConversionInfo.deeplinkExtra)) {
            adConversionInfo.deeplinkExtra = "";
        }
        adConversionInfo.adExt = jSONObject.optString("adExt");
        if (obj2.toString().equals(adConversionInfo.adExt)) {
            adConversionInfo.adExt = "";
        }
        adConversionInfo.appSecondConfirmationSwitch = jSONObject.optBoolean("appSecondConfirmationSwitch");
        adConversionInfo.h5SecondConfirmationSwitch = jSONObject.optBoolean("h5SecondConfirmationSwitch");
        adConversionInfo.appDownloadUrl = jSONObject.optString("appDownloadUrl");
        if (obj2.toString().equals(adConversionInfo.appDownloadUrl)) {
            adConversionInfo.appDownloadUrl = "";
        }
        adConversionInfo.marketUrl = jSONObject.optString("marketUrl");
        if (obj2.toString().equals(adConversionInfo.marketUrl)) {
            adConversionInfo.marketUrl = "";
        }
        adConversionInfo.supportThirdDownload = jSONObject.optInt("supportThirdDownload");
        adConversionInfo.retryH5TimeStep = jSONObject.optInt("retryH5TimeStep", new Integer(MUSAppMonitor.DownloadErrorCode.DOWNLOAD_ERROR).intValue());
        adConversionInfo.playableUrl = jSONObject.optString("playableUrl");
        if (obj2.toString().equals(adConversionInfo.playableUrl)) {
            adConversionInfo.playableUrl = "";
        }
        AdInfo.PlayableStyleInfo playableStyleInfo = new AdInfo.PlayableStyleInfo();
        adConversionInfo.playableStyleInfo = playableStyleInfo;
        playableStyleInfo.parseJson(jSONObject.optJSONObject("playableStyleInfo"));
        adConversionInfo.liveServiceToken = jSONObject.optString("liveServiceToken");
        if (obj2.toString().equals(adConversionInfo.liveServiceToken)) {
            adConversionInfo.liveServiceToken = "";
        }
        adConversionInfo.liveVisitorId = jSONObject.optLong("liveVisitorId");
        AdInfo.SmallAppJumpInfo smallAppJumpInfo = new AdInfo.SmallAppJumpInfo();
        adConversionInfo.smallAppJumpInfo = smallAppJumpInfo;
        smallAppJumpInfo.parseJson(jSONObject.optJSONObject("smallAppJumpInfo"));
        adConversionInfo.webUriSourceType = jSONObject.optInt("webUriSourceType");
        adConversionInfo.callbackUrl = jSONObject.optString("callbackUrl");
        if (obj2.toString().equals(adConversionInfo.callbackUrl)) {
            adConversionInfo.callbackUrl = "";
        }
        adConversionInfo.callbackUrlInfo = jSONObject.optString("callbackUrlInfo");
        if (obj2.toString().equals(adConversionInfo.callbackUrlInfo)) {
            adConversionInfo.callbackUrlInfo = "";
        }
        adConversionInfo.blockCallbackIfSpam = jSONObject.optBoolean("blockCallbackIfSpam");
        adConversionInfo.needDeeplinkReplaceAdapta = jSONObject.optBoolean("needDeeplinkReplaceAdapta");
        adConversionInfo.interceptH5JumpAppMkt = jSONObject.optBoolean("interceptH5JumpAppMkt");
        adConversionInfo.interceptH5JumpTimeOut = jSONObject.optInt("interceptH5JumpTimeOut", new Integer(MUSAppMonitor.AvailErrorCode.TEMPLATE_ERROR).intValue());
        adConversionInfo.h5DeeplinkLimitedTimeMs = jSONObject.optInt("h5DeeplinkLimitedTimeMs", new Integer("0").intValue());
        adConversionInfo.playableDeeplinkLimitedTimeMs = jSONObject.optInt("playableDeeplinkLimitedTimeMs", new Integer("0").intValue());
        adConversionInfo.isSupportKeepPlaying = jSONObject.optBoolean("isSupportKeepPlaying");
        adConversionInfo.keepPlayingBackOffTime = jSONObject.optLong("keepPlayingBackOffTime", new Long(AMap3DTileBuildType.HOUSING).longValue());
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67882b(AdInfo.AdConversionInfo adConversionInfo, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = adConversionInfo.h5Url;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, ParamsConstants.Key.PARAM_H5URL, adConversionInfo.h5Url);
        }
        int i = adConversionInfo.h5Type;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "h5Type", i);
        }
        String str2 = adConversionInfo.deeplinkUrl;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "deeplinkUrl", adConversionInfo.deeplinkUrl);
        }
        C15548ac.putValue(jSONObject, "deeplinkConf", adConversionInfo.deeplinkConf);
        String str3 = adConversionInfo.deeplinkExtra;
        if (str3 != null && !str3.equals("")) {
            C15548ac.putValue(jSONObject, "deeplinkExtra", adConversionInfo.deeplinkExtra);
        }
        String str4 = adConversionInfo.adExt;
        if (str4 != null && !str4.equals("")) {
            C15548ac.putValue(jSONObject, "adExt", adConversionInfo.adExt);
        }
        boolean z = adConversionInfo.appSecondConfirmationSwitch;
        if (z) {
            C15548ac.putValue(jSONObject, "appSecondConfirmationSwitch", z);
        }
        boolean z2 = adConversionInfo.h5SecondConfirmationSwitch;
        if (z2) {
            C15548ac.putValue(jSONObject, "h5SecondConfirmationSwitch", z2);
        }
        String str5 = adConversionInfo.appDownloadUrl;
        if (str5 != null && !str5.equals("")) {
            C15548ac.putValue(jSONObject, "appDownloadUrl", adConversionInfo.appDownloadUrl);
        }
        String str6 = adConversionInfo.marketUrl;
        if (str6 != null && !str6.equals("")) {
            C15548ac.putValue(jSONObject, "marketUrl", adConversionInfo.marketUrl);
        }
        int i2 = adConversionInfo.supportThirdDownload;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "supportThirdDownload", i2);
        }
        C15548ac.putValue(jSONObject, "retryH5TimeStep", adConversionInfo.retryH5TimeStep);
        String str7 = adConversionInfo.playableUrl;
        if (str7 != null && !str7.equals("")) {
            C15548ac.putValue(jSONObject, "playableUrl", adConversionInfo.playableUrl);
        }
        C15548ac.m70816a(jSONObject, "playableStyleInfo", adConversionInfo.playableStyleInfo);
        String str8 = adConversionInfo.liveServiceToken;
        if (str8 != null && !str8.equals("")) {
            C15548ac.putValue(jSONObject, "liveServiceToken", adConversionInfo.liveServiceToken);
        }
        long j = adConversionInfo.liveVisitorId;
        if (j != 0) {
            C15548ac.putValue(jSONObject, "liveVisitorId", j);
        }
        C15548ac.m70816a(jSONObject, "smallAppJumpInfo", adConversionInfo.smallAppJumpInfo);
        int i3 = adConversionInfo.webUriSourceType;
        if (i3 != 0) {
            C15548ac.putValue(jSONObject, "webUriSourceType", i3);
        }
        String str9 = adConversionInfo.callbackUrl;
        if (str9 != null && !str9.equals("")) {
            C15548ac.putValue(jSONObject, "callbackUrl", adConversionInfo.callbackUrl);
        }
        String str10 = adConversionInfo.callbackUrlInfo;
        if (str10 != null && !str10.equals("")) {
            C15548ac.putValue(jSONObject, "callbackUrlInfo", adConversionInfo.callbackUrlInfo);
        }
        boolean z3 = adConversionInfo.blockCallbackIfSpam;
        if (z3) {
            C15548ac.putValue(jSONObject, "blockCallbackIfSpam", z3);
        }
        boolean z4 = adConversionInfo.needDeeplinkReplaceAdapta;
        if (z4) {
            C15548ac.putValue(jSONObject, "needDeeplinkReplaceAdapta", z4);
        }
        boolean z5 = adConversionInfo.interceptH5JumpAppMkt;
        if (z5) {
            C15548ac.putValue(jSONObject, "interceptH5JumpAppMkt", z5);
        }
        C15548ac.putValue(jSONObject, "interceptH5JumpTimeOut", adConversionInfo.interceptH5JumpTimeOut);
        C15548ac.putValue(jSONObject, "h5DeeplinkLimitedTimeMs", adConversionInfo.h5DeeplinkLimitedTimeMs);
        C15548ac.putValue(jSONObject, "playableDeeplinkLimitedTimeMs", adConversionInfo.playableDeeplinkLimitedTimeMs);
        boolean z6 = adConversionInfo.isSupportKeepPlaying;
        if (z6) {
            C15548ac.putValue(jSONObject, "isSupportKeepPlaying", z6);
        }
        C15548ac.putValue(jSONObject, "keepPlayingBackOffTime", adConversionInfo.keepPlayingBackOffTime);
        return jSONObject;
    }
}
