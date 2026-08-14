package com.smartdigimkt.p1310d2;

import android.widget.RelativeLayout;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseG2CV2View;
import com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.FingerG2CV2View;

/* JADX INFO: renamed from: com.smartdigimkt.d2.a0 */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17651a0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseG2CV2View f65473a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C17663e0 f65474b;

    public RunnableC17651a0(C17663e0 c17663e0, FingerG2CV2View fingerG2CV2View) {
        this.f65474b = c17663e0;
        this.f65473a = fingerG2CV2View;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RelativeLayout relativeLayout = this.f65474b.f65495d;
        if (relativeLayout == null || relativeLayout.getMeasuredHeight() <= AbstractC19247k.m78321a(this.f65474b.f65492a, 90.0f)) {
            return;
        }
        ((FingerG2CV2View) this.f65473a).setFingerViewMode(506);
    }
}
