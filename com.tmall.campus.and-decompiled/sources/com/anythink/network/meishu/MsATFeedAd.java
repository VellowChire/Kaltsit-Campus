package com.anythink.network.meishu;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.anythink.nativead.api.ATNativePrepareInfo;
import com.anythink.nativead.unitgroup.api.CustomNativeAd;
import com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData;
import com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener;
import com.meishu.sdk.core.p1175ad.recycler.RecylcerAdInteractionListener;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class MsATFeedAd extends CustomNativeAd {

    /* JADX INFO: renamed from: b */
    Context f19730b;

    /* JADX INFO: renamed from: c */
    RecyclerAdData f19731c;

    /* JADX INFO: renamed from: e */
    FrameLayout f19733e;

    /* JADX INFO: renamed from: a */
    private final String f19729a = MsATFeedAd.class.getSimpleName();

    /* JADX INFO: renamed from: d */
    long f19732d = 0;

    /* JADX INFO: renamed from: com.anythink.network.meishu.MsATFeedAd$a */
    public class C5457a implements RecylcerAdInteractionListener {
        public C5457a() {
        }

        @Override // com.meishu.sdk.core.loader.InteractionListener
        public void onAdClicked() {
            Log.i(MsATFeedAd.this.f19729a, "onAdClicked()");
            MsATFeedAd.this.notifyAdClicked();
        }

        @Override // com.meishu.sdk.core.p1175ad.recycler.RecylcerAdInteractionListener, com.meishu.sdk.core.loader.InteractionListener
        public void onAdClosed() {
            Log.i(MsATFeedAd.this.f19729a, "onAdClosed()");
            MsATFeedAd.this.notifyAdDislikeClick();
        }

        @Override // com.meishu.sdk.core.p1175ad.recycler.RecylcerAdInteractionListener, com.meishu.sdk.core.loader.InteractionListener
        public void onAdExposure() {
            Log.i(MsATFeedAd.this.f19729a, "onAdExposure()");
            MsATFeedAd.this.notifyAdImpression();
        }

        @Override // com.meishu.sdk.core.p1175ad.recycler.RecylcerAdInteractionListener
        public void onAdRenderFailed() {
            Log.i(MsATFeedAd.this.f19729a, "onAdRenderFailed()");
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.meishu.MsATFeedAd$b */
    public class C5458b implements RecyclerAdMediaListener {
        public C5458b() {
        }

        @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener
        public void onProgressUpdate(long j, long j2) {
            try {
                MsATFeedAd.this.notifyAdVideoPlayProgress((int) (j / j2));
            } catch (Exception unused) {
            }
        }

        @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener
        public void onVideoCompleted() {
            MsATFeedAd.this.notifyAdVideoEnd();
        }

        @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener
        public void onVideoError() {
            Log.d(MsATFeedAd.this.f19729a, "onVideoError()");
            MsATFeedAd.this.notifyAdVideoVideoPlayFail("", "ms onVideoError");
        }

        @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener
        public void onVideoLoaded() {
            Log.d(MsATFeedAd.this.f19729a, "onVideoLoaded()");
        }

        @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener
        public void onVideoPause() {
            Log.d(MsATFeedAd.this.f19729a, "onVideoPause()");
        }

        @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener
        public void onVideoResume() {
            Log.d(MsATFeedAd.this.f19729a, "onVideoResume()");
        }

        @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener
        public void onVideoStart() {
            Log.d(MsATFeedAd.this.f19729a, "onVideoStart()");
            MsATFeedAd.this.notifyAdVideoStart();
        }
    }

    public MsATFeedAd(Context context, RecyclerAdData recyclerAdData) {
        this.f19730b = context.getApplicationContext();
        this.f19731c = recyclerAdData;
        m16572b();
    }

    /* JADX INFO: renamed from: b */
    private void m16572b() {
        try {
            setTitle(this.f19731c.getTitle());
            setIconImageUrl(this.f19731c.getIconUrl());
            setAdChoiceIconUrl(this.f19731c.getFromLogo());
            setNativeInteractionType(this.f19731c.getInteractionType() == 1 ? 1 : this.f19731c.getInteractionType() == 0 ? 2 : 0);
            Log.d(this.f19729a, "adPatternType: " + this.f19731c.getAdPatternType());
            int adPatternType = this.f19731c.getAdPatternType();
            if (adPatternType == 2) {
                this.mAdSourceType = "1";
            } else if (adPatternType == 1 || adPatternType == 12 || adPatternType == 11 || adPatternType == 13) {
                this.mAdSourceType = "2";
                ArrayList arrayList = new ArrayList();
                String[] imgUrls = this.f19731c.getImgUrls();
                if (imgUrls != null && imgUrls.length > 0) {
                    for (int i = 0; i < imgUrls.length; i++) {
                        String str = imgUrls[i];
                        if (!TextUtils.isEmpty(str)) {
                            arrayList.add(str);
                            if (i == 0) {
                                Log.d(this.f19729a, "setMainImageUrl: " + str);
                                setMainImageUrl(str);
                            }
                        }
                    }
                }
                setImageUrlList(arrayList);
            }
            setCallToActionText(this.f19731c.getActionText());
            setVideoDuration(this.f19731c.getDuration());
            setVideoUrl(this.f19731c.getVideoUrl());
            setVideoWidth(this.f19731c.getWidth());
            setVideoHeight(this.f19731c.getHeight());
            try {
                this.f19732d = Long.parseLong(this.f19731c.getAppSize());
            } catch (Exception unused) {
            }
            if (this.f19731c.getInteractionType() == 1) {
                setAdAppInfo(new MsATDownloadAppInfo(this.f19731c));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public void clear(View view) {
        m16570a(view);
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public void destroy() {
        RecyclerAdData recyclerAdData = this.f19731c;
        if (recyclerAdData != null) {
            recyclerAdData.destroy();
            this.f19731c = null;
        }
        this.f19730b = null;
        this.f19733e = null;
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.nativead.unitgroup.AbstractC5318a, com.anythink.core.api.IATThirdPartyMaterial
    public View getAdMediaView(Object... objArr) {
        if (this.f19731c == null || !m16571a()) {
            return null;
        }
        if (this.f19733e == null) {
            this.f19733e = new FrameLayout(this.f19730b);
        }
        return this.f19733e;
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.nativead.unitgroup.AbstractC5318a
    public void prepare(View view, ATNativePrepareInfo aTNativePrepareInfo) {
        List<View> clickViewList = aTNativePrepareInfo.getClickViewList();
        if (clickViewList == null) {
            clickViewList = new ArrayList<>();
            clickViewList.add(view);
        }
        RecyclerAdData recyclerAdData = this.f19731c;
        if (recyclerAdData != null) {
            recyclerAdData.bindAdToView(this.f19730b, (ViewGroup) view, clickViewList, new C5457a());
            if (m16571a()) {
                if (this.f19733e == null) {
                    this.f19733e = new FrameLayout(this.f19730b);
                }
                this.f19731c.bindMediaView(this.f19733e, new C5458b());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m16570a(View view) {
        if (view == null) {
            return;
        }
        if (!(view instanceof ViewGroup)) {
            view.setOnClickListener(null);
            view.setClickable(false);
        } else {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                m16570a(viewGroup.getChildAt(i));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m16571a() {
        RecyclerAdData recyclerAdData = this.f19731c;
        return recyclerAdData != null && recyclerAdData.getAdPatternType() == 2;
    }
}
