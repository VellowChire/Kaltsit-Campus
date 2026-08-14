package com.smartdigimkt.p1394r;

import com.smartdigimkt.p1292a5.AbstractC17504n;
import com.smartdigimkt.p1292a5.InterfaceC17505o;
import com.smartdigimkt.p1323f1.AbstractC17852f;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.format.SDMNative;

/* JADX INFO: renamed from: com.smartdigimkt.r.s */
/* JADX INFO: loaded from: classes6.dex */
public final class C18526s implements InterfaceC17505o {
    final /* synthetic */ SDMNative this$0;

    public C18526s(SDMNative sDMNative) {
        this.this$0 = sDMNative;
    }

    @Override // com.smartdigimkt.p1292a5.InterfaceC17505o
    public void onAdLoadFail(AdError adError) {
        this.this$0.printAdStatusLog("request_result", "fail", adError != null ? adError.getErrorInfo() : "", adError);
        synchronized (((AbstractC17504n) this.this$0).mLock) {
            this.this$0.isLoading = false;
        }
        C19202e.m78157a().m78162a(new RunnableC18525r(this, adError));
    }

    @Override // com.smartdigimkt.p1292a5.InterfaceC17505o
    public void onAdLoaded(AbstractC17852f abstractC17852f) {
        this.this$0.printAdStatusLog("request_result", "success", "");
        synchronized (((AbstractC17504n) this.this$0).mLock) {
            this.this$0.isLoading = false;
        }
        C19202e.m78157a().m78162a(new RunnableC18524q(this, abstractC17852f));
    }
}
