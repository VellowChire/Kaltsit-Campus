package com.smartdigimkt.p1310d2;

import android.widget.RelativeLayout;
import com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.PicVerifyG2CV2View;

/* JADX INFO: renamed from: com.smartdigimkt.d2.p0 */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17689p0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17691q0 f65542a;

    public RunnableC17689p0(C17691q0 c17691q0) {
        this.f65542a = c17691q0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((RelativeLayout.LayoutParams) this.f65542a.f65545b.f69727i.getLayoutParams()).setMargins(0, (this.f65542a.f65544a / 2) + (this.f65542a.f65545b.getMeasuredHeight() / 2), 0, 0);
        this.f65542a.f65545b.f69727i.setVisibility(0);
        PicVerifyG2CV2View.m77826a(this.f65542a.f65545b);
    }
}
