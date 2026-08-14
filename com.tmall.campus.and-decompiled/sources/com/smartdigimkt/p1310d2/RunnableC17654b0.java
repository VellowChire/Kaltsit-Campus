package com.smartdigimkt.p1310d2;

import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.FullOrientationG2CV2View;

/* JADX INFO: renamed from: com.smartdigimkt.d2.b0 */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17654b0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ FullOrientationG2CV2View f65476a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C17663e0 f65477b;

    public RunnableC17654b0(C17663e0 c17663e0, FullOrientationG2CV2View fullOrientationG2CV2View) {
        this.f65477b = c17663e0;
        this.f65476a = fullOrientationG2CV2View;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C17663e0 c17663e0 = this.f65477b;
        if (c17663e0.f65495d != null) {
            int iM78321a = AbstractC19247k.m78321a(c17663e0.f65492a, 120.0f);
            int iMin = Math.min(this.f65477b.f65495d.getMeasuredWidth(), this.f65477b.f65495d.getMeasuredHeight());
            if (iMin < iM78321a) {
                this.f65476a.updateSize(iMin);
                this.f65477b.f65496e.setVisibility(0);
            }
        }
    }
}
