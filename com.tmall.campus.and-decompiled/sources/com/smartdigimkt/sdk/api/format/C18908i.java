package com.smartdigimkt.sdk.api.format;

import com.smartdigimkt.p1292a5.AbstractC17493c;
import com.smartdigimkt.p1292a5.AbstractC17504n;
import com.smartdigimkt.p1323f1.AbstractC17852f;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.sdk.api.AdError;

/* JADX INFO: renamed from: com.smartdigimkt.sdk.api.format.i */
/* JADX INFO: loaded from: classes6.dex */
public final class C18908i extends AbstractC17493c {
    final /* synthetic */ RunnableC18909j this$1;

    public C18908i(RunnableC18909j runnableC18909j) {
        this.this$1 = runnableC18909j;
    }

    @Override // com.smartdigimkt.p1292a5.AbstractC17493c
    public void onAdLoadFail(String str, AdError adError) {
        this.this$1.this$0.printAdStatusLog("request_result", "fail", adError != null ? adError.getErrorInfo() : "", adError);
        synchronized (((AbstractC17504n) this.this$1.this$0).mLock) {
            this.this$1.this$0.isLoading = false;
        }
        C19202e.m78157a().m78162a(new RunnableC18906g(this, adError));
    }

    @Override // com.smartdigimkt.p1292a5.AbstractC17493c
    public void onTimeout(String str) {
        this.this$1.this$0.printAdStatusLog("request_result", "timeout", "");
        C19202e.m78157a().m78162a(new RunnableC18907h(this));
    }

    @Override // com.smartdigimkt.p1292a5.AbstractC17493c
    public void onAdLoaded(String str, boolean z, AbstractC17852f abstractC17852f) {
        synchronized (((AbstractC17504n) this.this$1.this$0).mLock) {
            this.this$1.this$0.isLoading = false;
            ((AbstractC17504n) this.this$1.this$0).mCacheAd = abstractC17852f;
        }
        this.this$1.this$0.printAdStatusLog("request_result", "success", "");
        C19202e.m78157a().m78162a(new RunnableC18905f(this, z));
    }
}
