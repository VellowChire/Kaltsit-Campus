package com.smartdigimkt.p1396r1;

import android.view.animation.Interpolator;
import com.smartdigimkt.sdk.basead.p1406ui.BaseShakeView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.i1 */
/* JADX INFO: loaded from: classes6.dex */
public final class InterpolatorC18638i1 implements Interpolator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseShakeView f68602a;

    public InterpolatorC18638i1(BaseShakeView baseShakeView) {
        this.f68602a = baseShakeView;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        if ((this.f68602a.f69140c / 2) % 3 == 0) {
            return 0.0f;
        }
        return f;
    }
}
