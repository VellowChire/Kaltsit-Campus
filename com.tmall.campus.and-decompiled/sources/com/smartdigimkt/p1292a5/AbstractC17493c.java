package com.smartdigimkt.p1292a5;

import com.smartdigimkt.p1411t3.C18969g;
import com.smartdigimkt.p1411t3.InterfaceC18963a;
import com.smartdigimkt.p1411t3.InterfaceRunnableC18964b;
import com.smartdigimkt.sdk.api.AdError;

/* JADX INFO: renamed from: com.smartdigimkt.a5.c */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC17493c implements InterfaceC17505o {
    private String mRequestId;
    private volatile boolean mHasReturn = false;
    private volatile boolean isAdTimeout = false;
    private final InterfaceC18963a timeOutHandler = C18969g.m77886a().f70062a;
    private final InterfaceRunnableC18964b timeoutRunnable = new C17491b(this);

    @Override // com.smartdigimkt.p1292a5.InterfaceC17505o
    public void onAdLoadFail(AdError adError) {
        this.timeOutHandler.mo77881a(this.timeoutRunnable);
        if (this.mHasReturn) {
            return;
        }
        this.mHasReturn = true;
        onAdLoadFail(this.mRequestId, adError);
    }

    public abstract void onAdLoadFail(String str, AdError adError);

    @Override // com.smartdigimkt.p1292a5.InterfaceC17505o
    public void onAdLoaded(Object obj) {
        this.timeOutHandler.mo77881a(this.timeoutRunnable);
        if (this.mHasReturn) {
            return;
        }
        this.mHasReturn = true;
        onAdLoaded(this.mRequestId, this.isAdTimeout, obj);
    }

    public abstract void onAdLoaded(String str, boolean z, Object obj);

    public abstract void onTimeout(String str);

    public void setRequestId(String str) {
        this.mRequestId = str;
    }

    public void startCountDown(long j) {
        this.timeOutHandler.mo77882a(this.timeoutRunnable, j);
    }
}
