package com.smartdigimkt.p1310d2;

import android.widget.RelativeLayout;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.GestureG2CV2View;

/* JADX INFO: renamed from: com.smartdigimkt.d2.w */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17702w implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ GestureG2CV2View f65555a;

    public RunnableC17702w(GestureG2CV2View gestureG2CV2View) {
        this.f65555a = gestureG2CV2View;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f65555a.getMeasuredWidth() < AbstractC19247k.m78321a(this.f65555a.getContext(), 182.0f)) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f65555a.f69700i.getLayoutParams();
            layoutParams.width = -1;
            this.f65555a.f69700i.setLayoutParams(layoutParams);
        }
        this.f65555a.f69700i.setVisibility(0);
    }
}
