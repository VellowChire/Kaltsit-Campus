package com.anythink.splashad.api;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.ViewGroup;
import com.anythink.core.api.ATAdInfo;
import com.anythink.core.api.ATAdMultipleLoadedListener;
import com.anythink.core.api.ATAdRequest;
import com.anythink.core.api.ATAdRevenueListener;
import com.anythink.core.api.ATAdSourceStatusListener;
import com.anythink.core.api.ATAdStatusInfo;
import com.anythink.core.api.ATEventInterface;
import com.anythink.core.api.ATNativeAdCustomRender;
import com.anythink.core.api.ATNetworkConfirmInfo;
import com.anythink.core.api.ATRequestingInfo;
import com.anythink.core.api.ATSDK;
import com.anythink.core.api.ATShowConfig;
import com.anythink.core.api.AdError;
import com.anythink.core.api.ErrorCode;
import com.anythink.core.basead.adx.api.ATAdxBidFloorInfo;
import com.anythink.core.common.C4595g;
import com.anythink.core.common.C5125t;
import com.anythink.core.common.p114a.C4523c;
import com.anythink.core.common.p117d.C4553c;
import com.anythink.core.common.p117d.C4559i;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.C4606ae;
import com.anythink.core.common.p121h.C4655c;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.common.p202v.C5170aa;
import com.anythink.core.common.p202v.C5180ak;
import com.anythink.core.common.p202v.C5189c;
import com.anythink.core.common.p202v.C5201o;
import com.anythink.core.common.p202v.p204b.C5185d;
import com.anythink.core.p215e.C5273l;
import com.anythink.core.p215e.C5275n;
import com.anythink.splashad.p228a.AbstractC5591a;
import com.anythink.splashad.p228a.AbstractC5592b;
import com.anythink.splashad.p228a.C5593c;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class ATSplashAd {
    public static final int DEFAULT_SPLASH_TIMEOUT_TIME = 5000;
    final String TAG;
    public ATAdMultipleLoadedListener adMultipleLoadedListener;
    private ATAdRequest adRequest;
    WeakReference<Activity> mActivityWeakRef;
    C5593c mAdLoadManager;
    ATAdRevenueListener mAdRevenueListener;
    C4553c mAdSourceEventListener;
    Context mContext;
    ATAdSourceStatusListener mDeveloperStatusListener;
    ATEventInterface mDownloadListener;
    int mFetchAdTimeout;
    ATSplashAdListener mListener;
    ATAdMultipleLoadedListener mMultipleLoadedListener;
    private ATNativeAdCustomRender mNativeAdCustomRender;
    String mPlacementId;
    Map<String, Object> mTKExtraMap;

    @Deprecated
    public void onDestory() {
    }

    public ATSplashAd(Context context, String str, ATSplashAdListener aTSplashAdListener) {
        this(context, str, aTSplashAdListener, 0);
    }

    @Deprecated
    public ATSplashAd(Context context, String str, ATSplashAdListener aTSplashAdListener, int i, String str2) {
        this(context, str, aTSplashAdListener, i);
    }

    public ATSplashAd(Context context, String str, ATSplashAdListener aTSplashAdListener, int i) {
        this.TAG = getClass().getSimpleName();
        this.adMultipleLoadedListener = new ATAdMultipleLoadedListener() { // from class: com.anythink.splashad.api.ATSplashAd.1
            @Override // com.anythink.core.api.ATAdMultipleLoadedListener
            public void onAdMultipleLoaded(final ATRequestingInfo aTRequestingInfo) {
                C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.splashad.api.ATSplashAd.1.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        ATAdMultipleLoadedListener aTAdMultipleLoadedListener = ATSplashAd.this.mMultipleLoadedListener;
                        if (aTAdMultipleLoadedListener != null) {
                            aTAdMultipleLoadedListener.onAdMultipleLoaded(aTRequestingInfo);
                        }
                    }
                });
            }
        };
        this.mContext = context.getApplicationContext();
        this.mPlacementId = str;
        this.mListener = aTSplashAdListener;
        this.mFetchAdTimeout = i;
        if (context instanceof Activity) {
            this.mActivityWeakRef = new WeakReference<>((Activity) context);
        }
        this.mAdLoadManager = C5593c.m17207a(context, str);
    }

    public void setAdListener(ATSplashAdListener aTSplashAdListener) {
        this.mListener = aTSplashAdListener;
    }

    public void setAdRevenueListener(ATAdRevenueListener aTAdRevenueListener) {
        this.mAdRevenueListener = aTAdRevenueListener;
    }

    public void setAdMultipleLoadedListener(ATAdMultipleLoadedListener aTAdMultipleLoadedListener) {
        this.mMultipleLoadedListener = aTAdMultipleLoadedListener;
    }

    public static void entryAdScenario(String str, String str2) {
        C4569s.m8182b().m8268a(str, str2, "4", (Map<String, Object>) null);
    }

    public static void entryAdScenario(String str, String str2, Map<String, Object> map) {
        C4569s.m8182b().m8268a(str, str2, "4", map);
    }

    public void setLocalExtra(Map<String, Object> map) {
        if (TextUtils.isEmpty(this.mPlacementId)) {
            Log.e(this.TAG, "You must set unit Id first.");
        } else {
            C5125t.m13864a().m13875a(this.mPlacementId, map);
        }
    }

    public void setTKExtra(Map<String, Object> map) {
        if (this.mTKExtraMap == null) {
            this.mTKExtraMap = new ConcurrentHashMap();
        }
        this.mTKExtraMap.clear();
        this.mTKExtraMap.putAll(map);
    }

    public void loadAd() {
        loadAd((ATAdRequest) null);
    }

    @Deprecated
    public void loadAd(ATAdxBidFloorInfo aTAdxBidFloorInfo) {
        loadAd(aTAdxBidFloorInfo != null ? new ATAdRequest.Builder().setATAdxBidFloorInfo(aTAdxBidFloorInfo).build() : null);
    }

    public void loadAd(ATAdRequest aTAdRequest) {
        loadAd(aTAdRequest, 0);
    }

    private void loadAd(ATAdRequest aTAdRequest, int i) {
        HashMap map;
        if (TextUtils.isEmpty(this.mPlacementId)) {
            ATSplashAdListener aTSplashAdListener = this.mListener;
            if (aTSplashAdListener != null) {
                aTSplashAdListener.onNoAdError(ErrorCode.getErrorCode("9999", "", "placementId maybe is null"));
                return;
            }
            return;
        }
        C5170aa.m14282a(this.mPlacementId, C4559i.s.f11503t, C4559i.s.f11508y, C4559i.s.f11498o, "", true);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.adRequest = aTAdRequest;
        if (this.mTKExtraMap != null) {
            map = new HashMap(this.mTKExtraMap);
        } else {
            map = new HashMap();
        }
        HashMap map2 = map;
        C5593c c5593c = this.mAdLoadManager;
        if (c5593c != null) {
            c5593c.m17221a();
        }
        C5185d.m14395a().m14404a(new RunnableC55982(i, map2, aTAdRequest, jElapsedRealtime));
    }

    /* JADX INFO: renamed from: com.anythink.splashad.api.ATSplashAd$2 */
    public class RunnableC55982 implements Runnable {
        final /* synthetic */ ATAdRequest val$adRequest;
        final /* synthetic */ Map val$finalTkExtraMap;
        final /* synthetic */ int val$loadType;
        final /* synthetic */ long val$startLoadTime;

        public RunnableC55982(int i, Map map, ATAdRequest aTAdRequest, long j) {
            this.val$loadType = i;
            this.val$finalTkExtraMap = map;
            this.val$adRequest = aTAdRequest;
            this.val$startLoadTime = j;
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x0048  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x004c  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0054  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x005b  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0060  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x006f  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x00a2  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            boolean z;
            boolean z2;
            C5593c c5593c;
            int i = ATSplashAd.this.mFetchAdTimeout;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            C5273l c5273lM15749a = C5275n.m15745a(ATSplashAd.this.mContext).m15749a(ATSplashAd.this.mPlacementId);
            if (c5273lM15749a == null) {
                c5273lM15749a = C5275n.m15745a(ATSplashAd.this.mContext).m15761f(ATSplashAd.this.mPlacementId);
            }
            C5273l c5273l = c5273lM15749a;
            int iM15708bp = c5273l != null ? c5273l.m15708bp() : -1;
            if (i > 0) {
                if (iM15708bp > 0) {
                }
                z = true;
                if (i <= 0) {
                }
                WeakReference<Activity> weakReference = ATSplashAd.this.mActivityWeakRef;
                AnonymousClass1 anonymousClass1 = null;
                if (weakReference != null) {
                }
                if (this.val$loadType == 0) {
                }
                AnonymousClass1 anonymousClass12 = anonymousClass1;
                ATSplashAd aTSplashAd = ATSplashAd.this;
                c5593c = aTSplashAd.mAdLoadManager;
                if (c5593c != null) {
                }
            } else if (iM15708bp <= 0) {
                z = false;
                if (i <= 0) {
                    i = 5000;
                    z2 = false;
                } else {
                    z2 = z;
                }
                WeakReference<Activity> weakReference2 = ATSplashAd.this.mActivityWeakRef;
                AnonymousClass1 anonymousClass13 = null;
                Activity activity = weakReference2 != null ? weakReference2.get() : null;
                if (this.val$loadType == 0) {
                    anonymousClass13 = new AnonymousClass1(i);
                    anonymousClass13.startCountDown(i);
                }
                AnonymousClass1 anonymousClass122 = anonymousClass13;
                ATSplashAd aTSplashAd2 = ATSplashAd.this;
                c5593c = aTSplashAd2.mAdLoadManager;
                if (c5593c != null) {
                    if (activity == null) {
                        activity = aTSplashAd2.mContext;
                    }
                    c5593c.m17223a(activity, anonymousClass122, aTSplashAd2.adMultipleLoadedListener, i, z2, this.val$loadType, aTSplashAd2.mAdSourceEventListener, this.val$finalTkExtraMap, this.val$adRequest, this.val$startLoadTime, jElapsedRealtime);
                    ATSplashAd aTSplashAd3 = ATSplashAd.this;
                    C5160f.m14140a(aTSplashAd3.mPlacementId, c5273l, aTSplashAd3.mFetchAdTimeout, iM15708bp, i, this.val$adRequest);
                    return;
                }
                C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.splashad.api.ATSplashAd.2.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        ATSplashAdListener aTSplashAdListener = ATSplashAd.this.mListener;
                        if (aTSplashAdListener != null) {
                            aTSplashAdListener.onNoAdError(ErrorCode.getErrorCode("9999", "", "adLoadManager is null"));
                        }
                    }
                });
                return;
            }
            i = iM15708bp;
            z = true;
            if (i <= 0) {
            }
            WeakReference<Activity> weakReference22 = ATSplashAd.this.mActivityWeakRef;
            AnonymousClass1 anonymousClass132 = null;
            if (weakReference22 != null) {
            }
            if (this.val$loadType == 0) {
            }
            AnonymousClass1 anonymousClass1222 = anonymousClass132;
            ATSplashAd aTSplashAd22 = ATSplashAd.this;
            c5593c = aTSplashAd22.mAdLoadManager;
            if (c5593c != null) {
            }
        }

        /* JADX INFO: renamed from: com.anythink.splashad.api.ATSplashAd$2$1, reason: invalid class name */
        public class AnonymousClass1 extends AbstractC5592b {
            boolean hasCacheWhenTimeout = false;
            final /* synthetic */ int val$finalTimeout;

            public AnonymousClass1(int i) {
                this.val$finalTimeout = i;
            }

            @Override // com.anythink.splashad.p228a.AbstractC5592b
            public void onAdLoaded(String str, final boolean z) {
                C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.splashad.api.ATSplashAd.2.1.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            C4569s.m8182b();
                            C5189c.m14421a();
                            C5189c.m14423a(ATSplashAd.this.getSplashCache());
                        } catch (Throwable unused) {
                        }
                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                        ATSplashAdListener aTSplashAdListener = ATSplashAd.this.mListener;
                        if (aTSplashAdListener != null) {
                            aTSplashAdListener.onAdLoaded(!anonymousClass1.hasCacheWhenTimeout && z);
                        }
                    }
                });
            }

            @Override // com.anythink.splashad.p228a.AbstractC5592b
            public void onNoAdError(String str, final AdError adError) {
                C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.splashad.api.ATSplashAd.2.1.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        ATSplashAdListener aTSplashAdListener = ATSplashAd.this.mListener;
                        if (aTSplashAdListener != null) {
                            aTSplashAdListener.onNoAdError(adError);
                        }
                    }
                });
            }

            @Override // com.anythink.splashad.p228a.AbstractC5592b
            public void onTimeout(final String str) {
                C5593c c5593c = ATSplashAd.this.mAdLoadManager;
                if (c5593c != null) {
                    final C4595g c4595gM17217a = c5593c.m17217a(str);
                    C4523c.a aVarM8721h = c4595gM17217a != null ? c4595gM17217a.m8721h() : null;
                    if (aVarM8721h != null) {
                        aVarM8721h.m7829b();
                    }
                    C4606ae c4606ae = new C4606ae();
                    c4606ae.m8892a(RunnableC55982.this.val$finalTkExtraMap);
                    c4606ae.m8890a(RunnableC55982.this.val$adRequest);
                    ATSplashAd aTSplashAd = ATSplashAd.this;
                    C4655c c4655cM17218a = aTSplashAd.mAdLoadManager.m17218a(aTSplashAd.mContext, c4606ae);
                    if (c4655cM17218a != null) {
                        this.hasCacheWhenTimeout = true;
                        if (c4595gM17217a != null) {
                            if (aVarM8721h != null && aVarM8721h.m7832e() == c4655cM17218a) {
                                c4595gM17217a.m8706a(11, c4655cM17218a.m9869o());
                            } else {
                                c4595gM17217a.m8706a(9, c4655cM17218a.m9869o());
                            }
                            C5160f.m14151a(ATSplashAd.this.mPlacementId, str, c4595gM17217a.m8722i(), "1", c4655cM17218a, this.val$finalTimeout, RunnableC55982.this.val$adRequest);
                            return;
                        }
                    }
                    C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.splashad.api.ATSplashAd.2.1.3
                        @Override // java.lang.Runnable
                        public final void run() {
                            String str2 = ATSplashAd.this.mPlacementId;
                            String str3 = str;
                            C4595g c4595g = c4595gM17217a;
                            C5273l c5273lM8722i = c4595g != null ? c4595g.m8722i() : null;
                            C5160f.m14151a(str2, str3, c5273lM8722i, "2", (C4655c) null, r0.val$finalTimeout, RunnableC55982.this.val$adRequest);
                            ATSplashAdListener aTSplashAdListener = ATSplashAd.this.mListener;
                            if (aTSplashAdListener != null) {
                                aTSplashAdListener.onAdLoadTimeout();
                            }
                        }
                    });
                }
            }
        }
    }

    public boolean isAdReady() {
        ATAdStatusInfo adStatus = getAdStatus();
        if (adStatus == null) {
            return false;
        }
        boolean zIsReady = adStatus.isReady();
        C5170aa.m14285b(this.mPlacementId, C4559i.s.f11503t, C4559i.s.f11479B, String.valueOf(zIsReady), "");
        return zIsReady;
    }

    public ATAdStatusInfo checkAdStatus() {
        ATAdStatusInfo adStatus = getAdStatus();
        if (adStatus == null) {
            return new ATAdStatusInfo(false, false, null);
        }
        C5170aa.m14285b(this.mPlacementId, C4559i.s.f11503t, C4559i.s.f11480C, adStatus.toString(), "");
        return adStatus;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C4655c getSplashCache() {
        C5593c c5593c = this.mAdLoadManager;
        if (c5593c != null) {
            return c5593c.m17219a(this.mTKExtraMap);
        }
        return null;
    }

    private ATAdStatusInfo getAdStatus() {
        if (C4569s.m8182b().m8317g() == null || TextUtils.isEmpty(C4569s.m8182b().m8334p()) || TextUtils.isEmpty(C4569s.m8182b().m8337q())) {
            Log.e(this.TAG, "SDK init error!");
            return null;
        }
        C5593c c5593c = this.mAdLoadManager;
        if (c5593c == null) {
            Log.e(this.TAG, "PlacementId is empty!");
            return new ATAdStatusInfo(false, false, null);
        }
        return c5593c.m17216a(this.mContext, this.mTKExtraMap);
    }

    public List<ATAdInfo> checkValidAdCaches() {
        C5593c c5593c = this.mAdLoadManager;
        if (c5593c != null) {
            return c5593c.m17220a(this.mContext);
        }
        return null;
    }

    public void show(Activity activity, ViewGroup viewGroup) {
        show(activity, viewGroup, "");
    }

    @Deprecated
    public void show(Activity activity, ViewGroup viewGroup, String str) {
        show(activity, viewGroup, (ATSplashSkipInfo) null, C5201o.m14638e(str));
    }

    public void show(Activity activity, ViewGroup viewGroup, ATSplashSkipInfo aTSplashSkipInfo) {
        show(activity, viewGroup, aTSplashSkipInfo, (ATShowConfig) null);
    }

    @Deprecated
    public void show(Activity activity, ViewGroup viewGroup, ATSplashSkipInfo aTSplashSkipInfo, String str) {
        show(activity, viewGroup, aTSplashSkipInfo, C5201o.m14638e(str));
    }

    public void show(Activity activity, ViewGroup viewGroup, ATSplashSkipInfo aTSplashSkipInfo, ATShowConfig aTShowConfig) {
        C5170aa.m14285b(this.mPlacementId, C4559i.s.f11503t, C4559i.s.f11478A, C4559i.s.f11498o, "");
        if (C4569s.m8182b().m8317g() == null || TextUtils.isEmpty(C4569s.m8182b().m8334p()) || TextUtils.isEmpty(C4569s.m8182b().m8337q())) {
            Log.e(this.TAG, "SDK init error!");
            return;
        }
        if (activity == null) {
            Log.e(this.TAG, "Splash Activity is null.");
        }
        if (viewGroup == null) {
            Log.e(this.TAG, "Splash Container is null.");
            return;
        }
        if (ATSDK.isNetworkLogDebug()) {
            C5180ak.m14363a(viewGroup);
        }
        AbstractC5591a abstractC5591a = new AbstractC5591a() { // from class: com.anythink.splashad.api.ATSplashAd.3
            @Override // com.anythink.splashad.p228a.AbstractC5591a
            public void onDeeplinkCallback(final ATAdInfo aTAdInfo, final boolean z) {
                C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.splashad.api.ATSplashAd.3.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        ATSplashAdListener aTSplashAdListener = ATSplashAd.this.mListener;
                        if (aTSplashAdListener == null || !(aTSplashAdListener instanceof ATSplashExListener)) {
                            return;
                        }
                        ((ATSplashExListener) aTSplashAdListener).onDeeplinkCallback(aTAdInfo, z);
                    }
                });
            }

            @Override // com.anythink.splashad.p228a.AbstractC5591a
            public void onDownloadConfirm(final Context context, final ATAdInfo aTAdInfo, final ATNetworkConfirmInfo aTNetworkConfirmInfo) {
                C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.splashad.api.ATSplashAd.3.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        ATSplashAd aTSplashAd = ATSplashAd.this;
                        ATSplashAdListener aTSplashAdListener = aTSplashAd.mListener;
                        if (aTSplashAdListener == null || !(aTSplashAdListener instanceof ATSplashExListener)) {
                            return;
                        }
                        ATSplashExListener aTSplashExListener = (ATSplashExListener) aTSplashAdListener;
                        Context context2 = context;
                        if (context2 == null) {
                            context2 = aTSplashAd.mContext;
                        }
                        aTSplashExListener.onDownloadConfirm(context2, aTAdInfo, aTNetworkConfirmInfo);
                    }
                });
            }

            @Override // com.anythink.splashad.p228a.AbstractC5591a
            public void onAdShow(final ATAdInfo aTAdInfo) {
                C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.splashad.api.ATSplashAd.3.3
                    @Override // java.lang.Runnable
                    public final void run() {
                        ATAdRevenueListener aTAdRevenueListener = ATSplashAd.this.mAdRevenueListener;
                        if (aTAdRevenueListener != null) {
                            aTAdRevenueListener.onAdRevenuePaid(aTAdInfo);
                        }
                        ATSplashAdListener aTSplashAdListener = ATSplashAd.this.mListener;
                        if (aTSplashAdListener != null) {
                            aTSplashAdListener.onAdShow(aTAdInfo);
                        }
                    }
                });
            }

            @Override // com.anythink.splashad.p228a.AbstractC5591a
            public void onAdClick(final ATAdInfo aTAdInfo) {
                C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.splashad.api.ATSplashAd.3.4
                    @Override // java.lang.Runnable
                    public final void run() {
                        ATSplashAdListener aTSplashAdListener = ATSplashAd.this.mListener;
                        if (aTSplashAdListener != null) {
                            aTSplashAdListener.onAdClick(aTAdInfo);
                        }
                    }
                });
            }

            @Override // com.anythink.splashad.p228a.AbstractC5591a
            public void onAdDismiss(final ATAdInfo aTAdInfo, final ATSplashAdExtraInfo aTSplashAdExtraInfo) {
                C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.splashad.api.ATSplashAd.3.5
                    @Override // java.lang.Runnable
                    public final void run() {
                        ATSplashAdListener aTSplashAdListener = ATSplashAd.this.mListener;
                        if (aTSplashAdListener != null) {
                            aTSplashAdListener.onAdDismiss(aTAdInfo, aTSplashAdExtraInfo);
                        }
                    }
                });
            }
        };
        C5593c c5593c = this.mAdLoadManager;
        if (c5593c != null) {
            c5593c.m17222a(activity, viewGroup, abstractC5591a, this.mDownloadListener, aTSplashSkipInfo, aTShowConfig, this.mTKExtraMap, this.mNativeAdCustomRender);
        }
    }

    public void setAdDownloadListener(ATEventInterface aTEventInterface) {
        this.mDownloadListener = aTEventInterface;
    }

    public void setAdSourceStatusListener(ATAdSourceStatusListener aTAdSourceStatusListener) {
        if (this.mAdSourceEventListener == null) {
            this.mAdSourceEventListener = new C4553c();
        }
        this.mDeveloperStatusListener = aTAdSourceStatusListener;
        this.mAdSourceEventListener.setAdSourceStatusListener(aTAdSourceStatusListener);
    }

    public void setNativeAdCustomRender(ATNativeAdCustomRender aTNativeAdCustomRender) {
        this.mNativeAdCustomRender = aTNativeAdCustomRender;
    }
}
