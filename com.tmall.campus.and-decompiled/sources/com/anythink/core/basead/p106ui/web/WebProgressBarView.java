package com.anythink.core.basead.p106ui.web;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public class WebProgressBarView extends View {

    /* JADX INFO: renamed from: a */
    int f10519a;

    /* JADX INFO: renamed from: b */
    int f10520b;

    /* JADX INFO: renamed from: c */
    Paint f10521c;

    public WebProgressBarView(Context context) {
        super(context);
        m7529a();
    }

    public WebProgressBarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m7529a();
    }

    public WebProgressBarView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m7529a();
    }

    /* JADX INFO: renamed from: a */
    private void m7529a() {
        this.f10520b = -14522893;
        Paint paint = new Paint();
        this.f10521c = paint;
        paint.setColor(this.f10520b);
        this.f10521c.setAntiAlias(true);
        this.f10521c.setDither(true);
        this.f10519a = 0;
        setBackgroundColor(16777215);
    }

    public void setProgress(int i) {
        this.f10519a = i;
        postInvalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.drawRect(0.0f, 0.0f, (getWidth() * this.f10519a) / 100, getHeight(), this.f10521c);
        canvas.restore();
    }
}
