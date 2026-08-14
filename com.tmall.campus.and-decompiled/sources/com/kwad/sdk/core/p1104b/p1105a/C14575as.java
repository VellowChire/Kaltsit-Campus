package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.as */
/* JADX INFO: loaded from: classes5.dex */
public final class C14575as implements InterfaceC14990d<AdInfo.AdSplashInfo> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67288a((AdInfo.AdSplashInfo) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67289b((AdInfo.AdSplashInfo) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67288a(AdInfo.AdSplashInfo adSplashInfo, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        adSplashInfo.logoPosition = jSONObject.optInt("logoPosition", new Integer("1").intValue());
        adSplashInfo.mute = jSONObject.optInt("mute", new Integer("1").intValue());
        adSplashInfo.skipType = jSONObject.optInt("skipType");
        adSplashInfo.skipTips = jSONObject.optString("skipTips");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(adSplashInfo.skipTips)) {
            adSplashInfo.skipTips = "";
        }
        adSplashInfo.speakerMuteIconUrl = jSONObject.optString("speakerMuteIconUrl");
        if (obj.toString().equals(adSplashInfo.speakerMuteIconUrl)) {
            adSplashInfo.speakerMuteIconUrl = "";
        }
        adSplashInfo.speakerIconUrl = jSONObject.optString("speakerIconUrl");
        if (obj.toString().equals(adSplashInfo.speakerIconUrl)) {
            adSplashInfo.speakerIconUrl = "";
        }
        adSplashInfo.imageDisplaySecond = jSONObject.optInt("imageDisplaySecond", new Integer("5").intValue());
        adSplashInfo.videoDisplaySecond = jSONObject.optInt("videoDisplaySecond", new Integer("5").intValue());
        adSplashInfo.countdownShow = jSONObject.optInt("countdownShow");
        adSplashInfo.fullScreenClickSwitch = jSONObject.optInt("fullScreenClickSwitch");
        adSplashInfo.skipButtonPosition = jSONObject.optInt("skipButtonPosition");
        adSplashInfo.splashShowClickButtonSwitch = jSONObject.optInt("splashShowClickButtonSwitch", new Integer("1").intValue());
        adSplashInfo.skipSecond = jSONObject.optInt("skipSecond");
        adSplashInfo.impressionStatisticalChangeSwitch = jSONObject.optBoolean("impressionStatisticalChangeSwitch");
        adSplashInfo.impressionLimitSize = jSONObject.optDouble("impressionLimitSize");
        AdInfo.CutRuleInfo cutRuleInfo = new AdInfo.CutRuleInfo();
        adSplashInfo.cutRuleInfo = cutRuleInfo;
        cutRuleInfo.parseJson(jSONObject.optJSONObject("cutRuleInfo"));
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67289b(AdInfo.AdSplashInfo adSplashInfo, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        C15548ac.putValue(jSONObject, "logoPosition", adSplashInfo.logoPosition);
        C15548ac.putValue(jSONObject, "mute", adSplashInfo.mute);
        int i = adSplashInfo.skipType;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "skipType", i);
        }
        String str = adSplashInfo.skipTips;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "skipTips", adSplashInfo.skipTips);
        }
        String str2 = adSplashInfo.speakerMuteIconUrl;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "speakerMuteIconUrl", adSplashInfo.speakerMuteIconUrl);
        }
        String str3 = adSplashInfo.speakerIconUrl;
        if (str3 != null && !str3.equals("")) {
            C15548ac.putValue(jSONObject, "speakerIconUrl", adSplashInfo.speakerIconUrl);
        }
        C15548ac.putValue(jSONObject, "imageDisplaySecond", adSplashInfo.imageDisplaySecond);
        C15548ac.putValue(jSONObject, "videoDisplaySecond", adSplashInfo.videoDisplaySecond);
        int i2 = adSplashInfo.countdownShow;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "countdownShow", i2);
        }
        int i3 = adSplashInfo.fullScreenClickSwitch;
        if (i3 != 0) {
            C15548ac.putValue(jSONObject, "fullScreenClickSwitch", i3);
        }
        int i4 = adSplashInfo.skipButtonPosition;
        if (i4 != 0) {
            C15548ac.putValue(jSONObject, "skipButtonPosition", i4);
        }
        C15548ac.putValue(jSONObject, "splashShowClickButtonSwitch", adSplashInfo.splashShowClickButtonSwitch);
        int i5 = adSplashInfo.skipSecond;
        if (i5 != 0) {
            C15548ac.putValue(jSONObject, "skipSecond", i5);
        }
        boolean z = adSplashInfo.impressionStatisticalChangeSwitch;
        if (z) {
            C15548ac.putValue(jSONObject, "impressionStatisticalChangeSwitch", z);
        }
        double d = adSplashInfo.impressionLimitSize;
        if (d != 0.0d) {
            C15548ac.putValue(jSONObject, "impressionLimitSize", d);
        }
        C15548ac.m70816a(jSONObject, "cutRuleInfo", adSplashInfo.cutRuleInfo);
        return jSONObject;
    }
}
