package p007cj.mobile.p012fw.widget;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.widget.LinearLayout;

/* JADX INFO: loaded from: classes.dex */
public class PtgOverlayTopLinerLayout extends LinearLayout {
    public PtgOverlayTopLinerLayout(Context context) {
        super(context);
        m1290_a();
    }

    public PtgOverlayTopLinerLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m1290_a();
    }

    public PtgOverlayTopLinerLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m1290_a();
    }

    /* JADX INFO: renamed from: _a */
    public final void m1290_a() {
        try {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
            gradientDrawable.setColors(new int[]{Integer.MIN_VALUE, 0});
            gradientDrawable.setShape(0);
            setBackground(gradientDrawable);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
