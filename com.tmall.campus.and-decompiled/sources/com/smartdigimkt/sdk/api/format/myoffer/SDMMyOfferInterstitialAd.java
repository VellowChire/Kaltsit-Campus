package com.smartdigimkt.sdk.api.format.myoffer;

import android.app.Activity;
import android.content.Context;
import com.anythink.core.common.inner.p124b.C4691b;
import com.smartdigimkt.p1292a5.AbstractC17508r;
import com.smartdigimkt.p1292a5.C17507q;
import com.smartdigimkt.p1292a5.InterfaceC17505o;
import com.smartdigimkt.p1292a5.RunnableC17506p;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1332g4.AbstractC17996b;
import com.smartdigimkt.p1343i3.C18072a;
import com.smartdigimkt.p1359l1.AbstractC18165b;
import com.smartdigimkt.p1359l1.InterfaceC18170g;
import com.smartdigimkt.p1371n1.AbstractC18305d;
import com.smartdigimkt.p1371n1.C18306e;
import com.smartdigimkt.p1371n1.C18307f;
import com.smartdigimkt.p1400s.C18823n;
import com.smartdigimkt.p1400s.C18825p;
import com.smartdigimkt.p1400s.RunnableC18824o;
import com.smartdigimkt.p1419v.AbstractC19057f;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1442y4.AbstractC19244h;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.api.SDMAdRequest;
import com.smartdigimkt.sdk.api.format.SDMInterstitialListener;
import com.smartdigimkt.sdk.basead.p1406ui.BaseATActivity;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class SDMMyOfferInterstitialAd extends AbstractC17508r {
    protected Context mContext;
    private SDMInterstitialListener mDevListener;
    protected String mPlacementId;
    private C17507q mSdmAdLoadManager;
    private volatile boolean isLoading = false;
    private InterfaceC17505o mLoadListener = new C18823n(this);

    public SDMMyOfferInterstitialAd(Context context, String str) {
        this.mPlacementId = str;
        if (context != null) {
            this.mContext = context.getApplicationContext();
        }
        this.mSdmAdLoadManager = new C17507q(3, str);
    }

    public Map<String, Object> getExtraInfoMap() {
        AbstractC18305d abstractC18305d = this.mCacheAd;
        if (abstractC18305d != null) {
            return AbstractC19057f.m77971a(abstractC18305d.f67888e);
        }
        return null;
    }

    public int getFormat() {
        return 3;
    }

    public String getPlacementId() {
        return this.mPlacementId;
    }

    public void load() {
        load(null);
    }

    @Override // com.smartdigimkt.p1292a5.AbstractC17508r
    public void onDestroy() {
        this.mDevListener = null;
    }

    public void setListener(SDMInterstitialListener sDMInterstitialListener) {
        this.mDevListener = sDMInterstitialListener;
    }

    public void show(Activity activity) {
        show(activity, null);
    }

    public void load(SDMAdRequest sDMAdRequest) {
        synchronized (this.mLock) {
            try {
                if (this.isLoading) {
                    C19202e.m78157a().m78162a(new RunnableC18824o(this));
                    return;
                }
                if (checkReady()) {
                    this.mLoadListener.onAdLoaded(this.mCacheAd);
                    return;
                }
                this.isLoading = true;
                C17507q c17507q = this.mSdmAdLoadManager;
                Context context = this.mContext;
                InterfaceC17505o interfaceC17505o = this.mLoadListener;
                c17507q.getClass();
                C19202e.m78157a().m78165c(new RunnableC17506p(c17507q, context, 0, sDMAdRequest, interfaceC17505o));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void show(Activity activity, Map<String, Object> map) {
        if (!checkReady()) {
            SDMInterstitialListener sDMInterstitialListener = this.mDevListener;
            if (sDMInterstitialListener != null) {
                sDMInterstitialListener.onAdShowFail(AbstractC17996b.m77003a("20002", "show fail without ad cache"));
                return;
            }
            return;
        }
        notifyShow();
        AbstractC18305d abstractC18305d = this.mCacheAd;
        if (!(abstractC18305d instanceof C18307f)) {
            SDMInterstitialListener sDMInterstitialListener2 = this.mDevListener;
            if (sDMInterstitialListener2 != null) {
                sDMInterstitialListener2.onAdShowFail(AbstractC17996b.m77003a("20002", "show fail by " + this.mCacheAd));
                return;
            }
            return;
        }
        ((C18307f) abstractC18305d).f67893g = new C18825p(this);
        C18307f c18307f = (C18307f) this.mCacheAd;
        c18307f.getClass();
        try {
            if (c18307f.f67884a == null) {
                InterfaceC18170g interfaceC18170g = c18307f.f67893g;
                if (interfaceC18170g != null) {
                    interfaceC18170g.onShowFailed(new C17633f(C4691b.f13854i, C4691b.f13820H));
                }
            } else {
                String str = (String) AbstractC19247k.m78325a(c18307f.f67889f, "extra_scenario", "");
                String str2 = c18307f.f67885b.f66593f;
                int iM78310y = AbstractC19244h.m78310y(activity);
                String str3 = c18307f.f67885b.f66588a + c18307f.f67886c + System.currentTimeMillis();
                AbstractC18165b.f67549a.f67555a.put(str3, new C18306e(c18307f, str3));
                C18072a c18072a = new C18072a();
                c18072a.f66732c = c18307f.f67888e;
                c18072a.f66733d = str3;
                c18072a.f66730a = 3;
                c18072a.f66735f = c18307f.f67885b;
                c18072a.f66734e = iM78310y;
                c18072a.f66731b = str;
                BaseATActivity.m77716a(activity, c18072a);
            }
        } catch (Exception e) {
            e.printStackTrace();
            InterfaceC18170g interfaceC18170g2 = c18307f.f67893g;
            if (interfaceC18170g2 != null) {
                interfaceC18170g2.onShowFailed(new C17633f("-9999", e.getMessage()));
            }
        }
    }
}
