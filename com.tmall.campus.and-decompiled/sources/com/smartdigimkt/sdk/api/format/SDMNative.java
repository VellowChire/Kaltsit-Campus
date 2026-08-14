package com.smartdigimkt.sdk.api.format;

import android.content.Context;
import com.smartdigimkt.p1292a5.AbstractC17504n;
import com.smartdigimkt.p1292a5.C17503m;
import com.smartdigimkt.p1292a5.C17513w;
import com.smartdigimkt.p1292a5.InterfaceC17505o;
import com.smartdigimkt.p1292a5.RunnableC17502l;
import com.smartdigimkt.p1394r.C18526s;
import com.smartdigimkt.p1394r.RunnableC18527t;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.sdk.api.SDMAdRequest;

/* JADX INFO: loaded from: classes6.dex */
public class SDMNative extends AbstractC17504n {
    protected Context mContext;
    private SDMNativeLoadListener mDevListener;
    private C17513w mNativeAdImp;
    protected String mPlacementId;
    private C17503m mSdmAdLoadManager;
    private volatile boolean isLoading = false;
    private InterfaceC17505o mLoadListener = new C18526s(this);

    public SDMNative(Context context, String str) {
        this.mPlacementId = str;
        if (context != null) {
            this.mContext = context.getApplicationContext();
        }
        this.mSdmAdLoadManager = new C17503m(0, str);
    }

    @Override // com.smartdigimkt.p1292a5.AbstractC17504n
    public int getFormat() {
        return 0;
    }

    public SDMNativeAd getNativeAd() {
        return this.mNativeAdImp;
    }

    @Override // com.smartdigimkt.p1292a5.AbstractC17504n
    public String getPlacementId() {
        return this.mPlacementId;
    }

    public void load() {
        load(null);
    }

    @Override // com.smartdigimkt.p1292a5.AbstractC17504n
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
                    C19202e.m78157a().m78162a(new RunnableC18527t(this));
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
