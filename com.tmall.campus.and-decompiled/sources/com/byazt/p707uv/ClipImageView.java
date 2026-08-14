package com.byazt.p707uv;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.ImageView;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1580, 1581})
public class ClipImageView extends ImageView {

    /* JADX INFO: renamed from: a */
    public Path f46570a;

    /* JADX INFO: renamed from: dt */
    public Paint f46571dt;

    /* JADX INFO: renamed from: i */
    public float[] f46572i;

    /* JADX INFO: renamed from: t */
    public RectF f46573t;

    /* JADX INFO: renamed from: vf */
    public boolean f46574vf;

    public ClipImageView(Context context) {
        super(context);
        this.f46574vf = true;
        m50270vf(context);
    }

    /* JADX INFO: renamed from: vf */
    public void m50270vf(Context context) {
        this.f46570a = new Path();
        this.f46573t = new RectF();
    }

    public void setRadius(float[] fArr) {
        if (fArr == null || fArr.length != 8) {
            return;
        }
        this.f46572i = fArr;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        Paint paint = new Paint(1);
        this.f46571dt = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f46571dt.setColor(i);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f46574vf) {
            this.f46570a.reset();
            this.f46573t.set(0.0f, 0.0f, getWidth(), getHeight());
            float[] fArr = this.f46572i;
            if (fArr != null) {
                this.f46570a.addRoundRect(this.f46573t, fArr, Path.Direction.CW);
            }
            canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
            canvas.clipPath(this.f46570a);
            Paint paint = this.f46571dt;
            if (paint != null) {
                canvas.drawPath(this.f46570a, paint);
            }
        }
        super.onDraw(canvas);
    }

    public void setRoundRadius(int i) {
        if (i > 0) {
            float f = i;
            setRadius(new float[]{f, f, f, f, f, f, f, f});
        }
    }

    public void setClip(boolean z) {
        this.f46574vf = z;
    }
}
