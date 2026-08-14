package com.kwad.sdk.core.p1104b.p1105a;

import com.anythink.network.p221ks.KSATConst;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdStatusInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.AdVideoPreCacheConfig;
import com.kwad.sdk.core.response.model.LiveDetailReward;
import com.kwad.sdk.core.response.model.LiveInfo;
import com.kwad.sdk.core.response.model.PageInfo;
import com.kwad.sdk.core.response.model.VideoPlayerStatus;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.utils.C15548ac;
import com.taobao.android.AliConfigListener;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.ax */
/* JADX INFO: loaded from: classes5.dex */
public final class C14580ax implements InterfaceC14990d<AdTemplate> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67298l((AdTemplate) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67299m((AdTemplate) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: l */
    private static void m67298l(AdTemplate adTemplate, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        adTemplate.mOriginJString = jSONObject.optString("mOriginJString");
        if (JSONObject.NULL.toString().equals(adTemplate.mOriginJString)) {
            adTemplate.mOriginJString = "";
        }
        adTemplate.posId = jSONObject.optLong("posId");
        adTemplate.adStyle = jSONObject.optInt("adStyle");
        adTemplate.type = jSONObject.optInt("type");
        adTemplate.subType = jSONObject.optInt("subType");
        adTemplate.defaultType = jSONObject.optInt("defaultType");
        adTemplate.contentType = jSONObject.optInt("contentType");
        adTemplate.adInfoList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("adInfo");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                AdInfo adInfo = new AdInfo();
                adInfo.parseJson(jSONArrayOptJSONArray.optJSONObject(i));
                adTemplate.adInfoList.add(adInfo);
            }
        }
        LiveInfo liveInfo = new LiveInfo();
        adTemplate.liveInfo = liveInfo;
        liveInfo.parseJson(jSONObject.optJSONObject("liveInfo"));
        adTemplate.impAdExtra = jSONObject.optString("impAdExtra");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(adTemplate.impAdExtra)) {
            adTemplate.impAdExtra = "";
        }
        adTemplate.llsid = jSONObject.optLong(KSATConst.KS_LLS_ID);
        adTemplate.mIsFromContent = jSONObject.optBoolean("mIsFromContent");
        adTemplate.extra = jSONObject.optString("extra");
        if (obj.toString().equals(adTemplate.extra)) {
            adTemplate.extra = "";
        }
        adTemplate.mUniqueId = jSONObject.optString("mUniqueId");
        if (obj.toString().equals(adTemplate.mUniqueId)) {
            adTemplate.mUniqueId = "";
        }
        adTemplate.mBidEcpm = jSONObject.optLong("mBidEcpm");
        SceneImpl sceneImpl = new SceneImpl();
        adTemplate.mAdScene = sceneImpl;
        sceneImpl.parseJson(jSONObject.optJSONObject("mAdScene"));
        adTemplate.realShowType = jSONObject.optInt("realShowType");
        adTemplate.mInitVoiceStatus = jSONObject.optInt("mInitVoiceStatus");
        adTemplate.mMediaPlayerType = jSONObject.optInt("mMediaPlayerType");
        VideoPlayerStatus videoPlayerStatus = new VideoPlayerStatus();
        adTemplate.mVideoPlayerStatus = videoPlayerStatus;
        videoPlayerStatus.parseJson(jSONObject.optJSONObject("mVideoPlayerStatus"));
        LiveDetailReward liveDetailReward = new LiveDetailReward();
        adTemplate.mLiveDetailRewardFromAdLive = liveDetailReward;
        liveDetailReward.parseJson(jSONObject.optJSONObject("mLiveDetailRewardFromAdLive"));
        adTemplate.mOutClickTimeParam = jSONObject.optLong("mOutClickTimeParam", new Long(BiddingConst.ADN_ID.OTHER).longValue());
        adTemplate.mVisibleTimeParam = jSONObject.optLong("mVisibleTimeParam", new Long(BiddingConst.ADN_ID.OTHER).longValue());
        adTemplate.mIsLeftSlipStatus = jSONObject.optInt("mIsLeftSlipStatus");
        adTemplate.mPhotoResponseType = jSONObject.optInt("mPhotoResponseType");
        PageInfo pageInfo = new PageInfo();
        adTemplate.mPageInfo = pageInfo;
        pageInfo.parseJson(jSONObject.optJSONObject("mPageInfo"));
        adTemplate.mIsForceJumpLandingPage = jSONObject.optBoolean("mIsForceJumpLandingPage", new Boolean("false").booleanValue());
        adTemplate.mIsAudioEnable = jSONObject.optBoolean("mIsAudioEnable");
        adTemplate.mRewardVerifyCalled = jSONObject.optBoolean("mRewardVerifyCalled");
        adTemplate.isWebViewDownload = jSONObject.optBoolean("isWebViewDownload");
        adTemplate.watched = jSONObject.optBoolean("watched");
        adTemplate.swipeAngle = jSONObject.optInt("swipeAngle");
        adTemplate.converted = jSONObject.optBoolean("converted");
        adTemplate.fromCache = jSONObject.optBoolean(AliConfigListener.FROM_CACHE, new Boolean("false").booleanValue());
        adTemplate.requestStartTime = jSONObject.optLong("requestStartTime");
        adTemplate.loadDataTime = jSONObject.optLong("loadDataTime");
        adTemplate.showStartTime = jSONObject.optLong("showStartTime");
        adTemplate.addStartTime = jSONObject.optLong("addStartTime");
        adTemplate.showTime = jSONObject.optLong("showTime");
        adTemplate.notNetworkRequest = jSONObject.optBoolean("notNetworkRequest");
        adTemplate.downloadDuration = jSONObject.optLong("downloadDuration");
        adTemplate.adLoadTotalTime = jSONObject.optLong("adLoadTotalTime");
        adTemplate.adShowStartTimeStamp = jSONObject.optLong("adShowStartTimeStamp");
        AdStatusInfo adStatusInfo = new AdStatusInfo();
        adTemplate.mAdStatusInfo = adStatusInfo;
        adStatusInfo.parseJson(jSONObject.optJSONObject("mAdStatusInfo"));
        AdVideoPreCacheConfig adVideoPreCacheConfig = new AdVideoPreCacheConfig();
        adTemplate.adVideoPreCacheConfig = adVideoPreCacheConfig;
        adVideoPreCacheConfig.parseJson(jSONObject.optJSONObject("adVideoPreCacheConfig"));
        adTemplate.isNativeRewardPreview = jSONObject.optBoolean("isNativeRewardPreview");
        adTemplate.mInstallApkFromSDK = jSONObject.optBoolean("mInstallApkFromSDK");
        adTemplate.mInstallApkFormUser = jSONObject.optBoolean("mInstallApkFormUser");
        adTemplate.mClickOpenAppStore = jSONObject.optBoolean("mClickOpenAppStore");
        adTemplate.mDataLoadTraceElement = jSONObject.optString("mDataLoadTraceElement");
        if (obj.toString().equals(adTemplate.mDataLoadTraceElement)) {
            adTemplate.mDataLoadTraceElement = "";
        }
        adTemplate.mDataCacheTraceElement = jSONObject.optString("mDataCacheTraceElement");
        if (obj.toString().equals(adTemplate.mDataCacheTraceElement)) {
            adTemplate.mDataCacheTraceElement = "";
        }
        adTemplate.downLoadType = jSONObject.optInt("downLoadType", new Integer("3").intValue());
        adTemplate.hasInnerEcFailed = jSONObject.optBoolean("hasInnerEcFailed");
        adTemplate.isDoAuth = jSONObject.optBoolean("isDoAuth");
    }

    /* JADX INFO: renamed from: m */
    private static JSONObject m67299m(AdTemplate adTemplate, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = adTemplate.mOriginJString;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "mOriginJString", adTemplate.mOriginJString);
        }
        long j = adTemplate.posId;
        if (j != 0) {
            C15548ac.putValue(jSONObject, "posId", j);
        }
        int i = adTemplate.adStyle;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "adStyle", i);
        }
        int i2 = adTemplate.type;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "type", i2);
        }
        int i3 = adTemplate.subType;
        if (i3 != 0) {
            C15548ac.putValue(jSONObject, "subType", i3);
        }
        int i4 = adTemplate.defaultType;
        if (i4 != 0) {
            C15548ac.putValue(jSONObject, "defaultType", i4);
        }
        int i5 = adTemplate.contentType;
        if (i5 != 0) {
            C15548ac.putValue(jSONObject, "contentType", i5);
        }
        C15548ac.putValue(jSONObject, "adInfo", adTemplate.adInfoList);
        C15548ac.m70816a(jSONObject, "liveInfo", adTemplate.liveInfo);
        String str2 = adTemplate.impAdExtra;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "impAdExtra", adTemplate.impAdExtra);
        }
        long j2 = adTemplate.llsid;
        if (j2 != 0) {
            C15548ac.putValue(jSONObject, KSATConst.KS_LLS_ID, j2);
        }
        boolean z = adTemplate.mIsFromContent;
        if (z) {
            C15548ac.putValue(jSONObject, "mIsFromContent", z);
        }
        String str3 = adTemplate.extra;
        if (str3 != null && !str3.equals("")) {
            C15548ac.putValue(jSONObject, "extra", adTemplate.extra);
        }
        String str4 = adTemplate.mUniqueId;
        if (str4 != null && !str4.equals("")) {
            C15548ac.putValue(jSONObject, "mUniqueId", adTemplate.mUniqueId);
        }
        long j3 = adTemplate.mBidEcpm;
        if (j3 != 0) {
            C15548ac.putValue(jSONObject, "mBidEcpm", j3);
        }
        C15548ac.m70816a(jSONObject, "mAdScene", adTemplate.mAdScene);
        int i6 = adTemplate.realShowType;
        if (i6 != 0) {
            C15548ac.putValue(jSONObject, "realShowType", i6);
        }
        int i7 = adTemplate.mInitVoiceStatus;
        if (i7 != 0) {
            C15548ac.putValue(jSONObject, "mInitVoiceStatus", i7);
        }
        int i8 = adTemplate.mMediaPlayerType;
        if (i8 != 0) {
            C15548ac.putValue(jSONObject, "mMediaPlayerType", i8);
        }
        C15548ac.m70816a(jSONObject, "mVideoPlayerStatus", adTemplate.mVideoPlayerStatus);
        C15548ac.m70816a(jSONObject, "mLiveDetailRewardFromAdLive", adTemplate.mLiveDetailRewardFromAdLive);
        C15548ac.putValue(jSONObject, "mOutClickTimeParam", adTemplate.mOutClickTimeParam);
        C15548ac.putValue(jSONObject, "mVisibleTimeParam", adTemplate.mVisibleTimeParam);
        int i9 = adTemplate.mIsLeftSlipStatus;
        if (i9 != 0) {
            C15548ac.putValue(jSONObject, "mIsLeftSlipStatus", i9);
        }
        int i10 = adTemplate.mPhotoResponseType;
        if (i10 != 0) {
            C15548ac.putValue(jSONObject, "mPhotoResponseType", i10);
        }
        C15548ac.m70816a(jSONObject, "mPageInfo", adTemplate.mPageInfo);
        C15548ac.putValue(jSONObject, "mIsForceJumpLandingPage", adTemplate.mIsForceJumpLandingPage);
        boolean z2 = adTemplate.mIsAudioEnable;
        if (z2) {
            C15548ac.putValue(jSONObject, "mIsAudioEnable", z2);
        }
        boolean z3 = adTemplate.mRewardVerifyCalled;
        if (z3) {
            C15548ac.putValue(jSONObject, "mRewardVerifyCalled", z3);
        }
        boolean z4 = adTemplate.isWebViewDownload;
        if (z4) {
            C15548ac.putValue(jSONObject, "isWebViewDownload", z4);
        }
        boolean z5 = adTemplate.watched;
        if (z5) {
            C15548ac.putValue(jSONObject, "watched", z5);
        }
        int i11 = adTemplate.swipeAngle;
        if (i11 != 0) {
            C15548ac.putValue(jSONObject, "swipeAngle", i11);
        }
        boolean z6 = adTemplate.converted;
        if (z6) {
            C15548ac.putValue(jSONObject, "converted", z6);
        }
        C15548ac.putValue(jSONObject, AliConfigListener.FROM_CACHE, adTemplate.fromCache);
        long j4 = adTemplate.requestStartTime;
        if (j4 != 0) {
            C15548ac.putValue(jSONObject, "requestStartTime", j4);
        }
        long j5 = adTemplate.loadDataTime;
        if (j5 != 0) {
            C15548ac.putValue(jSONObject, "loadDataTime", j5);
        }
        long j6 = adTemplate.showStartTime;
        if (j6 != 0) {
            C15548ac.putValue(jSONObject, "showStartTime", j6);
        }
        long j7 = adTemplate.addStartTime;
        if (j7 != 0) {
            C15548ac.putValue(jSONObject, "addStartTime", j7);
        }
        long j8 = adTemplate.showTime;
        if (j8 != 0) {
            C15548ac.putValue(jSONObject, "showTime", j8);
        }
        boolean z7 = adTemplate.notNetworkRequest;
        if (z7) {
            C15548ac.putValue(jSONObject, "notNetworkRequest", z7);
        }
        long j9 = adTemplate.downloadDuration;
        if (j9 != 0) {
            C15548ac.putValue(jSONObject, "downloadDuration", j9);
        }
        long j10 = adTemplate.adLoadTotalTime;
        if (j10 != 0) {
            C15548ac.putValue(jSONObject, "adLoadTotalTime", j10);
        }
        long j11 = adTemplate.adShowStartTimeStamp;
        if (j11 != 0) {
            C15548ac.putValue(jSONObject, "adShowStartTimeStamp", j11);
        }
        C15548ac.m70816a(jSONObject, "mAdStatusInfo", adTemplate.mAdStatusInfo);
        C15548ac.m70816a(jSONObject, "adVideoPreCacheConfig", adTemplate.adVideoPreCacheConfig);
        boolean z8 = adTemplate.isNativeRewardPreview;
        if (z8) {
            C15548ac.putValue(jSONObject, "isNativeRewardPreview", z8);
        }
        boolean z9 = adTemplate.mInstallApkFromSDK;
        if (z9) {
            C15548ac.putValue(jSONObject, "mInstallApkFromSDK", z9);
        }
        boolean z10 = adTemplate.mInstallApkFormUser;
        if (z10) {
            C15548ac.putValue(jSONObject, "mInstallApkFormUser", z10);
        }
        boolean z11 = adTemplate.mClickOpenAppStore;
        if (z11) {
            C15548ac.putValue(jSONObject, "mClickOpenAppStore", z11);
        }
        String str5 = adTemplate.mDataLoadTraceElement;
        if (str5 != null && !str5.equals("")) {
            C15548ac.putValue(jSONObject, "mDataLoadTraceElement", adTemplate.mDataLoadTraceElement);
        }
        String str6 = adTemplate.mDataCacheTraceElement;
        if (str6 != null && !str6.equals("")) {
            C15548ac.putValue(jSONObject, "mDataCacheTraceElement", adTemplate.mDataCacheTraceElement);
        }
        C15548ac.putValue(jSONObject, "downLoadType", adTemplate.downLoadType);
        boolean z12 = adTemplate.hasInnerEcFailed;
        if (z12) {
            C15548ac.putValue(jSONObject, "hasInnerEcFailed", z12);
        }
        boolean z13 = adTemplate.isDoAuth;
        if (z13) {
            C15548ac.putValue(jSONObject, "isDoAuth", z13);
        }
        return jSONObject;
    }
}
