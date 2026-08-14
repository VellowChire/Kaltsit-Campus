package com.amap.api.col.p0933l;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.View;

/* JADX INFO: renamed from: com.amap.api.col.3l.ed */
/* JADX INFO: compiled from: BlankView.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3915ed extends View {

    /* JADX INFO: renamed from: a */
    public static final int f6370a = Color.argb(255, 235, 235, 235);

    /* JADX INFO: renamed from: b */
    public static final int f6371b = Color.argb(255, 21, 21, 21);

    /* JADX INFO: renamed from: c */
    public Paint f6372c;

    public C3915ed(Context context) {
        super(context);
        Paint paint = new Paint();
        this.f6372c = paint;
        paint.setAntiAlias(true);
        this.f6372c.setColor(f6370a);
    }

    /* JADX INFO: renamed from: a */
    public final void m4035a(int i) {
        Paint paint = this.f6372c;
        if (paint != null) {
            paint.setColor(i);
            try {
                postInvalidate();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.f6372c);
    }

    /* JADX INFO: renamed from: a */
    public final void m4034a() {
        setVisibility(8);
    }
}
