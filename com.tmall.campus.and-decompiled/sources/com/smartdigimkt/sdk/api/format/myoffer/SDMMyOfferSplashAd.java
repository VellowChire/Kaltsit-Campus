package com.smartdigimkt.sdk.api.format.myoffer;

import android.content.Context;
import android.view.ViewGroup;
import com.smartdigimkt.p1292a5.AbstractC17508r;
import com.smartdigimkt.p1292a5.C17507q;
import com.smartdigimkt.p1332g4.AbstractC17996b;
import com.smartdigimkt.p1371n1.AbstractC18305d;
import com.smartdigimkt.p1371n1.C18318q;
import com.smartdigimkt.p1371n1.RunnableC18317p;
import com.smartdigimkt.p1400s.C18811b0;
import com.smartdigimkt.p1400s.RunnableC18809a0;
import com.smartdigimkt.p1400s.RunnableC18835z;
import com.smartdigimkt.p1419v.AbstractC19057f;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.api.SDMAdConst;
import com.smartdigimkt.sdk.api.SDMAdRequest;
import com.smartdigimkt.sdk.api.format.SDMSplashListener;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class SDMMyOfferSplashAd extends AbstractC17508r {
    private volatile boolean isLoading;
    protected Context mContext;
    private SDMSplashListener mDevListener;
    protected long mFetchAdTimeout;
    protected String mPlacementId;
    private C17507q mSdmAdLoadManager;

    public SDMMyOfferSplashAd(Context context, String str) {
        this(context, str, 0L);
    }

    public Map<String, Object> getExtraInfoMap() {
        AbstractC18305d abstractC18305d = this.mCacheAd;
        if (abstractC18305d != null) {
            return AbstractC19057f.m77971a(abstractC18305d.f67888e);
        }
        return null;
    }

    public int getFormat() {
        return 4;
    }

    public String getPlacementId() {
        return this.mPlacementId;
    }

    public boolean isSupportCustomSkipView() {
        AbstractC18305d abstractC18305d = this.mCacheAd;
        return abstractC18305d != null && (abstractC18305d instanceof C18318q);
    }

    public void load() {
        load(null);
    }

    @Override // com.smartdigimkt.p1292a5.AbstractC17508r
    public void onDestroy() {
        this.mDevListener = null;
    }

    public void setListener(SDMSplashListener sDMSplashListener) {
        this.mDevListener = sDMSplashListener;
    }

    public void show(ViewGroup viewGroup) {
        if (!checkReady()) {
            SDMSplashListener sDMSplashListener = this.mDevListener;
            if (sDMSplashListener != null) {
                sDMSplashListener.onAdShowFail(AbstractC17996b.m77003a("20002", "show fail without ad cache"));
                return;
            }
            return;
        }
        notifyShow();
        if (this.mCacheAd instanceof C18318q) {
            ((C18318q) this.mCacheAd).f67917g = new C18811b0(this, new WeakReference((C18318q) this.mCacheAd));
            C18318q c18318q = (C18318q) this.mCacheAd;
            c18318q.f67919i = ((Boolean) AbstractC19247k.m78325a(c18318q.f67889f, SDMAdConst.EXTRA_PARAMS.SHOW_HIDE_SPLASH_SKIP_VIEW, Boolean.FALSE)).booleanValue();
            C19202e.m78157a().m78162a(new RunnableC18317p(c18318q, viewGroup));
            return;
        }
        SDMSplashListener sDMSplashListener2 = this.mDevListener;
        if (sDMSplashListener2 != null) {
            sDMSplashListener2.onAdShowFail(AbstractC17996b.m77003a("20002", "show fail by " + this.mCacheAd));
        }
    }

    public SDMMyOfferSplashAd(Context context, String str, long j) {
        this.isLoading = false;
        this.mPlacementId = str;
        this.mFetchAdTimeout = j;
        if (context != null) {
            this.mContext = context.getApplicationContext();
        }
        this.mSdmAdLoadManager = new C17507q(4, str);
    }

    public void load(SDMAdRequest sDMAdRequest) {
        synchronized (this.mLock) {
            try {
                if (this.isLoading) {
                    C19202e.m78157a().m78162a(new RunnableC18835z(this));
                } else if (checkReady()) {
                    C19202e.m78157a().m78162a(new RunnableC18809a0(this));
                } else {
                    this.isLoading = true;
                    C19202e.m78157a().m78165c(new RunnableC18920j(this, sDMAdRequest));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
