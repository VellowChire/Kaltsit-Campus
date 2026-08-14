package com.smartdigimkt.p1396r1;

import android.view.animation.Interpolator;
import com.smartdigimkt.sdk.basead.p1406ui.BaseShakeView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.s1 */
/* JADX INFO: loaded from: classes6.dex */
public final class InterpolatorC18715s1 implements Interpolator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseShakeView f68704a;

    public InterpolatorC18715s1(BaseShakeView baseShakeView) {
        this.f68704a = baseShakeView;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        if (this.f68704a.f69140c % 3 == 2) {
            return 0.0f;
        }
        return f;
    }
}
