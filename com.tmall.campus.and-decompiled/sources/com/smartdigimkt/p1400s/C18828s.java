package com.smartdigimkt.p1400s;

import com.smartdigimkt.p1292a5.AbstractC17508r;
import com.smartdigimkt.p1292a5.InterfaceC17505o;
import com.smartdigimkt.p1371n1.AbstractC18305d;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.format.myoffer.SDMMyOfferNative;

/* JADX INFO: renamed from: com.smartdigimkt.s.s */
/* JADX INFO: loaded from: classes6.dex */
public final class C18828s implements InterfaceC17505o {
    final /* synthetic */ SDMMyOfferNative this$0;

    public C18828s(SDMMyOfferNative sDMMyOfferNative) {
        this.this$0 = sDMMyOfferNative;
    }

    @Override // com.smartdigimkt.p1292a5.InterfaceC17505o
    public void onAdLoadFail(AdError adError) {
        synchronized (((AbstractC17508r) this.this$0).mLock) {
            this.this$0.isLoading = false;
        }
        C19202e.m78157a().m78162a(new RunnableC18827r(this, adError));
    }

    @Override // com.smartdigimkt.p1292a5.InterfaceC17505o
    public void onAdLoaded(AbstractC18305d abstractC18305d) {
        synchronized (((AbstractC17508r) this.this$0).mLock) {
            this.this$0.isLoading = false;
        }
        C19202e.m78157a().m78162a(new RunnableC18826q(this, abstractC18305d));
    }
}
