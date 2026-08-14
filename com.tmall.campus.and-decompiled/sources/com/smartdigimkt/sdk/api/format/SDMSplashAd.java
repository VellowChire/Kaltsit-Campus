package com.smartdigimkt.sdk.api.format;

import android.content.Context;
import android.view.ViewGroup;
import com.smartdigimkt.p1292a5.AbstractC17504n;
import com.smartdigimkt.p1292a5.C17501k;
import com.smartdigimkt.p1292a5.C17503m;
import com.smartdigimkt.p1323f1.AbstractC17852f;
import com.smartdigimkt.p1323f1.C17858l;
import com.smartdigimkt.p1323f1.RunnableC17857k;
import com.smartdigimkt.p1332g4.AbstractC17996b;
import com.smartdigimkt.p1335h1.InterfaceC18008e;
import com.smartdigimkt.p1359l1.C18180q;
import com.smartdigimkt.p1394r.RunnableC18508a0;
import com.smartdigimkt.p1394r.RunnableC18533z;
import com.smartdigimkt.p1419v.AbstractC19080z;
import com.smartdigimkt.p1423v3.AbstractC19107d;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.api.SDMAdConst;
import com.smartdigimkt.sdk.api.SDMAdRequest;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes6.dex */
public class SDMSplashAd extends AbstractC17504n implements SDMAdHandler {
    private volatile boolean isLoading;
    protected Context mContext;
    private SDMSplashListener mDevListener;
    protected long mFetchAdTimeout;
    protected String mPlacementId;
    private C17503m mSdmAdLoadManager;

    public SDMSplashAd(Context context, String str) {
        this(context, str, 0L);
    }

    @Override // com.smartdigimkt.p1292a5.AbstractC17504n
    public int getFormat() {
        return 4;
    }

    @Override // com.smartdigimkt.p1292a5.AbstractC17504n
    public String getPlacementId() {
        return this.mPlacementId;
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMAdHandler
    public SDMAd getSDMAd() {
        AbstractC17852f abstractC17852f = this.mCacheAd;
        if (abstractC17852f != null) {
            return new C17501k(abstractC17852f);
        }
        return null;
    }

    public boolean isSupportCustomSkipView() {
        AbstractC17852f abstractC17852f = this.mCacheAd;
        if (abstractC17852f == null || !(abstractC17852f instanceof C17858l)) {
            return false;
        }
        C17858l c17858l = (C17858l) abstractC17852f;
        return (AbstractC19080z.m77994d(c17858l.f66030e, c17858l.f66028c) || AbstractC19080z.m77995e(c17858l.f66030e, c17858l.f66028c)) ? false : true;
    }

    public void load() {
        load(null);
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMAdHandler
    public void notifyLoss(SDMLossInfo sDMLossInfo) {
        sendLoss(sDMLossInfo);
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMAdHandler
    public void notifyWin(SDMWinInfo sDMWinInfo) {
        sendWin(sDMWinInfo);
    }

    @Override // com.smartdigimkt.p1292a5.AbstractC17504n
    public void onDestroy() {
        this.mDevListener = null;
    }

    public void setListener(SDMSplashListener sDMSplashListener) {
        this.mDevListener = sDMSplashListener;
    }

    public void show(ViewGroup viewGroup) {
        if (!checkReady(false)) {
            SDMSplashListener sDMSplashListener = this.mDevListener;
            if (sDMSplashListener != null) {
                sDMSplashListener.onAdShowFail(AbstractC17996b.m77003a("20002", "show fail without ad cache"));
                return;
            }
            return;
        }
        notifyShow();
        if (!(this.mCacheAd instanceof C17858l)) {
            SDMSplashListener sDMSplashListener2 = this.mDevListener;
            if (sDMSplashListener2 != null) {
                sDMSplashListener2.onAdShowFail(AbstractC17996b.m77003a("20002", "show fail by " + this.mCacheAd));
                return;
            }
            return;
        }
        WeakReference weakReference = new WeakReference((C17858l) this.mCacheAd);
        AbstractC17852f abstractC17852f = this.mCacheAd;
        C18910k c18910k = new C18910k(this, weakReference);
        abstractC17852f.getClass();
        C18180q c18180q = new C18180q(abstractC17852f, c18910k);
        abstractC17852f.f66031f = c18180q;
        InterfaceC18008e interfaceC18008e = abstractC17852f.f66034i;
        if (interfaceC18008e != null) {
            interfaceC18008e.mo77022a(c18180q);
        }
        printApiLog("show", "start", "");
        C17858l c17858l = (C17858l) this.mCacheAd;
        c17858l.getClass();
        AbstractC19107d.f70386a = false;
        c17858l.f66056n = ((Boolean) AbstractC19247k.m78325a(c17858l.f66033h, SDMAdConst.EXTRA_PARAMS.SHOW_HIDE_SPLASH_SKIP_VIEW, Boolean.FALSE)).booleanValue();
        C19202e.m78157a().m78162a(new RunnableC17857k(c17858l, viewGroup));
    }

    public SDMSplashAd(Context context, String str, long j) {
        this.isLoading = false;
        this.mPlacementId = str;
        this.mFetchAdTimeout = j;
        if (context != null) {
            this.mContext = context.getApplicationContext();
        }
        this.mSdmAdLoadManager = new C17503m(4, str);
    }

    public void load(SDMAdRequest sDMAdRequest) {
        synchronized (this.mLock) {
            try {
                if (this.isLoading) {
                    C19202e.m78157a().m78162a(new RunnableC18533z(this));
                } else if (checkReady(false)) {
                    C19202e.m78157a().m78162a(new RunnableC18508a0(this));
                } else {
                    this.isLoading = true;
                    C19202e.m78157a().m78165c(new RunnableC18909j(this, sDMAdRequest));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
