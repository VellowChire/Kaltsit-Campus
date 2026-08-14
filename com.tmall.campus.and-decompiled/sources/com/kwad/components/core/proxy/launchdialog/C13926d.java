package com.kwad.components.core.proxy.launchdialog;

import androidx.lifecycle.Lifecycle;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: renamed from: com.kwad.components.core.proxy.launchdialog.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C13926d {
    private final Lifecycle.Event ajg;
    private final long ajh = System.currentTimeMillis();

    public C13926d(Lifecycle.Event event) {
        this.ajg = event;
    }

    public final String toString() {
        return "LifecycleStamp{mEvent=" + this.ajg + ", mEventTimestamp=" + this.ajh + DinamicTokenizer.TokenRBR;
    }

    /* JADX INFO: renamed from: vH */
    public final Lifecycle.Event m64573vH() {
        return this.ajg;
    }

    /* JADX INFO: renamed from: vI */
    public final long m64574vI() {
        return this.ajh;
    }
}
