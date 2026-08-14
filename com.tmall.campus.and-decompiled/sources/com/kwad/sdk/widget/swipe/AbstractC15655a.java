package com.kwad.sdk.widget.swipe;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: renamed from: com.kwad.sdk.widget.swipe.a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC15655a {
    private boolean btP;

    /* JADX INFO: renamed from: XR */
    public abstract boolean m71538XR();

    /* JADX INFO: renamed from: XS */
    public abstract boolean m71539XS();

    /* JADX INFO: renamed from: b */
    public final boolean m71540b(View view, MotionEvent motionEvent) {
        return !this.btP && m71538XR();
    }

    /* JADX INFO: renamed from: c */
    public final boolean m71541c(View view, MotionEvent motionEvent) {
        return !this.btP && m71539XS();
    }
}
