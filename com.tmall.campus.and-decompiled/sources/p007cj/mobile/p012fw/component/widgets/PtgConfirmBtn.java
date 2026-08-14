package p007cj.mobile.p012fw.component.widgets;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public class PtgConfirmBtn extends TextView {
    public PtgConfirmBtn(Context context) {
        super(context);
        m1270_a();
    }

    public PtgConfirmBtn(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m1270_a();
    }

    public PtgConfirmBtn(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m1270_a();
    }

    /* JADX INFO: renamed from: _a */
    public final void m1270_a() {
        setGravity(17);
        Context context = getContext();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(TypedValue.applyDimension(1, 45.0f, context.getResources().getDisplayMetrics()));
        gradientDrawable.setColor(Color.parseColor("#E83647"));
        gradientDrawable.setStroke(0, Color.parseColor("#E83647"));
        setBackground(gradientDrawable);
    }
}
