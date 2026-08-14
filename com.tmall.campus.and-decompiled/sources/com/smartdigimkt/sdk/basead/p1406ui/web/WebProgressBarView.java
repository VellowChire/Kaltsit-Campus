package com.smartdigimkt.sdk.basead.p1406ui.web;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: classes6.dex */
public class WebProgressBarView extends View {

    /* JADX INFO: renamed from: a */
    public int f69887a;

    /* JADX INFO: renamed from: b */
    public int f69888b;

    /* JADX INFO: renamed from: c */
    public Paint f69889c;

    public WebProgressBarView(Context context) {
        super(context);
        m77855a();
    }

    /* JADX INFO: renamed from: a */
    public final void m77855a() {
        this.f69888b = -14522893;
        Paint paint = new Paint();
        this.f69889c = paint;
        paint.setColor(this.f69888b);
        this.f69889c.setAntiAlias(true);
        this.f69889c.setDither(true);
        this.f69887a = 0;
        setBackgroundColor(16777215);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.drawRect(0.0f, 0.0f, (getWidth() * this.f69887a) / 100, getHeight(), this.f69889c);
        canvas.restore();
    }

    public void setProgress(int i) {
        this.f69887a = i;
        if (Looper.getMainLooper() == Looper.myLooper()) {
            invalidate();
        } else {
            postInvalidate();
        }
    }

    public WebProgressBarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m77855a();
    }

    public WebProgressBarView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m77855a();
    }
}
