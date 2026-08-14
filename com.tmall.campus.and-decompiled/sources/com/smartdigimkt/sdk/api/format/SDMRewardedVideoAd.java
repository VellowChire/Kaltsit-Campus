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
import com.smartdigimkt.p1323f1.C17856j;
import com.smartdigimkt.p1332g4.AbstractC17996b;
import com.smartdigimkt.p1335h1.InterfaceC18008e;
import com.smartdigimkt.p1359l1.C18180q;
import com.smartdigimkt.p1359l1.RunnableC18178o;
import com.smartdigimkt.p1394r.C18530w;
import com.smartdigimkt.p1394r.C18532y;
import com.smartdigimkt.p1394r.RunnableC18531x;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.api.SDMAdRequest;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class SDMRewardedVideoAd extends AbstractC17504n implements SDMAdHandler {
    protected Context mContext;
    private SDMRewardVideoListener mDevListener;
    protected String mPlacementId;
    private final C17503m mSdmAdLoadManager;
    private volatile boolean isLoading = false;
    private final InterfaceC17505o mLoadListener = new C18530w(this);

    public SDMRewardedVideoAd(Context context, String str) {
        this.mPlacementId = str;
        if (context != null) {
            this.mContext = context.getApplicationContext();
        }
        this.mSdmAdLoadManager = new C17503m(1, str);
    }

    @Override // com.smartdigimkt.p1292a5.AbstractC17504n
    public int getFormat() {
        return 1;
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

    public void setListener(SDMRewardVideoListener sDMRewardVideoListener) {
        this.mDevListener = sDMRewardVideoListener;
    }

    public void show(Activity activity) {
        String str;
        if (!checkReady(false)) {
            SDMRewardVideoListener sDMRewardVideoListener = this.mDevListener;
            if (sDMRewardVideoListener != null) {
                sDMRewardVideoListener.onAdPlayFailed(AbstractC17996b.m77003a("20002", "show fail without ad cache"));
                return;
            }
            return;
        }
        notifyShow();
        AbstractC17852f abstractC17852f = this.mCacheAd;
        if (!(abstractC17852f instanceof C17856j)) {
            SDMRewardVideoListener sDMRewardVideoListener2 = this.mDevListener;
            if (sDMRewardVideoListener2 != null) {
                sDMRewardVideoListener2.onAdPlayFailed(AbstractC17996b.m77003a("20002", "show fail by " + this.mCacheAd));
                return;
            }
            return;
        }
        C18532y c18532y = new C18532y(this);
        abstractC17852f.getClass();
        C18180q c18180q = new C18180q(abstractC17852f, c18532y);
        abstractC17852f.f66031f = c18180q;
        InterfaceC18008e interfaceC18008e = abstractC17852f.f66034i;
        if (interfaceC18008e != null) {
            interfaceC18008e.mo77022a(c18180q);
        }
        printApiLog("show", "start", "");
        C17856j c17856j = (C17856j) this.mCacheAd;
        c17856j.getClass();
        try {
            String str2 = c17856j.f66028c.f66588a + c17856j.f66028c.f66592e + c17856j.f66028c.f66597j + c17856j.f66030e.f66765a + System.currentTimeMillis();
            Map map = c17856j.f66033h;
            if (map == null) {
                map = new HashMap(2);
            }
            Map map2 = map;
            if (c17856j.f66028c != null) {
                str = c17856j.f66028c.f66593f + c17856j.f66028c.f66592e;
            } else {
                str = "";
            }
            c17856j.f66034i.mo77020a(activity, map2, str2, (String) AbstractC19247k.m78325a(map2, "extra_scenario", ""), str);
        } catch (Exception e) {
            e.printStackTrace();
            C18180q c18180q2 = c17856j.f66031f;
            if (c18180q2 != null) {
                C19202e.m78157a().m78162a(new RunnableC18178o(c18180q2, new C17633f("-9999", e.getMessage())));
            }
        }
    }

    public void load(SDMAdRequest sDMAdRequest) {
        synchronized (this.mLock) {
            try {
                if (this.isLoading) {
                    C19202e.m78157a().m78162a(new RunnableC18531x(this));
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
