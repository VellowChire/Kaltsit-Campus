package com.smartdigimkt.p1394r;

import com.anythink.core.common.inner.p124b.C4691b;
import com.smartdigimkt.p1292a5.C17513w;
import com.smartdigimkt.p1323f1.AbstractC17852f;
import com.smartdigimkt.p1323f1.C17855i;
import com.smartdigimkt.p1332g4.AbstractC17996b;

/* JADX INFO: renamed from: com.smartdigimkt.r.q */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18524q implements Runnable {
    final /* synthetic */ C18526s this$1;
    final /* synthetic */ AbstractC17852f val$ownBaseAd;

    public RunnableC18524q(C18526s c18526s, AbstractC17852f abstractC17852f) {
        this.this$1 = c18526s;
        this.val$ownBaseAd = abstractC17852f;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!(this.val$ownBaseAd instanceof C17855i)) {
            if (this.this$1.this$0.mDevListener != null) {
                this.this$1.this$0.mDevListener.onAdLoadFail(AbstractC17996b.m77003a(C4691b.f13849d, "Ad is loaded but not match type."));
            }
        } else if (this.this$1.this$0.mDevListener != null) {
            this.this$1.this$0.mNativeAdImp = new C17513w((C17855i) this.val$ownBaseAd);
            this.this$1.this$0.mDevListener.onAdLoaded(this.this$1.this$0.mNativeAdImp);
        }
    }
}
