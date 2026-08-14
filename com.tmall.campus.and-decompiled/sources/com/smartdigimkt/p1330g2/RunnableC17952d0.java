package com.smartdigimkt.p1330g2;

import com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.TwistG2CV2View;

/* JADX INFO: renamed from: com.smartdigimkt.g2.d0 */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17952d0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17956f0 f66461a;

    public RunnableC17952d0(C17956f0 c17956f0) {
        this.f66461a = c17956f0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TwistG2CV2View twistG2CV2View = this.f66461a.f66471i;
        if (twistG2CV2View != null) {
            twistG2CV2View.registerGyroscopeAfterShowNotified();
        }
    }
}
