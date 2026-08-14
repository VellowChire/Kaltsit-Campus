package com.anythink.network.lingye;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.anythink.nativead.api.ATNativePrepareInfo;
import com.anythink.nativead.unitgroup.api.CustomNativeAd;
import java.util.ArrayList;
import java.util.List;
import p007cj.mobile.CJRenderNative;
import p007cj.mobile.constants.RenderAdInfo;
import p007cj.mobile.listener.CJMediaListener;

/* JADX INFO: loaded from: classes2.dex */
public class LyATFeedAd extends CustomNativeAd {

    /* JADX INFO: renamed from: a */
    private final String f19636a = LyATFeedAd.class.getSimpleName();

    /* JADX INFO: renamed from: b */
    private CJRenderNative f19637b;

    /* JADX INFO: renamed from: c */
    private final RenderAdInfo f19638c;

    /* JADX INFO: renamed from: d */
    private FrameLayout f19639d;

    /* JADX INFO: renamed from: e */
    private final Context f19640e;

    /* JADX INFO: renamed from: com.anythink.network.lingye.LyATFeedAd$a */
    public class ViewOnClickListenerC5435a implements View.OnClickListener {
        public ViewOnClickListenerC5435a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Log.d(LyATFeedAd.this.f19636a, "notifyAdDislikeClick: " + view);
            LyATFeedAd.this.notifyAdDislikeClick();
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.lingye.LyATFeedAd$b */
    public class C5436b implements CJMediaListener {
        public C5436b() {
        }

        @Override // p007cj.mobile.listener.CJMediaListener
        public void onVideoClicked() {
            Log.d(LyATFeedAd.this.f19636a, "onVideoClicked()");
            LyATFeedAd.this.notifyAdClicked();
        }

        @Override // p007cj.mobile.listener.CJMediaListener
        public void onVideoCompleted() {
            Log.d(LyATFeedAd.this.f19636a, "onVideoCompleted()");
            LyATFeedAd.this.notifyAdVideoEnd();
        }

        @Override // p007cj.mobile.listener.CJMediaListener
        public void onVideoError(String str, String str2) {
            Log.d(LyATFeedAd.this.f19636a, "onVideoError()");
            LyATFeedAd.this.notifyAdVideoVideoPlayFail(str, str2);
        }

        @Override // p007cj.mobile.listener.CJMediaListener
        public void onVideoInit() {
            Log.d(LyATFeedAd.this.f19636a, "onVideoInit()");
        }

        @Override // p007cj.mobile.listener.CJMediaListener
        public void onVideoLoaded(int i) {
            Log.d(LyATFeedAd.this.f19636a, "onVideoLoaded()");
        }

        @Override // p007cj.mobile.listener.CJMediaListener
        public void onVideoLoading() {
            Log.d(LyATFeedAd.this.f19636a, "onVideoLoading()");
        }

        @Override // p007cj.mobile.listener.CJMediaListener
        public void onVideoPause() {
            Log.d(LyATFeedAd.this.f19636a, "onVideoPause()");
        }

        @Override // p007cj.mobile.listener.CJMediaListener
        public void onVideoReady() {
            Log.d(LyATFeedAd.this.f19636a, "onVideoReady()");
        }

        @Override // p007cj.mobile.listener.CJMediaListener
        public void onVideoResume() {
            Log.d(LyATFeedAd.this.f19636a, "onVideoResume()");
        }

        @Override // p007cj.mobile.listener.CJMediaListener
        public void onVideoStart() {
            Log.d(LyATFeedAd.this.f19636a, "onVideoStart()");
            LyATFeedAd.this.notifyAdVideoStart();
        }

        @Override // p007cj.mobile.listener.CJMediaListener
        public void onVideoStop() {
            Log.d(LyATFeedAd.this.f19636a, "onVideoStop()");
        }
    }

    public LyATFeedAd(Context context, CJRenderNative cJRenderNative) {
        this.f19640e = context.getApplicationContext();
        this.f19637b = cJRenderNative;
        this.f19638c = cJRenderNative.getRenderAdInfo();
        m16498a();
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public void clear(View view) {
        m16499a(view);
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public void destroy() {
        CJRenderNative cJRenderNative = this.f19637b;
        if (cJRenderNative != null) {
            cJRenderNative.destroy();
            this.f19637b = null;
        }
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.nativead.unitgroup.AbstractC5318a, com.anythink.core.api.IATThirdPartyMaterial
    public View getAdMediaView(Object... objArr) {
        RenderAdInfo renderAdInfo = this.f19638c;
        if (renderAdInfo == null || renderAdInfo.getAdType() != 3) {
            return null;
        }
        if (this.f19639d == null) {
            this.f19639d = new FrameLayout(this.f19640e);
        }
        return this.f19639d;
    }

    @Override // com.anythink.nativead.unitgroup.AbstractC5318a
    public Object getObject() {
        return this.f19638c;
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.nativead.unitgroup.AbstractC5318a
    public void prepare(View view, ATNativePrepareInfo aTNativePrepareInfo) {
        if (aTNativePrepareInfo == null || view == null) {
            return;
        }
        try {
            bindDislikeListener(new ViewOnClickListenerC5435a());
            List<View> clickViewList = aTNativePrepareInfo.getClickViewList();
            if (clickViewList == null) {
                clickViewList = new ArrayList<>();
                m16500a(clickViewList, view);
            }
            if (this.f19637b != null) {
                ViewGroup viewGroup = (ViewGroup) view;
                Log.d(this.f19636a, "view name : " + viewGroup.getClass().getSimpleName() + ", child count: " + viewGroup.getChildCount());
                View childAt = viewGroup.getChildAt(0);
                if (childAt.getParent() != null) {
                    ((ViewGroup) childAt.getParent()).removeView(childAt);
                }
                viewGroup.addView(this.f19637b.transformView(this.f19640e, (ViewGroup) childAt, clickViewList));
                if (this.f19637b.getRenderAdInfo().getAdType() == 3) {
                    if (this.f19639d == null) {
                        this.f19639d = new FrameLayout(this.f19640e);
                    }
                    this.f19637b.bindMediaView(this.f19640e, this.f19639d, new C5436b());
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private void m16498a() {
        try {
            setTitle(this.f19638c.getTitle());
            setIconImageUrl(this.f19638c.getAdIconUrl());
            setDescriptionText(this.f19638c.getDesc());
            setCallToActionText(this.f19638c.getButtonText());
            if (TextUtils.isEmpty(this.f19638c.getAppName()) && TextUtils.isEmpty(this.f19638c.getAppAuthorName()) && TextUtils.isEmpty(this.f19638c.getAppIconUrl()) && TextUtils.isEmpty(this.f19638c.getAppVersionName())) {
                setNativeInteractionType(2);
            } else {
                setNativeInteractionType(1);
            }
            int adType = this.f19638c.getAdType();
            Log.d(this.f19636a, "adPatternType: " + adType);
            if (adType == 1 || adType == 2) {
                this.mAdSourceType = "2";
            } else if (adType == 3) {
                this.mAdSourceType = "1";
            }
            setMainImageHeight(this.f19638c.getImgHeight());
            setMainImageWidth(this.f19638c.getImgWidth());
            setMainImageUrl(this.f19638c.getImgUrl());
            setImageUrlList(this.f19638c.getImgListUrls());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m16500a(List<View> list, View view) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                m16500a(list, viewGroup.getChildAt(i));
            }
            return;
        }
        list.add(view);
    }

    /* JADX INFO: renamed from: a */
    private void m16499a(View view) {
        if (view == null) {
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                m16499a(viewGroup.getChildAt(i));
            }
            return;
        }
        view.setOnClickListener(null);
        view.setClickable(false);
    }
}
