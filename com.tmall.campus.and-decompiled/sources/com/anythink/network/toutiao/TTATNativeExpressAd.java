package com.anythink.network.toutiao;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import android.view.View;
import com.anythink.china.api.CustomAdapterDownloadListener;
import com.anythink.core.api.ATAdConst;
import com.anythink.nativead.api.ATNativePrepareInfo;
import com.anythink.nativead.unitgroup.AbstractC5318a;
import com.anythink.nativead.unitgroup.api.CustomNativeAd;
import com.bytedance.sdk.openadsdk.DislikeInfo;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.TTAdDislike;
import com.bytedance.sdk.openadsdk.TTAppDownloadListener;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class TTATNativeExpressAd extends CustomNativeAd {

    /* JADX INFO: renamed from: j */
    private static final String f20121j = "TTATNativeExpressAd";

    /* JADX INFO: renamed from: a */
    TTNativeExpressAd f20122a;

    /* JADX INFO: renamed from: b */
    Context f20123b;

    /* JADX INFO: renamed from: c */
    String f20124c;

    /* JADX INFO: renamed from: d */
    double f20125d;

    /* JADX INFO: renamed from: e */
    double f20126e;

    /* JADX INFO: renamed from: f */
    boolean f20127f;

    /* JADX INFO: renamed from: g */
    TTDislikeDialogAbstract f20128g;

    /* JADX INFO: renamed from: h */
    private final Map<String, Object> f20129h;

    /* JADX INFO: renamed from: i */
    View f20130i;

    /* JADX INFO: renamed from: com.anythink.network.toutiao.TTATNativeExpressAd$a */
    public class C5534a implements TTNativeExpressAd.ExpressVideoAdListener {
        public C5534a() {
        }

        @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressVideoAdListener
        public void onClickRetry() {
        }

        @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressVideoAdListener
        public void onProgressUpdate(long j, long j2) {
            if (TTATNativeExpressAd.this.getVideoDuration() == 0.0d) {
                TTATNativeExpressAd.this.setVideoDuration(j2 / 1000.0d);
            }
            TTATNativeExpressAd tTATNativeExpressAd = TTATNativeExpressAd.this;
            double d = j / 1000.0d;
            tTATNativeExpressAd.f20125d = d;
            tTATNativeExpressAd.notifyAdVideoPlayProgress((int) d);
        }

        @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressVideoAdListener
        public void onVideoAdComplete() {
            TTATNativeExpressAd.this.notifyAdVideoEnd();
        }

        @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressVideoAdListener
        public void onVideoAdContinuePlay() {
        }

        @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressVideoAdListener
        public void onVideoAdPaused() {
        }

        @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressVideoAdListener
        public void onVideoAdStartPlay() {
            TTATNativeExpressAd.this.notifyAdVideoStart();
        }

        @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressVideoAdListener
        public void onVideoError(int i, int i2) {
            Log.i(TTATNativeExpressAd.f20121j, String.format("onVideoError, errorCode: %d, errorMsg: %s", Integer.valueOf(i), i2 + ""));
            TTATNativeExpressAd.this.notifyAdVideoVideoPlayFail("" + i, "" + i2);
        }

        @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressVideoAdListener
        public void onVideoLoad() {
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.toutiao.TTATNativeExpressAd$b */
    public class C5535b implements TTAppDownloadListener {
        public C5535b() {
        }

        @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
        public void onDownloadActive(long j, long j2, String str, String str2) {
            TTATNativeExpressAd tTATNativeExpressAd = TTATNativeExpressAd.this;
            if (tTATNativeExpressAd.f20127f) {
                if (((AbstractC5318a) tTATNativeExpressAd).mDownloadListener == null || !(((AbstractC5318a) TTATNativeExpressAd.this).mDownloadListener instanceof CustomAdapterDownloadListener)) {
                    return;
                }
                ((CustomAdapterDownloadListener) ((AbstractC5318a) TTATNativeExpressAd.this).mDownloadListener).onDownloadUpdate(j, j2, str, str2);
                return;
            }
            tTATNativeExpressAd.f20127f = true;
            if (((AbstractC5318a) tTATNativeExpressAd).mDownloadListener == null || !(((AbstractC5318a) TTATNativeExpressAd.this).mDownloadListener instanceof CustomAdapterDownloadListener)) {
                return;
            }
            ((CustomAdapterDownloadListener) ((AbstractC5318a) TTATNativeExpressAd.this).mDownloadListener).onDownloadStart(j, j2, str, str2);
        }

        @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
        public void onDownloadFailed(long j, long j2, String str, String str2) {
            if (((AbstractC5318a) TTATNativeExpressAd.this).mDownloadListener == null || !(((AbstractC5318a) TTATNativeExpressAd.this).mDownloadListener instanceof CustomAdapterDownloadListener)) {
                return;
            }
            ((CustomAdapterDownloadListener) ((AbstractC5318a) TTATNativeExpressAd.this).mDownloadListener).onDownloadFail(j, j2, str, str2);
        }

        @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
        public void onDownloadFinished(long j, String str, String str2) {
            if (((AbstractC5318a) TTATNativeExpressAd.this).mDownloadListener == null || !(((AbstractC5318a) TTATNativeExpressAd.this).mDownloadListener instanceof CustomAdapterDownloadListener)) {
                return;
            }
            ((CustomAdapterDownloadListener) ((AbstractC5318a) TTATNativeExpressAd.this).mDownloadListener).onDownloadFinish(j, str, str2);
        }

        @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
        public void onDownloadPaused(long j, long j2, String str, String str2) {
            if (((AbstractC5318a) TTATNativeExpressAd.this).mDownloadListener == null || !(((AbstractC5318a) TTATNativeExpressAd.this).mDownloadListener instanceof CustomAdapterDownloadListener)) {
                return;
            }
            ((CustomAdapterDownloadListener) ((AbstractC5318a) TTATNativeExpressAd.this).mDownloadListener).onDownloadPause(j, j2, str, str2);
        }

        @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
        public void onIdle() {
        }

        @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
        public void onInstalled(String str, String str2) {
            if (((AbstractC5318a) TTATNativeExpressAd.this).mDownloadListener == null || !(((AbstractC5318a) TTATNativeExpressAd.this).mDownloadListener instanceof CustomAdapterDownloadListener)) {
                return;
            }
            ((CustomAdapterDownloadListener) ((AbstractC5318a) TTATNativeExpressAd.this).mDownloadListener).onInstalled(str, str2);
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.toutiao.TTATNativeExpressAd$c */
    public class C5536c implements TTAdDislike.DislikeInteractionCallback {
        public C5536c() {
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdDislike.DislikeInteractionCallback
        public void onCancel() {
        }

        @Deprecated
        public void onRefuse() {
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdDislike.DislikeInteractionCallback
        public void onSelected(int i, String str, boolean z) {
            TTATNativeExpressAd.this.notifyAdDislikeClick();
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdDislike.DislikeInteractionCallback
        public void onShow() {
        }

        @Deprecated
        public void onSelected(int i, String str) {
            TTATNativeExpressAd.this.notifyAdDislikeClick();
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.toutiao.TTATNativeExpressAd$d */
    public class C5537d implements TTNativeExpressAd.ExpressAdInteractionListener {
        public C5537d() {
        }

        @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
        public void onAdClicked(View view, int i) {
            TTATNativeExpressAd.this.notifyAdClicked();
        }

        @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
        public void onAdShow(View view, int i) {
            Log.i(TTATNativeExpressAd.f20121j, "onAdShow()");
            TTATNativeExpressAd tTATNativeExpressAd = TTATNativeExpressAd.this;
            TTATInitManager tTATInitManager = TTATInitManager.getInstance();
            TTATNativeExpressAd tTATNativeExpressAd2 = TTATNativeExpressAd.this;
            tTATNativeExpressAd.setNetworkInfoMap(tTATInitManager.m16871a(tTATNativeExpressAd2.f20122a, tTATNativeExpressAd2.f20129h));
            TTATNativeExpressAd.this.notifyAdImpression();
        }

        @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
        public void onRenderFail(View view, String str, int i) {
        }

        @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
        public void onRenderSuccess(View view, float f, float f2) {
        }
    }

    public TTATNativeExpressAd(Context context, String str, TTNativeExpressAd tTNativeExpressAd, boolean z, boolean z2) {
        this(context, str, tTNativeExpressAd, z, z2, 0.0f, 0.0f);
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public void clear(View view) {
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public void destroy() {
        Log.i(f20121j, "destroy()");
        this.f20130i = null;
        TTNativeExpressAd tTNativeExpressAd = this.f20122a;
        if (tTNativeExpressAd != null) {
            tTNativeExpressAd.setExpressInteractionListener((TTNativeExpressAd.AdInteractionListener) null);
            this.f20122a.destroy();
            this.f20122a = null;
        }
        this.f20123b = null;
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.IATThirdPartyMaterial
    public Bitmap getAdLogo() {
        return null;
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.nativead.unitgroup.AbstractC5318a, com.anythink.core.api.IATThirdPartyMaterial
    public View getAdMediaView(Object... objArr) {
        TTNativeExpressAd tTNativeExpressAd;
        try {
            if (this.f20130i == null && (tTNativeExpressAd = this.f20122a) != null) {
                this.f20130i = tTNativeExpressAd.getExpressAdView();
                m16944b();
            }
            return this.f20130i;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.IATThirdPartyMaterial
    public double getVideoProgress() {
        return this.f20125d;
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public boolean isNativeExpress() {
        return true;
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.nativead.unitgroup.AbstractC5318a
    public void prepare(View view, ATNativePrepareInfo aTNativePrepareInfo) {
        if (view == null || !(view.getContext() instanceof Activity)) {
            return;
        }
        m16942a((Activity) view.getContext());
    }

    public void setAdData(boolean z) {
        this.f20122a.setCanInterruptVideoPlay(z);
        int i = this.f20122a.getInteractionType() == 4 ? 1 : 0;
        if (this.f20122a.getInteractionType() == 3) {
            i = 3;
        }
        if (this.f20122a.getInteractionType() == 2) {
            i = 2;
        }
        setNativeInteractionType(i);
        this.f20122a.setVideoAdListener(new C5534a());
        this.f20122a.setDownloadListener(new C5535b());
        int imageMode = this.f20122a.getImageMode();
        if (imageMode != 15) {
            if (imageMode == 16 || imageMode == 2 || imageMode == 3 || imageMode == 4) {
                this.mAdSourceType = "2";
                return;
            } else if (imageMode != 5) {
                return;
            }
        }
        this.mAdSourceType = "1";
    }

    @Override // com.anythink.nativead.unitgroup.AbstractC5318a, com.anythink.core.api.BaseAd
    public void setDevParams(Map<String, Object> map) {
        Object obj = map.get(ATAdConst.KEY.CUSTOM_DISLIKE_DIALOG);
        if (obj instanceof TTDislikeDialogAbstract) {
            Log.i(f20121j, "setExtraMap: dislikeDialog=" + obj);
            this.f20128g = (TTDislikeDialogAbstract) obj;
        }
    }

    public TTATNativeExpressAd(Context context, String str, TTNativeExpressAd tTNativeExpressAd, boolean z, boolean z2, float f, float f2) {
        List<FilterWord> filterWords;
        this.f20127f = false;
        this.f20123b = context.getApplicationContext();
        this.f20124c = str;
        this.f20122a = tTNativeExpressAd;
        HashMap map = new HashMap();
        this.f20129h = map;
        if (f > 0.0f) {
            map.put("express_width", Float.valueOf(f));
        }
        if (f2 > 0.0f) {
            map.put("express_height", Float.valueOf(f2));
        }
        if (this.f20122a.getMediaExtraInfo() != null) {
            Map<String, Object> mediaExtraInfo = this.f20122a.getMediaExtraInfo();
            mediaExtraInfo.get(MediationConstant.KEY_GM_POLICY);
            map.putAll(mediaExtraInfo);
        }
        DislikeInfo dislikeInfo = this.f20122a.getDislikeInfo();
        if (dislikeInfo != null && (filterWords = dislikeInfo.getFilterWords()) != null && filterWords.size() > 0) {
            Log.i(f20121j, "getDislikeInfo, dislikeInfo=" + dislikeInfo);
            map.put(TTATConst.CUSTOM_DISLIKE_INFO, dislikeInfo);
        }
        setNetworkInfoMap(TTATInitManager.getInstance().m16872a((Map<String, Object>) map, (Map<String, Object>) null));
        setAdData(z);
    }

    /* JADX INFO: renamed from: b */
    private void m16944b() {
        TTNativeExpressAd tTNativeExpressAd = this.f20122a;
        if (tTNativeExpressAd == null) {
            return;
        }
        tTNativeExpressAd.setExpressInteractionListener(new C5537d());
    }

    /* JADX INFO: renamed from: a */
    private void m16942a(Activity activity) {
        TTNativeExpressAd tTNativeExpressAd = this.f20122a;
        if (tTNativeExpressAd == null) {
            return;
        }
        if (this.f20128g != null) {
            Log.e(f20121j, "bindDislike: setDislikeDialog=" + this.f20128g);
            this.f20122a.setDislikeDialog(this.f20128g);
            return;
        }
        tTNativeExpressAd.setDislikeCallback(activity, new C5536c());
    }
}
