package com.anythink.nativead.api;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATAdInfo;
import com.anythink.core.api.ATAdRevenueListener;
import com.anythink.core.api.ATCustomVideo;
import com.anythink.core.api.ATEventInterface;
import com.anythink.core.api.ATNativeAdInfo;
import com.anythink.core.api.ATNetworkConfirmInfo;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.common.C4520a;
import com.anythink.core.common.C4575f;
import com.anythink.core.common.C5125t;
import com.anythink.core.common.inner.mixad.p129b.C4712e;
import com.anythink.core.common.inner.mixad.p130c.C4717b;
import com.anythink.core.common.p117d.C4559i;
import com.anythink.core.common.p117d.C4561k;
import com.anythink.core.common.p117d.C4568r;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p117d.InterfaceC4564n;
import com.anythink.core.common.p121h.C4655c;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p145l.p149c.p150a.InterfaceC4831d;
import com.anythink.core.common.p145l.p151d.C4834a;
import com.anythink.core.common.p145l.p151d.C4835b;
import com.anythink.core.common.p145l.p152e.AbstractC4836a;
import com.anythink.core.common.p145l.p152e.p153a.InterfaceC4840d;
import com.anythink.core.common.p145l.p156g.C4848d;
import com.anythink.core.common.p191u.C5159e;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.common.p191u.C5161g;
import com.anythink.core.common.p202v.C5170aa;
import com.anythink.core.common.p202v.C5177ah;
import com.anythink.core.common.p202v.C5189c;
import com.anythink.core.common.p202v.C5201o;
import com.anythink.core.common.p202v.C5202p;
import com.anythink.core.common.p202v.p204b.C5185d;
import com.anythink.nativead.p220a.C5299b;
import com.anythink.nativead.unitgroup.AbstractC5318a;
import com.anythink.nativead.unitgroup.api.CustomNativeAd;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class NativeAd {
    private boolean hasSetShowTkDetail;
    private View innerChildView;
    private C4655c mAdCacheInfo;
    protected AbstractC5318a mBaseNativeAd;
    DownloadConfirmListener mConfirmListener;
    private Context mContext;
    private ATNativeDislikeListener mDislikeListener;
    ATEventInterface mEventInterface;
    private boolean mIsDestroyed;
    private int mNativeAdHeight;
    private int mNativeAdWidth;
    private ATNativeEventListener mNativeEventListener;
    ATNativeAdView mNativeView;
    private String mPlacementId;
    private boolean mRecordedImpression;
    private boolean mRecordedShow;
    private ATAdRevenueListener mRevenueListener;
    ATNativeMaterial nativeMaterial;
    private ATNativeAdInfo.AdPrepareInfo thirdPartyAdPrepareInfo;
    private final String TAG = getClass().getSimpleName();
    private boolean hasCallPrepareApi = false;
    private boolean hasCallPrepareRenderApi = false;
    private boolean hasReportRenderTypeAgent = false;
    View.OnClickListener mDefaultCloseViewListener = new View.OnClickListener() { // from class: com.anythink.nativead.api.NativeAd.11
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            AbstractC5318a abstractC5318a = NativeAd.this.mBaseNativeAd;
            if (abstractC5318a != null) {
                abstractC5318a.notifyAdDislikeClick();
            }
        }
    };
    boolean isManualImpressionTrack = false;

    public interface DownloadConfirmListener {
        void onDownloadConfirm(Context context, ATAdInfo aTAdInfo, View view, ATNetworkConfirmInfo aTNetworkConfirmInfo);
    }

    public interface ImpressionEventListener {
        void onImpression();
    }

    public NativeAd(Context context, String str, C4655c c4655c) {
        this.mNativeAdWidth = 0;
        this.mNativeAdHeight = 0;
        this.mContext = context.getApplicationContext();
        this.mPlacementId = str;
        this.mAdCacheInfo = c4655c;
        AbstractC5318a abstractC5318a = (AbstractC5318a) c4655c.m9860f();
        this.mBaseNativeAd = abstractC5318a;
        abstractC5318a.setNativeEventListener(new InterfaceC4564n() { // from class: com.anythink.nativead.api.NativeAd.1
            @Override // com.anythink.core.common.p117d.InterfaceC4564n
            public final void onAdDislikeButtonClick() {
                NativeAd nativeAd = NativeAd.this;
                nativeAd.handleAdDislikeButtonClick(nativeAd.mNativeView);
            }

            @Override // com.anythink.core.common.p117d.InterfaceC4564n
            public final void onDeeplinkCallback(boolean z) {
                NativeAd nativeAd = NativeAd.this;
                nativeAd.handleDeeplinkCallback(nativeAd.mNativeView, z);
            }

            @Override // com.anythink.core.common.p117d.InterfaceC4564n
            public final void onDownloadConfirmCallback(Context context2, View view, ATNetworkConfirmInfo aTNetworkConfirmInfo) {
                NativeAd.this.handleDownloadConfirm(context2, view, aTNetworkConfirmInfo);
            }

            @Override // com.anythink.core.common.p117d.InterfaceC4564n
            public final void onAdImpressed() {
                NativeAd nativeAd = NativeAd.this;
                nativeAd.handleImpression(nativeAd.mNativeView);
            }

            @Override // com.anythink.core.common.p117d.InterfaceC4564n
            public final void onAdClicked(View view) {
                NativeAd nativeAd = NativeAd.this;
                nativeAd.handleClick(nativeAd.mNativeView, view);
            }

            @Override // com.anythink.core.common.p117d.InterfaceC4564n
            public final void onAdVideoStart() {
                NativeAd nativeAd = NativeAd.this;
                nativeAd.handleVideoStart(nativeAd.mNativeView);
            }

            @Override // com.anythink.core.common.p117d.InterfaceC4564n
            public final void onAdVideoEnd() {
                NativeAd nativeAd = NativeAd.this;
                nativeAd.handleVideoEnd(nativeAd.mNativeView);
            }

            @Override // com.anythink.core.common.p117d.InterfaceC4564n
            public final void onAdVideoProgress(int i) {
                NativeAd nativeAd = NativeAd.this;
                nativeAd.handleVideoProgress(nativeAd.mNativeView, i);
            }
        });
        AbstractC5318a abstractC5318a2 = this.mBaseNativeAd;
        if (abstractC5318a2 instanceof CustomNativeAd) {
            this.nativeMaterial = new C5299b((CustomNativeAd) abstractC5318a2, isSupportRenderToInnerTemplate());
        }
        C4655c c4655c2 = this.mAdCacheInfo;
        if (c4655c2 == null || c4655c2.m9863i() == null || this.mAdCacheInfo.m9863i().m10287j() == null) {
            return;
        }
        Map<String, Object> mapM10287j = this.mAdCacheInfo.m9863i().m10287j();
        this.mNativeAdWidth = ((Integer) C5202p.m14643a(mapM10287j, ATAdConst.KEY.AD_WIDTH, 0)).intValue();
        this.mNativeAdHeight = ((Integer) C5202p.m14643a(mapM10287j, ATAdConst.KEY.AD_HEIGHT, 0)).intValue();
    }

    public ATNativeMaterial getAdMaterial() {
        return this.nativeMaterial;
    }

    public synchronized void renderAdContainer(final ATNativeAdView aTNativeAdView, final View view) {
        C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.nativead.api.NativeAd.7
            @Override // java.lang.Runnable
            public final void run() {
                NativeAd.this.renderAdOnUiThread(aTNativeAdView, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void renderAdOnUiThread(ATNativeAdView aTNativeAdView, View view) {
        C4835b serverExtraInfo;
        C4712e c4712e;
        try {
            if (this.mIsDestroyed) {
                return;
            }
            if (aTNativeAdView != null) {
                aTNativeAdView.clear();
            }
            if (aTNativeAdView == null) {
                Log.e("anythink", "renderAdContainer: ATNativeAdView cannot be null for template-rendering ads!");
                return;
            }
            View adMediaView = null;
            if (isNativeExpressByNativeAd()) {
                AbstractC5318a abstractC5318a = this.mBaseNativeAd;
                if (abstractC5318a != null && (adMediaView = abstractC5318a.getAdMediaView(aTNativeAdView, Integer.valueOf(aTNativeAdView.getWidth()))) == null) {
                    Log.e("anythink", "renderAdContainer: getAdMediaView() cannot be null for template-rendering ads!");
                    return;
                }
            } else {
                if (isSupportRenderToInnerTemplate(view != null) && (view = this.innerChildView) == null) {
                    C4834a c4834aM11485a = new C4834a.a().m11478a(aTNativeAdView.getContext()).m11481a(this.mBaseNativeAd.getDetail()).m11483a(new AbstractC4836a() { // from class: com.anythink.nativead.api.NativeAd.8
                        @Override // com.anythink.core.common.p145l.p152e.AbstractC4836a, com.anythink.core.common.p145l.p152e.p153a.InterfaceC4838b
                        public final void onAdDislikeButtonClick() {
                            super.onAdDislikeButtonClick();
                            NativeAd nativeAd = NativeAd.this;
                            nativeAd.handleAdDislikeButtonClick(nativeAd.mNativeView);
                        }
                    }).m11480a(new C4848d(this.mBaseNativeAd, this.mAdCacheInfo.m9859e().getServerExtraInfo().m11492a())).m11477a(this.mNativeAdWidth).m11486b(this.mNativeAdHeight).m11485a();
                    ATBaseAdAdapter aTBaseAdAdapterM9859e = this.mAdCacheInfo.m9859e();
                    if (aTBaseAdAdapterM9859e == null || (serverExtraInfo = aTBaseAdAdapterM9859e.getServerExtraInfo()) == null) {
                        c4712e = null;
                    } else {
                        c4834aM11485a.m11466a(serverExtraInfo);
                        c4712e = serverExtraInfo.m11503j() ? new C4712e() : null;
                        if (c4712e != null) {
                            c4712e.mo10930a(new C4717b(c4834aM11485a));
                        }
                    }
                    if (c4712e instanceof InterfaceC4831d) {
                        view = c4712e.mo10938a();
                        this.thirdPartyAdPrepareInfo = c4712e.mo10939b();
                        this.innerChildView = view;
                    } else {
                        view = null;
                    }
                }
                if (view == null) {
                    Log.e("anythink", "renderAdContainer: selfRenderView cannot be null for self-rendering ads!");
                    checkToReportRenderErrorAgent(true);
                    return;
                }
                adMediaView = view;
            }
            this.hasCallPrepareRenderApi = true;
            this.mNativeView = aTNativeAdView;
            aTNativeAdView.attachNativeAd(this);
            if (adMediaView != null) {
                adMediaView.setVisibility(0);
                renderViewToWindow(adMediaView);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public int getAdInteractionType() {
        AbstractC5318a abstractC5318a = this.mBaseNativeAd;
        if (abstractC5318a == null || !(abstractC5318a instanceof CustomNativeAd)) {
            return 0;
        }
        return ((CustomNativeAd) abstractC5318a).getNativeAdInteractionType();
    }

    private void renderViewToWindow(View view) {
        C5170aa.m14285b(this.mPlacementId, C4559i.s.f11502s, C4559i.s.f11478A, C4559i.s.f11498o, "");
        ViewGroup customAdContainer = this.mBaseNativeAd.getCustomAdContainer();
        int iHashCode = hashCode();
        if (view.getParent() != null) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        if (customAdContainer != null) {
            if (customAdContainer.getParent() != null) {
                ((ViewGroup) customAdContainer.getParent()).removeView(customAdContainer);
            }
            customAdContainer.addView(view);
        }
        if (customAdContainer != null) {
            view = customAdContainer;
        }
        this.mNativeView.renderView(iHashCode, view, new ImpressionEventListener() { // from class: com.anythink.nativead.api.NativeAd.9
            @Override // com.anythink.nativead.api.NativeAd.ImpressionEventListener
            public final void onImpression() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                AbstractC5318a abstractC5318a = NativeAd.this.mBaseNativeAd;
                C4672n detail = abstractC5318a != null ? abstractC5318a.getDetail() : null;
                if (detail != null && TextUtils.isEmpty(detail.m10357z())) {
                    detail.m10311n(C5201o.m14609a(detail.m9533aP(), detail.m10150M(), jCurrentTimeMillis));
                }
                AbstractC5318a abstractC5318a2 = NativeAd.this.mBaseNativeAd;
                if (abstractC5318a2 instanceof CustomNativeAd) {
                    ((CustomNativeAd) abstractC5318a2).setShowId(detail.m10357z());
                }
                NativeAd nativeAd = NativeAd.this;
                nativeAd.recordShow(nativeAd.mNativeView);
            }
        });
    }

    public synchronized void prepare(final ATNativeAdView aTNativeAdView, final ATNativePrepareInfo aTNativePrepareInfo) {
        C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.nativead.api.NativeAd.10
            @Override // java.lang.Runnable
            public final void run() {
                NativeAd.this.prepareOnUiThread(aTNativeAdView, aTNativePrepareInfo);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void prepareOnUiThread(ATNativeAdView aTNativeAdView, ATNativePrepareInfo aTNativePrepareInfo) {
        try {
            if (this.mIsDestroyed) {
                return;
            }
            this.hasCallPrepareApi = true;
            if (aTNativeAdView != null) {
                ATNativeAdInfo.AdPrepareInfo adPrepareInfo = this.thirdPartyAdPrepareInfo;
                if (adPrepareInfo != null) {
                    AbstractC5318a abstractC5318a = this.mBaseNativeAd;
                    if (abstractC5318a instanceof CustomNativeAd) {
                        aTNativePrepareInfo = ((CustomNativeAd) abstractC5318a).castToATNativePrepareInfo(adPrepareInfo);
                    }
                }
                if (aTNativePrepareInfo == null) {
                    aTNativePrepareInfo = new ATNativePrepareInfo();
                }
                this.mBaseNativeAd.setNativePrepareInfo(aTNativePrepareInfo);
                this.mBaseNativeAd.prepare(aTNativeAdView, aTNativePrepareInfo);
                bindListener();
                if (!this.mBaseNativeAd.isNativeExpress()) {
                    checkBindView(aTNativePrepareInfo);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private void checkBindView(ATNativePrepareInfo aTNativePrepareInfo) {
        if (aTNativePrepareInfo == null) {
            return;
        }
        if (aTNativePrepareInfo.getTitleView() == null) {
            printNotSetViewLog("titleView");
        }
        if (aTNativePrepareInfo.getCtaView() == null) {
            printNotSetViewLog("ctaView");
        }
        if (aTNativePrepareInfo.getDescView() == null) {
            printNotSetViewLog("descView");
        }
        if (aTNativePrepareInfo.getIconView() == null) {
            printNotSetViewLog("iconView");
        }
        if (aTNativePrepareInfo.getMainImageView() == null) {
            printNotSetViewLog("mainImageView");
        }
    }

    private void printNotSetViewLog(String str) {
        Log.w(this.TAG, "The " + str + " is not set, it may cause the ad to not be clicked normally.");
    }

    private void bindListener() {
        ATNativePrepareInfo nativePrepareInfo;
        View closeView;
        AbstractC5318a abstractC5318a = this.mBaseNativeAd;
        if (abstractC5318a instanceof CustomNativeAd) {
            CustomNativeAd customNativeAd = (CustomNativeAd) abstractC5318a;
            if (customNativeAd.checkHasCloseViewListener() || (nativePrepareInfo = customNativeAd.getNativePrepareInfo()) == null || (closeView = nativePrepareInfo.getCloseView()) == null) {
                return;
            }
            closeView.setOnClickListener(this.mDefaultCloseViewListener);
        }
    }

    public void setNativeEventListener(ATNativeEventListener aTNativeEventListener) {
        if (this.mIsDestroyed) {
            return;
        }
        this.mNativeEventListener = aTNativeEventListener;
    }

    public void setAdRevenueListener(ATAdRevenueListener aTAdRevenueListener) {
        this.mRevenueListener = aTAdRevenueListener;
    }

    public void setDislikeCallbackListener(ATNativeDislikeListener aTNativeDislikeListener) {
        if (this.mIsDestroyed) {
            return;
        }
        this.mDislikeListener = aTNativeDislikeListener;
    }

    public void setDownloadConfirmListener(DownloadConfirmListener downloadConfirmListener) {
        if (downloadConfirmListener != null) {
            AbstractC5318a abstractC5318a = this.mBaseNativeAd;
            if (abstractC5318a instanceof CustomNativeAd) {
                ((CustomNativeAd) abstractC5318a).registerDownloadConfirmListener();
            }
        } else {
            AbstractC5318a abstractC5318a2 = this.mBaseNativeAd;
            if (abstractC5318a2 instanceof CustomNativeAd) {
                ((CustomNativeAd) abstractC5318a2).unregeisterDownloadConfirmListener();
            }
        }
        this.mConfirmListener = downloadConfirmListener;
    }

    public synchronized void clear(ATNativeAdView aTNativeAdView) {
        if (this.mIsDestroyed) {
            return;
        }
        try {
            AbstractC5318a abstractC5318a = this.mBaseNativeAd;
            if (abstractC5318a != null) {
                abstractC5318a.clear(this.mNativeView);
            }
        } catch (Throwable unused) {
        }
        ATNativeAdView aTNativeAdView2 = this.mNativeView;
        if (aTNativeAdView2 != null) {
            aTNativeAdView2.clearImpressionListener(hashCode());
            this.mNativeView = null;
        }
    }

    public synchronized void destory() {
        try {
            if (this.mIsDestroyed) {
                return;
            }
            checkToReportRenderErrorAgent(false);
            clear(this.mNativeView);
            this.mIsDestroyed = true;
            this.mNativeEventListener = null;
            this.mDislikeListener = null;
            this.mDefaultCloseViewListener = null;
            this.mNativeView = null;
            KeyEvent.Callback callback = this.innerChildView;
            if (callback != null) {
                if (callback instanceof InterfaceC4840d) {
                    ((InterfaceC4840d) callback).destroyNativeAd();
                }
                this.innerChildView = null;
            }
            this.thirdPartyAdPrepareInfo = null;
            AbstractC5318a abstractC5318a = this.mBaseNativeAd;
            if (abstractC5318a != null) {
                C5189c.m14421a().m14427b().m14001d(abstractC5318a.getDetail());
            }
            AbstractC5318a abstractC5318a2 = this.mBaseNativeAd;
            if (abstractC5318a2 != null) {
                abstractC5318a2.setNativePrepareInfo(null);
                this.mBaseNativeAd.destroy();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private void checkToReportRenderErrorAgent(boolean z) {
        C4672n detail;
        String str;
        try {
            if (this.mRecordedShow && this.mRecordedImpression) {
                return;
            }
            if (this.hasReportRenderTypeAgent) {
                return;
            }
            this.hasReportRenderTypeAgent = true;
            AbstractC5318a abstractC5318a = this.mBaseNativeAd;
            if (abstractC5318a == null || (detail = abstractC5318a.getDetail()) == null || detail.m10173Y() != 66) {
                return;
            }
            String str2 = "2";
            String str3 = this.hasCallPrepareRenderApi ? "1" : "2";
            String str4 = this.hasCallPrepareApi ? "1" : "2";
            if (!this.mRecordedShow && !this.mRecordedImpression) {
                str2 = "1";
            } else if (this.mRecordedImpression) {
                str2 = "";
            }
            if (z) {
                str2 = "3";
                str = "0";
                str4 = str;
            } else {
                str = str3;
            }
            Map<String, Object> networkInfoMap = this.mBaseNativeAd.getNetworkInfoMap();
            Object obj = networkInfoMap.get("dsp_id");
            Object obj2 = networkInfoMap.get("offer_id");
            C5160f.m14092a(detail, str2, str, str4, obj != null ? obj.toString() : "", obj2 != null ? obj2.toString() : "");
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void finalize() throws Throwable {
        checkToReportRenderErrorAgent(false);
        super.finalize();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void fillShowTrackingInfo(C4672n c4672n) {
        if (!this.hasSetShowTkDetail) {
            this.hasSetShowTkDetail = true;
            if (c4672n != null) {
                C5177ah.m14332a(this.mContext, c4672n);
            }
        }
    }

    public synchronized void recordShow(ATNativeAdView aTNativeAdView) {
        C4575f c4575fM13867a;
        try {
            if (!this.mRecordedShow) {
                final C4672n detail = this.mBaseNativeAd.getDetail();
                this.mRecordedShow = true;
                if (this.mAdCacheInfo != null && (c4575fM13867a = C5125t.m13864a().m13867a(this.mPlacementId, "0")) != null) {
                    c4575fM13867a.m8441a(this.mAdCacheInfo);
                }
                C5185d.m14395a().m14404a(new Runnable() { // from class: com.anythink.nativead.api.NativeAd.12
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (NativeAd.this.mIsDestroyed || NativeAd.this.mAdCacheInfo == null) {
                            return;
                        }
                        NativeAd.this.fillShowTrackingInfo(detail);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        try {
                            jCurrentTimeMillis = Long.parseLong(detail.m10357z().split("_")[r2.length - 1]);
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                        AbstractC5318a abstractC5318a = NativeAd.this.mBaseNativeAd;
                        if (abstractC5318a != null && (abstractC5318a instanceof CustomNativeAd)) {
                            ((CustomNativeAd) abstractC5318a).setShowId(detail.m10357z());
                        }
                        C4520a.m7776a().m7798a(NativeAd.this.mContext.getApplicationContext(), NativeAd.this.mAdCacheInfo);
                        C5159e.m14054a(NativeAd.this.mContext);
                        C5159e.m14057a(13, detail, NativeAd.this.mAdCacheInfo.m9859e().getUnitGroupInfo(), jCurrentTimeMillis);
                    }
                });
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void setManualImpressionTrack(boolean z) {
        this.isManualImpressionTrack = z;
    }

    public void manualImpressionTrack() {
        if (this.mIsDestroyed) {
            Log.e(this.TAG, "NativeAd had been destroyed.");
            return;
        }
        if (!this.isManualImpressionTrack) {
            if (C4569s.m8182b().m8231H()) {
                Log.e(this.TAG, "Must call \"setManualImpressionTrack(true);\" first.");
                return;
            }
            return;
        }
        ATNativeAdView aTNativeAdView = this.mNativeView;
        C4655c c4655c = this.mAdCacheInfo;
        ATBaseAdAdapter aTBaseAdAdapterM9859e = c4655c != null ? c4655c.m9859e() : null;
        if (aTBaseAdAdapterM9859e != null && aTBaseAdAdapterM9859e.supportImpressionCallback()) {
            if (C4569s.m8182b().m8231H()) {
                Log.e(this.TAG, "This NativeAd don't support tracking impressions manually.");
                return;
            }
            return;
        }
        if (aTNativeAdView == null) {
            if (C4569s.m8182b().m8231H()) {
                Log.e(this.TAG, "NativeAd don't call render.");
                return;
            }
            return;
        }
        if (!aTNativeAdView.isShown()) {
            if (C4569s.m8182b().m8231H()) {
                Log.e(this.TAG, "ATNativeAdView isn't visible.");
            }
        } else if (!aTNativeAdView.isAttachedToWindow()) {
            if (C4569s.m8182b().m8231H()) {
                Log.e(this.TAG, "ATNativeAdView don't attach window.");
            }
        } else {
            if (C4569s.m8182b().m8231H()) {
                Log.i(this.TAG, "try to track impression manually.");
            }
            AbstractC5318a abstractC5318a = this.mBaseNativeAd;
            if (abstractC5318a instanceof CustomNativeAd) {
                ((CustomNativeAd) abstractC5318a).impressionTrack(aTNativeAdView);
            }
        }
    }

    public synchronized void handleImpression(final ATNativeAdView aTNativeAdView) {
        try {
            if (!this.mRecordedImpression && !this.mIsDestroyed) {
                this.mRecordedImpression = true;
                if (this.mAdCacheInfo != null && this.mBaseNativeAd != null) {
                    C5189c.m14421a().m14425a(this.mAdCacheInfo.m9859e(), this.mBaseNativeAd.getDetail(), isNativeExpressByNativeAd());
                }
                C5185d.m14395a().m14404a(new Runnable() { // from class: com.anythink.nativead.api.NativeAd.13
                    @Override // java.lang.Runnable
                    public void run() {
                        if (NativeAd.this.mIsDestroyed) {
                            return;
                        }
                        try {
                            AbstractC5318a abstractC5318a = NativeAd.this.mBaseNativeAd;
                            if (abstractC5318a != null) {
                                C4672n detail = abstractC5318a.getDetail();
                                detail.m10193a(NativeAd.this.mBaseNativeAd.getNetworkInfoMap());
                                C5170aa.m14274a(detail, C4559i.s.f11486c, C4559i.s.f11496m, "");
                                NativeAd.this.fillShowTrackingInfo(detail);
                                NativeAd.this.fillRenderAreaToTrackingInfo(detail, aTNativeAdView);
                                C5177ah.m14344b(detail, NativeAd.this.mAdCacheInfo.m9859e());
                                C5159e.m14054a(NativeAd.this.mContext.getApplicationContext());
                                C5159e.m14056a(4, detail, NativeAd.this.mAdCacheInfo.m9859e().getUnitGroupInfo());
                                NativeAd nativeAd = NativeAd.this;
                                final C4561k c4561kM8128a = C4561k.m8128a(nativeAd.mBaseNativeAd, nativeAd.mAdCacheInfo.m9859e());
                                if (c4561kM8128a.getNetworkFirmId() == -1) {
                                    C5161g.m14186a("Native", NativeAd.this.mAdCacheInfo.m9859e(), NativeAd.this.mBaseNativeAd);
                                }
                                C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.nativead.api.NativeAd.13.1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        if (NativeAd.this.mRevenueListener != null) {
                                            NativeAd.this.mRevenueListener.onAdRevenuePaid(c4561kM8128a);
                                        }
                                        if (NativeAd.this.mNativeEventListener != null) {
                                            NativeAd.this.mNativeEventListener.onAdImpressed(aTNativeAdView, c4561kM8128a);
                                        }
                                    }
                                });
                            }
                        } catch (Exception unused) {
                            Log.e("NativeAd", "BaseNativeAd has been destotyed.");
                        }
                    }
                });
            }
        } finally {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fillRenderAreaToTrackingInfo(C4672n c4672n, ATNativeAdView aTNativeAdView) {
        if (c4672n == null || aTNativeAdView == null || c4672n.m10173Y() != 66) {
            return;
        }
        c4672n.m10180a(aTNativeAdView.getWidth(), aTNativeAdView.getHeight());
    }

    public synchronized void handleDeeplinkCallback(final ATNativeAdView aTNativeAdView, final boolean z) {
        if (this.mIsDestroyed) {
            return;
        }
        C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.nativead.api.NativeAd.14
            @Override // java.lang.Runnable
            public final void run() {
                if (NativeAd.this.mNativeEventListener == null || !(NativeAd.this.mNativeEventListener instanceof ATNativeEventExListener)) {
                    return;
                }
                ATNativeEventExListener aTNativeEventExListener = (ATNativeEventExListener) NativeAd.this.mNativeEventListener;
                ATNativeAdView aTNativeAdView2 = aTNativeAdView;
                NativeAd nativeAd = NativeAd.this;
                aTNativeEventExListener.onDeeplinkCallback(aTNativeAdView2, C4561k.m8128a(nativeAd.mBaseNativeAd, nativeAd.mAdCacheInfo.m9859e()), z);
            }
        });
    }

    public synchronized void handleClick(final ATNativeAdView aTNativeAdView, View view) {
        try {
            if (this.mIsDestroyed) {
                return;
            }
            AbstractC5318a abstractC5318a = this.mBaseNativeAd;
            if (abstractC5318a != null) {
                C4672n detail = abstractC5318a.getDetail();
                if (detail.m10173Y() == 66) {
                    try {
                        Object object = this.mBaseNativeAd.getObject();
                        if (object instanceof Map) {
                            C5177ah.m14340a(detail, (Map<String, Object>) object);
                        }
                    } catch (Throwable unused) {
                    }
                }
                C5159e.m14054a(this.mContext.getApplicationContext());
                C5159e.m14055a(6, detail);
                if (detail.m10195aA()) {
                    return;
                } else {
                    C5170aa.m14274a(detail, C4559i.s.f11487d, C4559i.s.f11496m, "");
                }
            }
            if (this.mAdCacheInfo != null && this.mBaseNativeAd != null) {
                C5189c.m14421a().m14429b(this.mAdCacheInfo.m9859e(), this.mBaseNativeAd.getDetail(), isNativeExpressByNativeAd());
            }
            C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.nativead.api.NativeAd.2
                @Override // java.lang.Runnable
                public final void run() {
                    if (NativeAd.this.mNativeEventListener != null) {
                        ATNativeEventListener aTNativeEventListener = NativeAd.this.mNativeEventListener;
                        ATNativeAdView aTNativeAdView2 = aTNativeAdView;
                        NativeAd nativeAd = NativeAd.this;
                        aTNativeEventListener.onAdClicked(aTNativeAdView2, C4561k.m8128a(nativeAd.mBaseNativeAd, nativeAd.mAdCacheInfo.m9859e()));
                    }
                }
            });
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void handleVideoStart(final ATNativeAdView aTNativeAdView) {
        try {
            if (this.mIsDestroyed) {
                return;
            }
            AbstractC5318a abstractC5318a = this.mBaseNativeAd;
            if (abstractC5318a != null) {
                C4672n detail = abstractC5318a.getDetail();
                detail.f13472w = 0;
                C5159e.m14054a(this.mContext.getApplicationContext());
                C5159e.m14055a(8, detail);
            }
            C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.nativead.api.NativeAd.3
                @Override // java.lang.Runnable
                public final void run() {
                    if (NativeAd.this.mNativeEventListener != null) {
                        NativeAd.this.mNativeEventListener.onAdVideoStart(aTNativeAdView);
                    }
                }
            });
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void handleAdDislikeButtonClick(final ATNativeAdView aTNativeAdView) {
        if (this.mIsDestroyed) {
            return;
        }
        C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.nativead.api.NativeAd.4
            @Override // java.lang.Runnable
            public final void run() {
                if (NativeAd.this.mDislikeListener != null) {
                    ATNativeDislikeListener aTNativeDislikeListener = NativeAd.this.mDislikeListener;
                    ATNativeAdView aTNativeAdView2 = aTNativeAdView;
                    NativeAd nativeAd = NativeAd.this;
                    aTNativeDislikeListener.onAdCloseButtonClick(aTNativeAdView2, C4561k.m8128a(nativeAd.mBaseNativeAd, nativeAd.mAdCacheInfo.m9859e()));
                }
            }
        });
        if (this.mAdCacheInfo != null && this.mBaseNativeAd != null) {
            C5189c c5189cM14421a = C5189c.m14421a();
            this.mAdCacheInfo.m9859e();
            C4672n detail = this.mBaseNativeAd.getDetail();
            isNativeExpressByNativeAd();
            c5189cM14421a.m14426a(detail);
        }
    }

    public synchronized void handleVideoEnd(final ATNativeAdView aTNativeAdView) {
        try {
            if (this.mIsDestroyed) {
                return;
            }
            AbstractC5318a abstractC5318a = this.mBaseNativeAd;
            if (abstractC5318a != null) {
                C4672n detail = abstractC5318a.getDetail();
                detail.f13472w = 100;
                C5159e.m14054a(this.mContext.getApplicationContext());
                C5159e.m14055a(9, detail);
            }
            C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.nativead.api.NativeAd.5
                @Override // java.lang.Runnable
                public final void run() {
                    if (NativeAd.this.mNativeEventListener != null) {
                        NativeAd.this.mNativeEventListener.onAdVideoEnd(aTNativeAdView);
                    }
                }
            });
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void handleVideoProgress(final ATNativeAdView aTNativeAdView, final int i) {
        if (this.mIsDestroyed) {
            return;
        }
        C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.nativead.api.NativeAd.6
            @Override // java.lang.Runnable
            public final void run() {
                if (NativeAd.this.mNativeEventListener != null) {
                    NativeAd.this.mNativeEventListener.onAdVideoProgress(aTNativeAdView, i);
                }
            }
        });
    }

    public synchronized void handleDownloadConfirm(Context context, View view, ATNetworkConfirmInfo aTNetworkConfirmInfo) {
        AbstractC5318a abstractC5318a;
        if (this.mIsDestroyed) {
            return;
        }
        DownloadConfirmListener downloadConfirmListener = this.mConfirmListener;
        if (downloadConfirmListener != null && (abstractC5318a = this.mBaseNativeAd) != null) {
            if (context == null) {
                context = this.mContext;
            }
            downloadConfirmListener.onDownloadConfirm(context, C4561k.m8128a(abstractC5318a, this.mAdCacheInfo.m9859e()), view, aTNetworkConfirmInfo);
        }
    }

    public void setAdDownloadListener(ATEventInterface aTEventInterface) {
        this.mEventInterface = aTEventInterface;
        C4568r c4568rM8298c = C4569s.m8182b().m8298c();
        if (c4568rM8298c == null) {
            this.mBaseNativeAd.setDownloadListener(null);
            Log.e(this.TAG, "This method is not supported in this version");
        } else if (aTEventInterface != null) {
            this.mBaseNativeAd.setDownloadListener(c4568rM8298c.createDataFetchListener(this.mAdCacheInfo.m9859e(), this.mBaseNativeAd, aTEventInterface));
        } else {
            this.mBaseNativeAd.setDownloadListener(null);
        }
    }

    public void onPause() {
        AbstractC5318a abstractC5318a;
        if (this.mIsDestroyed || (abstractC5318a = this.mBaseNativeAd) == null) {
            return;
        }
        abstractC5318a.onPause();
    }

    public void onResume() {
        AbstractC5318a abstractC5318a;
        if (this.mIsDestroyed || (abstractC5318a = this.mBaseNativeAd) == null) {
            return;
        }
        abstractC5318a.onResume();
    }

    public void resumeVideo() {
        AbstractC5318a abstractC5318a;
        if (this.mIsDestroyed || (abstractC5318a = this.mBaseNativeAd) == null) {
            return;
        }
        abstractC5318a.resumeVideo();
    }

    public void pauseVideo() {
        AbstractC5318a abstractC5318a;
        if (this.mIsDestroyed || (abstractC5318a = this.mBaseNativeAd) == null) {
            return;
        }
        abstractC5318a.pauseVideo();
    }

    public void setVideoMute(boolean z) {
        AbstractC5318a abstractC5318a;
        if (this.mIsDestroyed || (abstractC5318a = this.mBaseNativeAd) == null) {
            return;
        }
        abstractC5318a.setVideoMute(z);
    }

    public double getVideoDuration() {
        AbstractC5318a abstractC5318a = this.mBaseNativeAd;
        if (abstractC5318a == null || !(abstractC5318a instanceof CustomNativeAd)) {
            return 0.0d;
        }
        return ((CustomNativeAd) abstractC5318a).getVideoDuration();
    }

    public double getVideoProgress() {
        AbstractC5318a abstractC5318a = this.mBaseNativeAd;
        if (abstractC5318a == null || !(abstractC5318a instanceof CustomNativeAd)) {
            return 0.0d;
        }
        return ((CustomNativeAd) abstractC5318a).getVideoProgress();
    }

    public boolean isNativeExpress() {
        if (isSupportRenderToInnerTemplate()) {
            return true;
        }
        return isNativeExpressByNativeAd();
    }

    private boolean isNativeExpressByNativeAd() {
        AbstractC5318a abstractC5318a = this.mBaseNativeAd;
        if (abstractC5318a == null || !(abstractC5318a instanceof CustomNativeAd)) {
            return false;
        }
        return ((CustomNativeAd) abstractC5318a).isNativeExpress();
    }

    public int getNativeType() {
        AbstractC5318a abstractC5318a = this.mBaseNativeAd;
        if (abstractC5318a == null || !(abstractC5318a instanceof CustomNativeAd)) {
            return 0;
        }
        return ((CustomNativeAd) abstractC5318a).getNativeType();
    }

    @Deprecated
    public ATCustomVideo getCustomVideo() {
        AbstractC5318a abstractC5318a = this.mBaseNativeAd;
        if (abstractC5318a == null || !(abstractC5318a instanceof CustomNativeAd)) {
            return null;
        }
        return ((CustomNativeAd) abstractC5318a).getNativeCustomVideo();
    }

    public ATAdInfo getAdInfo() {
        return C4561k.m8129a(this.mBaseNativeAd, this.mAdCacheInfo.m9859e(), this.mRecordedImpression ? 5 : 4);
    }

    public int getDownloadStatus() {
        AbstractC5318a abstractC5318a = this.mBaseNativeAd;
        if (abstractC5318a == null || !(abstractC5318a instanceof CustomNativeAd)) {
            return 0;
        }
        return abstractC5318a.getDownloadStatus();
    }

    public int getDownloadProgress() {
        AbstractC5318a abstractC5318a = this.mBaseNativeAd;
        if (abstractC5318a == null || !(abstractC5318a instanceof CustomNativeAd)) {
            return 0;
        }
        return abstractC5318a.getDownloadProgress();
    }

    public void setDevParams(Map<String, Object> map) {
        AbstractC5318a abstractC5318a;
        if (map == null || (abstractC5318a = this.mBaseNativeAd) == null || !(abstractC5318a instanceof CustomNativeAd)) {
            return;
        }
        abstractC5318a.setDevParams(map);
    }

    public boolean isValid() {
        AbstractC5318a abstractC5318a = this.mBaseNativeAd;
        if (abstractC5318a == null || !(abstractC5318a instanceof CustomNativeAd)) {
            return true;
        }
        return abstractC5318a.isValid();
    }

    private boolean isSupportRenderToInnerTemplate() {
        return isSupportRenderToInnerTemplate(true);
    }

    private boolean isSupportRenderToInnerTemplate(boolean z) {
        C4835b serverExtraInfo = this.mAdCacheInfo.m9859e() != null ? this.mAdCacheInfo.m9859e().getServerExtraInfo() : null;
        if (serverExtraInfo == null || serverExtraInfo.m11509p() <= 0) {
            return false;
        }
        return !z || serverExtraInfo.m11509p() > 1;
    }

    public Object getObject() {
        AbstractC5318a abstractC5318a = this.mBaseNativeAd;
        if (abstractC5318a == null || !(abstractC5318a instanceof CustomNativeAd)) {
            return null;
        }
        return abstractC5318a.getObject();
    }
}
