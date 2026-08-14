package com.kwad.sdk.api.core.lifecycle;

import androidx.annotation.Keep;
import androidx.lifecycle.LifecycleObserver;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public class KsLifecycleObserver {
    LifecycleObserver mBase;

    public void setBase(LifecycleObserver lifecycleObserver) {
        this.mBase = lifecycleObserver;
    }

    public LifecycleObserver getBase() {
        return this.mBase;
    }
}
