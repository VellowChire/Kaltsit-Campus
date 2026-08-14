package com.smartdigimkt.sdk.api.format.myoffer;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.smartdigimkt.p1292a5.C17489a;
import com.smartdigimkt.p1292a5.C17495e;
import com.smartdigimkt.p1292a5.C17507q;
import com.smartdigimkt.p1292a5.InterfaceC17496f;
import com.smartdigimkt.p1292a5.InterfaceC17497g;
import com.smartdigimkt.p1292a5.InterfaceC17498h;
import com.smartdigimkt.p1292a5.InterfaceC17505o;
import com.smartdigimkt.p1292a5.RunnableC17506p;
import com.smartdigimkt.p1371n1.AbstractC18305d;
import com.smartdigimkt.p1371n1.C18302a;
import com.smartdigimkt.p1400s.C18814e;
import com.smartdigimkt.p1400s.C18818i;
import com.smartdigimkt.p1400s.C18820k;
import com.smartdigimkt.p1400s.RunnableC18815f;
import com.smartdigimkt.p1400s.RunnableC18816g;
import com.smartdigimkt.p1400s.RunnableC18817h;
import com.smartdigimkt.p1400s.RunnableC18819j;
import com.smartdigimkt.p1419v.AbstractC19057f;
import com.smartdigimkt.p1429w3.C19175c;
import com.smartdigimkt.p1429w3.C19178f;
import com.smartdigimkt.p1429w3.C19180h;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.sdk.api.SDMAdRequest;
import com.smartdigimkt.sdk.api.format.SDMBannerListener;
import com.smartdigimkt.sdk.basead.p1406ui.MraidBannerATView;
import com.smartdigimkt.sdk.basead.p1406ui.SdkBannerATView;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class SDMMyOfferBannerView extends FrameLayout implements InterfaceC17497g {
    private final String TAG;
    private boolean canRenderBanner;
    boolean hasTouchWindow;
    C19175c impressionTracker;
    private volatile boolean isLoading;
    boolean isShowCall;
    private final InterfaceC17496f mAdCallbackHandler;
    private C17495e mBannerRefreshTimer;
    private AbstractC18305d mCacheAd;
    private SDMBannerListener mDevListener;
    private InterfaceC17498h mInnerBannerListener;
    boolean mIsRefresh;
    private AbstractC18305d mLastPresentCacheAd;
    private SDMAdRequest mLastSdmAdRequest;
    private InterfaceC17505o mLoadListener;
    private final Object mLock;
    private String mPlacementId;
    private boolean mRequestConfigRefresh;
    private C17507q mSdmAdLoadManager;
    C19178f visibilityChecker;

    public SDMMyOfferBannerView(Context context) {
        super(context);
        this.TAG = "SDMMyOfferBannerView";
        this.mLock = new Object();
        this.mAdCallbackHandler = new C17489a();
        this.isLoading = false;
        this.hasTouchWindow = false;
        this.mIsRefresh = false;
        this.mRequestConfigRefresh = true;
        this.mInnerBannerListener = new C18814e(this);
        this.mLoadListener = new C18913c(this);
        this.mBannerRefreshTimer = new C17495e(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C18302a getBannerCache() {
        AbstractC18305d abstractC18305d = this.mCacheAd;
        if (abstractC18305d == null || !abstractC18305d.mo77338d()) {
            return null;
        }
        return (C18302a) this.mCacheAd;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isInView() {
        return this.hasTouchWindow && isShown();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isRefreshOpen() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyBannerShow(Context context, C18302a c18302a, boolean z) {
        System.currentTimeMillis();
        C19202e.m78157a().m78165c(new RunnableC18819j(this));
    }

    private void registerDelayShow(View view, Context context, C18302a c18302a, boolean z) {
        if (view == null) {
            view = this;
        }
        C19175c c19175c = this.impressionTracker;
        if (c19175c != null) {
            c19175c.m78108a(view, new C18818i(this, context, c18302a, z));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void renderBannerView(C18302a c18302a, boolean z) {
        if (c18302a != null) {
            c18302a.f67879g = new C18820k(this, z);
            View mraidBannerATView = c18302a.mo77338d() ? c18302a.f67888e.m77085j() ? new MraidBannerATView(c18302a.f67884a, c18302a.f67885b, c18302a.f67888e, c18302a.f67879g) : new SdkBannerATView(c18302a.f67884a, c18302a.f67885b, c18302a.f67888e, c18302a.f67879g) : null;
            if (mraidBannerATView != null && mraidBannerATView.getParent() != null && mraidBannerATView.getParent() != this) {
                ((ViewGroup) mraidBannerATView.getParent()).removeView(mraidBannerATView);
            }
            AbstractC18305d abstractC18305d = this.mLastPresentCacheAd;
            if (abstractC18305d != null) {
                abstractC18305d.mo77335c();
            }
            this.mLastPresentCacheAd = c18302a;
            if (mraidBannerATView != null) {
                if (isInView()) {
                    notifyBannerShow(getContext().getApplicationContext(), c18302a, z);
                } else {
                    registerDelayShow(mraidBannerATView, getContext().getApplicationContext(), c18302a, z);
                }
                removeAllViews();
                int i = mraidBannerATView.getLayoutParams() != null ? mraidBannerATView.getLayoutParams().width : 0;
                if (i == 0) {
                    i = -2;
                }
                int i2 = mraidBannerATView.getLayoutParams() != null ? mraidBannerATView.getLayoutParams().height : 0;
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, i2 != 0 ? i2 : -2);
                layoutParams.gravity = 17;
                mraidBannerATView.setLayoutParams(layoutParams);
                addView(mraidBannerATView, layoutParams);
            } else {
                Log.e(this.TAG, "Network's banner view = null. Did you call destroy()?");
            }
            this.mBannerRefreshTimer.m76491b();
            if (isRefreshOpen()) {
                load(1, this.mLastSdmAdRequest);
            }
        }
    }

    public boolean checkReady() {
        AbstractC18305d abstractC18305d = this.mCacheAd;
        boolean zMo77338d = abstractC18305d != null ? abstractC18305d.mo77338d() : false;
        if (!zMo77338d) {
            this.mCacheAd = null;
        }
        return zMo77338d;
    }

    public void controlShow() {
        C19202e.m78157a().m78165c(new RunnableC18915e(this, this.mIsRefresh));
    }

    public void destroy() {
        synchronized (this.mLock) {
            removeAllViews();
            synchronized (this.mLock) {
                try {
                    AbstractC18305d abstractC18305d = this.mCacheAd;
                    if (abstractC18305d != null) {
                        abstractC18305d.mo77335c();
                        this.mCacheAd = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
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

    public Map<String, Object> getExtraInfoMap() {
        AbstractC18305d abstractC18305d = this.mCacheAd;
        if (abstractC18305d != null) {
            return AbstractC19057f.m77971a(abstractC18305d.f67888e);
        }
        return null;
    }

    public boolean isAdReady() {
        return checkReady();
    }

    public void load() {
        load(null);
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
        this.mSdmAdLoadManager = new C17507q(2, str);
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
                        C19202e.m78157a().m78162a(new RunnableC18816g(this));
                        return;
                    }
                    if (!this.mIsRefresh && this.mCacheAd != null && checkReady()) {
                        C19202e.m78157a().m78162a(new RunnableC18817h(this));
                        return;
                    }
                    this.isLoading = true;
                    C17507q c17507q = this.mSdmAdLoadManager;
                    Context context = getContext();
                    InterfaceC17505o interfaceC17505o = this.mLoadListener;
                    c17507q.getClass();
                    C19202e.m78157a().m78165c(new RunnableC17506p(c17507q, context, i, sDMAdRequest, interfaceC17505o));
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        C19202e.m78157a().m78162a(new RunnableC18815f(this));
    }

    public SDMMyOfferBannerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.TAG = "SDMMyOfferBannerView";
        this.mLock = new Object();
        this.mAdCallbackHandler = new C17489a();
        this.isLoading = false;
        this.hasTouchWindow = false;
        this.mIsRefresh = false;
        this.mRequestConfigRefresh = true;
        this.mInnerBannerListener = new C18814e(this);
        this.mLoadListener = new C18913c(this);
        this.mBannerRefreshTimer = new C17495e(this);
    }

    public SDMMyOfferBannerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.TAG = "SDMMyOfferBannerView";
        this.mLock = new Object();
        this.mAdCallbackHandler = new C17489a();
        this.isLoading = false;
        this.hasTouchWindow = false;
        this.mIsRefresh = false;
        this.mRequestConfigRefresh = true;
        this.mInnerBannerListener = new C18814e(this);
        this.mLoadListener = new C18913c(this);
        this.mBannerRefreshTimer = new C17495e(this);
    }
}
