package com.smartdigimkt.p1396r1;

import com.smartdigimkt.sdk.basead.p1406ui.PanelView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.o2 */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18687o2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AnimationAnimationListenerC18695p2 f68665a;

    public RunnableC18687o2(AnimationAnimationListenerC18695p2 animationAnimationListenerC18695p2) {
        this.f68665a = animationAnimationListenerC18695p2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        super/*com.smartdigimkt.sdk.basead.ui.BaseScreenATView*/.mo77773z();
        PanelView panelView = this.f68665a.f68676b.f69225C0;
        if (panelView != null) {
            panelView.setVisibility(8);
        }
    }
}
