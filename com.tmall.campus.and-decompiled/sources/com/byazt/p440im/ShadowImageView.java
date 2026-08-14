package com.byazt.p440im;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.ImageView;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"AppCompatCustomView"})
@InterfaceC10114vf(m49241vf = {0, 1, 148, 2288})
public class ShadowImageView extends ImageView {

    /* JADX INFO: renamed from: a */
    public RectF f36840a;

    /* JADX INFO: renamed from: vf */
    public Paint f36841vf;

    public ShadowImageView(Context context) {
        super(context);
        m38327vf();
    }

    /* JADX INFO: renamed from: vf */
    private void m38327vf() {
        Paint paint = new Paint();
        this.f36841vf = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.f36841vf.setColor(Color.parseColor("#99333333"));
        this.f36841vf.setAntiAlias(true);
        this.f36841vf.setStrokeWidth(0.0f);
        this.f36840a = new RectF();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f36840a.right == getMeasuredWidth() && this.f36840a.bottom == getMeasuredHeight()) {
            return;
        }
        this.f36840a.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        RectF rectF = this.f36840a;
        canvas.drawRoundRect(rectF, rectF.right / 2.0f, rectF.bottom / 2.0f, this.f36841vf);
        super.onDraw(canvas);
    }
}
