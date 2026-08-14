package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.utils.C15548ac;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.s */
/* JADX INFO: loaded from: classes5.dex */
public final class C14952s implements InterfaceC14990d<AdMatrixInfo.AdDataV2> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m68025a((AdMatrixInfo.AdDataV2) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m68026b((AdMatrixInfo.AdDataV2) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m68025a(AdMatrixInfo.AdDataV2 adDataV2, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        adDataV2.templateDataList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("templateDatas");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                AdMatrixInfo.TemplateData templateData = new AdMatrixInfo.TemplateData();
                templateData.parseJson(jSONArrayOptJSONArray.optJSONObject(i));
                adDataV2.templateDataList.add(templateData);
            }
        }
        AdMatrixInfo.BottomBannerInfo bottomBannerInfo = new AdMatrixInfo.BottomBannerInfo();
        adDataV2.bottomBannerInfo = bottomBannerInfo;
        bottomBannerInfo.parseJson(jSONObject.optJSONObject("bottomBannerInfo"));
        AdMatrixInfo.ActionBarInfoNew actionBarInfoNew = new AdMatrixInfo.ActionBarInfoNew();
        adDataV2.actionBarInfo = actionBarInfoNew;
        actionBarInfoNew.parseJson(jSONObject.optJSONObject("actionBarInfo"));
        AdMatrixInfo.AggregationCardInfo aggregationCardInfo = new AdMatrixInfo.AggregationCardInfo();
        adDataV2.aggregationCardInfo = aggregationCardInfo;
        aggregationCardInfo.parseJson(jSONObject.optJSONObject("aggregationCardInfo"));
        AdMatrixInfo.BaseMatrixTemplate baseMatrixTemplate = new AdMatrixInfo.BaseMatrixTemplate();
        adDataV2.halfCardInfo = baseMatrixTemplate;
        baseMatrixTemplate.parseJson(jSONObject.optJSONObject("halfCardInfo"));
        AdMatrixInfo.EndCardInfo endCardInfo = new AdMatrixInfo.EndCardInfo();
        adDataV2.endCardInfo = endCardInfo;
        endCardInfo.parseJson(jSONObject.optJSONObject("endCardInfo"));
        AdMatrixInfo.InterstitialCardInfo interstitialCardInfo = new AdMatrixInfo.InterstitialCardInfo();
        adDataV2.interstitialCardInfo = interstitialCardInfo;
        interstitialCardInfo.parseJson(jSONObject.optJSONObject("interstitialCardInfo"));
        AdMatrixInfo.FeedInfo feedInfo = new AdMatrixInfo.FeedInfo();
        adDataV2.feedInfo = feedInfo;
        feedInfo.parseJson(jSONObject.optJSONObject("feedInfo"));
        AdMatrixInfo.FeedTKInfo feedTKInfo = new AdMatrixInfo.FeedTKInfo();
        adDataV2.feedTKCardInfo = feedTKInfo;
        feedTKInfo.parseJson(jSONObject.optJSONObject("feedTKCardInfo"));
        AdMatrixInfo.NativeTKInfo nativeTKInfo = new AdMatrixInfo.NativeTKInfo();
        adDataV2.nativeTKCardInfo = nativeTKInfo;
        nativeTKInfo.parseJson(jSONObject.optJSONObject("nativeTKCardInfo"));
        AdMatrixInfo.DrawTKInfo drawTKInfo = new AdMatrixInfo.DrawTKInfo();
        adDataV2.drawTKCardInfo = drawTKInfo;
        drawTKInfo.parseJson(jSONObject.optJSONObject("drawTKCardInfo"));
        AdMatrixInfo.FeedInfo feedInfo2 = new AdMatrixInfo.FeedInfo();
        adDataV2.adUnionFeedLiveMediaInfo = feedInfo2;
        feedInfo2.parseJson(jSONObject.optJSONObject("adUnionFeedLiveMediaInfo"));
        AdMatrixInfo.FeedInfo feedInfo3 = new AdMatrixInfo.FeedInfo();
        adDataV2.adUnionFeedLiveTemplateInfo = feedInfo3;
        feedInfo3.parseJson(jSONObject.optJSONObject("adUnionFeedLiveTemplateInfo"));
        AdMatrixInfo.NativeMatrixAdInfo nativeMatrixAdInfo = new AdMatrixInfo.NativeMatrixAdInfo();
        adDataV2.nativeAdInfo = nativeMatrixAdInfo;
        nativeMatrixAdInfo.parseJson(jSONObject.optJSONObject("nativeAdInfo"));
        AdMatrixInfo.BaseMatrixTemplate baseMatrixTemplate2 = new AdMatrixInfo.BaseMatrixTemplate();
        adDataV2.complianceCardInfo = baseMatrixTemplate2;
        baseMatrixTemplate2.parseJson(jSONObject.optJSONObject("complianceCardInfo"));
        AdMatrixInfo.BaseMatrixTemplate baseMatrixTemplate3 = new AdMatrixInfo.BaseMatrixTemplate();
        adDataV2.downloadConfirmCardInfo = baseMatrixTemplate3;
        baseMatrixTemplate3.parseJson(jSONObject.optJSONObject("downloadConfirmCardInfo"));
        AdMatrixInfo.SplashInfo splashInfo = new AdMatrixInfo.SplashInfo();
        adDataV2.splashInfo = splashInfo;
        splashInfo.parseJson(jSONObject.optJSONObject("splashInfo"));
        AdMatrixInfo.NeoVideoInfo neoVideoInfo = new AdMatrixInfo.NeoVideoInfo();
        adDataV2.neoVideoInfo = neoVideoInfo;
        neoVideoInfo.parseJson(jSONObject.optJSONObject("neoVideoInfo"));
        AdMatrixInfo.FullScreenInfo fullScreenInfo = new AdMatrixInfo.FullScreenInfo();
        adDataV2.fullScreenInfo = fullScreenInfo;
        fullScreenInfo.parseJson(jSONObject.optJSONObject("fullScreenInfo"));
        AdMatrixInfo.BaseMatrixTemplate baseMatrixTemplate4 = new AdMatrixInfo.BaseMatrixTemplate();
        adDataV2.middleTKCardInfo = baseMatrixTemplate4;
        baseMatrixTemplate4.parseJson(jSONObject.optJSONObject("middleTKCardInfo"));
        AdMatrixInfo.BaseMatrixTemplate baseMatrixTemplate5 = new AdMatrixInfo.BaseMatrixTemplate();
        adDataV2.actionBarTKInfo = baseMatrixTemplate5;
        baseMatrixTemplate5.parseJson(jSONObject.optJSONObject("actionBarTKInfo"));
        AdMatrixInfo.BaseMatrixTemplate baseMatrixTemplate6 = new AdMatrixInfo.BaseMatrixTemplate();
        adDataV2.topBarTKInfo = baseMatrixTemplate6;
        baseMatrixTemplate6.parseJson(jSONObject.optJSONObject("topBarTKInfo"));
        AdMatrixInfo.SplashPlayCardTKInfo splashPlayCardTKInfo = new AdMatrixInfo.SplashPlayCardTKInfo();
        adDataV2.splashPlayCardTKInfo = splashPlayCardTKInfo;
        splashPlayCardTKInfo.parseJson(jSONObject.optJSONObject("splashPlayCardTKInfo"));
        AdMatrixInfo.SplashEndCardTKInfo splashEndCardTKInfo = new AdMatrixInfo.SplashEndCardTKInfo();
        adDataV2.splashEndCardTKInfo = splashEndCardTKInfo;
        splashEndCardTKInfo.parseJson(jSONObject.optJSONObject("splashEndCardTKInfo"));
        AdMatrixInfo.TopFloorTKInfo topFloorTKInfo = new AdMatrixInfo.TopFloorTKInfo();
        adDataV2.topFloorTKInfo = topFloorTKInfo;
        topFloorTKInfo.parseJson(jSONObject.optJSONObject("topFloorTKInfo"));
        AdMatrixInfo.ActivityMiddlePageInfo activityMiddlePageInfo = new AdMatrixInfo.ActivityMiddlePageInfo();
        adDataV2.activityMiddlePageInfo = activityMiddlePageInfo;
        activityMiddlePageInfo.parseJson(jSONObject.optJSONObject("activityMiddlePageInfo"));
        AdMatrixInfo.AdBannerTKInfo adBannerTKInfo = new AdMatrixInfo.AdBannerTKInfo();
        adDataV2.bannerTKInfo = adBannerTKInfo;
        adBannerTKInfo.parseJson(jSONObject.optJSONObject("bannerTKInfo"));
        AdMatrixInfo.BaseMatrixTemplate baseMatrixTemplate7 = new AdMatrixInfo.BaseMatrixTemplate();
        adDataV2.confirmTKInfo = baseMatrixTemplate7;
        baseMatrixTemplate7.parseJson(jSONObject.optJSONObject("confirmTKInfo"));
        AdMatrixInfo.BaseMatrixTemplate baseMatrixTemplate8 = new AdMatrixInfo.BaseMatrixTemplate();
        adDataV2.playendTKInfo = baseMatrixTemplate8;
        baseMatrixTemplate8.parseJson(jSONObject.optJSONObject("playendTKInfo"));
        AdMatrixInfo.BaseMatrixTemplate baseMatrixTemplate9 = new AdMatrixInfo.BaseMatrixTemplate();
        adDataV2.activityTKInfo = baseMatrixTemplate9;
        baseMatrixTemplate9.parseJson(jSONObject.optJSONObject("activityTKInfo"));
        AdMatrixInfo.BaseMatrixTemplate baseMatrixTemplate10 = new AdMatrixInfo.BaseMatrixTemplate();
        adDataV2.neoTKInfo = baseMatrixTemplate10;
        baseMatrixTemplate10.parseJson(jSONObject.optJSONObject("neoTKInfo"));
        AdMatrixInfo.RewardVideoInteractInfo rewardVideoInteractInfo = new AdMatrixInfo.RewardVideoInteractInfo();
        adDataV2.rewardVideoInteractInfo = rewardVideoInteractInfo;
        rewardVideoInteractInfo.parseJson(jSONObject.optJSONObject("rewardVideoInteractInfo"));
        AdMatrixInfo.RewardVideoTaskInfo rewardVideoTaskInfo = new AdMatrixInfo.RewardVideoTaskInfo();
        adDataV2.rewardVideoTaskInfo = rewardVideoTaskInfo;
        rewardVideoTaskInfo.parseJson(jSONObject.optJSONObject("rewardVideoTaskInfo"));
        AdMatrixInfo.RewardWebTaskCloseInfo rewardWebTaskCloseInfo = new AdMatrixInfo.RewardWebTaskCloseInfo();
        adDataV2.rewardWebTaskCloseInfo = rewardWebTaskCloseInfo;
        rewardWebTaskCloseInfo.parseJson(jSONObject.optJSONObject("rewardWebTaskCloseInfo"));
        AdMatrixInfo.MerchantLiveReservationInfo merchantLiveReservationInfo = new AdMatrixInfo.MerchantLiveReservationInfo();
        adDataV2.merchantLiveReservationInfo = merchantLiveReservationInfo;
        merchantLiveReservationInfo.parseJson(jSONObject.optJSONObject("merchantLiveReservationInfo"));
        AdMatrixInfo.PushTKInfo pushTKInfo = new AdMatrixInfo.PushTKInfo();
        adDataV2.pushTKInfo = pushTKInfo;
        pushTKInfo.parseJson(jSONObject.optJSONObject("pushTKInfo"));
        AdMatrixInfo.BaseMatrixTemplate baseMatrixTemplate11 = new AdMatrixInfo.BaseMatrixTemplate();
        adDataV2.splashActionBarInfo = baseMatrixTemplate11;
        baseMatrixTemplate11.parseJson(jSONObject.optJSONObject("splashActionBarInfo"));
        AdMatrixInfo.BaseMatrixTemplate baseMatrixTemplate12 = new AdMatrixInfo.BaseMatrixTemplate();
        adDataV2.videoLiveTKInfo = baseMatrixTemplate12;
        baseMatrixTemplate12.parseJson(jSONObject.optJSONObject("videoLiveTKInfo"));
        AdMatrixInfo.PreLandingPageTKInfo preLandingPageTKInfo = new AdMatrixInfo.PreLandingPageTKInfo();
        adDataV2.preLandingPageTKInfo = preLandingPageTKInfo;
        preLandingPageTKInfo.parseJson(jSONObject.optJSONObject("preLandingPageTKInfo"));
        AdMatrixInfo.InstalledActivateInfo installedActivateInfo = new AdMatrixInfo.InstalledActivateInfo();
        adDataV2.installedActivateInfo = installedActivateInfo;
        installedActivateInfo.parseJson(jSONObject.optJSONObject("installedActivateInfo"));
        AdMatrixInfo.InnerEcAuthInfo innerEcAuthInfo = new AdMatrixInfo.InnerEcAuthInfo();
        adDataV2.innerEcAuthInfo = innerEcAuthInfo;
        innerEcAuthInfo.parseJson(jSONObject.optJSONObject("innerEcAuthInfo"));
        AdMatrixInfo.BaseMatrixTemplate baseMatrixTemplate13 = new AdMatrixInfo.BaseMatrixTemplate();
        adDataV2.innerEcLiveTKInfo = baseMatrixTemplate13;
        baseMatrixTemplate13.parseJson(jSONObject.optJSONObject("innerEcLiveTKInfo"));
        AdMatrixInfo.BaseMatrixTemplate baseMatrixTemplate14 = new AdMatrixInfo.BaseMatrixTemplate();
        adDataV2.videoImageTKInfo = baseMatrixTemplate14;
        baseMatrixTemplate14.parseJson(jSONObject.optJSONObject("videoImageTKInfo"));
        AdMatrixInfo.DynamicAdStyleInfo dynamicAdStyleInfo = new AdMatrixInfo.DynamicAdStyleInfo();
        adDataV2.dynamicAdStyleInfo = dynamicAdStyleInfo;
        dynamicAdStyleInfo.parseJson(jSONObject.optJSONObject("dynamicAdStyleInfo"));
        AdMatrixInfo.StyleComponentInfo styleComponentInfo = new AdMatrixInfo.StyleComponentInfo();
        adDataV2.styleComponentInfo = styleComponentInfo;
        styleComponentInfo.parseJson(jSONObject.optJSONObject("styleComponentInfo"));
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m68026b(AdMatrixInfo.AdDataV2 adDataV2, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        C15548ac.putValue(jSONObject, "templateDatas", adDataV2.templateDataList);
        C15548ac.m70816a(jSONObject, "bottomBannerInfo", adDataV2.bottomBannerInfo);
        C15548ac.m70816a(jSONObject, "actionBarInfo", adDataV2.actionBarInfo);
        C15548ac.m70816a(jSONObject, "aggregationCardInfo", adDataV2.aggregationCardInfo);
        C15548ac.m70816a(jSONObject, "halfCardInfo", adDataV2.halfCardInfo);
        C15548ac.m70816a(jSONObject, "endCardInfo", adDataV2.endCardInfo);
        C15548ac.m70816a(jSONObject, "interstitialCardInfo", adDataV2.interstitialCardInfo);
        C15548ac.m70816a(jSONObject, "feedInfo", adDataV2.feedInfo);
        C15548ac.m70816a(jSONObject, "feedTKCardInfo", adDataV2.feedTKCardInfo);
        C15548ac.m70816a(jSONObject, "nativeTKCardInfo", adDataV2.nativeTKCardInfo);
        C15548ac.m70816a(jSONObject, "drawTKCardInfo", adDataV2.drawTKCardInfo);
        C15548ac.m70816a(jSONObject, "adUnionFeedLiveMediaInfo", adDataV2.adUnionFeedLiveMediaInfo);
        C15548ac.m70816a(jSONObject, "adUnionFeedLiveTemplateInfo", adDataV2.adUnionFeedLiveTemplateInfo);
        C15548ac.m70816a(jSONObject, "nativeAdInfo", adDataV2.nativeAdInfo);
        C15548ac.m70816a(jSONObject, "complianceCardInfo", adDataV2.complianceCardInfo);
        C15548ac.m70816a(jSONObject, "downloadConfirmCardInfo", adDataV2.downloadConfirmCardInfo);
        C15548ac.m70816a(jSONObject, "splashInfo", adDataV2.splashInfo);
        C15548ac.m70816a(jSONObject, "neoVideoInfo", adDataV2.neoVideoInfo);
        C15548ac.m70816a(jSONObject, "fullScreenInfo", adDataV2.fullScreenInfo);
        C15548ac.m70816a(jSONObject, "middleTKCardInfo", adDataV2.middleTKCardInfo);
        C15548ac.m70816a(jSONObject, "actionBarTKInfo", adDataV2.actionBarTKInfo);
        C15548ac.m70816a(jSONObject, "topBarTKInfo", adDataV2.topBarTKInfo);
        C15548ac.m70816a(jSONObject, "splashPlayCardTKInfo", adDataV2.splashPlayCardTKInfo);
        C15548ac.m70816a(jSONObject, "splashEndCardTKInfo", adDataV2.splashEndCardTKInfo);
        C15548ac.m70816a(jSONObject, "topFloorTKInfo", adDataV2.topFloorTKInfo);
        C15548ac.m70816a(jSONObject, "activityMiddlePageInfo", adDataV2.activityMiddlePageInfo);
        C15548ac.m70816a(jSONObject, "bannerTKInfo", adDataV2.bannerTKInfo);
        C15548ac.m70816a(jSONObject, "confirmTKInfo", adDataV2.confirmTKInfo);
        C15548ac.m70816a(jSONObject, "playendTKInfo", adDataV2.playendTKInfo);
        C15548ac.m70816a(jSONObject, "activityTKInfo", adDataV2.activityTKInfo);
        C15548ac.m70816a(jSONObject, "neoTKInfo", adDataV2.neoTKInfo);
        C15548ac.m70816a(jSONObject, "rewardVideoInteractInfo", adDataV2.rewardVideoInteractInfo);
        C15548ac.m70816a(jSONObject, "rewardVideoTaskInfo", adDataV2.rewardVideoTaskInfo);
        C15548ac.m70816a(jSONObject, "rewardWebTaskCloseInfo", adDataV2.rewardWebTaskCloseInfo);
        C15548ac.m70816a(jSONObject, "merchantLiveReservationInfo", adDataV2.merchantLiveReservationInfo);
        C15548ac.m70816a(jSONObject, "pushTKInfo", adDataV2.pushTKInfo);
        C15548ac.m70816a(jSONObject, "splashActionBarInfo", adDataV2.splashActionBarInfo);
        C15548ac.m70816a(jSONObject, "videoLiveTKInfo", adDataV2.videoLiveTKInfo);
        C15548ac.m70816a(jSONObject, "preLandingPageTKInfo", adDataV2.preLandingPageTKInfo);
        C15548ac.m70816a(jSONObject, "installedActivateInfo", adDataV2.installedActivateInfo);
        C15548ac.m70816a(jSONObject, "innerEcAuthInfo", adDataV2.innerEcAuthInfo);
        C15548ac.m70816a(jSONObject, "innerEcLiveTKInfo", adDataV2.innerEcLiveTKInfo);
        C15548ac.m70816a(jSONObject, "videoImageTKInfo", adDataV2.videoImageTKInfo);
        C15548ac.m70816a(jSONObject, "dynamicAdStyleInfo", adDataV2.dynamicAdStyleInfo);
        C15548ac.m70816a(jSONObject, "styleComponentInfo", adDataV2.styleComponentInfo);
        return jSONObject;
    }
}
