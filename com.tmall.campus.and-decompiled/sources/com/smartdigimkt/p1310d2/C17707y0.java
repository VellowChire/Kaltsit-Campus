package com.smartdigimkt.p1310d2;

import android.animation.ValueAnimator;
import com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.PuzzleV2G2CV2View;

/* JADX INFO: renamed from: com.smartdigimkt.d2.y0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C17707y0 implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PuzzleV2G2CV2View f65560a;

    public C17707y0(PuzzleV2G2CV2View puzzleV2G2CV2View) {
        this.f65560a = puzzleV2G2CV2View;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        PuzzleV2G2CV2View puzzleV2G2CV2View = this.f65560a;
        if (puzzleV2G2CV2View.f69745s != iIntValue) {
            puzzleV2G2CV2View.f69745s = iIntValue;
            puzzleV2G2CV2View.f69740n.setProgress(iIntValue);
        }
    }
}
