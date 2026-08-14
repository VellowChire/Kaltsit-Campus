package com.anythink.network.toutiao;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.anythink.china.api.CustomAdapterDownloadListener;
import com.anythink.core.api.ATCustomVideo;
import com.anythink.nativead.api.ATNativePrepareExInfo;
import com.anythink.nativead.api.ATNativePrepareInfo;
import com.anythink.nativead.unitgroup.AbstractC5318a;
import com.anythink.nativead.unitgroup.api.CustomNativeAd;
import com.bytedance.sdk.openadsdk.ComplianceInfo;
import com.bytedance.sdk.openadsdk.TTAdDislike;
import com.bytedance.sdk.openadsdk.TTAppDownloadListener;
import com.bytedance.sdk.openadsdk.TTDrawFeedAd;
import com.bytedance.sdk.openadsdk.TTFeedAd;
import com.bytedance.sdk.openadsdk.TTImage;
import com.bytedance.sdk.openadsdk.TTNativeAd;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class TTATNativeAd extends CustomNativeAd {

    /* JADX INFO: renamed from: a */
    TTNativeAd f20106a;

    /* JADX INFO: renamed from: b */
    Context f20107b;

    /* JADX INFO: renamed from: c */
    String f20108c;

    /* JADX INFO: renamed from: d */
    boolean f20109d = false;

    /* JADX INFO: renamed from: e */
    TTATCustomVideo f20110e;

    /* JADX INFO: renamed from: f */
    boolean f20111f;

    /* JADX INFO: renamed from: g */
    private final Map<String, Object> f20112g;

    /* JADX INFO: renamed from: h */
    double f20113h;

    /* JADX INFO: renamed from: i */
    View f20114i;

    /* JADX INFO: renamed from: com.anythink.network.toutiao.TTATNativeAd$a */
    public class C5530a implements TTFeedAd.VideoAdListener {
        public C5530a() {
        }

        @Override // com.bytedance.sdk.openadsdk.TTFeedAd.VideoAdListener
        public void onProgressUpdate(long j, long j2) {
            if (TTATNativeAd.this.getVideoDuration() == 0.0d) {
                TTATNativeAd.this.setVideoDuration(j2 / 1000.0d);
            }
            TTATNativeAd tTATNativeAd = TTATNativeAd.this;
            double d = j / 1000.0d;
            tTATNativeAd.f20113h = d;
            tTATNativeAd.notifyAdVideoPlayProgress((int) d);
        }

        @Override // com.bytedance.sdk.openadsdk.TTFeedAd.VideoAdListener
        public void onVideoAdComplete(TTFeedAd tTFeedAd) {
            TTATNativeAd.this.notifyAdVideoEnd();
        }

        @Override // com.bytedance.sdk.openadsdk.TTFeedAd.VideoAdListener
        public void onVideoAdContinuePlay(TTFeedAd tTFeedAd) {
        }

        @Override // com.bytedance.sdk.openadsdk.TTFeedAd.VideoAdListener
        public void onVideoAdPaused(TTFeedAd tTFeedAd) {
        }

        @Override // com.bytedance.sdk.openadsdk.TTFeedAd.VideoAdListener
        public void onVideoAdStartPlay(TTFeedAd tTFeedAd) {
            TTATNativeAd.this.notifyAdVideoStart();
        }

        @Override // com.bytedance.sdk.openadsdk.TTFeedAd.VideoAdListener
        public void onVideoError(int i, int i2) {
            TTATNativeAd.this.notifyAdVideoVideoPlayFail("" + i, "" + i2);
        }

        @Override // com.bytedance.sdk.openadsdk.TTFeedAd.VideoAdListener
        public void onVideoLoad(TTFeedAd tTFeedAd) {
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.toutiao.TTATNativeAd$b */
    public class C5531b implements TTAppDownloadListener {
        public C5531b() {
        }

        @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
        public void onDownloadActive(long j, long j2, String str, String str2) {
            TTATNativeAd tTATNativeAd = TTATNativeAd.this;
            if (tTATNativeAd.f20109d) {
                if (((AbstractC5318a) tTATNativeAd).mDownloadListener == null || !(((AbstractC5318a) TTATNativeAd.this).mDownloadListener instanceof CustomAdapterDownloadListener)) {
                    return;
                }
                ((CustomAdapterDownloadListener) ((AbstractC5318a) TTATNativeAd.this).mDownloadListener).onDownloadUpdate(j, j2, str, str2);
                return;
            }
            tTATNativeAd.f20109d = true;
            if (((AbstractC5318a) tTATNativeAd).mDownloadListener == null || !(((AbstractC5318a) TTATNativeAd.this).mDownloadListener instanceof CustomAdapterDownloadListener)) {
                return;
            }
            ((CustomAdapterDownloadListener) ((AbstractC5318a) TTATNativeAd.this).mDownloadListener).onDownloadStart(j, j2, str, str2);
        }

        @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
        public void onDownloadFailed(long j, long j2, String str, String str2) {
            if (((AbstractC5318a) TTATNativeAd.this).mDownloadListener == null || !(((AbstractC5318a) TTATNativeAd.this).mDownloadListener instanceof CustomAdapterDownloadListener)) {
                return;
            }
            ((CustomAdapterDownloadListener) ((AbstractC5318a) TTATNativeAd.this).mDownloadListener).onDownloadFail(j, j2, str, str2);
        }

        @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
        public void onDownloadFinished(long j, String str, String str2) {
            if (((AbstractC5318a) TTATNativeAd.this).mDownloadListener == null || !(((AbstractC5318a) TTATNativeAd.this).mDownloadListener instanceof CustomAdapterDownloadListener)) {
                return;
            }
            ((CustomAdapterDownloadListener) ((AbstractC5318a) TTATNativeAd.this).mDownloadListener).onDownloadFinish(j, str, str2);
        }

        @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
        public void onDownloadPaused(long j, long j2, String str, String str2) {
            if (((AbstractC5318a) TTATNativeAd.this).mDownloadListener == null || !(((AbstractC5318a) TTATNativeAd.this).mDownloadListener instanceof CustomAdapterDownloadListener)) {
                return;
            }
            ((CustomAdapterDownloadListener) ((AbstractC5318a) TTATNativeAd.this).mDownloadListener).onDownloadPause(j, j2, str, str2);
        }

        @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
        public void onIdle() {
        }

        @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
        public void onInstalled(String str, String str2) {
            if (((AbstractC5318a) TTATNativeAd.this).mDownloadListener == null || !(((AbstractC5318a) TTATNativeAd.this).mDownloadListener instanceof CustomAdapterDownloadListener)) {
                return;
            }
            ((CustomAdapterDownloadListener) ((AbstractC5318a) TTATNativeAd.this).mDownloadListener).onInstalled(str, str2);
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.toutiao.TTATNativeAd$c */
    public class ViewOnClickListenerC5532c implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Activity f20117a;

        /* JADX INFO: renamed from: com.anythink.network.toutiao.TTATNativeAd$c$a */
        public class a implements TTAdDislike.DislikeInteractionCallback {
            public a() {
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdDislike.DislikeInteractionCallback
            public void onCancel() {
            }

            @Deprecated
            public void onRefuse() {
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdDislike.DislikeInteractionCallback
            public void onSelected(int i, String str, boolean z) {
                TTATNativeAd.this.notifyAdDislikeClick();
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdDislike.DislikeInteractionCallback
            public void onShow() {
            }

            @Deprecated
            public void onSelected(int i, String str) {
                TTATNativeAd.this.notifyAdDislikeClick();
            }
        }

        public ViewOnClickListenerC5532c(Activity activity) {
            this.f20117a = activity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TTNativeAd tTNativeAd = TTATNativeAd.this.f20106a;
            if (tTNativeAd == null) {
                return;
            }
            TTAdDislike dislikeDialog = tTNativeAd.getDislikeDialog(this.f20117a);
            dislikeDialog.setDislikeInteractionCallback(new a());
            if (dislikeDialog.isShow()) {
                return;
            }
            dislikeDialog.showDislikeDialog();
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.toutiao.TTATNativeAd$d */
    public class C5533d implements TTNativeAd.AdInteractionListener {
        private C5533d() {
        }

        @Override // com.bytedance.sdk.openadsdk.TTNativeAd.AdInteractionListener
        public void onAdClicked(View view, TTNativeAd tTNativeAd) {
            TTATNativeAd.this.notifyAdClicked();
        }

        @Override // com.bytedance.sdk.openadsdk.TTNativeAd.AdInteractionListener
        public void onAdCreativeClick(View view, TTNativeAd tTNativeAd) {
            TTATNativeAd.this.notifyAdClicked();
        }

        @Override // com.bytedance.sdk.openadsdk.TTNativeAd.AdInteractionListener
        public void onAdShow(TTNativeAd tTNativeAd) {
            TTATNativeAd tTATNativeAd = TTATNativeAd.this;
            TTATInitManager tTATInitManager = TTATInitManager.getInstance();
            TTATNativeAd tTATNativeAd2 = TTATNativeAd.this;
            tTATNativeAd.setNetworkInfoMap(tTATInitManager.m16871a(tTATNativeAd2.f20106a, tTATNativeAd2.f20112g));
            TTATNativeAd.this.notifyAdImpression();
        }

        public /* synthetic */ C5533d(TTATNativeAd tTATNativeAd, C5530a c5530a) {
            this();
        }
    }

    public TTATNativeAd(Context context, String str, TTNativeAd tTNativeAd, boolean z, Bitmap bitmap, int i, boolean z2) {
        this.f20107b = context.getApplicationContext();
        this.f20108c = str;
        this.f20106a = tTNativeAd;
        this.f20111f = z2;
        HashMap map = new HashMap();
        this.f20112g = map;
        if (this.f20106a.getMediaExtraInfo() != null) {
            Map<String, Object> mediaExtraInfo = this.f20106a.getMediaExtraInfo();
            mediaExtraInfo.get(MediationConstant.KEY_GM_POLICY);
            map.putAll(mediaExtraInfo);
        }
        setNetworkInfoMap(TTATInitManager.getInstance().m16872a((Map<String, Object>) map, (Map<String, Object>) null));
        setAdData(z, bitmap, i);
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public void clear(View view) {
        m16920a(view);
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public void destroy() {
        super.destroy();
        try {
            TTNativeAd tTNativeAd = this.f20106a;
            if (tTNativeAd != null) {
                tTNativeAd.setActivityForDownloadApp(null);
                this.f20106a.destroy();
                this.f20106a = null;
            }
        } catch (Exception unused) {
        }
        this.f20107b = null;
        this.f20114i = null;
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.IATThirdPartyMaterial
    public Bitmap getAdLogo() {
        try {
            TTNativeAd tTNativeAd = this.f20106a;
            if (tTNativeAd != null) {
                return tTNativeAd.getAdLogo();
            }
            return null;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.nativead.unitgroup.AbstractC5318a, com.anythink.core.api.IATThirdPartyMaterial
    public View getAdMediaView(Object... objArr) {
        TTNativeAd tTNativeAd = this.f20106a;
        if (tTNativeAd != null) {
            this.f20114i = tTNativeAd.getAdView();
        }
        return this.f20114i;
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.IATThirdPartyMaterial
    public ATCustomVideo getNativeCustomVideo() {
        return this.f20110e;
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.IATThirdPartyMaterial
    public double getVideoProgress() {
        return this.f20113h;
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.nativead.unitgroup.AbstractC5318a
    public void prepare(View view, ATNativePrepareInfo aTNativePrepareInfo) {
        View view2;
        try {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            if (aTNativePrepareInfo instanceof ATNativePrepareExInfo) {
                List<View> creativeClickViewList = ((ATNativePrepareExInfo) aTNativePrepareInfo).getCreativeClickViewList();
                if (creativeClickViewList != null) {
                    arrayList.addAll(creativeClickViewList);
                }
                List<View> directDownloadViewList = ((ATNativePrepareExInfo) aTNativePrepareInfo).getDirectDownloadViewList();
                if (directDownloadViewList != null) {
                    arrayList2.addAll(directDownloadViewList);
                }
            }
            List<View> clickViewList = aTNativePrepareInfo.getClickViewList();
            if (clickViewList == null || clickViewList.isEmpty()) {
                clickViewList = new ArrayList<>();
                m16921a(clickViewList, view);
            }
            List<View> list = clickViewList;
            C5533d c5533d = new C5533d(this, null);
            if (list.isEmpty()) {
                this.f20106a.registerViewForInteraction((ViewGroup) view, view, c5533d);
            } else {
                if (!this.f20111f && (view2 = this.f20114i) != null) {
                    list.add(view2);
                }
                if (arrayList.isEmpty() && arrayList2.isEmpty()) {
                    this.f20106a.registerViewForInteraction((ViewGroup) view, list, list, c5533d);
                } else {
                    this.f20106a.registerViewForInteraction((ViewGroup) view, list, list, arrayList, arrayList2, (View) null, c5533d);
                }
            }
            if (view.getContext() instanceof Activity) {
                this.f20106a.setActivityForDownloadApp((Activity) view.getContext());
                m16919a((Activity) view.getContext());
            }
        } catch (Throwable th) {
            Log.e("TTATNativeAd", "prepare() >>> failed: " + th.getMessage());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0198  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setAdData(boolean z, Bitmap bitmap, int i) {
        setTitle(this.f20106a.getTitle());
        setDescriptionText(this.f20106a.getDescription());
        setAdFrom(this.f20106a.getSource());
        setStarRating(Double.valueOf(this.f20106a.getAppScore()));
        setAppCommentNum(this.f20106a.getAppCommentNum());
        TTImage icon = this.f20106a.getIcon();
        if (icon != null) {
            setIconImageUrl(icon.getImageUrl());
        }
        List<TTImage> imageList = this.f20106a.getImageList();
        ArrayList arrayList = new ArrayList();
        if (imageList != null && imageList.size() > 0) {
            for (int i2 = 0; i2 < imageList.size(); i2++) {
                TTImage tTImage = imageList.get(i2);
                if (tTImage != null) {
                    arrayList.add(tTImage.getImageUrl());
                    if (i2 == 0) {
                        setMainImageUrl(tTImage.getImageUrl());
                        setMainImageWidth(tTImage.getWidth());
                        setMainImageHeight(tTImage.getHeight());
                    }
                }
            }
        }
        setImageUrlList(arrayList);
        setCallToActionText(this.f20106a.getButtonText());
        TTNativeAd tTNativeAd = this.f20106a;
        if (tTNativeAd instanceof TTDrawFeedAd) {
            TTFeedAd.CustomizeVideo customVideo = ((TTDrawFeedAd) tTNativeAd).getCustomVideo();
            if (customVideo != null) {
                setVideoUrl(customVideo.getVideoUrl());
                this.f20110e = new TTATCustomVideo(customVideo);
            }
            ((TTDrawFeedAd) this.f20106a).setCanInterruptVideoPlay(z);
            if (bitmap != null && i > 0) {
                ((TTDrawFeedAd) this.f20106a).setPauseIcon(bitmap, i);
            }
        }
        ComplianceInfo complianceInfo = this.f20106a.getComplianceInfo();
        if (complianceInfo != null && (!TextUtils.isEmpty(complianceInfo.getAppName()) || !TextUtils.isEmpty(complianceInfo.getAppVersion()) || !TextUtils.isEmpty(complianceInfo.getDeveloperName()) || !TextUtils.isEmpty(complianceInfo.getPrivacyUrl()) || !TextUtils.isEmpty(complianceInfo.getPermissionUrl()) || !TextUtils.isEmpty(complianceInfo.getFunctionDescUrl()))) {
            setAdAppInfo(new TTATDownloadAppInfo(complianceInfo, this.f20106a.getAppSize()));
        }
        int i3 = this.f20106a.getInteractionType() == 4 ? 1 : 0;
        if (this.f20106a.getInteractionType() == 3) {
            i3 = 3;
        }
        if (this.f20106a.getInteractionType() == 2) {
            i3 = 2;
        }
        setNativeInteractionType(i3);
        TTNativeAd tTNativeAd2 = this.f20106a;
        if (tTNativeAd2 instanceof TTFeedAd) {
            TTFeedAd.CustomizeVideo customVideo2 = ((TTFeedAd) tTNativeAd2).getCustomVideo();
            if (customVideo2 != null) {
                setVideoUrl(customVideo2.getVideoUrl());
                this.f20110e = new TTATCustomVideo(customVideo2);
            }
            setVideoDuration(((TTFeedAd) this.f20106a).getVideoDuration());
            ((TTFeedAd) this.f20106a).setVideoAdListener(new C5530a());
        }
        this.f20106a.setDownloadListener(new C5531b());
        int imageMode = this.f20106a.getImageMode();
        if (imageMode == 15) {
            this.mAdSourceType = "1";
        } else if (imageMode == 16) {
            this.mAdSourceType = "2";
        } else if (imageMode == 166) {
            this.mAdSourceType = "3";
        } else if (imageMode != 2 && imageMode != 3 && imageMode != 4) {
            if (imageMode == 5) {
            }
        }
        if (TextUtils.equals(this.mAdSourceType, "1") || TextUtils.equals(this.mAdSourceType, "3")) {
            TTNativeAd tTNativeAd3 = this.f20106a;
            if (tTNativeAd3 instanceof TTFeedAd) {
                setVideoWidth(((TTFeedAd) tTNativeAd3).getAdViewWidth());
                setVideoHeight(((TTFeedAd) this.f20106a).getAdViewHeight());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m16921a(List<View> list, View view) {
        if (!(view instanceof ViewGroup) || view == this.f20106a.getAdView()) {
            if (view != this.f20106a.getAdView()) {
                list.add(view);
            }
        } else {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                m16921a(list, viewGroup.getChildAt(i));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m16919a(Activity activity) {
        bindDislikeListener(new ViewOnClickListenerC5532c(activity));
    }

    /* JADX INFO: renamed from: a */
    private void m16920a(View view) {
        if (view == null) {
            return;
        }
        if (view instanceof ViewGroup) {
            TTNativeAd tTNativeAd = this.f20106a;
            if (tTNativeAd == null || view != tTNativeAd.getAdView()) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    m16920a(viewGroup.getChildAt(i));
                }
                return;
            }
            return;
        }
        view.setOnClickListener(null);
        view.setClickable(false);
    }
}
