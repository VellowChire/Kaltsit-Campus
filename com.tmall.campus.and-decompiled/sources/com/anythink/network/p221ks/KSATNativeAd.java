package com.anythink.network.p221ks;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.anythink.china.api.CustomAdapterDownloadListener;
import com.anythink.core.api.ATCompViewListener;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.ATShakeViewListener;
import com.anythink.nativead.api.ATNativePrepareInfo;
import com.anythink.nativead.unitgroup.AbstractC5318a;
import com.anythink.nativead.unitgroup.api.CustomNativeAd;
import com.kwad.sdk.api.KsAdVideoPlayConfig;
import com.kwad.sdk.api.KsAppDownloadListener;
import com.kwad.sdk.api.KsImage;
import com.kwad.sdk.api.KsNativeAd;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class KSATNativeAd extends CustomNativeAd {

    /* JADX INFO: renamed from: k */
    private static final String f19568k = "KSATNativeAd";

    /* JADX INFO: renamed from: a */
    Context f19569a;

    /* JADX INFO: renamed from: b */
    KsNativeAd f19570b;

    /* JADX INFO: renamed from: c */
    View f19571c;

    /* JADX INFO: renamed from: e */
    FrameLayout f19573e;

    /* JADX INFO: renamed from: f */
    boolean f19574f;

    /* JADX INFO: renamed from: h */
    int f19576h;

    /* JADX INFO: renamed from: i */
    int f19577i;

    /* JADX INFO: renamed from: d */
    long f19572d = 0;

    /* JADX INFO: renamed from: g */
    int f19575g = 0;

    /* JADX INFO: renamed from: j */
    long f19578j = 0;

    /* JADX INFO: renamed from: com.anythink.network.ks.KSATNativeAd$a */
    public class C5421a implements KsNativeAd.AdInteractionListener {
        public C5421a() {
        }

        @Override // com.kwad.sdk.api.KsNativeAd.AdInteractionListener
        public boolean handleDownloadDialog(DialogInterface.OnClickListener onClickListener) {
            return false;
        }

        @Override // com.kwad.sdk.api.KsNativeAd.AdInteractionListener
        public void onAdClicked(View view, KsNativeAd ksNativeAd) {
            Log.i("anythink", "KuaiShou onAdClicked");
            KSATNativeAd.this.notifyAdClicked();
        }

        @Override // com.kwad.sdk.api.KsNativeAd.AdInteractionListener
        public void onAdShow(KsNativeAd ksNativeAd) {
            KSATInitManager.getInstance().m16376a(KSATNativeAd.this.getShowId(), new WeakReference(ksNativeAd));
            KSATNativeAd.this.notifyAdImpression();
        }

        @Override // com.kwad.sdk.api.KsNativeAd.AdInteractionListener
        public void onDownloadTipsDialogDismiss() {
        }

        @Override // com.kwad.sdk.api.KsNativeAd.AdInteractionListener
        public void onDownloadTipsDialogShow() {
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.ks.KSATNativeAd$b */
    public class C5422b implements KsAppDownloadListener {
        public C5422b() {
        }

        @Override // com.kwad.sdk.api.KsAppDownloadListener
        public void onDownloadFailed() {
            if (((AbstractC5318a) KSATNativeAd.this).mDownloadListener == null || !(((AbstractC5318a) KSATNativeAd.this).mDownloadListener instanceof CustomAdapterDownloadListener)) {
                return;
            }
            CustomAdapterDownloadListener customAdapterDownloadListener = (CustomAdapterDownloadListener) ((AbstractC5318a) KSATNativeAd.this).mDownloadListener;
            KSATNativeAd kSATNativeAd = KSATNativeAd.this;
            customAdapterDownloadListener.onDownloadFail(kSATNativeAd.f19572d, kSATNativeAd.f19578j, "", kSATNativeAd.getTitle());
        }

        @Override // com.kwad.sdk.api.KsAppDownloadListener
        public void onDownloadFinished() {
            if (((AbstractC5318a) KSATNativeAd.this).mDownloadListener == null || !(((AbstractC5318a) KSATNativeAd.this).mDownloadListener instanceof CustomAdapterDownloadListener)) {
                return;
            }
            CustomAdapterDownloadListener customAdapterDownloadListener = (CustomAdapterDownloadListener) ((AbstractC5318a) KSATNativeAd.this).mDownloadListener;
            KSATNativeAd kSATNativeAd = KSATNativeAd.this;
            customAdapterDownloadListener.onDownloadFinish(kSATNativeAd.f19572d, "", kSATNativeAd.getTitle());
        }

        @Override // com.kwad.sdk.api.KsAppDownloadListener
        public void onDownloadStarted() {
            if (((AbstractC5318a) KSATNativeAd.this).mDownloadListener == null || !(((AbstractC5318a) KSATNativeAd.this).mDownloadListener instanceof CustomAdapterDownloadListener)) {
                return;
            }
            CustomAdapterDownloadListener customAdapterDownloadListener = (CustomAdapterDownloadListener) ((AbstractC5318a) KSATNativeAd.this).mDownloadListener;
            KSATNativeAd kSATNativeAd = KSATNativeAd.this;
            customAdapterDownloadListener.onDownloadStart(kSATNativeAd.f19572d, 0L, "", kSATNativeAd.getTitle());
        }

        @Override // com.kwad.sdk.api.KsAppDownloadListener
        public void onIdle() {
        }

        @Override // com.kwad.sdk.api.KsAppDownloadListener
        public void onInstalled() {
            if (((AbstractC5318a) KSATNativeAd.this).mDownloadListener == null || !(((AbstractC5318a) KSATNativeAd.this).mDownloadListener instanceof CustomAdapterDownloadListener)) {
                return;
            }
            ((CustomAdapterDownloadListener) ((AbstractC5318a) KSATNativeAd.this).mDownloadListener).onInstalled("", KSATNativeAd.this.getTitle());
        }

        @Override // com.kwad.sdk.api.KsAppDownloadListener
        public void onProgressUpdate(int i) {
            if (((AbstractC5318a) KSATNativeAd.this).mDownloadListener == null || !(((AbstractC5318a) KSATNativeAd.this).mDownloadListener instanceof CustomAdapterDownloadListener)) {
                return;
            }
            KSATNativeAd kSATNativeAd = KSATNativeAd.this;
            kSATNativeAd.f19578j = (kSATNativeAd.f19572d * ((long) i)) / 100;
            CustomAdapterDownloadListener customAdapterDownloadListener = (CustomAdapterDownloadListener) ((AbstractC5318a) kSATNativeAd).mDownloadListener;
            KSATNativeAd kSATNativeAd2 = KSATNativeAd.this;
            customAdapterDownloadListener.onDownloadUpdate(kSATNativeAd2.f19572d, kSATNativeAd2.f19578j, "", kSATNativeAd2.getTitle());
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.ks.KSATNativeAd$c */
    public class C5423c implements KsNativeAd.VideoPlayListener {
        public C5423c() {
        }

        @Override // com.kwad.sdk.api.KsNativeAd.VideoPlayListener
        public void onVideoPlayComplete() {
            KSATNativeAd.this.notifyAdVideoEnd();
        }

        @Override // com.kwad.sdk.api.KsNativeAd.VideoPlayListener
        public void onVideoPlayError(int i, int i2) {
            Log.i("anythink", "KuaiShou Video play error:" + i + TextNode.PADDING_TEXT + i2);
            KSATNativeAd kSATNativeAd = KSATNativeAd.this;
            StringBuilder sb = new StringBuilder();
            sb.append("");
            sb.append(i);
            kSATNativeAd.notifyAdVideoVideoPlayFail(sb.toString(), "" + i2);
        }

        @Override // com.kwad.sdk.api.KsNativeAd.VideoPlayListener
        public void onVideoPlayPause() {
        }

        @Override // com.kwad.sdk.api.KsNativeAd.VideoPlayListener
        public void onVideoPlayReady() {
        }

        @Override // com.kwad.sdk.api.KsNativeAd.VideoPlayListener
        public void onVideoPlayResume() {
        }

        @Override // com.kwad.sdk.api.KsNativeAd.VideoPlayListener
        public void onVideoPlayStart() {
            KSATNativeAd.this.notifyAdVideoStart();
        }
    }

    public KSATNativeAd(Context context, KsNativeAd ksNativeAd, boolean z, Map<String, Object> map) {
        this.f19576h = 0;
        this.f19569a = context.getApplicationContext();
        this.f19570b = ksNativeAd;
        this.f19574f = z;
        try {
            if (ATInitMediation.getIntFromMap(map, KSATConst.NATIVE_AD_SOURCE_LOGO_TYPE, 0) == 1) {
                this.f19576h = 1;
            }
        } catch (Throwable unused) {
        }
        this.f19577i = ATInitMediation.getIntFromMap(map, KSATConst.NATIVE_CONVERT_TYPE_KEY, 2);
        m16420b();
        this.f19573e = new FrameLayout(context.getApplicationContext());
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public void clear(View view) {
        m16415a(view);
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public void destroy() {
        KsNativeAd ksNativeAd = this.f19570b;
        if (ksNativeAd != null) {
            ksNativeAd.setDownloadListener(null);
            try {
                this.f19570b.registerViewForInteraction(null, null, null);
            } catch (Exception unused) {
            }
        }
        this.f19569a = null;
        this.f19573e = null;
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.nativead.unitgroup.AbstractC5318a, com.anythink.core.api.IATThirdPartyMaterial
    public View getAdMediaView(Object... objArr) {
        if (m16418a()) {
            return this.f19573e;
        }
        return null;
    }

    @Override // com.anythink.nativead.unitgroup.AbstractC5318a
    public Object getObject() {
        return this.f19570b;
    }

    @Override // com.anythink.nativead.unitgroup.AbstractC5318a, com.anythink.core.api.IATThirdPartyMaterial
    public View getRoateView(Map<String, Object> map, ATCompViewListener aTCompViewListener) {
        try {
            KsNativeAd ksNativeAd = this.f19570b;
            if (ksNativeAd == null || this.f19569a == null || !ksNativeAd.enableRotate()) {
                return null;
            }
            return this.f19570b.getRotateView(this.f19569a);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.anythink.nativead.unitgroup.AbstractC5318a, com.anythink.core.api.IATThirdPartyMaterial
    public View getShakeView(int i, int i2, ATShakeViewListener aTShakeViewListener) {
        try {
            KsNativeAd ksNativeAd = this.f19570b;
            if (ksNativeAd != null && ksNativeAd.enableRotate()) {
                return this.f19570b.getRotateView(this.f19569a);
            }
            if (this.f19570b == null) {
                return null;
            }
            Log.i(f19568k, "Does not support shake function.");
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.nativead.unitgroup.AbstractC5318a
    public void prepare(View view, ATNativePrepareInfo aTNativePrepareInfo) {
        List<View> clickViewList = aTNativePrepareInfo.getClickViewList();
        if (clickViewList == null || clickViewList.isEmpty()) {
            clickViewList = new ArrayList<>();
            m16417a(clickViewList, view);
        }
        m16416a((ViewGroup) view, clickViewList);
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public void setVideoMute(boolean z) {
        super.setVideoMute(z);
        this.f19575g = z ? 1 : 2;
    }

    /* JADX INFO: renamed from: a */
    private void m16417a(List<View> list, View view) {
        if (!(view instanceof ViewGroup) || view == this.f19571c) {
            if (view != this.f19571c) {
                list.add(view);
            }
        } else {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                m16417a(list, viewGroup.getChildAt(i));
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m16420b() {
        if (this.f19570b.getInteractionType() == 1) {
            setTitle(this.f19570b.getAppName());
        } else {
            setTitle(this.f19570b.getProductName());
        }
        setIconImageUrl(this.f19570b.getAppIconUrl());
        setAdFrom(this.f19570b.getAdSource());
        setStarRating(Double.valueOf(this.f19570b.getAppScore()));
        setDescriptionText(this.f19570b.getAdDescription());
        setAdChoiceIconUrl(this.f19570b.getAdSourceLogoUrl(this.f19576h));
        int i = this.f19570b.getInteractionType() == 1 ? 1 : 0;
        if (this.f19570b.getInteractionType() == 2) {
            i = 2;
        }
        setNetworkInfoMap(KSATInitManager.getInstance().m16373a(this.f19570b.getMediaExtraInfo(), (Map<String, Object>) null));
        setNativeInteractionType(i);
        ArrayList arrayList = new ArrayList();
        List<KsImage> imageList = this.f19570b.getImageList();
        if (imageList != null && imageList.size() > 0) {
            for (int i2 = 0; i2 < imageList.size(); i2++) {
                KsImage ksImage = imageList.get(i2);
                if (ksImage != null) {
                    arrayList.add(ksImage.getImageUrl());
                    if (i2 == 0) {
                        setMainImageUrl(ksImage.getImageUrl());
                        setMainImageWidth(ksImage.getWidth());
                        setMainImageHeight(ksImage.getHeight());
                    }
                }
            }
        }
        setImageUrlList(arrayList);
        setCallToActionText(this.f19570b.getActionDescription());
        setVideoDuration(this.f19570b.getVideoDuration());
        setVideoUrl(this.f19570b.getVideoUrl());
        setVideoWidth(this.f19570b.getVideoWidth());
        setVideoHeight(this.f19570b.getVideoHeight());
        this.f19572d = this.f19570b.getAppPackageSize();
        if (this.f19570b.getInteractionType() == 1) {
            setAdAppInfo(new KSATDownloadAppInfo(this.f19570b));
        }
        if (this.f19570b.getMaterialType() == 1) {
            this.mAdSourceType = "1";
            return;
        }
        if (this.f19570b.getMaterialType() == 8) {
            this.mAdSourceType = "3";
        } else if (this.f19570b.getMaterialType() == 3 || this.f19570b.getMaterialType() == 2 || this.f19570b.getMaterialType() == 5) {
            this.mAdSourceType = "2";
        }
    }

    /* JADX INFO: renamed from: a */
    private void m16416a(ViewGroup viewGroup, List<View> list) {
        C5421a c5421a = new C5421a();
        HashMap map = new HashMap();
        if (list != null && !list.isEmpty()) {
            for (int i = 0; i < list.size(); i++) {
                map.put(list.get(i), Integer.valueOf(this.f19577i));
            }
        }
        this.f19570b.setDownloadListener(new C5422b());
        this.f19570b.setVideoPlayListener(new C5423c());
        if (m16418a()) {
            KsAdVideoPlayConfig.Builder builder = new KsAdVideoPlayConfig.Builder();
            builder.videoSoundEnable(this.f19574f);
            int i2 = this.f19575g;
            if (i2 > 0) {
                builder.videoSoundEnable(i2 != 1);
            }
            View videoView = this.f19570b.getVideoView(viewGroup.getContext(), builder.build());
            this.f19571c = videoView;
            if (videoView != null) {
                map.put(videoView, Integer.valueOf(this.f19577i));
            }
        }
        if (viewGroup.getContext() instanceof Activity) {
            this.f19570b.registerViewForInteraction((Activity) viewGroup.getContext(), viewGroup, map, c5421a);
        } else {
            this.f19570b.registerViewForInteraction(viewGroup, list, c5421a);
        }
        View view = this.f19571c;
        if (view == null || this.f19573e == null || view.getParent() != null) {
            return;
        }
        this.f19573e.addView(this.f19571c);
    }

    /* JADX INFO: renamed from: a */
    private void m16415a(View view) {
        if (view == null) {
            return;
        }
        if ((view instanceof ViewGroup) && view != this.f19571c) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                m16415a(viewGroup.getChildAt(i));
            }
            return;
        }
        view.setOnClickListener(null);
        view.setClickable(false);
    }

    /* JADX INFO: renamed from: a */
    private boolean m16418a() {
        KsNativeAd ksNativeAd = this.f19570b;
        if (ksNativeAd != null) {
            return ksNativeAd.getMaterialType() == 1 || this.f19570b.getMaterialType() == 8;
        }
        return false;
    }
}
