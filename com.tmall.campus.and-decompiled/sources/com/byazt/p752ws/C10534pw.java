package com.byazt.p752ws;

import com.byazt.p429ia.AbstractC8219i;
import com.byazt.p429ia.C8213cz;
import com.byazt.p429ia.C8232w;
import com.byazt.p575oy.C9397gn;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ws.pw */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.VALUE_CLICK_AREA_OTHER, 34})
public class C10534pw extends AbstractC8219i<JSONObject, JSONObject> {

    /* JADX INFO: renamed from: a */
    public C9397gn f48024a;

    /* JADX INFO: renamed from: vf */
    public String f48025vf;

    public C10534pw(String str, C9397gn c9397gn) {
        this.f48024a = c9397gn;
        this.f48025vf = str;
    }

    /* JADX INFO: renamed from: vf */
    public static void m51469vf(C8213cz c8213cz, C9397gn c9397gn) {
        c8213cz.m37276vf("appInfo", (AbstractC8219i<?, ?>) new C10534pw("appInfo", c9397gn));
        c8213cz.m37276vf("adInfo", (AbstractC8219i<?, ?>) new C10534pw("adInfo", c9397gn));
        c8213cz.m37276vf("getTemplateInfo", (AbstractC8219i<?, ?>) new C10534pw("getTemplateInfo", c9397gn));
        c8213cz.m37276vf("getTeMaiAds", (AbstractC8219i<?, ?>) new C10534pw("getTeMaiAds", c9397gn));
        c8213cz.m37276vf("isViewable", (AbstractC8219i<?, ?>) new C10534pw("isViewable", c9397gn));
        c8213cz.m37276vf("getScreenSize", (AbstractC8219i<?, ?>) new C10534pw("getScreenSize", c9397gn));
        c8213cz.m37276vf("getCloseButtonInfo", (AbstractC8219i<?, ?>) new C10534pw("getCloseButtonInfo", c9397gn));
        c8213cz.m37276vf("getVolume", (AbstractC8219i<?, ?>) new C10534pw("getVolume", c9397gn));
        c8213cz.m37276vf("sendReward", (AbstractC8219i<?, ?>) new C10534pw("sendReward", c9397gn));
        c8213cz.m37276vf("subscribe_app_ad", (AbstractC8219i<?, ?>) new C10534pw("subscribe_app_ad", c9397gn));
        c8213cz.m37276vf("download_app_ad", (AbstractC8219i<?, ?>) new C10534pw("download_app_ad", c9397gn));
        c8213cz.m37276vf("cancel_download_app_ad", (AbstractC8219i<?, ?>) new C10534pw("cancel_download_app_ad", c9397gn));
        c8213cz.m37276vf("unsubscribe_app_ad", (AbstractC8219i<?, ?>) new C10534pw("unsubscribe_app_ad", c9397gn));
        c8213cz.m37276vf("clickEvent", (AbstractC8219i<?, ?>) new C10534pw("clickEvent", c9397gn));
        c8213cz.m37276vf("renderDidFinish", (AbstractC8219i<?, ?>) new C10534pw("renderDidFinish", c9397gn));
        c8213cz.m37276vf("dynamicTrack", (AbstractC8219i<?, ?>) new C10534pw("dynamicTrack", c9397gn));
        c8213cz.m37276vf("skipVideo", (AbstractC8219i<?, ?>) new C10534pw("skipVideo", c9397gn));
        c8213cz.m37276vf("muteVideo", (AbstractC8219i<?, ?>) new C10534pw("muteVideo", c9397gn));
        c8213cz.m37276vf("changeVideoState", (AbstractC8219i<?, ?>) new C10534pw("changeVideoState", c9397gn));
        c8213cz.m37276vf("getCurrentVideoState", (AbstractC8219i<?, ?>) new C10534pw("getCurrentVideoState", c9397gn));
        c8213cz.m37276vf("send_temai_product_ids", (AbstractC8219i<?, ?>) new C10534pw("send_temai_product_ids", c9397gn));
        c8213cz.m37276vf("getMaterialMeta", (AbstractC8219i<?, ?>) new C10534pw("getMaterialMeta", c9397gn));
        c8213cz.m37276vf("endcard_load", (AbstractC8219i<?, ?>) new C10534pw("endcard_load", c9397gn));
        c8213cz.m37276vf("pauseWebView", (AbstractC8219i<?, ?>) new C10534pw("pauseWebView", c9397gn));
        c8213cz.m37276vf("pauseWebViewTimers", (AbstractC8219i<?, ?>) new C10534pw("pauseWebViewTimers", c9397gn));
        c8213cz.m37276vf("webview_time_track", (AbstractC8219i<?, ?>) new C10534pw("webview_time_track", c9397gn));
        c8213cz.m37276vf("adInfoStash", (AbstractC8219i<?, ?>) new C10534pw("adInfoStash", c9397gn));
    }

    @Override // com.byazt.p429ia.AbstractC8219i
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public JSONObject mo34650vf(JSONObject jSONObject, C8232w c8232w) throws Exception {
        C9397gn.vf vfVar = new C9397gn.vf();
        vfVar.f41835vf = "call";
        vfVar.f41834t = this.f48025vf;
        vfVar.f41832dt = jSONObject;
        return this.f48024a.m44601vf(vfVar, 3);
    }
}
