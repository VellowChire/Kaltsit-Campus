package com.smartdigimkt.sdk.api.format.myoffer;

import android.content.Context;
import com.smartdigimkt.p1292a5.AbstractC17508r;
import com.smartdigimkt.p1292a5.C17507q;
import com.smartdigimkt.p1292a5.C17510t;
import com.smartdigimkt.p1292a5.InterfaceC17505o;
import com.smartdigimkt.p1292a5.RunnableC17506p;
import com.smartdigimkt.p1371n1.AbstractC18305d;
import com.smartdigimkt.p1400s.C18828s;
import com.smartdigimkt.p1400s.RunnableC18829t;
import com.smartdigimkt.p1419v.AbstractC19057f;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.sdk.api.SDMAdRequest;
import com.smartdigimkt.sdk.api.format.SDMNativeAd;
import com.smartdigimkt.sdk.api.format.SDMNativeLoadListener;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class SDMMyOfferNative extends AbstractC17508r {
    protected Context mContext;
    private SDMNativeLoadListener mDevListener;
    private C17510t mNativeAdImp;
    protected String mPlacementId;
    private C17507q mSdmAdLoadManager;
    private volatile boolean isLoading = false;
    private InterfaceC17505o mLoadListener = new C18828s(this);

    public SDMMyOfferNative(Context context, String str) {
        this.mPlacementId = str;
        if (context != null) {
            this.mContext = context.getApplicationContext();
        }
        this.mSdmAdLoadManager = new C17507q(0, str);
    }

    public Map<String, Object> getExtraInfoMap() {
        AbstractC18305d abstractC18305d = this.mCacheAd;
        if (abstractC18305d != null) {
            return AbstractC19057f.m77971a(abstractC18305d.f67888e);
        }
        return null;
    }

    public int getFormat() {
        return 0;
    }

    public SDMNativeAd getNativeAd() {
        return this.mNativeAdImp;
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

    public void setListener(SDMNativeLoadListener sDMNativeLoadListener) {
        this.mDevListener = sDMNativeLoadListener;
    }

    public void load(SDMAdRequest sDMAdRequest) {
        synchronized (this.mLock) {
            try {
                if (this.isLoading) {
                    C19202e.m78157a().m78162a(new RunnableC18829t(this));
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
}
