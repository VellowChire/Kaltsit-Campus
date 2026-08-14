package com.smartdigimkt.sdk.basead.p1406ui.component;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.smartdigimkt.p1423v3.AbstractC19107d;

/* JADX INFO: loaded from: classes6.dex */
public class RoundFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public int f69620a;

    public RoundFrameLayout(Context context) {
        super(context);
        this.f69620a = dip2px(getContext(), 10.0f);
    }

    public static int dip2px(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
        super.dispatchDraw(canvas);
        AbstractC19107d.m78050a(canvas, getWidth(), getHeight(), this.f69620a);
        canvas.restoreToCount(iSaveLayer);
    }

    public void setRadius(int i) {
        this.f69620a = dip2px(getContext(), i);
        postInvalidate();
    }

    public RoundFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f69620a = dip2px(getContext(), 10.0f);
    }

    public RoundFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f69620a = dip2px(getContext(), 10.0f);
    }
}
