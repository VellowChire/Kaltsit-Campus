package com.smartdigimkt.sdk.basead.p1406ui.animplayerview.viewpager;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: classes6.dex */
public class CircleIndicatorView extends View {

    /* JADX INFO: renamed from: a */
    public boolean f69604a;

    /* JADX INFO: renamed from: b */
    public final Path f69605b;

    public CircleIndicatorView(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        int width = getWidth() / 2;
        int height = getHeight() / 2;
        int iMin = Math.min(width, height);
        this.f69605b.reset();
        this.f69605b.addCircle(width, height, iMin, Path.Direction.CCW);
        canvas.clipPath(this.f69605b);
        canvas.drawColor(this.f69604a ? -7829368 : -1);
        canvas.restore();
    }

    public void setSelectStatus(boolean z) {
        this.f69604a = z;
        invalidate();
    }

    public CircleIndicatorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CircleIndicatorView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f69605b = new Path();
    }
}
