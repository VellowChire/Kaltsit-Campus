package com.baidu.mobads.sdk.api;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.baidu.mobads.sdk.api.NativeResponse;
import com.baidu.mobads.sdk.internal.C5688a;
import com.baidu.mobads.sdk.internal.C5705al;
import com.baidu.mobads.sdk.internal.C5713at;
import com.baidu.mobads.sdk.internal.C5743bv;
import com.baidu.mobads.sdk.internal.C5773cs;
import com.baidu.mobads.sdk.internal.C5788dg;
import com.baidu.mobads.sdk.internal.C5807r;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.p1274qq.p1275e.comm.p1276pi.IReward;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class XAdNativeResponse implements NativeResponse {
    private static final String TAG = "NativeResponse";
    private boolean isDownloadApp;
    private int mAdActionType = 1;
    private NativeResponse.AdCloseListener mAdCloseListener;
    private NativeResponse.AdDislikeListener mAdDislikeListener;
    private NativeResponse.AdEventListener mAdEventListener;
    private C5688a mAdInstanceInfo;
    private NativeResponse.AdInteractionListener mAdInteractionListener;
    private NativeResponse.AdPrivacyListener mAdPrivacyListener;
    private NativeResponse.AdShakeViewListener mAdShakeViewListener;
    private NativeResponse.AdShakeViewListener mCouponFloatViewListener;
    private NativeResponse.CustomizeMediaPlayer mCustomizeMediaPlayer;
    private Context mCxt;
    private NativeResponse.AdShakeViewListener mECommerceViewListener;
    private C5788dg mFeedsProd;
    private String mNoAdUniqueId;
    private C5773cs mUriUtils;

    public XAdNativeResponse(Context context, C5788dg c5788dg, C5688a c5688a) {
        this.isDownloadApp = false;
        this.mCxt = context;
        this.mAdInstanceInfo = c5688a;
        this.mFeedsProd = c5788dg;
        if (c5688a != null && c5688a.m17861q() == 2) {
            this.isDownloadApp = true;
        }
        this.mUriUtils = C5773cs.m18423a();
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public String getAdLogoUrl() {
        C5688a c5688a = this.mAdInstanceInfo;
        if (c5688a != null) {
            return c5688a.m17852h();
        }
        return "https://cpro.baidustatic.com/cpro/logo/sdk/mob-adIcon_2x.png";
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public String getBaiduLogoUrl() {
        C5688a c5688a = this.mAdInstanceInfo;
        if (c5688a != null) {
            return c5688a.m17853i();
        }
        return "https://cpro.baidustatic.com/cpro/logo/sdk/new-bg-logo.png";
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public String getTitle() {
        C5688a c5688a = this.mAdInstanceInfo;
        if (c5688a != null) {
            return c5688a.m17841a();
        }
        return "";
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public String getDesc() {
        C5688a c5688a = this.mAdInstanceInfo;
        if (c5688a != null) {
            return c5688a.m17846b();
        }
        return "";
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public String getIconUrl() {
        C5688a c5688a = this.mAdInstanceInfo;
        if (c5688a != null) {
            String strM17847c = c5688a.m17847c();
            return TextUtils.isEmpty(strM17847c) ? this.mAdInstanceInfo.m17848d() : strM17847c;
        }
        return "";
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public String getImageUrl() {
        C5688a c5688a = this.mAdInstanceInfo;
        if (c5688a != null) {
            return c5688a.m17848d();
        }
        return "";
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public int getAdActionType() {
        return this.mAdActionType;
    }

    public void setAdActionType(int i) {
        this.mAdActionType = i;
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public boolean isNeedDownloadApp() {
        return this.isDownloadApp;
    }

    public void setIsDownloadApp(boolean z) {
        this.isDownloadApp = z;
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public void pauseAppDownload() {
        if (this.mCxt == null || !this.isDownloadApp || this.mFeedsProd == null) {
            return;
        }
        JSONObject jSONObjectM17839Y = this.mAdInstanceInfo.m17839Y();
        try {
            jSONObjectM17839Y.put(PushConstants.URI_PACKAGE_NAME, getAppPackage());
            jSONObjectM17839Y.put("msg", "pauseDownload");
        } catch (JSONException unused) {
        }
        this.mFeedsProd.m18191a(jSONObjectM17839Y);
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public void cancelAppDownload() {
        if (this.mCxt == null || !this.isDownloadApp || this.mFeedsProd == null) {
            return;
        }
        JSONObject jSONObjectM17839Y = this.mAdInstanceInfo.m17839Y();
        try {
            jSONObjectM17839Y.put(PushConstants.URI_PACKAGE_NAME, getAppPackage());
            jSONObjectM17839Y.put("msg", "cancelDownload");
        } catch (JSONException unused) {
        }
        this.mFeedsProd.m18191a(jSONObjectM17839Y);
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public void resumeAppDownload() {
        C5688a c5688a;
        if (!this.isDownloadApp || this.mFeedsProd == null || (c5688a = this.mAdInstanceInfo) == null) {
            return;
        }
        JSONObject jSONObjectM17839Y = c5688a.m17839Y();
        try {
            jSONObjectM17839Y.put("msg", "resumeDownload");
        } catch (JSONException unused) {
        }
        this.mFeedsProd.m18191a(jSONObjectM17839Y);
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public int getDownloadStatus() {
        Context context;
        if (!this.isDownloadApp || (context = this.mCxt) == null) {
            return -1;
        }
        return C5713at.m18033a(context.getApplicationContext()).m18034a(this.mCxt.getApplicationContext(), getAppPackage());
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public boolean isReady(Context context) {
        return this.mAdInstanceInfo != null && System.currentTimeMillis() - this.mAdInstanceInfo.m17870z() <= this.mAdInstanceInfo.m17825K();
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public boolean isAdAvailable(Context context) {
        return this.mAdInstanceInfo != null && System.currentTimeMillis() - this.mAdInstanceInfo.m17870z() <= this.mAdInstanceInfo.m17825K();
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public long getAppSize() {
        C5688a c5688a = this.mAdInstanceInfo;
        if (c5688a != null) {
            return c5688a.m17854j();
        }
        return 0L;
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public boolean isAutoPlay() {
        C5688a c5688a = this.mAdInstanceInfo;
        return c5688a != null && c5688a.m17855k() == 1;
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public boolean isNonWifiAutoPlay() {
        C5688a c5688a = this.mAdInstanceInfo;
        return c5688a == null || c5688a.m17856l() == 1;
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public String getAppPackage() {
        C5688a c5688a = this.mAdInstanceInfo;
        if (c5688a != null) {
            return c5688a.m17857m();
        }
        return "";
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public List<String> getMultiPicUrls() {
        C5688a c5688a = this.mAdInstanceInfo;
        if (c5688a != null) {
            return c5688a.m17826L();
        }
        return null;
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public Map<String, String> getExtras() {
        HashMap map = new HashMap();
        C5788dg c5788dg = this.mFeedsProd;
        if (c5788dg != null) {
            map.put("appsid", c5788dg.f21282q);
        }
        return map;
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public void clearImpressionTaskWhenBack() {
        C5788dg c5788dg = this.mFeedsProd;
        if (c5788dg != null) {
            c5788dg.m18224o();
        }
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public void dislikeClick(DislikeEvent dislikeEvent) {
        C5688a c5688a = this.mAdInstanceInfo;
        if (c5688a == null || this.mFeedsProd == null || !(dislikeEvent instanceof DislikeInfo)) {
            return;
        }
        JSONObject jSONObjectM17839Y = c5688a.m17839Y();
        try {
            jSONObjectM17839Y.put("dislike_type", dislikeEvent.getDislikeType());
            jSONObjectM17839Y.put("msg", "dislike_click");
        } catch (Exception unused) {
        }
        this.mFeedsProd.m18191a(jSONObjectM17839Y);
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public List<DislikeEvent> getDislikeList() {
        ArrayList arrayList = new ArrayList();
        if (this.mAdInstanceInfo != null && this.mFeedsProd != null) {
            try {
                HashMap map = new HashMap();
                JSONObject jSONObjectM17839Y = this.mAdInstanceInfo.m17839Y();
                jSONObjectM17839Y.put("msg", "dislike_mapping");
                this.mFeedsProd.m18192a(jSONObjectM17839Y, map);
                Object obj = map.get("dislike_data");
                if (obj instanceof Map) {
                    Map map2 = (Map) obj;
                    for (String str : map2.keySet()) {
                        DislikeInfo dislikeInfo = new DislikeInfo();
                        dislikeInfo.dislikeName = str;
                        dislikeInfo.dislikeType = ((Integer) map2.get(str)).intValue();
                        arrayList.add(dislikeInfo);
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return arrayList;
    }

    public static class DislikeInfo implements DislikeEvent {
        private String dislikeName;
        private int dislikeType;

        private DislikeInfo() {
        }

        @Override // com.baidu.mobads.sdk.api.DislikeEvent
        public String getDislikeName() {
            return this.dislikeName;
        }

        @Override // com.baidu.mobads.sdk.api.DislikeEvent
        public int getDislikeType() {
            return this.dislikeType;
        }
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public void permissionClick() {
        C5688a c5688a = this.mAdInstanceInfo;
        if (c5688a == null || this.mFeedsProd == null) {
            return;
        }
        String strM17824J = c5688a.m17824J();
        JSONObject jSONObjectM17839Y = this.mAdInstanceInfo.m17839Y();
        try {
            jSONObjectM17839Y.put("permissionUrl", strM17824J);
            jSONObjectM17839Y.put("msg", "permissionClick");
        } catch (JSONException unused) {
        }
        this.mFeedsProd.m18191a(jSONObjectM17839Y);
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public void privacyClick() {
        C5688a c5688a = this.mAdInstanceInfo;
        if (c5688a == null || this.mFeedsProd == null) {
            return;
        }
        String strM17822H = c5688a.m17822H();
        JSONObject jSONObjectM17839Y = this.mAdInstanceInfo.m17839Y();
        try {
            jSONObjectM17839Y.put("privacy_link", strM17822H);
            jSONObjectM17839Y.put("msg", "privacyClick");
        } catch (JSONException unused) {
        }
        this.mFeedsProd.m18191a(jSONObjectM17839Y);
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public void functionClick() {
        C5688a c5688a = this.mAdInstanceInfo;
        if (c5688a == null || this.mFeedsProd == null) {
            return;
        }
        String strM17823I = c5688a.m17823I();
        JSONObject jSONObjectM17839Y = this.mAdInstanceInfo.m17839Y();
        try {
            jSONObjectM17839Y.put("function_link", strM17823I);
            jSONObjectM17839Y.put("msg", "functionClick");
        } catch (JSONException unused) {
        }
        this.mFeedsProd.m18191a(jSONObjectM17839Y);
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public void unionLogoClick() {
        if (this.mFeedsProd == null || this.mUriUtils == null) {
            return;
        }
        JSONObject jSONObjectM17839Y = this.mAdInstanceInfo.m17839Y();
        try {
            jSONObjectM17839Y.put("unionUrl", "https://union.baidu.com/");
            jSONObjectM17839Y.put("msg", "unionLogoClick");
        } catch (Throwable unused) {
        }
        this.mFeedsProd.m18191a(jSONObjectM17839Y);
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public void recordImpression(View view) {
        C5688a c5688a;
        C5788dg c5788dg = this.mFeedsProd;
        if (c5788dg == null || (c5688a = this.mAdInstanceInfo) == null) {
            return;
        }
        c5788dg.m18185a(view, c5688a.m17839Y());
    }

    public void onAdClose(NativeResponse nativeResponse) {
        NativeResponse.AdCloseListener adCloseListener = this.mAdCloseListener;
        if (adCloseListener != null) {
            adCloseListener.onAdClose(nativeResponse);
        }
    }

    public void onDislikeShow() {
        NativeResponse.AdDislikeListener adDislikeListener = this.mAdDislikeListener;
        if (adDislikeListener != null) {
            adDislikeListener.onDislikeWindowShow();
        }
    }

    public void onDislikeClick(String str) {
        NativeResponse.AdDislikeListener adDislikeListener = this.mAdDislikeListener;
        if (adDislikeListener != null) {
            adDislikeListener.onDislikeItemClick(str);
        }
    }

    public void onDislikeClose() {
        NativeResponse.AdDislikeListener adDislikeListener = this.mAdDislikeListener;
        if (adDislikeListener != null) {
            adDislikeListener.onDislikeWindowClose();
        }
    }

    public void handleClick(View view) {
        handleClick(view, -1);
    }

    public void handleClick(View view, int i) {
        handleClick(view, i, false);
    }

    public void handleClick(View view, boolean z) {
        handleClick(view, -1, z);
    }

    public void handleClick(View view, int i, boolean z) {
        C5688a c5688a;
        if (this.mFeedsProd == null || (c5688a = this.mAdInstanceInfo) == null) {
            return;
        }
        JSONObject jSONObjectM17839Y = c5688a.m17839Y();
        try {
            jSONObjectM17839Y.put("progress", i);
            jSONObjectM17839Y.put(SplashAd.KEY_POPDIALOG_DOWNLOAD, z);
            jSONObjectM17839Y.put("isDownloadApp", this.isDownloadApp);
        } catch (Throwable unused) {
        }
        this.mFeedsProd.m18198b(view, jSONObjectM17839Y);
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public String getPublisher() {
        C5688a c5688a = this.mAdInstanceInfo;
        if (c5688a != null) {
            return c5688a.m17821G();
        }
        return "";
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public String getAppPrivacyLink() {
        C5688a c5688a = this.mAdInstanceInfo;
        if (c5688a != null) {
            return c5688a.m17822H();
        }
        return "";
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public String getAppPermissionLink() {
        C5688a c5688a = this.mAdInstanceInfo;
        if (c5688a != null) {
            return c5688a.m17824J();
        }
        return "";
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public String getAppFunctionLink() {
        C5688a c5688a = this.mAdInstanceInfo;
        if (c5688a != null) {
            return c5688a.m17823I();
        }
        return "";
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public String getAppVersion() {
        C5688a c5688a = this.mAdInstanceInfo;
        if (c5688a != null) {
            return c5688a.m17820F();
        }
        return "";
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public String getMarketingPendant() {
        C5688a c5688a = this.mAdInstanceInfo;
        if (c5688a != null) {
            return c5688a.m17831Q();
        }
        return "";
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public String getActButtonString() {
        C5688a c5688a = this.mAdInstanceInfo;
        if (c5688a != null) {
            JSONObject jSONObjectM17839Y = c5688a.m17839Y();
            try {
                jSONObjectM17839Y.put("msg", "creative_call");
                jSONObjectM17839Y.put("creative_type", "cta_get");
            } catch (Exception unused) {
            }
            this.mFeedsProd.m18191a(jSONObjectM17839Y);
            return this.mAdInstanceInfo.m17832R();
        }
        return "";
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public String getVideoUrl() {
        C5688a c5688a = this.mAdInstanceInfo;
        if (c5688a != null) {
            return c5688a.m17858n();
        }
        return "";
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public int getDuration() {
        C5688a c5688a = this.mAdInstanceInfo;
        if (c5688a != null) {
            return c5688a.m17868x();
        }
        return 0;
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public NativeResponse.MaterialType getMaterialType() {
        C5688a c5688a = this.mAdInstanceInfo;
        if (c5688a == null) {
            return NativeResponse.MaterialType.NORMAL;
        }
        if ("video".equals(c5688a.m17869y())) {
            return NativeResponse.MaterialType.VIDEO;
        }
        if ("live".equals(this.mAdInstanceInfo.m17869y())) {
            return NativeResponse.MaterialType.LIVE;
        }
        if (C5688a.f20924f.equals(this.mAdInstanceInfo.m17869y())) {
            return NativeResponse.MaterialType.HTML;
        }
        return NativeResponse.MaterialType.NORMAL;
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public String getHtmlSnippet() {
        C5688a c5688a = this.mAdInstanceInfo;
        if (c5688a != null) {
            return c5688a.m17860p();
        }
        return "";
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public WebView getWebView() {
        C5788dg c5788dg = this.mFeedsProd;
        if (c5788dg != null) {
            return (WebView) c5788dg.mo18232w();
        }
        return null;
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public String getAdMaterialType() {
        C5688a c5688a = this.mAdInstanceInfo;
        if (c5688a == null) {
            return NativeResponse.MaterialType.NORMAL.getValue();
        }
        if ("video".equals(c5688a.m17869y())) {
            return NativeResponse.MaterialType.VIDEO.getValue();
        }
        if ("live".equals(this.mAdInstanceInfo.m17869y())) {
            return NativeResponse.MaterialType.LIVE.getValue();
        }
        if (C5688a.f20924f.equals(this.mAdInstanceInfo.m17869y())) {
            return NativeResponse.MaterialType.HTML.getValue();
        }
        return NativeResponse.MaterialType.NORMAL.getValue();
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public int getStyleType() {
        C5688a c5688a = this.mAdInstanceInfo;
        if (c5688a != null) {
            return c5688a.m17866v();
        }
        return 0;
    }

    private int getActionType() {
        return this.mAdInstanceInfo.m17861q();
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public int getContainerWidth() {
        C5688a c5688a = this.mAdInstanceInfo;
        if (c5688a != null) {
            return c5688a.m17863s();
        }
        return 0;
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public int getContainerHeight() {
        C5688a c5688a = this.mAdInstanceInfo;
        if (c5688a != null) {
            return c5688a.m17864t();
        }
        return 0;
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public int getContainerSizeType() {
        C5688a c5688a = this.mAdInstanceInfo;
        if (c5688a != null) {
            return c5688a.m17865u();
        }
        return 0;
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public String getECPMLevel() {
        C5688a c5688a = this.mAdInstanceInfo;
        if (c5688a != null) {
            return c5688a.m17815A();
        }
        return "";
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public int getRewardTime() {
        C5688a c5688a = this.mAdInstanceInfo;
        if (c5688a != null) {
            return c5688a.m17817C();
        }
        return 0;
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public String getRewardText() {
        C5688a c5688a = this.mAdInstanceInfo;
        if (c5688a != null) {
            return c5688a.m17818D();
        }
        return "";
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public String getPECPM() {
        C5688a c5688a = this.mAdInstanceInfo;
        if (c5688a != null) {
            return c5688a.m17816B();
        }
        return "";
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public String getAuthorName() {
        C5688a c5688a = this.mAdInstanceInfo;
        if (c5688a != null && !TextUtils.isEmpty(c5688a.m17819E())) {
            return DinamicTokenizer.TokenDLR + this.mAdInstanceInfo.m17819E();
        }
        return "";
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public void biddingSuccess(LinkedHashMap<String, Object> linkedHashMap, BiddingListener biddingListener) {
        C5788dg c5788dg;
        C5688a c5688a = this.mAdInstanceInfo;
        if (c5688a == null || (c5788dg = this.mFeedsProd) == null) {
            return;
        }
        c5788dg.m18189a(c5688a.m17827M(), true, linkedHashMap, biddingListener);
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public void biddingFail(LinkedHashMap<String, Object> linkedHashMap, BiddingListener biddingListener) {
        if (this.mFeedsProd != null) {
            String strM17827M = this.mNoAdUniqueId;
            C5688a c5688a = this.mAdInstanceInfo;
            if (c5688a != null) {
                strM17827M = c5688a.m17827M();
            }
            this.mFeedsProd.m18189a(strM17827M, false, linkedHashMap, biddingListener);
        }
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public void registerViewForInteraction(View view, List<View> list, List<View> list2, NativeResponse.AdInteractionListener adInteractionListener) {
        registerViewForInteraction(view, list, list2, null, adInteractionListener);
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public void registerViewForInteraction(View view, List<View> list, List<View> list2, Map<String, List<View>> map, NativeResponse.AdInteractionListener adInteractionListener) {
        this.mAdInteractionListener = adInteractionListener;
        if (this.mFeedsProd != null) {
            try {
                HashMap map2 = new HashMap();
                map2.put(IReward.AD_VIEW, view);
                map2.put("clickViews", list);
                map2.put("creativeViews", list2);
                map2.put("extraViews", map);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("msg", "registerViewForInteraction");
                jSONObject.put("uniqueId", getUniqueId());
                jSONObject.put("isDownloadApp", this.isDownloadApp);
                this.mFeedsProd.m18192a(jSONObject, map2);
            } catch (Throwable th) {
                C5743bv.m18291a().m18308c(TAG, "registerViewForInteraction failed: " + th.getMessage());
            }
        }
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public View renderShakeView(int i, int i2, NativeResponse.AdShakeViewListener adShakeViewListener) {
        if (this.mFeedsProd == null) {
            return null;
        }
        try {
            this.mAdShakeViewListener = adShakeViewListener;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("msg", "renderShakeView");
            jSONObject.put("uniqueId", getUniqueId());
            jSONObject.put("w", i);
            jSONObject.put(IAdInterListener.AdReqParam.HEIGHT, i2);
            jSONObject.put("isDownloadApp", this.isDownloadApp);
            HashMap map = new HashMap();
            this.mFeedsProd.m18192a(jSONObject, map);
            Object obj = map.get("shake_view");
            if (obj instanceof View) {
                return (View) obj;
            }
            return null;
        } catch (Throwable th) {
            C5743bv.m18291a().m18308c(TAG, "renderShakeView failed: " + th.getMessage());
            return null;
        }
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public ShakeViewContainer renderShakeViewContainer() {
        if (this.mFeedsProd == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("msg", "renderShakeView");
            jSONObject.put("uniqueId", getUniqueId());
            jSONObject.put("w", 80);
            jSONObject.put(IAdInterListener.AdReqParam.HEIGHT, 80);
            jSONObject.put("isDownloadApp", this.isDownloadApp);
            jSONObject.put("isContainer", "1");
            HashMap map = new HashMap();
            this.mFeedsProd.m18192a(jSONObject, map);
            Object obj = map.get("shake_view");
            Object obj2 = map.get("shake_controller");
            if ((obj instanceof RelativeLayout) && (obj2 instanceof IOAdEventListener)) {
                return new C5705al((RelativeLayout) obj, (IOAdEventListener) obj2);
            }
            return null;
        } catch (Throwable th) {
            C5743bv.m18291a().m18308c(TAG, "renderShakeView failed: " + th.getMessage());
            return null;
        }
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public View renderSlideView(int i, int i2, int i3, NativeResponse.AdShakeViewListener adShakeViewListener) {
        if (this.mFeedsProd == null) {
            return null;
        }
        try {
            this.mAdShakeViewListener = adShakeViewListener;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("w", i);
            jSONObject.put(IAdInterListener.AdReqParam.HEIGHT, i2);
            jSONObject.put("repeat", i3);
            return renderNativeView("native_slide_view", jSONObject);
        } catch (Throwable th) {
            C5743bv.m18291a().m18308c(TAG, "renderSlideView failed: " + th.getMessage());
            return null;
        }
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public View renderFlipPageView() {
        if (this.mFeedsProd == null) {
            return null;
        }
        try {
            return renderNativeView("native_coupon_flip_page", new JSONObject());
        } catch (Throwable th) {
            C5743bv.m18291a().m18308c(TAG, "renderFlipPageView failed: " + th.getMessage());
            return null;
        }
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public View renderCouponFloatView(NativeResponse.AdShakeViewListener adShakeViewListener) {
        if (this.mFeedsProd == null) {
            return null;
        }
        try {
            this.mCouponFloatViewListener = adShakeViewListener;
            return renderNativeView("native_coupon_float_icon", new JSONObject());
        } catch (Throwable th) {
            C5743bv.m18291a().m18308c(TAG, "renderCouponFloatView failed: " + th.getMessage());
            return null;
        }
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public View renderBulletView(int i, int i2) {
        if (this.mFeedsProd == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("w", i);
            jSONObject.put(IAdInterListener.AdReqParam.HEIGHT, i2);
            return renderNativeView("native_bullet_view", jSONObject);
        } catch (Throwable th) {
            C5743bv.m18291a().m18308c(TAG, "renderBulletView failed: " + th.getMessage());
            return null;
        }
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public View renderECommerceView(NativeResponse.AdShakeViewListener adShakeViewListener) {
        if (this.mFeedsProd == null) {
            return null;
        }
        try {
            this.mECommerceViewListener = adShakeViewListener;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("viewId", "native_e_commerce_view");
            jSONObject.put("msg", "renderECommerceView");
            jSONObject.put("uniqueId", getUniqueId());
            jSONObject.put("isDownloadApp", this.isDownloadApp);
            HashMap map = new HashMap();
            this.mFeedsProd.m18192a(jSONObject, map);
            Object obj = map.get("native_e_commerce_view");
            if (obj instanceof View) {
                return (View) obj;
            }
            return null;
        } catch (Throwable th) {
            C5743bv.m18291a().m18308c(TAG, "renderECommerceView failed: " + th.getMessage());
            return null;
        }
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public View renderECommerceView(int i, int i2, NativeResponse.AdShakeViewListener adShakeViewListener) {
        if (this.mFeedsProd == null) {
            return null;
        }
        try {
            this.mECommerceViewListener = adShakeViewListener;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("viewId", "native_e_commerce_view");
            jSONObject.put("msg", "renderECommerceView");
            jSONObject.put("w", i);
            jSONObject.put(IAdInterListener.AdReqParam.HEIGHT, i2);
            jSONObject.put("uniqueId", getUniqueId());
            jSONObject.put("isDownloadApp", this.isDownloadApp);
            HashMap map = new HashMap();
            this.mFeedsProd.m18192a(jSONObject, map);
            Object obj = map.get("native_e_commerce_view");
            if (obj instanceof View) {
                return (View) obj;
            }
            return null;
        } catch (Throwable th) {
            C5743bv.m18291a().m18308c(TAG, "renderECommerceView failed: " + th.getMessage());
            return null;
        }
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public View renderShopCouponMagneticStickerView(int i, int i2, NativeResponse.AdShakeViewListener adShakeViewListener) {
        if (this.mFeedsProd == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("viewId", "native_magnetic_patch");
            jSONObject.put("msg", "renderShopCouponMagneticStickerView");
            jSONObject.put("w", i);
            jSONObject.put(IAdInterListener.AdReqParam.HEIGHT, i2);
            jSONObject.put("uniqueId", getUniqueId());
            jSONObject.put("isDownloadApp", this.isDownloadApp);
            HashMap map = new HashMap();
            this.mFeedsProd.m18192a(jSONObject, map);
            Object obj = map.get("native_magnetic_patch");
            if (obj instanceof View) {
                return (View) obj;
            }
            return null;
        } catch (Throwable th) {
            C5743bv.m18291a().m18308c(TAG, "renderShopCouponMagneticStickerView failed: " + th.getMessage());
            return null;
        }
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public View renderShopCouponMagneticStickerView(int i, int i2) {
        return renderShopCouponMagneticStickerView(i, i2, null);
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public void setAdPrivacyListener(NativeResponse.AdPrivacyListener adPrivacyListener) {
        this.mAdPrivacyListener = adPrivacyListener;
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public void setAdEventListener(NativeResponse.AdEventListener adEventListener) {
        this.mAdEventListener = adEventListener;
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public int getMainPicWidth() {
        C5688a c5688a = this.mAdInstanceInfo;
        if (c5688a != null) {
            return c5688a.m17849e();
        }
        return 0;
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public int getMainPicHeight() {
        C5688a c5688a = this.mAdInstanceInfo;
        if (c5688a != null) {
            return c5688a.m17850f();
        }
        return 0;
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public String getBrandName() {
        C5688a c5688a = this.mAdInstanceInfo;
        if (c5688a != null) {
            return c5688a.m17851g();
        }
        return "";
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public NativeResponse.CustomizeMediaPlayer getCustomizeMediaPlayer() {
        C5688a c5688a;
        if (this.mCustomizeMediaPlayer == null && (c5688a = this.mAdInstanceInfo) != null && c5688a.m17838X() == 1) {
            this.mCustomizeMediaPlayer = new C5807r(this.mFeedsProd, this.mAdInstanceInfo);
        }
        return this.mCustomizeMediaPlayer;
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public void stopNativeView(View view) {
        if (this.mFeedsProd != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("msg", "stopNativeView");
                jSONObject.put("uniqueId", getUniqueId());
                HashMap map = new HashMap();
                map.put("native_view", view);
                this.mFeedsProd.m18192a(jSONObject, map);
            } catch (Throwable th) {
                C5743bv.m18291a().m18308c(TAG, "stopNativeView failed: " + th.getMessage());
            }
        }
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse
    public Object getAdDataForKey(String str) {
        if (this.mAdInstanceInfo == null) {
            return null;
        }
        if ("request_id".equals(str)) {
            return this.mAdInstanceInfo.m17840Z();
        }
        if ("dp_id".equals(str)) {
            return this.mAdInstanceInfo.m17843aa();
        }
        if ("ecafd_bind".equals(str)) {
            return Integer.valueOf(this.mAdInstanceInfo.m17844ab());
        }
        if ("ecafd_order".equals(str)) {
            return Integer.valueOf(this.mAdInstanceInfo.m17845ac());
        }
        return this.mAdInstanceInfo.m17842a(str);
    }

    public JSONObject getExtraParams() {
        C5688a c5688a = this.mAdInstanceInfo;
        if (c5688a != null) {
            return c5688a.m17828N();
        }
        return null;
    }

    public void preloadVideoMaterial() {
        C5688a c5688a;
        if (this.mFeedsProd == null || (c5688a = this.mAdInstanceInfo) == null) {
            return;
        }
        JSONObject jSONObjectM17839Y = c5688a.m17839Y();
        try {
            jSONObjectM17839Y.put("msg", "preloadVideoMaterial");
        } catch (JSONException unused) {
        }
        this.mFeedsProd.m18191a(jSONObjectM17839Y);
    }

    public void setNoAdUniqueId(String str) {
        this.mNoAdUniqueId = str;
    }

    public String getUniqueId() {
        C5688a c5688a = this.mAdInstanceInfo;
        if (c5688a != null) {
            return c5688a.m17827M();
        }
        return "";
    }

    public void onAdClick() {
        NativeResponse.AdInteractionListener adInteractionListener = this.mAdInteractionListener;
        if (adInteractionListener != null) {
            adInteractionListener.onAdClick();
        }
    }

    public void onADExposed() {
        NativeResponse.AdInteractionListener adInteractionListener = this.mAdInteractionListener;
        if (adInteractionListener != null) {
            adInteractionListener.onADExposed();
        }
    }

    public void onADExposureFailed(int i) {
        NativeResponse.AdInteractionListener adInteractionListener = this.mAdInteractionListener;
        if (adInteractionListener != null) {
            adInteractionListener.onADExposureFailed(i);
        }
    }

    public void onADStatusChanged() {
        NativeResponse.AdInteractionListener adInteractionListener = this.mAdInteractionListener;
        if (adInteractionListener != null) {
            adInteractionListener.onADStatusChanged();
        }
    }

    public void onADPermissionShow(boolean z) {
        NativeResponse.AdPrivacyListener adPrivacyListener = this.mAdPrivacyListener;
        if (adPrivacyListener != null) {
            if (z) {
                adPrivacyListener.onADPermissionShow();
            } else {
                adPrivacyListener.onADPermissionClose();
            }
        }
    }

    public void onAdDownloadWindow(boolean z) {
        NativeResponse.AdPrivacyListener adPrivacyListener = this.mAdPrivacyListener;
        if (adPrivacyListener == null || !(adPrivacyListener instanceof NativeResponse.AdDownloadWindowListener)) {
            return;
        }
        if (z) {
            ((NativeResponse.AdDownloadWindowListener) adPrivacyListener).adDownloadWindowShow();
        } else {
            ((NativeResponse.AdDownloadWindowListener) adPrivacyListener).adDownloadWindowClose();
        }
    }

    public void onADPrivacyClick() {
        NativeResponse.AdPrivacyListener adPrivacyListener = this.mAdPrivacyListener;
        if (adPrivacyListener != null) {
            adPrivacyListener.onADPrivacyClick();
        }
    }

    public void onADFunctionClick() {
        NativeResponse.AdPrivacyListener adPrivacyListener = this.mAdPrivacyListener;
        if (adPrivacyListener != null) {
            adPrivacyListener.onADFunctionClick();
        }
    }

    public void onShakeViewDismiss() {
        NativeResponse.AdShakeViewListener adShakeViewListener = this.mAdShakeViewListener;
        if (adShakeViewListener != null) {
            adShakeViewListener.onDismiss();
        }
    }

    public void onCouponFloatDismiss() {
        NativeResponse.AdShakeViewListener adShakeViewListener = this.mCouponFloatViewListener;
        if (adShakeViewListener != null) {
            adShakeViewListener.onDismiss();
        }
    }

    public void onECommerceDismiss() {
        NativeResponse.AdShakeViewListener adShakeViewListener = this.mECommerceViewListener;
        if (adShakeViewListener != null) {
            adShakeViewListener.onDismiss();
        }
    }

    public void onAdEvent(int i, Map<String, Object> map) {
        if (i == 1) {
            NativeResponse.AdEventListener adEventListener = this.mAdEventListener;
            if (adEventListener != null) {
                adEventListener.onAdEvent(i, map);
                return;
            }
            return;
        }
        if (i != 2 || this.mAdInteractionListener == null || map == null) {
            return;
        }
        String str = map.get("reward_type") instanceof String ? (String) map.get("reward_type") : "";
        int iIntValue = map.get("reward_remaining_time_s") instanceof Integer ? ((Integer) map.get("reward_remaining_time_s")).intValue() : 0;
        if (TextUtils.equals("1", str)) {
            this.mAdInteractionListener.adActRewardSuccess();
        } else if (TextUtils.equals(str, "0")) {
            this.mAdInteractionListener.adActReward(iIntValue);
        }
    }

    public void setAdDislikeListener(NativeResponse.AdDislikeListener adDislikeListener) {
        this.mAdDislikeListener = adDislikeListener;
    }

    public NativeResponse.AdDislikeListener getAdDislikeListener() {
        return this.mAdDislikeListener;
    }

    public void setAdCloseListener(NativeResponse.AdCloseListener adCloseListener) {
        this.mAdCloseListener = adCloseListener;
    }

    public NativeResponse.AdCloseListener getAdCloseListener() {
        return this.mAdCloseListener;
    }

    public void onAdUnionClick() {
        NativeResponse.AdInteractionListener adInteractionListener = this.mAdInteractionListener;
        if (adInteractionListener != null) {
            adInteractionListener.onAdUnionClick();
        }
    }

    public String getMarketingICONUrl() {
        C5688a c5688a = this.mAdInstanceInfo;
        if (c5688a != null) {
            return c5688a.m17829O();
        }
        return "";
    }

    public String getMarketingDesc() {
        C5688a c5688a = this.mAdInstanceInfo;
        if (c5688a != null) {
            return c5688a.m17830P();
        }
        return "";
    }

    public int getBtnStyleType() {
        C5688a c5688a = this.mAdInstanceInfo;
        if (c5688a != null) {
            return c5688a.m17833S();
        }
        return 0;
    }

    public List<String> getBtnStyleColors() {
        C5688a c5688a = this.mAdInstanceInfo;
        if (c5688a != null) {
            return c5688a.m17834T();
        }
        return null;
    }

    private IAdInterListener getAdInterListener() {
        C5788dg c5788dg = this.mFeedsProd;
        if (c5788dg != null) {
            return c5788dg.f21278m;
        }
        return null;
    }

    public List<String> getThirdTrackers(String str) {
        if (this.mAdInstanceInfo == null) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            JSONObject jSONObjectM17835U = this.mAdInstanceInfo.m17835U();
            if (jSONObjectM17835U != null) {
                Iterator<String> itKeys = jSONObjectM17835U.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (next.equals(str)) {
                        JSONArray jSONArrayOptJSONArray = jSONObjectM17835U.optJSONArray(next);
                        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                            arrayList.add(jSONArrayOptJSONArray.optString(i));
                        }
                    }
                }
            }
            return arrayList;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public View renderNativeView(String str, JSONObject jSONObject) {
        try {
            jSONObject.put("viewId", str);
            jSONObject.put("msg", "renderNativeView");
            jSONObject.put("uniqueId", getUniqueId());
            jSONObject.put("isDownloadApp", this.isDownloadApp);
            HashMap map = new HashMap();
            this.mFeedsProd.m18192a(jSONObject, map);
            Object obj = map.get(str);
            if (obj instanceof View) {
                return (View) obj;
            }
            return null;
        } catch (Throwable th) {
            C5743bv.m18291a().m18308c(TAG, "renderNativeView failed: " + th.getMessage());
            return null;
        }
    }

    public void renderNativeView(String str, JSONObject jSONObject, Map<String, Object> map) {
        try {
            jSONObject.put("viewId", str);
            jSONObject.put("msg", "renderNativeView");
            jSONObject.put("uniqueId", getUniqueId());
            jSONObject.put("isDownloadApp", this.isDownloadApp);
            this.mFeedsProd.m18192a(jSONObject, map);
        } catch (Throwable th) {
            C5743bv.m18291a().m18308c(TAG, "renderNativeView failed: " + th.getMessage());
        }
    }

    public int isRegionClick() {
        C5688a c5688a = this.mAdInstanceInfo;
        if (c5688a != null) {
            return c5688a.m17836V();
        }
        return 2;
    }

    public int isShowDialog() {
        C5688a c5688a = this.mAdInstanceInfo;
        if (c5688a != null) {
            return c5688a.m17837W();
        }
        return 2;
    }

    private String getProd() {
        C5788dg c5788dg = this.mFeedsProd;
        if (c5788dg != null) {
            return c5788dg.m18495e();
        }
        return "";
    }
}
