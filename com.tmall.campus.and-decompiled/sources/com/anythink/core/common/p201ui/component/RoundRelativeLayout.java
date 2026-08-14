package com.anythink.core.common.p201ui.component;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.anythink.core.common.p202v.C5180ak;

/* JADX INFO: loaded from: classes2.dex */
public class RoundRelativeLayout extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    int f17454a;

    public RoundRelativeLayout(Context context) {
        this(context, null);
    }

    public RoundRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f17454a = dip2px(context, 4.0f);
    }

    public RoundRelativeLayout(Context context, AttributeSet attributeSet, int i) {
        this(context);
    }

    /* JADX INFO: renamed from: a */
    private void m14187a(Context context) {
        this.f17454a = dip2px(context, 4.0f);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
        super.draw(canvas);
        C5180ak.m14357a(canvas, getWidth(), getHeight(), this.f17454a);
        canvas.restoreToCount(iSaveLayer);
    }

    public static int dip2px(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
