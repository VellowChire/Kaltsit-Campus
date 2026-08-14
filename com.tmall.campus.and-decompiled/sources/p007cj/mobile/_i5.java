package p007cj.mobile;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;

/* JADX INFO: loaded from: classes.dex */
public final class _i5 implements _d9 {
    @Override // p007cj.mobile._d9
    /* JADX INFO: renamed from: _a */
    public final GradientDrawable mo557_a(Context context) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(TypedValue.applyDimension(1, 100.0f, context.getResources().getDisplayMetrics()));
        gradientDrawable.setColor(1883390530);
        gradientDrawable.setStroke((int) TypedValue.applyDimension(1, 2.0f, context.getResources().getDisplayMetrics()), 1895825407);
        return gradientDrawable;
    }
}
