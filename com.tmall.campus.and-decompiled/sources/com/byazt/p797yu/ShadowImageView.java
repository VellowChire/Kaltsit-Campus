package com.byazt.p797yu;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.ImageView;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"AppCompatCustomView"})
@InterfaceC10114vf(m49241vf = {0, 1, 151, 2288})
public class ShadowImageView extends ImageView {

    /* JADX INFO: renamed from: a */
    public RectF f50305a;

    /* JADX INFO: renamed from: vf */
    public Paint f50306vf;

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f50305a.right == getMeasuredWidth() && this.f50305a.bottom == getMeasuredHeight()) {
            return;
        }
        this.f50305a.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        RectF rectF = this.f50305a;
        canvas.drawRoundRect(rectF, rectF.right / 2.0f, rectF.bottom / 2.0f, this.f50306vf);
        super.onDraw(canvas);
    }
}
