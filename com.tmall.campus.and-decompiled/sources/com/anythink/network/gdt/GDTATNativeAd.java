package com.anythink.network.gdt;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.anythink.china.api.CustomAdapterDownloadListener;
import com.anythink.nativead.api.ATNativePrepareExInfo;
import com.anythink.nativead.api.ATNativePrepareInfo;
import com.anythink.nativead.unitgroup.AbstractC5318a;
import com.anythink.nativead.unitgroup.api.CustomNativeAd;
import com.p1274qq.p1275e.ads.cfg.VideoOption;
import com.p1274qq.p1275e.ads.nativ.MediaView;
import com.p1274qq.p1275e.ads.nativ.NativeADEventListenerWithClickInfo;
import com.p1274qq.p1275e.ads.nativ.NativeADMediaListener;
import com.p1274qq.p1275e.ads.nativ.NativeUnifiedADAppMiitInfo;
import com.p1274qq.p1275e.ads.nativ.NativeUnifiedADData;
import com.p1274qq.p1275e.ads.nativ.widget.NativeAdContainer;
import com.p1274qq.p1275e.comm.compliance.DownloadConfirmCallBack;
import com.p1274qq.p1275e.comm.compliance.DownloadConfirmListener;
import com.p1274qq.p1275e.comm.util.AdError;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class GDTATNativeAd extends CustomNativeAd {

    /* JADX INFO: renamed from: n */
    private static final String f19397n = "GDTATNativeAd";

    /* JADX INFO: renamed from: a */
    WeakReference<Context> f19398a;

    /* JADX INFO: renamed from: b */
    Context f19399b;

    /* JADX INFO: renamed from: c */
    NativeUnifiedADData f19400c;

    /* JADX INFO: renamed from: d */
    int f19401d;

    /* JADX INFO: renamed from: e */
    int f19402e;

    /* JADX INFO: renamed from: f */
    int f19403f;

    /* JADX INFO: renamed from: h */
    boolean f19405h;

    /* JADX INFO: renamed from: j */
    View f19407j;

    /* JADX INFO: renamed from: k */
    MediaView f19408k;

    /* JADX INFO: renamed from: m */
    NativeAdContainer f19410m;

    /* JADX INFO: renamed from: g */
    int f19404g = 0;

    /* JADX INFO: renamed from: i */
    private boolean f19406i = false;

    /* JADX INFO: renamed from: l */
    boolean f19409l = false;

    /* JADX INFO: renamed from: com.anythink.network.gdt.GDTATNativeAd$a */
    public class C5389a implements DownloadConfirmListener {
        public C5389a() {
        }

        @Override // com.p1274qq.p1275e.comm.compliance.DownloadConfirmListener
        public void onDownloadConfirm(Activity activity, int i, String str, DownloadConfirmCallBack downloadConfirmCallBack) {
            Log.i(GDTATNativeAd.f19397n, "onDownloadConfirm....");
            GDTATNativeAd gDTATNativeAd = GDTATNativeAd.this;
            View view = gDTATNativeAd.f19407j;
            gDTATNativeAd.f19407j = null;
            GDTDownloadFirmInfo gDTDownloadFirmInfo = new GDTDownloadFirmInfo();
            gDTDownloadFirmInfo.appInfoUrl = str;
            gDTDownloadFirmInfo.scenes = i;
            gDTDownloadFirmInfo.confirmCallBack = downloadConfirmCallBack;
            GDTATNativeAd.this.notifyDownloadConfirm(activity, view, gDTDownloadFirmInfo);
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.gdt.GDTATNativeAd$b */
    public class C5390b extends NativeADEventListenerWithClickInfo {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ NativeUnifiedADData f19412a;

        public C5390b(NativeUnifiedADData nativeUnifiedADData) {
            this.f19412a = nativeUnifiedADData;
        }

        @Override // com.p1274qq.p1275e.ads.nativ.NativeADEventListenerWithClickInfo
        public void onADClicked(View view) {
            GDTATNativeAd.this.f19407j = view;
            Log.i(GDTATNativeAd.f19397n, "onADClicked...." + view);
            GDTATNativeAd.this.notifyAdClicked();
        }

        @Override // com.p1274qq.p1275e.ads.nativ.NativeADEventListener
        public void onADError(AdError adError) {
        }

        @Override // com.p1274qq.p1275e.ads.nativ.NativeADEventListener
        public void onADExposed() {
            GDTATInitManager.getInstance().m16232a(GDTATNativeAd.this.getShowId(), new WeakReference(this.f19412a));
            GDTATNativeAd.this.notifyAdImpression();
        }

        @Override // com.p1274qq.p1275e.ads.nativ.NativeADEventListener
        public void onADStatusChanged() {
            NativeUnifiedADData nativeUnifiedADData;
            String str;
            long j;
            long downloadProgress;
            if (((AbstractC5318a) GDTATNativeAd.this).mDownloadListener == null || (nativeUnifiedADData = GDTATNativeAd.this.f19400c) == null) {
                return;
            }
            int appStatus = nativeUnifiedADData.getAppStatus();
            NativeUnifiedADAppMiitInfo appMiitInfo = GDTATNativeAd.this.f19400c.getAppMiitInfo();
            if (!GDTATNativeAd.this.f19400c.isAppAd() || appMiitInfo == null) {
                str = "";
                j = 0;
                downloadProgress = 0;
            } else {
                String appName = appMiitInfo.getAppName();
                long packageSizeBytes = appMiitInfo.getPackageSizeBytes();
                str = appName;
                downloadProgress = (((long) GDTATNativeAd.this.getDownloadProgress()) * packageSizeBytes) / 100;
                j = packageSizeBytes;
            }
            if (appStatus == 1) {
                ((CustomAdapterDownloadListener) ((AbstractC5318a) GDTATNativeAd.this).mDownloadListener).onInstalled("", str);
                return;
            }
            if (appStatus == 4) {
                if (GDTATNativeAd.this.f19406i) {
                    ((CustomAdapterDownloadListener) ((AbstractC5318a) GDTATNativeAd.this).mDownloadListener).onDownloadUpdate(j, downloadProgress, "", str);
                    return;
                } else {
                    ((CustomAdapterDownloadListener) ((AbstractC5318a) GDTATNativeAd.this).mDownloadListener).onDownloadStart(j, downloadProgress, "", str);
                    GDTATNativeAd.this.f19406i = true;
                    return;
                }
            }
            if (appStatus == 8) {
                ((CustomAdapterDownloadListener) ((AbstractC5318a) GDTATNativeAd.this).mDownloadListener).onDownloadFinish(j, "", str);
                GDTATNativeAd.this.f19406i = false;
            } else if (appStatus == 16) {
                ((CustomAdapterDownloadListener) ((AbstractC5318a) GDTATNativeAd.this).mDownloadListener).onDownloadFail(j, downloadProgress, "", str);
                GDTATNativeAd.this.f19406i = false;
            } else if (appStatus == 32 && GDTATNativeAd.this.f19406i) {
                ((CustomAdapterDownloadListener) ((AbstractC5318a) GDTATNativeAd.this).mDownloadListener).onDownloadPause(j, downloadProgress, "", str);
                GDTATNativeAd.this.f19406i = false;
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.gdt.GDTATNativeAd$c */
    public class C5391c implements NativeADMediaListener {
        public C5391c() {
        }

        @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
        public void onVideoClicked() {
        }

        @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
        public void onVideoCompleted() {
            GDTATNativeAd.this.notifyAdVideoEnd();
        }

        @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
        public void onVideoError(AdError adError) {
            GDTATNativeAd.this.notifyAdVideoVideoPlayFail("" + adError.getErrorCode(), adError.getErrorMsg());
        }

        @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
        public void onVideoInit() {
        }

        @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
        public void onVideoLoaded(int i) {
        }

        @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
        public void onVideoLoading() {
        }

        @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
        public void onVideoPause() {
        }

        @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
        public void onVideoReady() {
        }

        @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
        public void onVideoResume() {
        }

        @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
        public void onVideoStart() {
            GDTATNativeAd.this.notifyAdVideoStart();
        }

        @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
        public void onVideoStop() {
        }
    }

    public GDTATNativeAd(Context context, NativeUnifiedADData nativeUnifiedADData, int i, int i2, int i3, boolean z) {
        this.f19405h = false;
        this.f19399b = context.getApplicationContext();
        this.f19398a = new WeakReference<>(context);
        this.f19401d = i;
        this.f19402e = i2;
        this.f19403f = i3;
        this.f19400c = nativeUnifiedADData;
        m16262a(nativeUnifiedADData);
        this.f19405h = z;
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public void clear(View view) {
        m16260a(view);
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public void destroy() {
        super.destroy();
        NativeUnifiedADData nativeUnifiedADData = this.f19400c;
        if (nativeUnifiedADData != null) {
            nativeUnifiedADData.setNativeAdEventListener(null);
            this.f19400c.destroy();
            this.f19400c = null;
        }
        this.f19408k = null;
        this.f19399b = null;
        WeakReference<Context> weakReference = this.f19398a;
        if (weakReference != null) {
            weakReference.clear();
            this.f19398a = null;
        }
        NativeAdContainer nativeAdContainer = this.f19410m;
        if (nativeAdContainer != null) {
            nativeAdContainer.removeAllViews();
            this.f19410m = null;
        }
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.nativead.unitgroup.AbstractC5318a, com.anythink.core.api.IATThirdPartyMaterial
    public View getAdMediaView(Object... objArr) {
        NativeUnifiedADData nativeUnifiedADData = this.f19400c;
        if (nativeUnifiedADData == null) {
            return super.getAdMediaView(objArr);
        }
        if (nativeUnifiedADData.getAdPatternType() != 2) {
            return super.getAdMediaView(objArr);
        }
        if (this.f19408k == null) {
            MediaView mediaView = new MediaView(this.f19399b);
            this.f19408k = mediaView;
            mediaView.setBackgroundColor(-16777216);
            ViewGroup.LayoutParams layoutParams = this.f19408k.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new ViewGroup.LayoutParams(-1, -2);
            }
            this.f19408k.setLayoutParams(layoutParams);
        }
        return this.f19408k;
    }

    public String getCallToAction(NativeUnifiedADData nativeUnifiedADData) {
        if (!TextUtils.isEmpty(nativeUnifiedADData.getCTAText())) {
            return nativeUnifiedADData.getCTAText();
        }
        boolean zIsAppAd = nativeUnifiedADData.isAppAd();
        int appStatus = nativeUnifiedADData.getAppStatus();
        return !zIsAppAd ? "浏览" : appStatus != 0 ? appStatus != 1 ? appStatus != 2 ? appStatus != 4 ? appStatus != 8 ? appStatus != 16 ? "浏览" : "下载" : "安装" : "下载" : "更新" : "启动" : "下载";
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public ViewGroup getCustomAdContainer() {
        if (this.f19400c != null) {
            this.f19410m = new NativeAdContainer(this.f19399b);
        }
        return this.f19410m;
    }

    @Override // com.anythink.nativead.unitgroup.AbstractC5318a, com.anythink.core.api.IATThirdPartyMaterial
    public int getDownloadProgress() {
        NativeUnifiedADData nativeUnifiedADData = this.f19400c;
        if (nativeUnifiedADData != null) {
            return nativeUnifiedADData.getProgress();
        }
        return 0;
    }

    @Override // com.anythink.nativead.unitgroup.AbstractC5318a, com.anythink.core.api.IATThirdPartyMaterial
    public int getDownloadStatus() {
        NativeUnifiedADData nativeUnifiedADData = this.f19400c;
        if (nativeUnifiedADData == null) {
            return 0;
        }
        int appStatus = nativeUnifiedADData.getAppStatus();
        if (appStatus == 0) {
            return 1;
        }
        if (appStatus == 1) {
            return 2;
        }
        if (appStatus == 2) {
            return 3;
        }
        if (appStatus == 4) {
            return 4;
        }
        if (appStatus == 8) {
            return 5;
        }
        if (appStatus == 16) {
            return 6;
        }
        if (appStatus != 32) {
            return appStatus != 64 ? 0 : 8;
        }
        return 7;
    }

    @Override // com.anythink.nativead.unitgroup.AbstractC5318a
    public Object getObject() {
        return this.f19400c;
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.IATThirdPartyMaterial
    public double getVideoProgress() {
        NativeUnifiedADData nativeUnifiedADData = this.f19400c;
        return nativeUnifiedADData != null ? ((double) nativeUnifiedADData.getVideoCurrentPosition()) / 1000.0d : super.getVideoProgress();
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public boolean isNativeExpress() {
        return false;
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.nativead.unitgroup.AbstractC5318a
    public void onResume() {
        NativeUnifiedADData nativeUnifiedADData = this.f19400c;
        if (nativeUnifiedADData != null) {
            nativeUnifiedADData.resume();
        }
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public void pauseVideo() {
        NativeUnifiedADData nativeUnifiedADData = this.f19400c;
        if (nativeUnifiedADData != null) {
            nativeUnifiedADData.pauseVideo();
        }
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.nativead.unitgroup.AbstractC5318a
    public void prepare(View view, ATNativePrepareInfo aTNativePrepareInfo) {
        List<View> creativeClickViewList;
        if (this.f19400c == null || this.f19410m == null) {
            return;
        }
        List<View> clickViewList = aTNativePrepareInfo.getClickViewList();
        if (clickViewList == null || clickViewList.size() == 0) {
            clickViewList = new ArrayList<>();
            m16261a(view, clickViewList);
        }
        List<View> list = clickViewList;
        FrameLayout.LayoutParams choiceViewLayoutParams = aTNativePrepareInfo.getChoiceViewLayoutParams();
        ArrayList arrayList = new ArrayList();
        if ((aTNativePrepareInfo instanceof ATNativePrepareExInfo) && (creativeClickViewList = ((ATNativePrepareExInfo) aTNativePrepareInfo).getCreativeClickViewList()) != null) {
            arrayList.addAll(creativeClickViewList);
        }
        this.f19400c.bindAdToView(view.getContext(), this.f19410m, choiceViewLayoutParams, list, arrayList);
        try {
            if (this.f19408k == null) {
                return;
            }
            int i = this.f19404g;
            boolean zIsPlayMute = i > 0 ? i == 1 : GDTATInitManager.getInstance().isPlayMute(this.f19401d);
            VideoOption.Builder autoPlayPolicy = new VideoOption.Builder().setAutoPlayMuted(zIsPlayMute).setDetailPageMuted(zIsPlayMute).setAutoPlayPolicy(this.f19402e);
            if (this.f19405h) {
                autoPlayPolicy.setEnableUserControl(true);
            }
            this.f19400c.bindMediaView(this.f19408k, autoPlayPolicy.build(), new C5391c());
            this.f19400c.setVideoMute(zIsPlayMute);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd
    public void registerDownloadConfirmListener() {
        this.f19400c.setDownloadConfirmListener(new C5389a());
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public void resumeVideo() {
        NativeUnifiedADData nativeUnifiedADData = this.f19400c;
        if (nativeUnifiedADData != null) {
            nativeUnifiedADData.resumeVideo();
        }
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public void setVideoMute(boolean z) {
        this.f19404g = z ? 1 : 2;
        NativeUnifiedADData nativeUnifiedADData = this.f19400c;
        if (nativeUnifiedADData != null) {
            nativeUnifiedADData.setVideoMute(z);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m16262a(NativeUnifiedADData nativeUnifiedADData) {
        String strValueOf;
        setTitle(nativeUnifiedADData.getTitle());
        setDescriptionText(nativeUnifiedADData.getDesc());
        setIconImageUrl(nativeUnifiedADData.getIconUrl());
        setStarRating(Double.valueOf(nativeUnifiedADData.getAppScore()));
        setAppPrice(nativeUnifiedADData.getAppPrice());
        setCallToActionText(getCallToAction(nativeUnifiedADData));
        setMainImageUrl(nativeUnifiedADData.getImgUrl());
        setMainImageWidth(nativeUnifiedADData.getPictureWidth());
        setMainImageHeight(nativeUnifiedADData.getPictureHeight());
        setImageUrlList(nativeUnifiedADData.getImgList());
        setVideoDuration(((double) nativeUnifiedADData.getVideoDuration()) / 1000.0d);
        setNativeInteractionType(nativeUnifiedADData.isAppAd() ? 1 : 0);
        NativeUnifiedADAppMiitInfo appMiitInfo = nativeUnifiedADData.getAppMiitInfo();
        if (nativeUnifiedADData.isAppAd() && appMiitInfo != null) {
            try {
                strValueOf = String.valueOf(nativeUnifiedADData.getDownloadCount());
            } catch (Exception unused) {
                strValueOf = "";
            }
            setAdAppInfo(new GDTATDownloadAppInfo(appMiitInfo, strValueOf));
        }
        if (nativeUnifiedADData.getAdPatternType() == 2) {
            this.mAdSourceType = "1";
        } else {
            this.mAdSourceType = "2";
        }
        nativeUnifiedADData.setNativeAdEventListener(new C5390b(nativeUnifiedADData));
        setNetworkInfoMap(GDTATInitManager.getInstance().m16227a(nativeUnifiedADData.getExtraInfo(), (Map<String, Object>) null));
    }

    /* JADX INFO: renamed from: a */
    private void m16261a(View view, List<View> list) {
        if ((view instanceof ViewGroup) && view != this.f19408k) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                m16261a(viewGroup.getChildAt(i), list);
            }
            return;
        }
        list.add(view);
    }

    /* JADX INFO: renamed from: a */
    private void m16260a(View view) {
        if (view == null) {
            return;
        }
        if ((view instanceof ViewGroup) && view != this.f19408k) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                m16260a(viewGroup.getChildAt(i));
            }
            return;
        }
        view.setOnClickListener(null);
        view.setClickable(false);
    }
}
