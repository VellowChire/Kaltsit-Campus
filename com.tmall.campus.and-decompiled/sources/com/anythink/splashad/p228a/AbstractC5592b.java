package com.anythink.splashad.p228a;

import com.anythink.core.api.AdError;
import com.anythink.core.common.p117d.InterfaceC4551a;
import com.anythink.core.common.p190t.C5129d;
import com.anythink.core.common.p190t.InterfaceC5126a;
import com.anythink.core.common.p190t.InterfaceRunnableC5127b;

/* JADX INFO: renamed from: com.anythink.splashad.a.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5592b implements InterfaceC4551a {
    private String mRequestId;
    private volatile boolean mHasReturn = false;
    private volatile boolean isAdTimeout = false;
    private final InterfaceC5126a timeOutHandler = C5129d.m13894a();
    private final InterfaceRunnableC5127b timeoutRunnable = new InterfaceRunnableC5127b() { // from class: com.anythink.splashad.a.b.1
        @Override // java.lang.Runnable
        public final void run() {
            if (AbstractC5592b.this.mHasReturn) {
                return;
            }
            AbstractC5592b.this.isAdTimeout = true;
            AbstractC5592b abstractC5592b = AbstractC5592b.this;
            abstractC5592b.onTimeout(abstractC5592b.mRequestId);
        }
    };

    public abstract void onAdLoaded(String str, boolean z);

    public abstract void onNoAdError(String str, AdError adError);

    public abstract void onTimeout(String str);

    public void startCountDown(int i) {
        this.timeOutHandler.mo13889a(this.timeoutRunnable, i, false);
    }

    public void setRequestId(String str) {
        this.mRequestId = str;
    }

    @Override // com.anythink.core.common.p117d.InterfaceC4551a
    public void onAdLoaded() {
        this.timeOutHandler.mo13887a(this.timeoutRunnable);
        if (this.mHasReturn) {
            return;
        }
        this.mHasReturn = true;
        onAdLoaded(this.mRequestId, this.isAdTimeout);
    }

    @Override // com.anythink.core.common.p117d.InterfaceC4551a
    public void onAdLoadFail(AdError adError) {
        this.timeOutHandler.mo13887a(this.timeoutRunnable);
        if (this.mHasReturn) {
            return;
        }
        this.mHasReturn = true;
        onNoAdError(this.mRequestId, adError);
    }
}
