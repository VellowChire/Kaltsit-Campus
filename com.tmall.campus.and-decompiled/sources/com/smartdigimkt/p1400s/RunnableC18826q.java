package com.smartdigimkt.p1400s;

import com.anythink.core.common.inner.p124b.C4691b;
import com.smartdigimkt.p1292a5.C17510t;
import com.smartdigimkt.p1332g4.AbstractC17996b;
import com.smartdigimkt.p1371n1.AbstractC18305d;
import com.smartdigimkt.p1371n1.C18314m;

/* JADX INFO: renamed from: com.smartdigimkt.s.q */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18826q implements Runnable {
    final /* synthetic */ C18828s this$1;
    final /* synthetic */ AbstractC18305d val$ownBaseAd;

    public RunnableC18826q(C18828s c18828s, AbstractC18305d abstractC18305d) {
        this.this$1 = c18828s;
        this.val$ownBaseAd = abstractC18305d;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!(this.val$ownBaseAd instanceof C18314m)) {
            if (this.this$1.this$0.mDevListener != null) {
                this.this$1.this$0.mDevListener.onAdLoadFail(AbstractC17996b.m77003a(C4691b.f13849d, "Ad is loaded but not match type."));
            }
        } else if (this.this$1.this$0.mDevListener != null) {
            this.this$1.this$0.mNativeAdImp = new C17510t((C18314m) this.val$ownBaseAd);
            this.this$1.this$0.mDevListener.onAdLoaded(this.this$1.this$0.mNativeAdImp);
        }
    }
}
