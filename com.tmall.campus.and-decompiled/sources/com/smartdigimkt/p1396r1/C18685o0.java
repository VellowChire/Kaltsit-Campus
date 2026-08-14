package com.smartdigimkt.p1396r1;

import android.animation.ValueAnimator;
import com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView;
import com.smartdigimkt.sdk.basead.p1406ui.FullScreenHeaderPanelView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.o0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18685o0 implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseScreenATView f68663a;

    public C18685o0(BaseScreenATView baseScreenATView) {
        this.f68663a = baseScreenATView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        FullScreenHeaderPanelView fullScreenHeaderPanelView = this.f68663a.f69118n0;
        if (fullScreenHeaderPanelView != null) {
            fullScreenHeaderPanelView.setAlpha(fFloatValue);
        }
    }
}
