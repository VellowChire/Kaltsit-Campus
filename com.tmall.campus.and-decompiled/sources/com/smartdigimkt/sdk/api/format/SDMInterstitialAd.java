package com.smartdigimkt.sdk.api.format;

import android.app.Activity;
import android.content.Context;
import com.smartdigimkt.p1292a5.AbstractC17504n;
import com.smartdigimkt.p1292a5.C17501k;
import com.smartdigimkt.p1292a5.C17503m;
import com.smartdigimkt.p1292a5.InterfaceC17505o;
import com.smartdigimkt.p1292a5.RunnableC17502l;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1323f1.AbstractC17852f;
import com.smartdigimkt.p1323f1.C17854h;
import com.smartdigimkt.p1332g4.AbstractC17996b;
import com.smartdigimkt.p1335h1.InterfaceC18008e;
import com.smartdigimkt.p1359l1.C18180q;
import com.smartdigimkt.p1359l1.RunnableC18178o;
import com.smartdigimkt.p1394r.C18521n;
import com.smartdigimkt.p1394r.C18523p;
import com.smartdigimkt.p1394r.RunnableC18522o;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.api.SDMAdRequest;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class SDMInterstitialAd extends AbstractC17504n implements SDMAdHandler {
    protected Context mContext;
    private SDMInterstitialListener mDevListener;
    protected String mPlacementId;
    private C17503m mSdmAdLoadManager;
    private volatile boolean isLoading = false;
    private InterfaceC17505o mLoadListener = new C18521n(this);

    public SDMInterstitialAd(Context context, String str) {
        this.mPlacementId = str;
        if (context != null) {
            this.mContext = context.getApplicationContext();
        }
        this.mSdmAdLoadManager = new C17503m(3, str);
    }

    @Override // com.smartdigimkt.p1292a5.AbstractC17504n
    public int getFormat() {
        return 3;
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

    public void setListener(SDMInterstitialListener sDMInterstitialListener) {
        this.mDevListener = sDMInterstitialListener;
    }

    public void show(Activity activity) {
        if (!checkReady(false)) {
            SDMInterstitialListener sDMInterstitialListener = this.mDevListener;
            if (sDMInterstitialListener != null) {
                sDMInterstitialListener.onAdShowFail(AbstractC17996b.m77003a("20002", "show fail without ad cache"));
                return;
            }
            return;
        }
        notifyShow();
        AbstractC17852f abstractC17852f = this.mCacheAd;
        if (!(abstractC17852f instanceof C17854h)) {
            SDMInterstitialListener sDMInterstitialListener2 = this.mDevListener;
            if (sDMInterstitialListener2 != null) {
                sDMInterstitialListener2.onAdShowFail(AbstractC17996b.m77003a("20002", "show fail by " + this.mCacheAd));
                return;
            }
            return;
        }
        C18523p c18523p = new C18523p(this);
        abstractC17852f.getClass();
        C18180q c18180q = new C18180q(abstractC17852f, c18523p);
        abstractC17852f.f66031f = c18180q;
        InterfaceC18008e interfaceC18008e = abstractC17852f.f66034i;
        if (interfaceC18008e != null) {
            interfaceC18008e.mo77022a(c18180q);
        }
        String str = "";
        printApiLog("show", "start", "");
        C17854h c17854h = (C17854h) this.mCacheAd;
        c17854h.getClass();
        try {
            Map map = c17854h.f66033h;
            if (map == null) {
                map = new HashMap(2);
            }
            Map map2 = map;
            String str2 = (String) AbstractC19247k.m78325a(map2, "extra_scenario", "");
            String str3 = c17854h.f66028c.f66588a + c17854h.f66028c.f66592e + c17854h.f66028c.f66597j + c17854h.f66030e.f66765a + System.currentTimeMillis();
            if (c17854h.f66028c != null) {
                str = c17854h.f66028c.f66593f + c17854h.f66028c.f66592e;
            }
            c17854h.f66034i.mo77023b(activity, map2, str3, str2, str);
        } catch (Exception e) {
            e.printStackTrace();
            C18180q c18180q2 = c17854h.f66031f;
            if (c18180q2 != null) {
                C19202e.m78157a().m78162a(new RunnableC18178o(c18180q2, new C17633f("-9999", e.getMessage())));
            }
        }
    }

    public void load(SDMAdRequest sDMAdRequest) {
        synchronized (this.mLock) {
            try {
                if (this.isLoading) {
                    C19202e.m78157a().m78162a(new RunnableC18522o(this));
                    return;
                }
                if (checkReady(false)) {
                    this.mLoadListener.onAdLoaded(this.mCacheAd);
                    return;
                }
                this.isLoading = true;
                C17503m c17503m = this.mSdmAdLoadManager;
                Context context = this.mContext;
                InterfaceC17505o interfaceC17505o = this.mLoadListener;
                c17503m.getClass();
                C19202e.m78157a().m78165c(new RunnableC17502l(c17503m, context, 0, sDMAdRequest, interfaceC17505o));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
