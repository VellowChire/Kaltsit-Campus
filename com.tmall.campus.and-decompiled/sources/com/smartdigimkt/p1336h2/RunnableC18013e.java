package com.smartdigimkt.p1336h2;

import com.smartdigimkt.sdk.basead.p1406ui.improveclick.ambience.BubbleDropAnimView;

/* JADX INFO: renamed from: com.smartdigimkt.h2.e */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18013e implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BubbleDropAnimView f66586a;

    public RunnableC18013e(BubbleDropAnimView bubbleDropAnimView) {
        this.f66586a = bubbleDropAnimView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BubbleDropAnimView bubbleDropAnimView = this.f66586a;
        bubbleDropAnimView.f69803e = bubbleDropAnimView.f69800b.getMeasuredHeight();
        this.f66586a.m77840a();
    }
}
