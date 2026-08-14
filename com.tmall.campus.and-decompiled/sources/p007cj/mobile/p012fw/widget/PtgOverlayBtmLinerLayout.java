package p007cj.mobile.p012fw.widget;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.widget.LinearLayout;

/* JADX INFO: loaded from: classes.dex */
public class PtgOverlayBtmLinerLayout extends LinearLayout {
    public PtgOverlayBtmLinerLayout(Context context) {
        super(context);
        m1289_a();
    }

    public PtgOverlayBtmLinerLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m1289_a();
    }

    public PtgOverlayBtmLinerLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m1289_a();
    }

    /* JADX INFO: renamed from: _a */
    public final void m1289_a() {
        try {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
            gradientDrawable.setColors(new int[]{0, Integer.MIN_VALUE});
            gradientDrawable.setShape(0);
            setBackground(gradientDrawable);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
