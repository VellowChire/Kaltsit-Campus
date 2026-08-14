package com.anythink.banner.api;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.anythink.banner.p095a.C4405a;
import com.anythink.banner.p095a.C4406b;
import com.anythink.banner.p095a.InterfaceC4407c;
import com.anythink.banner.p095a.InterfaceC4408d;
import com.anythink.banner.p096b.C4418a;
import com.anythink.banner.unitgroup.api.CustomBannerAdapter;
import com.anythink.core.api.ATAdInfo;
import com.anythink.core.api.ATAdMultipleLoadedListener;
import com.anythink.core.api.ATAdRequest;
import com.anythink.core.api.ATAdRevenueListener;
import com.anythink.core.api.ATAdSourceStatusListener;
import com.anythink.core.api.ATAdStatusInfo;
import com.anythink.core.api.ATCustomContentResult;
import com.anythink.core.api.ATEventInterface;
import com.anythink.core.api.ATNativeAdCustomRender;
import com.anythink.core.api.ATNetworkConfirmInfo;
import com.anythink.core.api.ATRequestingInfo;
import com.anythink.core.api.ATShowConfig;
import com.anythink.core.api.AdError;
import com.anythink.core.api.ErrorCode;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.basead.adx.api.ATAdxBidFloorInfo;
import com.anythink.core.basead.adx.api.ATAdxSetting;
import com.anythink.core.common.C4520a;
import com.anythink.core.common.C5125t;
import com.anythink.core.common.p117d.C4553c;
import com.anythink.core.common.p117d.C4559i;
import com.anythink.core.common.p117d.C4561k;
import com.anythink.core.common.p117d.C4568r;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p117d.InterfaceC4551a;
import com.anythink.core.common.p121h.C4606ae;
import com.anythink.core.common.p121h.C4655c;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p145l.p152e.p153a.InterfaceC4839c;
import com.anythink.core.common.p145l.p152e.p153a.InterfaceC4840d;
import com.anythink.core.common.p191u.C5132a;
import com.anythink.core.common.p191u.C5159e;
import com.anythink.core.common.p191u.C5161g;
import com.anythink.core.common.p202v.C5170aa;
import com.anythink.core.common.p202v.C5177ah;
import com.anythink.core.common.p202v.C5189c;
import com.anythink.core.common.p202v.C5201o;
import com.anythink.core.common.p202v.C5203q;
import com.anythink.core.common.p202v.p203a.AbstractC5164a;
import com.anythink.core.common.p202v.p203a.C5166c;
import com.anythink.core.common.p202v.p203a.C5169f;
import com.anythink.core.common.p202v.p204b.C5185d;
import com.anythink.core.p215e.C5273l;
import com.anythink.core.p215e.C5275n;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class ATBannerView extends FrameLayout implements InterfaceC4407c {
    private final String TAG;
    InterfaceC4551a adLoadListener;
    public ATAdMultipleLoadedListener adMultipleLoadedListener;
    private ATAdxBidFloorInfo adxBidFloorInfo;
    private boolean canRenderBanner;
    boolean hasTouchWindow;
    C5166c impressionTracker;
    private volatile boolean isControlShowing;
    boolean isShowCall;
    private ATCustomContentResult mATCustomContentResult;
    private C4405a mAdLoadManager;
    private ATAdRequest mAdRequest;
    C4553c mAdSourceEventListener;
    private C4418a mBannerRefreshTimer;
    CustomBannerAdapter mCustomBannerAd;
    ATAdSourceStatusListener mDeveloperStatusListener;
    ATEventInterface mDownloadListener;
    private InterfaceC4408d mInnerBannerListener;
    boolean mIsRefresh;
    private InterfaceC4839c mLastShowBannerView;
    private ATBannerListener mListener;
    private ATAdMultipleLoadedListener mMultipleLoadedListener;
    private String mPlacementId;
    private ATAdRevenueListener mRevenueListener;
    private String mScenario;
    private String mShowCustomExt;
    Map<String, Object> mTKExtraMap;
    private ATNativeAdCustomRender nativeAdCustomRender;
    C5169f.b visibilityChecker;

    /* JADX INFO: renamed from: com.anythink.banner.api.ATBannerView$a */
    public static class C4417a {
        static final int AD_LOADED = 0;
        static final int AUTO_REFRESH = 1;
        static final int ON_ATTACH_TO_WINDOW = 2;
        static final int ON_VISIBILITY_CHANGED = 3;
        static final int ON_WINDOW_FOCUS_CHANGED = 4;

        private C4417a() {
        }
    }

    public ATBannerView(Context context) {
        super(context);
        this.TAG = ATBannerView.class.getSimpleName();
        this.mScenario = "";
        this.mShowCustomExt = "";
        this.hasTouchWindow = false;
        this.mIsRefresh = false;
        this.isControlShowing = false;
        this.mInnerBannerListener = new InterfaceC4408d() { // from class: com.anythink.banner.api.ATBannerView.1
            @Override // com.anythink.banner.p095a.InterfaceC4408d
            public void onBannerClicked(final CustomBannerAdapter customBannerAdapter) {
                C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.banner.api.ATBannerView.1.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (ATBannerView.this.mListener != null) {
                            ATBannerView.this.mListener.onBannerClicked(C4561k.m8130a(customBannerAdapter));
                        }
                    }
                });
            }

            @Override // com.anythink.banner.p095a.InterfaceC4408d
            public void onBannerShow(final CustomBannerAdapter customBannerAdapter, final boolean z) {
                C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.banner.api.ATBannerView.1.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        C4561k c4561kM8130a = C4561k.m8130a(customBannerAdapter);
                        if (ATBannerView.this.mRevenueListener != null) {
                            ATBannerView.this.mRevenueListener.onAdRevenuePaid(c4561kM8130a);
                        }
                        if (ATBannerView.this.mListener != null) {
                            if (customBannerAdapter == null || !z) {
                                ATBannerView.this.mListener.onBannerShow(c4561kM8130a);
                            } else {
                                ATBannerView.this.mListener.onBannerAutoRefreshed(c4561kM8130a);
                            }
                        }
                    }
                });
            }

            @Override // com.anythink.banner.p095a.InterfaceC4408d
            public void onBannerClose(final CustomBannerAdapter customBannerAdapter) {
                C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.banner.api.ATBannerView.1.3
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (ATBannerView.this.mListener != null) {
                            ATBannerView.this.mListener.onBannerClose(C4561k.m8130a(customBannerAdapter));
                        }
                    }
                });
                if (ATAdxSetting.getInstance().isAdxNetworkMode(ATBannerView.this.mPlacementId)) {
                    return;
                }
                ATBannerView.this.canRenderBanner = true;
                ATBannerView aTBannerView = ATBannerView.this;
                aTBannerView.loadAd(1, aTBannerView.mAdRequest);
            }

            @Override // com.anythink.banner.p095a.InterfaceC4408d
            public void onDeeplinkCallback(final CustomBannerAdapter customBannerAdapter, final boolean z) {
                C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.banner.api.ATBannerView.1.4
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (ATBannerView.this.mListener == null || !(ATBannerView.this.mListener instanceof ATBannerExListener)) {
                            return;
                        }
                        ((ATBannerExListener) ATBannerView.this.mListener).onDeeplinkCallback(ATBannerView.this.mIsRefresh, C4561k.m8130a(customBannerAdapter), z);
                    }
                });
            }

            @Override // com.anythink.banner.p095a.InterfaceC4408d
            public void onDownloadConfirm(final Context context2, final CustomBannerAdapter customBannerAdapter, final ATNetworkConfirmInfo aTNetworkConfirmInfo) {
                C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.banner.api.ATBannerView.1.5
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (ATBannerView.this.mListener == null || !(ATBannerView.this.mListener instanceof ATBannerExListener)) {
                            return;
                        }
                        ((ATBannerExListener) ATBannerView.this.mListener).onDownloadConfirm(context2, C4561k.m8130a(customBannerAdapter), aTNetworkConfirmInfo);
                    }
                });
            }
        };
        this.adLoadListener = new InterfaceC4551a() { // from class: com.anythink.banner.api.ATBannerView.2
            @Override // com.anythink.core.common.p117d.InterfaceC4551a
            public void onAdLoaded() {
                ATBannerView.this.isShowCall = true;
                C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.banner.api.ATBannerView.2.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            C4569s.m8182b();
                            C5189c.m14421a();
                            C5189c.m14423a(ATBannerView.this.getBannerCache(false));
                        } catch (Throwable unused) {
                        }
                        if (ATBannerView.this.mListener != null) {
                            ATBannerView aTBannerView = ATBannerView.this;
                            if (!aTBannerView.mIsRefresh) {
                                aTBannerView.mListener.onBannerLoaded();
                            }
                        }
                        ATBannerView.this.controlShow(0);
                    }
                });
            }

            @Override // com.anythink.core.common.p117d.InterfaceC4551a
            public void onAdLoadFail(final AdError adError) {
                C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.banner.api.ATBannerView.2.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (ATBannerView.this.mListener == null || !ATBannerView.this.canRenderBanner) {
                            return;
                        }
                        ATBannerView aTBannerView = ATBannerView.this;
                        if (aTBannerView.mIsRefresh) {
                            aTBannerView.mListener.onBannerAutoRefreshFail(adError);
                        } else {
                            aTBannerView.mListener.onBannerFailed(adError);
                        }
                    }
                });
                if (ATBannerView.this.mAdLoadManager == null || !ATBannerView.this.isInView() || ATBannerView.this.mBannerRefreshTimer.m7166a()) {
                    return;
                }
                ATBannerView.this.mBannerRefreshTimer.m7167b();
            }
        };
        this.adMultipleLoadedListener = new ATAdMultipleLoadedListener() { // from class: com.anythink.banner.api.ATBannerView.3
            @Override // com.anythink.core.api.ATAdMultipleLoadedListener
            public void onAdMultipleLoaded(final ATRequestingInfo aTRequestingInfo) {
                C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.banner.api.ATBannerView.3.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (ATBannerView.this.mMultipleLoadedListener != null) {
                            ATBannerView.this.mMultipleLoadedListener.onAdMultipleLoaded(aTRequestingInfo);
                        }
                    }
                });
            }
        };
        this.mBannerRefreshTimer = new C4418a(this);
    }

    public ATBannerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.TAG = ATBannerView.class.getSimpleName();
        this.mScenario = "";
        this.mShowCustomExt = "";
        this.hasTouchWindow = false;
        this.mIsRefresh = false;
        this.isControlShowing = false;
        this.mInnerBannerListener = new InterfaceC4408d() { // from class: com.anythink.banner.api.ATBannerView.1
            @Override // com.anythink.banner.p095a.InterfaceC4408d
            public void onBannerClicked(final CustomBannerAdapter customBannerAdapter) {
                C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.banner.api.ATBannerView.1.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (ATBannerView.this.mListener != null) {
                            ATBannerView.this.mListener.onBannerClicked(C4561k.m8130a(customBannerAdapter));
                        }
                    }
                });
            }

            @Override // com.anythink.banner.p095a.InterfaceC4408d
            public void onBannerShow(final CustomBannerAdapter customBannerAdapter, final boolean z) {
                C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.banner.api.ATBannerView.1.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        C4561k c4561kM8130a = C4561k.m8130a(customBannerAdapter);
                        if (ATBannerView.this.mRevenueListener != null) {
                            ATBannerView.this.mRevenueListener.onAdRevenuePaid(c4561kM8130a);
                        }
                        if (ATBannerView.this.mListener != null) {
                            if (customBannerAdapter == null || !z) {
                                ATBannerView.this.mListener.onBannerShow(c4561kM8130a);
                            } else {
                                ATBannerView.this.mListener.onBannerAutoRefreshed(c4561kM8130a);
                            }
                        }
                    }
                });
            }

            @Override // com.anythink.banner.p095a.InterfaceC4408d
            public void onBannerClose(final CustomBannerAdapter customBannerAdapter) {
                C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.banner.api.ATBannerView.1.3
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (ATBannerView.this.mListener != null) {
                            ATBannerView.this.mListener.onBannerClose(C4561k.m8130a(customBannerAdapter));
                        }
                    }
                });
                if (ATAdxSetting.getInstance().isAdxNetworkMode(ATBannerView.this.mPlacementId)) {
                    return;
                }
                ATBannerView.this.canRenderBanner = true;
                ATBannerView aTBannerView = ATBannerView.this;
                aTBannerView.loadAd(1, aTBannerView.mAdRequest);
            }

            @Override // com.anythink.banner.p095a.InterfaceC4408d
            public void onDeeplinkCallback(final CustomBannerAdapter customBannerAdapter, final boolean z) {
                C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.banner.api.ATBannerView.1.4
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (ATBannerView.this.mListener == null || !(ATBannerView.this.mListener instanceof ATBannerExListener)) {
                            return;
                        }
                        ((ATBannerExListener) ATBannerView.this.mListener).onDeeplinkCallback(ATBannerView.this.mIsRefresh, C4561k.m8130a(customBannerAdapter), z);
                    }
                });
            }

            @Override // com.anythink.banner.p095a.InterfaceC4408d
            public void onDownloadConfirm(final Context context2, final CustomBannerAdapter customBannerAdapter, final ATNetworkConfirmInfo aTNetworkConfirmInfo) {
                C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.banner.api.ATBannerView.1.5
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (ATBannerView.this.mListener == null || !(ATBannerView.this.mListener instanceof ATBannerExListener)) {
                            return;
                        }
                        ((ATBannerExListener) ATBannerView.this.mListener).onDownloadConfirm(context2, C4561k.m8130a(customBannerAdapter), aTNetworkConfirmInfo);
                    }
                });
            }
        };
        this.adLoadListener = new InterfaceC4551a() { // from class: com.anythink.banner.api.ATBannerView.2
            @Override // com.anythink.core.common.p117d.InterfaceC4551a
            public void onAdLoaded() {
                ATBannerView.this.isShowCall = true;
                C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.banner.api.ATBannerView.2.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            C4569s.m8182b();
                            C5189c.m14421a();
                            C5189c.m14423a(ATBannerView.this.getBannerCache(false));
                        } catch (Throwable unused) {
                        }
                        if (ATBannerView.this.mListener != null) {
                            ATBannerView aTBannerView = ATBannerView.this;
                            if (!aTBannerView.mIsRefresh) {
                                aTBannerView.mListener.onBannerLoaded();
                            }
                        }
                        ATBannerView.this.controlShow(0);
                    }
                });
            }

            @Override // com.anythink.core.common.p117d.InterfaceC4551a
            public void onAdLoadFail(final AdError adError) {
                C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.banner.api.ATBannerView.2.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (ATBannerView.this.mListener == null || !ATBannerView.this.canRenderBanner) {
                            return;
                        }
                        ATBannerView aTBannerView = ATBannerView.this;
                        if (aTBannerView.mIsRefresh) {
                            aTBannerView.mListener.onBannerAutoRefreshFail(adError);
                        } else {
                            aTBannerView.mListener.onBannerFailed(adError);
                        }
                    }
                });
                if (ATBannerView.this.mAdLoadManager == null || !ATBannerView.this.isInView() || ATBannerView.this.mBannerRefreshTimer.m7166a()) {
                    return;
                }
                ATBannerView.this.mBannerRefreshTimer.m7167b();
            }
        };
        this.adMultipleLoadedListener = new ATAdMultipleLoadedListener() { // from class: com.anythink.banner.api.ATBannerView.3
            @Override // com.anythink.core.api.ATAdMultipleLoadedListener
            public void onAdMultipleLoaded(final ATRequestingInfo aTRequestingInfo) {
                C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.banner.api.ATBannerView.3.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (ATBannerView.this.mMultipleLoadedListener != null) {
                            ATBannerView.this.mMultipleLoadedListener.onAdMultipleLoaded(aTRequestingInfo);
                        }
                    }
                });
            }
        };
        this.mBannerRefreshTimer = new C4418a(this);
    }

    public ATBannerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.TAG = ATBannerView.class.getSimpleName();
        this.mScenario = "";
        this.mShowCustomExt = "";
        this.hasTouchWindow = false;
        this.mIsRefresh = false;
        this.isControlShowing = false;
        this.mInnerBannerListener = new InterfaceC4408d() { // from class: com.anythink.banner.api.ATBannerView.1
            @Override // com.anythink.banner.p095a.InterfaceC4408d
            public void onBannerClicked(final CustomBannerAdapter customBannerAdapter) {
                C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.banner.api.ATBannerView.1.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (ATBannerView.this.mListener != null) {
                            ATBannerView.this.mListener.onBannerClicked(C4561k.m8130a(customBannerAdapter));
                        }
                    }
                });
            }

            @Override // com.anythink.banner.p095a.InterfaceC4408d
            public void onBannerShow(final CustomBannerAdapter customBannerAdapter, final boolean z) {
                C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.banner.api.ATBannerView.1.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        C4561k c4561kM8130a = C4561k.m8130a(customBannerAdapter);
                        if (ATBannerView.this.mRevenueListener != null) {
                            ATBannerView.this.mRevenueListener.onAdRevenuePaid(c4561kM8130a);
                        }
                        if (ATBannerView.this.mListener != null) {
                            if (customBannerAdapter == null || !z) {
                                ATBannerView.this.mListener.onBannerShow(c4561kM8130a);
                            } else {
                                ATBannerView.this.mListener.onBannerAutoRefreshed(c4561kM8130a);
                            }
                        }
                    }
                });
            }

            @Override // com.anythink.banner.p095a.InterfaceC4408d
            public void onBannerClose(final CustomBannerAdapter customBannerAdapter) {
                C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.banner.api.ATBannerView.1.3
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (ATBannerView.this.mListener != null) {
                            ATBannerView.this.mListener.onBannerClose(C4561k.m8130a(customBannerAdapter));
                        }
                    }
                });
                if (ATAdxSetting.getInstance().isAdxNetworkMode(ATBannerView.this.mPlacementId)) {
                    return;
                }
                ATBannerView.this.canRenderBanner = true;
                ATBannerView aTBannerView = ATBannerView.this;
                aTBannerView.loadAd(1, aTBannerView.mAdRequest);
            }

            @Override // com.anythink.banner.p095a.InterfaceC4408d
            public void onDeeplinkCallback(final CustomBannerAdapter customBannerAdapter, final boolean z) {
                C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.banner.api.ATBannerView.1.4
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (ATBannerView.this.mListener == null || !(ATBannerView.this.mListener instanceof ATBannerExListener)) {
                            return;
                        }
                        ((ATBannerExListener) ATBannerView.this.mListener).onDeeplinkCallback(ATBannerView.this.mIsRefresh, C4561k.m8130a(customBannerAdapter), z);
                    }
                });
            }

            @Override // com.anythink.banner.p095a.InterfaceC4408d
            public void onDownloadConfirm(final Context context2, final CustomBannerAdapter customBannerAdapter, final ATNetworkConfirmInfo aTNetworkConfirmInfo) {
                C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.banner.api.ATBannerView.1.5
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (ATBannerView.this.mListener == null || !(ATBannerView.this.mListener instanceof ATBannerExListener)) {
                            return;
                        }
                        ((ATBannerExListener) ATBannerView.this.mListener).onDownloadConfirm(context2, C4561k.m8130a(customBannerAdapter), aTNetworkConfirmInfo);
                    }
                });
            }
        };
        this.adLoadListener = new InterfaceC4551a() { // from class: com.anythink.banner.api.ATBannerView.2
            @Override // com.anythink.core.common.p117d.InterfaceC4551a
            public void onAdLoaded() {
                ATBannerView.this.isShowCall = true;
                C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.banner.api.ATBannerView.2.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            C4569s.m8182b();
                            C5189c.m14421a();
                            C5189c.m14423a(ATBannerView.this.getBannerCache(false));
                        } catch (Throwable unused) {
                        }
                        if (ATBannerView.this.mListener != null) {
                            ATBannerView aTBannerView = ATBannerView.this;
                            if (!aTBannerView.mIsRefresh) {
                                aTBannerView.mListener.onBannerLoaded();
                            }
                        }
                        ATBannerView.this.controlShow(0);
                    }
                });
            }

            @Override // com.anythink.core.common.p117d.InterfaceC4551a
            public void onAdLoadFail(final AdError adError) {
                C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.banner.api.ATBannerView.2.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (ATBannerView.this.mListener == null || !ATBannerView.this.canRenderBanner) {
                            return;
                        }
                        ATBannerView aTBannerView = ATBannerView.this;
                        if (aTBannerView.mIsRefresh) {
                            aTBannerView.mListener.onBannerAutoRefreshFail(adError);
                        } else {
                            aTBannerView.mListener.onBannerFailed(adError);
                        }
                    }
                });
                if (ATBannerView.this.mAdLoadManager == null || !ATBannerView.this.isInView() || ATBannerView.this.mBannerRefreshTimer.m7166a()) {
                    return;
                }
                ATBannerView.this.mBannerRefreshTimer.m7167b();
            }
        };
        this.adMultipleLoadedListener = new ATAdMultipleLoadedListener() { // from class: com.anythink.banner.api.ATBannerView.3
            @Override // com.anythink.core.api.ATAdMultipleLoadedListener
            public void onAdMultipleLoaded(final ATRequestingInfo aTRequestingInfo) {
                C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.banner.api.ATBannerView.3.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (ATBannerView.this.mMultipleLoadedListener != null) {
                            ATBannerView.this.mMultipleLoadedListener.onAdMultipleLoaded(aTRequestingInfo);
                        }
                    }
                });
            }
        };
        this.mBannerRefreshTimer = new C4418a(this);
    }

    public void setPlacementId(String str) {
        this.mAdLoadManager = C4405a.m7151a(getContext(), str);
        this.mPlacementId = str;
        this.mBannerRefreshTimer.m7165a(str);
        if (this.impressionTracker == null) {
            getContext();
            this.impressionTracker = new C5166c();
        }
    }

    @Deprecated
    public void setScenario(String str) {
        setShowConfig(C5201o.m14638e(str));
    }

    public void setShowConfig(ATShowConfig aTShowConfig) {
        if (aTShowConfig != null) {
            this.mScenario = aTShowConfig.getScenarioId();
            this.mShowCustomExt = aTShowConfig.getShowCustomExt();
            this.mATCustomContentResult = aTShowConfig.getATCustomContentResult();
        }
    }

    public ATAdStatusInfo checkAdStatus() {
        if (C4569s.m8182b().m8317g() == null || TextUtils.isEmpty(C4569s.m8182b().m8334p()) || TextUtils.isEmpty(C4569s.m8182b().m8337q())) {
            Log.e(this.TAG, "SDK init error!");
            return new ATAdStatusInfo(false, false, null);
        }
        C4405a c4405a = this.mAdLoadManager;
        if (c4405a == null) {
            Log.e(this.TAG, "PlacementId is empty!");
            return new ATAdStatusInfo(false, false, null);
        }
        ATAdStatusInfo aTAdStatusInfoM7154a = c4405a.m7154a(getContext(), this.mTKExtraMap);
        C5170aa.m14285b(this.mPlacementId, C4559i.s.f11499p, C4559i.s.f11480C, aTAdStatusInfoM7154a.toString(), "");
        return aTAdStatusInfoM7154a;
    }

    public void setTKExtra(Map<String, Object> map) {
        if (this.mTKExtraMap == null) {
            this.mTKExtraMap = new ConcurrentHashMap();
        }
        this.mTKExtraMap.clear();
        this.mTKExtraMap.putAll(map);
    }

    public List<ATAdInfo> checkValidAdCaches() {
        C4405a c4405a = this.mAdLoadManager;
        if (c4405a != null) {
            return c4405a.m7157a(getContext());
        }
        return null;
    }

    public void setLocalExtra(Map<String, Object> map) {
        if (TextUtils.isEmpty(this.mPlacementId)) {
            Log.e(this.TAG, "You must set unit Id first.");
        } else {
            C5125t.m13864a().m13875a(this.mPlacementId, map);
        }
    }

    @Deprecated
    public void setAdxBidFloorInfo(ATAdxBidFloorInfo aTAdxBidFloorInfo) {
        this.adxBidFloorInfo = aTAdxBidFloorInfo;
    }

    public void loadAd() {
        loadAd(null);
    }

    public void loadAd(ATAdRequest aTAdRequest) {
        loadAd(0, aTAdRequest);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadAd(int i, ATAdRequest aTAdRequest) {
        C5170aa.m14282a(this.mPlacementId, C4559i.s.f11499p, C4559i.s.f11508y, C4559i.s.f11498o, "", true);
        if (this.adxBidFloorInfo != null) {
            if (aTAdRequest == null) {
                aTAdRequest = new ATAdRequest.Builder().setATAdxBidFloorInfo(this.adxBidFloorInfo).build();
            } else if (aTAdRequest.getATAdxBidFloorInfo() == null) {
                aTAdRequest.setAdxBidFloorInfo(this.adxBidFloorInfo);
            }
        }
        ATAdRequest aTAdRequest2 = aTAdRequest;
        this.mAdRequest = aTAdRequest2;
        this.mIsRefresh = i == 1;
        if (i == 0) {
            this.canRenderBanner = true;
        }
        C4405a c4405a = this.mAdLoadManager;
        if (c4405a != null) {
            c4405a.m7158a(getContext(), i, this.adLoadListener, this.mAdSourceEventListener, this.adMultipleLoadedListener, this.mTKExtraMap, aTAdRequest2);
            return;
        }
        InterfaceC4551a interfaceC4551a = this.adLoadListener;
        if (interfaceC4551a != null) {
            interfaceC4551a.onAdLoadFail(ErrorCode.getErrorCode("9999", "", "placementId maybe is null"));
        }
    }

    public void setBannerAdListener(ATBannerListener aTBannerListener) {
        this.mListener = aTBannerListener;
    }

    public void setAdRevenueListener(ATAdRevenueListener aTAdRevenueListener) {
        this.mRevenueListener = aTAdRevenueListener;
    }

    public void setAdMultipleLoadedListener(ATAdMultipleLoadedListener aTAdMultipleLoadedListener) {
        this.mMultipleLoadedListener = aTAdMultipleLoadedListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C4655c getBannerCache(boolean z) {
        C4606ae cacheCheckInfo = getCacheCheckInfo(this.mTKExtraMap);
        C4405a c4405a = this.mAdLoadManager;
        if (c4405a != null) {
            return c4405a.m7155a(getContext(), z, cacheCheckInfo);
        }
        return null;
    }

    private C4606ae getCacheCheckInfo(Map<String, Object> map) {
        C4606ae c4606ae = new C4606ae();
        c4606ae.m8892a(map);
        c4606ae.m8890a(this.mAdRequest);
        return c4606ae;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.hasTouchWindow = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.hasTouchWindow = false;
        CustomBannerAdapter customBannerAdapter = this.mCustomBannerAd;
        if (customBannerAdapter != null) {
            clearAdClickRecord(customBannerAdapter.getTrackingInfo());
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (i == 0) {
            controlShow(3);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            controlShow(4);
        }
    }

    private void registerDelayShow(View view, final Context context, final C4655c c4655c, CustomBannerAdapter customBannerAdapter, final boolean z) {
        if (view == null) {
            view = this;
        }
        C5166c c5166c = this.impressionTracker;
        if (c5166c != null) {
            c5166c.m14251a(view, new AbstractC5164a() { // from class: com.anythink.banner.api.ATBannerView.4
                @Override // com.anythink.core.common.p202v.p203a.AbstractC5164a, com.anythink.core.common.p202v.p203a.InterfaceC5165b
                public final int getImpressionMinPercentageViewed() {
                    return 50;
                }

                @Override // com.anythink.core.common.p202v.p203a.AbstractC5164a, com.anythink.core.common.p202v.p203a.InterfaceC5165b
                public final int getImpressionMinTimeViewed() {
                    return 0;
                }

                @Override // com.anythink.core.common.p202v.p203a.AbstractC5164a, com.anythink.core.common.p202v.p203a.InterfaceC5165b
                public final void recordImpression(View view2) {
                    ATBannerView.this.notifyBannerShow(context, c4655c, z);
                }
            });
        }
    }

    public static void entryAdScenario(String str, String str2) {
        entryAdScenario(str, str2, null);
    }

    public static void entryAdScenario(String str, String str2, Map<String, Object> map) {
        C4569s.m8182b().m8268a(str, str2, "2", map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isInView() {
        if (this.hasTouchWindow && isShown()) {
            return this.mCustomBannerAd == null || checkVisibilityPercent();
        }
        return false;
    }

    private boolean checkVisibilityPercent() {
        if (this.visibilityChecker == null) {
            this.visibilityChecker = new C5169f.b(1);
        }
        if (getParent() != null) {
            return this.visibilityChecker.m14273a((View) getParent(), this, 80, 0);
        }
        return false;
    }

    public void controlShow(int i) {
        if (this.mAdLoadManager == null || this.isControlShowing) {
            return;
        }
        final boolean z = this.mIsRefresh;
        this.isControlShowing = true;
        C5185d.m14395a().m14405a(new Runnable() { // from class: com.anythink.banner.api.ATBannerView.5
            /* JADX WARN: Removed duplicated region for block: B:31:0x0085 A[Catch: all -> 0x003f, TryCatch #1 {all -> 0x003f, blocks: (B:5:0x0008, B:7:0x0010, B:9:0x001f, B:11:0x0025, B:14:0x0041, B:16:0x0047, B:29:0x007d, B:31:0x0085, B:19:0x004e, B:21:0x0054, B:23:0x005c, B:25:0x0068, B:27:0x0077, B:32:0x008e), top: B:41:0x0008, outer: #0 }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void run() {
                try {
                    synchronized (ATBannerView.this.mAdLoadManager) {
                        try {
                            if (ATBannerView.this.canRenderBanner) {
                                ATBannerView aTBannerView = ATBannerView.this;
                                final C4655c bannerCache = aTBannerView.getBannerCache(aTBannerView.isShowCall);
                                ATBannerView aTBannerView2 = ATBannerView.this;
                                aTBannerView2.isShowCall = false;
                                if (bannerCache != null) {
                                    if (aTBannerView2.isInView()) {
                                        bannerCache.m9848a(bannerCache.m9856c() + 1);
                                        ATBannerView.this.canRenderBanner = false;
                                        C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.banner.api.ATBannerView.5.1
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                RunnableC44135 runnableC44135 = RunnableC44135.this;
                                                ATBannerView.this.renderBannerView(bannerCache, z);
                                            }
                                        });
                                    } else {
                                        ATBannerView aTBannerView3 = ATBannerView.this;
                                        if (aTBannerView3.hasTouchWindow && aTBannerView3.isShown()) {
                                            if (ATBannerView.this.mBannerRefreshTimer != null) {
                                                ATBannerView.this.mBannerRefreshTimer.m7167b();
                                            }
                                        }
                                    }
                                } else if (aTBannerView2.isRefreshOpen() && ATBannerView.this.mAdLoadManager != null && !ATBannerView.this.mAdLoadManager.m7160b()) {
                                    ATBannerView aTBannerView4 = ATBannerView.this;
                                    aTBannerView4.loadAd(1, aTBannerView4.mAdRequest);
                                    ATBannerView aTBannerView5 = ATBannerView.this;
                                    if (aTBannerView5.hasTouchWindow && aTBannerView5.isShown()) {
                                        if (ATBannerView.this.mBannerRefreshTimer != null) {
                                        }
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } finally {
                    ATBannerView.this.isControlShowing = false;
                }
            }
        }, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isRefreshOpen() {
        if (TextUtils.isEmpty(this.mPlacementId)) {
            Log.e(this.TAG, "You must set unit Id first.");
            return false;
        }
        C5273l c5273lM15749a = C5275n.m15745a(getContext().getApplicationContext()).m15749a(this.mPlacementId);
        return c5273lM15749a != null && c5273lM15749a.m15666am() == 1;
    }

    private boolean isShowToReload() {
        if (TextUtils.isEmpty(this.mPlacementId)) {
            Log.e(this.TAG, "You must set unit Id first.");
            return false;
        }
        C5273l c5273lM15749a = C5275n.m15745a(getContext().getApplicationContext()).m15749a(this.mPlacementId);
        if (c5273lM15749a == null) {
            return false;
        }
        int iM15724h = c5273lM15749a.m15724h();
        return -1 == iM15724h || 1 == iM15724h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyBannerShow(final Context context, final C4655c c4655c, final boolean z) {
        final ATBaseAdAdapter aTBaseAdAdapterM9859e = c4655c.m9859e();
        final C4672n trackingInfo = aTBaseAdAdapterM9859e.getTrackingInfo();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C5185d.m14395a().m14405a(new Runnable() { // from class: com.anythink.banner.api.ATBannerView.6
            @Override // java.lang.Runnable
            public final void run() {
                if (trackingInfo != null) {
                    C5177ah.m14332a(ATBannerView.this.getContext(), trackingInfo);
                    C4520a.m7776a().m7798a(context.getApplicationContext(), c4655c);
                    C5159e.m14054a(context);
                    C5159e.m14057a(13, trackingInfo, aTBaseAdAdapterM9859e.getUnitGroupInfo(), jCurrentTimeMillis);
                    if (aTBaseAdAdapterM9859e.supportImpressionCallback()) {
                        return;
                    }
                    ATBannerView.this.notifyBannerImpression(context, aTBaseAdAdapterM9859e, z);
                }
            }
        }, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyBannerImpression(final Context context, final ATBaseAdAdapter aTBaseAdAdapter, final boolean z) {
        final C4672n trackingInfo = aTBaseAdAdapter.getTrackingInfo();
        C5185d.m14395a().m14405a(new Runnable() { // from class: com.anythink.banner.api.ATBannerView.7
            @Override // java.lang.Runnable
            public void run() {
                C5189c.m14421a().m14424a(aTBaseAdAdapter);
                trackingInfo.m10193a(aTBaseAdAdapter.getInternalNetworkInfoMap());
                C5170aa.m14274a(trackingInfo, C4559i.s.f11486c, C4559i.s.f11496m, "");
                C5177ah.m14344b(trackingInfo, aTBaseAdAdapter);
                C5159e.m14054a(context);
                C5159e.m14056a(4, trackingInfo, aTBaseAdAdapter.getUnitGroupInfo());
                C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.banner.api.ATBannerView.7.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (ATBannerView.this.mListener != null) {
                            C4561k c4561kM8130a = C4561k.m8130a(aTBaseAdAdapter);
                            if (c4561kM8130a != null && c4561kM8130a.getNetworkFirmId() == -1) {
                                C5161g.m14186a(C4559i.o.f11462c, aTBaseAdAdapter, null);
                            }
                            if (ATBannerView.this.mRevenueListener != null) {
                                ATBannerView.this.mRevenueListener.onAdRevenuePaid(c4561kM8130a);
                            }
                            RunnableC44157 runnableC44157 = RunnableC44157.this;
                            if (z) {
                                ATBannerView.this.mListener.onBannerAutoRefreshed(c4561kM8130a);
                            } else {
                                ATBannerView.this.mListener.onBannerShow(c4561kM8130a);
                            }
                        }
                    }
                });
            }
        }, 2);
    }

    public void setAdDownloadListener(ATEventInterface aTEventInterface) {
        C4568r c4568rM8298c;
        this.mDownloadListener = aTEventInterface;
        if (this.mCustomBannerAd == null || (c4568rM8298c = C4569s.m8182b().m8298c()) == null) {
            return;
        }
        CustomBannerAdapter customBannerAdapter = this.mCustomBannerAd;
        customBannerAdapter.setAdDownloadListener(c4568rM8298c.createDataFetchListener(customBannerAdapter, null, this.mDownloadListener));
    }

    public void setAdSourceStatusListener(ATAdSourceStatusListener aTAdSourceStatusListener) {
        if (this.mAdSourceEventListener == null) {
            this.mAdSourceEventListener = new C4553c();
        }
        this.mDeveloperStatusListener = aTAdSourceStatusListener;
        this.mAdSourceEventListener.setAdSourceStatusListener(aTAdSourceStatusListener);
    }

    @Override // com.anythink.banner.p095a.InterfaceC4407c
    public void timeUpRefreshView() {
        this.isShowCall = true;
        this.canRenderBanner = true;
        if (!isShowToReload()) {
            loadAd(1, this.mAdRequest);
        } else {
            controlShow(1);
        }
    }

    public void destroy() {
        removeAllViews();
        this.isControlShowing = false;
        CustomBannerAdapter customBannerAdapter = this.mCustomBannerAd;
        if (customBannerAdapter != null) {
            clearAdClickRecord(customBannerAdapter.getTrackingInfo());
            this.mCustomBannerAd.internalDestroy();
        }
        C4418a c4418a = this.mBannerRefreshTimer;
        if (c4418a != null) {
            c4418a.m7168c();
        }
        C5166c c5166c = this.impressionTracker;
        if (c5166c != null) {
            c5166c.m14249a();
        }
        if (this.mAdLoadManager != null) {
            C4405a.m7152a(this.mPlacementId);
        }
        InterfaceC4839c interfaceC4839c = this.mLastShowBannerView;
        if (interfaceC4839c instanceof InterfaceC4840d) {
            ((InterfaceC4840d) interfaceC4839c).destroyNativeAd();
            this.mLastShowBannerView = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        CustomBannerAdapter customBannerAdapter = this.mCustomBannerAd;
        if (customBannerAdapter != null) {
            C5132a.m13902a(getContext(), motionEvent, customBannerAdapter.getTrackingInfo());
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    private void clearAdClickRecord(C4672n c4672n) {
        C5189c.m14421a().m14427b().m14001d(c4672n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void renderBannerView(final C4655c c4655c, boolean z) {
        CustomBannerAdapter customBannerAdapter;
        boolean z2;
        if (c4655c != null) {
            try {
                customBannerAdapter = c4655c.m9859e() instanceof CustomBannerAdapter ? (CustomBannerAdapter) c4655c.m9859e() : null;
            } catch (Throwable unused) {
                return;
            }
        }
        CustomBannerAdapter customBannerAdapter2 = this.mCustomBannerAd;
        if (customBannerAdapter2 == null || customBannerAdapter2.getUnitGroupInfo() == null) {
            z2 = false;
        } else {
            z2 = customBannerAdapter2.getUnitGroupInfo().m9795n() == 11;
        }
        if (customBannerAdapter2 != null) {
            clearAdClickRecord(customBannerAdapter2.getTrackingInfo());
        }
        if (customBannerAdapter == null || this.mAdLoadManager == null) {
            return;
        }
        if (customBannerAdapter2 != null && !z2) {
            customBannerAdapter2.internalDestroy();
        }
        InterfaceC4839c interfaceC4839c = this.mLastShowBannerView;
        if (interfaceC4839c instanceof InterfaceC4840d) {
            ((InterfaceC4840d) interfaceC4839c).destroyNativeAd();
            this.mLastShowBannerView = null;
        }
        View viewM7153a = this.mAdLoadManager.m7153a(getContext(), c4655c, customBannerAdapter, new C4406b(this.mInnerBannerListener, customBannerAdapter, z), this.nativeAdCustomRender);
        if (viewM7153a instanceof InterfaceC4839c) {
            this.mLastShowBannerView = (InterfaceC4839c) viewM7153a;
        }
        if (viewM7153a != 0 && viewM7153a.getParent() != null && viewM7153a.getParent() != this) {
            ((ViewGroup) viewM7153a.getParent()).removeView(viewM7153a);
        }
        this.mCustomBannerAd = customBannerAdapter;
        C5185d.m14395a().m14405a(new Runnable() { // from class: com.anythink.banner.api.ATBannerView.8
            @Override // java.lang.Runnable
            public final void run() {
                C4520a.m7776a().m7799a(c4655c, 5);
            }
        }, 2);
        if (viewM7153a != 0) {
            C4672n trackingInfo = this.mCustomBannerAd.getTrackingInfo();
            C5177ah.m14333a(this.mAdRequest, trackingInfo);
            trackingInfo.f13475z = this.mAdLoadManager.m7156a();
            trackingInfo.f13306H = this.mScenario;
            trackingInfo.m10360z(this.mShowCustomExt);
            C5177ah.m14343a(this.mTKExtraMap, trackingInfo);
            C5177ah.m14341a(this.mPlacementId, trackingInfo);
            C5203q.m14687a(this.mATCustomContentResult, trackingInfo);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (TextUtils.isEmpty(trackingInfo.m10357z())) {
                trackingInfo.m10311n(C5201o.m14609a(trackingInfo.m9533aP(), trackingInfo.m10150M(), jCurrentTimeMillis));
            }
            if (!isInView()) {
                registerDelayShow(viewM7153a, getContext().getApplicationContext(), c4655c, customBannerAdapter, z);
            } else {
                notifyBannerShow(getContext().getApplicationContext(), c4655c, z);
            }
            C4568r c4568rM8298c = C4569s.m8182b().m8298c();
            if (c4568rM8298c != null) {
                customBannerAdapter.setAdDownloadListener(c4568rM8298c.createDataFetchListener(customBannerAdapter, null, this.mDownloadListener));
            }
            removeAllViews();
            int i = viewM7153a.getLayoutParams() != null ? viewM7153a.getLayoutParams().width : 0;
            int i2 = -2;
            if (i == 0) {
                i = -2;
            }
            int i3 = viewM7153a.getLayoutParams() != null ? viewM7153a.getLayoutParams().height : 0;
            if (i3 > 0) {
                i2 = i3;
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, i2);
            layoutParams.gravity = 17;
            viewM7153a.setLayoutParams(layoutParams);
            if (viewM7153a.getParent() instanceof ViewGroup) {
                ((ViewGroup) viewM7153a.getParent()).removeView(viewM7153a);
            }
            addView(viewM7153a, layoutParams);
        } else {
            Log.e(this.TAG, "Network's banner view = null. Did you call destroy()?");
        }
        this.mAdLoadManager.m7159a(c4655c);
        this.mBannerRefreshTimer.m7164a(this.mCustomBannerAd);
        this.mBannerRefreshTimer.m7167b();
        if (customBannerAdapter2 != null && z2) {
            customBannerAdapter2.internalDestroy();
        }
        if (isRefreshOpen() && isShowToReload()) {
            loadAd(1, this.mAdRequest);
        }
    }

    public void setNativeAdCustomRender(ATNativeAdCustomRender aTNativeAdCustomRender) {
        this.nativeAdCustomRender = aTNativeAdCustomRender;
    }
}
