package p007cj.mobile.p013jt.core.p014ui.widget;

import android.animation.TypeEvaluator;
import android.graphics.PointF;

/* JADX INFO: renamed from: cj.mobile.jt.core.ui.widget.n0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2608n0 implements TypeEvaluator {
    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f, Object obj, Object obj2) {
        PointF pointF = (PointF) obj;
        PointF pointF2 = (PointF) obj2;
        float f2 = pointF.x;
        float f3 = ((pointF2.x - f2) * f) + f2;
        float f4 = pointF.y;
        return new PointF(f3, ((pointF2.y - f4) * f) + f4);
    }
}
