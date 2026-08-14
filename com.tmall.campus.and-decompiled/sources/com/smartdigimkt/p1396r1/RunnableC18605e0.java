package com.smartdigimkt.p1396r1;

import android.view.ViewGroup;
import com.smartdigimkt.sdk.basead.p1406ui.BaseMediaATView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.e0 */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18605e0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseMediaATView f68561a;

    public RunnableC18605e0(BaseMediaATView baseMediaATView) {
        this.f68561a = baseMediaATView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BaseMediaATView baseMediaATView = this.f68561a;
        baseMediaATView.f69077f = baseMediaATView.getMeasuredWidth();
        this.f68561a.m77741a();
        BaseMediaATView baseMediaATView2 = this.f68561a;
        if (baseMediaATView2.getParent() != null) {
            ViewGroup.LayoutParams layoutParams = baseMediaATView2.getLayoutParams();
            layoutParams.width = baseMediaATView2.getMediaViewWidth();
            layoutParams.height = baseMediaATView2.getMediaViewHeight();
            baseMediaATView2.setLayoutParams(layoutParams);
            baseMediaATView2.postInvalidate();
        }
    }
}
