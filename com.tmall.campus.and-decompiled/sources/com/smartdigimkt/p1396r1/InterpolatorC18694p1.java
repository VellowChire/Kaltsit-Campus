package com.smartdigimkt.p1396r1;

import android.view.animation.Interpolator;
import com.smartdigimkt.sdk.basead.p1406ui.BaseShakeView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.p1 */
/* JADX INFO: loaded from: classes6.dex */
public final class InterpolatorC18694p1 implements Interpolator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseShakeView f68674a;

    public InterpolatorC18694p1(BaseShakeView baseShakeView) {
        this.f68674a = baseShakeView;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        if (this.f68674a.f69140c % 3 == 2) {
            return 0.0f;
        }
        return f;
    }
}
