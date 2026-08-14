package com.smartdigimkt.sdk.api.format;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.smartdigimkt.p1292a5.C17489a;
import com.smartdigimkt.p1292a5.C17492b0;
import com.smartdigimkt.p1292a5.C17495e;
import com.smartdigimkt.p1292a5.C17501k;
import com.smartdigimkt.p1292a5.C17503m;
import com.smartdigimkt.p1292a5.InterfaceC17496f;
import com.smartdigimkt.p1292a5.InterfaceC17497g;
import com.smartdigimkt.p1292a5.InterfaceC17498h;
import com.smartdigimkt.p1292a5.InterfaceC17505o;
import com.smartdigimkt.p1292a5.RunnableC17502l;
import com.smartdigimkt.p1323f1.AbstractC17852f;
import com.smartdigimkt.p1323f1.C17847a;
import com.smartdigimkt.p1335h1.InterfaceC18008e;
import com.smartdigimkt.p1359l1.C18180q;
import com.smartdigimkt.p1367m3.C18238a;
import com.smartdigimkt.p1394r.C18512e;
import com.smartdigimkt.p1394r.C18516i;
import com.smartdigimkt.p1394r.C18518k;
import com.smartdigimkt.p1394r.RunnableC18513f;
import com.smartdigimkt.p1394r.RunnableC18514g;
import com.smartdigimkt.p1394r.RunnableC18515h;
import com.smartdigimkt.p1394r.RunnableC18517j;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1424v4.C19120m;
import com.smartdigimkt.p1429w3.C19175c;
import com.smartdigimkt.p1429w3.C19178f;
import com.smartdigimkt.p1429w3.C19180h;
import com.smartdigimkt.p1430w4.C19185e;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1442y4.AbstractC19246j;
import com.smartdigimkt.p1442y4.AbstractC19259w;
import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.SDMAdRequest;
import com.smartdigimkt.sdk.api.format.SDMLossInfo;

/* JADX INFO: loaded from: classes6.dex */
public class SDMBannerView extends FrameLayout implements InterfaceC17497g, SDMAdHandler {
    private final String TAG;
    private boolean canRenderBanner;
    boolean hasTouchWindow;
    C19175c impressionTracker;
    private volatile boolean isLoading;
    boolean isShowCall;
    private final InterfaceC17496f mAdCallbackHandler;
    private C17495e mBannerRefreshTimer;
    private C17847a mCacheAd;
    private SDMBannerListener mDevListener;
    private InterfaceC17498h mInnerBannerListener;
    boolean mIsRefresh;
    private C17847a mLastPresentCacheAd;
    private SDMAdRequest mLastSdmAdRequest;
    private InterfaceC17505o mLoadListener;
    private final Object mLock;
    private String mPlacementId;
    private C17847a mRefreshCacheAd;
    private boolean mRequestConfigRefresh;
    private C17503m mSdmAdLoadManager;
    C19178f visibilityChecker;

    public SDMBannerView(Context context) {
        super(context);
        this.TAG = "SDMBannerView";
        this.mLock = new Object();
        this.mAdCallbackHandler = new C17489a();
        this.isLoading = false;
        this.hasTouchWindow = false;
        this.mIsRefresh = false;
        this.mRequestConfigRefresh = true;
        this.mInnerBannerListener = new C18512e(this);
        this.mLoadListener = new C18902c(this);
        this.mBannerRefreshTimer = new C17495e(this);
    }

    private boolean checkVisibilityPercent() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C17847a getBannerCache() {
        C17847a c17847a = this.mRefreshCacheAd;
        if (c17847a != null && AbstractC17852f.m76829a(c17847a.m76831b())) {
            return this.mRefreshCacheAd;
        }
        C17847a c17847a2 = this.mCacheAd;
        if (c17847a2 == null || !AbstractC17852f.m76829a(c17847a2.m76831b())) {
            return null;
        }
        return this.mCacheAd;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isInView() {
        return this.hasTouchWindow && isShown() && checkVisibilityPercent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isRefreshOpen() {
        C19185e c19185eM78071a;
        return this.mRequestConfigRefresh && (c19185eM78071a = C19120m.m78070a().m78071a(this.mPlacementId)) != null && c19185eM78071a.f70715n == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyBannerShow(Context context, C17847a c17847a, boolean z) {
        System.currentTimeMillis();
        C19202e.m78157a().m78165c(new RunnableC18517j(this, c17847a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onAdStatus(String str, String str2) {
        onAdStatus(str, str2, null);
    }

    private void printReadyLog(AbstractC17852f abstractC17852f, boolean z) {
        if (!z || abstractC17852f == null) {
            AbstractC19259w.m78360a(this.mPlacementId, AbstractC19246j.m78318a(String.valueOf(2)), "isready", String.valueOf(false), "");
        } else if (abstractC17852f.f66028c != null) {
            AbstractC19259w.m78360a(this.mPlacementId, AbstractC19246j.m78318a(String.valueOf(2)), "isready", String.valueOf(true), "");
        }
    }

    private void registerDelayShow(View view, Context context, C17847a c17847a, boolean z) {
        if (view == null) {
            view = this;
        }
        C19175c c19175c = this.impressionTracker;
        if (c19175c != null) {
            c19175c.m78108a(view, new C18516i(this, context, c17847a, z));
        }
    }

    private void releaseExpireCache() {
        notifyLoss(new SDMLossInfo(SDMLossInfo.LOSS_REASON.LOSS_TO_EXPIRE, 0.0d));
        destroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void renderBannerView(C17847a c17847a, boolean z) {
        if (c17847a != null) {
            C18180q c18180q = new C18180q(c17847a, new C18518k(this, z));
            c17847a.f66031f = c18180q;
            InterfaceC18008e interfaceC18008e = c17847a.f66034i;
            if (interfaceC18008e != null) {
                interfaceC18008e.mo77022a(c18180q);
            }
            InterfaceC18008e interfaceC18008e2 = c17847a.f66034i;
            View viewMo77018a = interfaceC18008e2 != null ? interfaceC18008e2.mo77018a(c17847a.f66027b) : null;
            if (viewMo77018a != null && viewMo77018a.getParent() != null && viewMo77018a.getParent() != this) {
                ((ViewGroup) viewMo77018a.getParent()).removeView(viewMo77018a);
            }
            C17847a c17847a2 = this.mLastPresentCacheAd;
            if (c17847a2 != null) {
                c17847a2.mo76825a();
            }
            this.mLastPresentCacheAd = c17847a;
            if (viewMo77018a != null) {
                if (isInView()) {
                    notifyBannerShow(getContext().getApplicationContext(), c17847a, z);
                } else {
                    registerDelayShow(viewMo77018a, getContext().getApplicationContext(), c17847a, z);
                }
                removeAllViews();
                int i = viewMo77018a.getLayoutParams() != null ? viewMo77018a.getLayoutParams().width : 0;
                if (i == 0) {
                    i = -2;
                }
                int i2 = viewMo77018a.getLayoutParams() != null ? viewMo77018a.getLayoutParams().height : 0;
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, i2 != 0 ? i2 : -2);
                layoutParams.gravity = 17;
                viewMo77018a.setLayoutParams(layoutParams);
                addView(viewMo77018a, layoutParams);
            } else {
                Log.e(this.TAG, "Network's banner view = null. Did you call destroy()?");
            }
            this.mBannerRefreshTimer.m76491b();
            if (isRefreshOpen()) {
                load(1, this.mLastSdmAdRequest);
            }
        }
    }

    public boolean checkReady(boolean z) {
        boolean z2;
        int i;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C17847a c17847a = this.mCacheAd;
        if (c17847a != null) {
            int iM76831b = c17847a.m76831b();
            this.mCacheAd.getClass();
            boolean zM76829a = AbstractC17852f.m76829a(iM76831b);
            if (iM76831b == 1) {
                releaseExpireCache();
            }
            i = iM76831b;
            z2 = zM76829a;
        } else {
            z2 = false;
            i = 0;
        }
        if (z) {
            AbstractC19029h.m77938a(z2, this.mPlacementId, this.mCacheAd, System.currentTimeMillis() - jCurrentTimeMillis, i);
            printReadyLog(this.mCacheAd, z2);
        }
        if (!z2) {
            this.mCacheAd = null;
        }
        return z2;
    }

    public void controlShow() {
        C19202e.m78157a().m78165c(new RunnableC18904e(this, this.mIsRefresh));
    }

    public void destroy() {
        synchronized (this.mLock) {
            try {
                removeAllViews();
                synchronized (this.mLock) {
                    try {
                        C17847a c17847a = this.mCacheAd;
                        if (c17847a != null) {
                            c17847a.mo76825a();
                            this.mCacheAd = null;
                        }
                    } finally {
                    }
                }
                C17847a c17847a2 = this.mRefreshCacheAd;
                if (c17847a2 != null) {
                    c17847a2.mo76825a();
                    this.mRefreshCacheAd = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        C17495e c17495e = this.mBannerRefreshTimer;
        if (c17495e != null) {
            c17495e.m76490a();
        }
        C19175c c19175c = this.impressionTracker;
        if (c19175c != null) {
            c19175c.f70608b.clear();
            c19175c.f70609c.clear();
            C19180h c19180h = c19175c.f70607a;
            c19180h.f70624d.clear();
            c19180h.f70628h.removeMessages(0);
            c19180h.f70629i = false;
        }
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMAdHandler
    public SDMAd getSDMAd() {
        C17847a c17847a = this.mCacheAd;
        if (c17847a != null) {
            return new C17501k(c17847a);
        }
        return null;
    }

    public boolean isAdReady() {
        return checkReady(true);
    }

    public void load() {
        load(null);
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMAdHandler
    public void notifyLoss(SDMLossInfo sDMLossInfo) {
        C17492b0.m76487a(this.mCacheAd, sDMLossInfo);
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMAdHandler
    public void notifyWin(SDMWinInfo sDMWinInfo) {
        C17492b0.m76488a(this.mCacheAd, sDMWinInfo);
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
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (i == 0) {
            controlShow();
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            controlShow();
        }
    }

    public void setListener(SDMBannerListener sDMBannerListener) {
        this.mDevListener = sDMBannerListener;
    }

    public void setPlacementId(String str) {
        this.mSdmAdLoadManager = new C17503m(2, str);
        this.mPlacementId = str;
        this.mBannerRefreshTimer.f65033a = str;
        if (this.impressionTracker == null) {
            getContext();
            this.impressionTracker = new C19175c(1, 50);
        }
    }

    @Override // com.smartdigimkt.p1292a5.InterfaceC17497g
    public void timeUpRefreshView() {
        this.isShowCall = true;
        this.canRenderBanner = true;
        controlShow();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onAdStatus(String str, String str2, AdError adError) {
        InterfaceC17496f interfaceC17496f = this.mAdCallbackHandler;
        ((C17489a) interfaceC17496f).f65028a = this.mCacheAd;
        C17489a.m76479a(interfaceC17496f, str, str2, adError);
        C17847a c17847a = this.mCacheAd;
        C18238a c18238a = null;
        C18238a c18238a2 = c17847a != null ? c17847a.f66037l : null;
        if (c18238a2 == null) {
            C17847a c17847a2 = this.mRefreshCacheAd;
            if (c17847a2 != null) {
                c18238a = c17847a2.f66037l;
            }
        } else {
            c18238a = c18238a2;
        }
        AbstractC19259w.m78359a(c18238a, str, str2, adError != null ? adError.getErrorInfo() : "");
    }

    public void load(SDMAdRequest sDMAdRequest) {
        load(0, sDMAdRequest);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void load(int i, SDMAdRequest sDMAdRequest) {
        if (this.mSdmAdLoadManager != null && !TextUtils.isEmpty(this.mPlacementId)) {
            this.mIsRefresh = i == 1;
            if (i == 0) {
                this.canRenderBanner = true;
            }
            if (sDMAdRequest != null) {
                this.mRequestConfigRefresh = sDMAdRequest.getBannerRefresh();
            }
            this.mLastSdmAdRequest = sDMAdRequest;
            synchronized (this.mLock) {
                try {
                    if (this.isLoading) {
                        C19202e.m78157a().m78162a(new RunnableC18514g(this));
                        return;
                    }
                    if (!this.mIsRefresh && this.mCacheAd != null && checkReady(false)) {
                        C19202e.m78157a().m78162a(new RunnableC18515h(this));
                        return;
                    }
                    this.isLoading = true;
                    C17503m c17503m = this.mSdmAdLoadManager;
                    Context context = getContext();
                    InterfaceC17505o interfaceC17505o = this.mLoadListener;
                    c17503m.getClass();
                    C19202e.m78157a().m78165c(new RunnableC17502l(c17503m, context, i, sDMAdRequest, interfaceC17505o));
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        C19202e.m78157a().m78162a(new RunnableC18513f(this));
    }

    public SDMBannerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.TAG = "SDMBannerView";
        this.mLock = new Object();
        this.mAdCallbackHandler = new C17489a();
        this.isLoading = false;
        this.hasTouchWindow = false;
        this.mIsRefresh = false;
        this.mRequestConfigRefresh = true;
        this.mInnerBannerListener = new C18512e(this);
        this.mLoadListener = new C18902c(this);
        this.mBannerRefreshTimer = new C17495e(this);
    }

    public SDMBannerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.TAG = "SDMBannerView";
        this.mLock = new Object();
        this.mAdCallbackHandler = new C17489a();
        this.isLoading = false;
        this.hasTouchWindow = false;
        this.mIsRefresh = false;
        this.mRequestConfigRefresh = true;
        this.mInnerBannerListener = new C18512e(this);
        this.mLoadListener = new C18902c(this);
        this.mBannerRefreshTimer = new C17495e(this);
    }
}
