package com.byazt.p797yu;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.component.sdk.annotation.RequiresApi;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 151, 1397})
public class BrushMaskView extends View {

    /* JADX INFO: renamed from: vf */
    public static final String f50117vf = "BrushMaskView";

    /* JADX INFO: renamed from: a */
    public Paint f50118a;

    /* JADX INFO: renamed from: dt */
    public Canvas f50119dt;

    /* JADX INFO: renamed from: i */
    public Paint f50120i;

    /* JADX INFO: renamed from: mj */
    public Paint f50121mj;

    /* JADX INFO: renamed from: t */
    public Bitmap f50122t;

    /* JADX INFO: renamed from: w */
    public BitmapDrawable f50123w;

    /* JADX INFO: renamed from: y */
    public Paint f50124y;

    public void setEraserSize(float f) {
        this.f50121mj.setStrokeWidth(f);
        this.f50124y.setStrokeWidth(f);
    }

    public void setMaskColor(int i) {
        this.f50118a.setColor(i);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(m53579vf(i), m53579vf(i2));
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Bitmap bitmap = this.f50122t;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, this.f50120i);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        m53580vf(i, i2);
    }

    /* JADX INFO: renamed from: vf */
    private void m53580vf(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return;
        }
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            this.f50122t = bitmapCreateBitmap;
            Canvas canvas = this.f50119dt;
            if (canvas == null) {
                this.f50119dt = new Canvas(this.f50122t);
            } else {
                canvas.setBitmap(bitmapCreateBitmap);
            }
            this.f50119dt.drawRoundRect(new RectF(0.0f, 0.0f, i, i2), 120.0f, 120.0f, this.f50118a);
            if (this.f50123w != null) {
                this.f50123w.setBounds(new Rect(0, 0, i, i2));
                this.f50123w.draw(this.f50119dt);
            }
        } catch (Exception e) {
            C8826qa.m41125dt(f50117vf, e.getMessage());
        }
    }

    /* JADX INFO: renamed from: vf */
    private int m53579vf(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == 1073741824) {
            return size;
        }
        if (mode == Integer.MIN_VALUE) {
            return Math.min(0, size);
        }
        return 0;
    }

    @RequiresApi(api = 21)
    public void setWatermark(int i) {
        if (i == -1) {
            this.f50123w = null;
        } else {
            this.f50123w = new BitmapDrawable(BitmapFactory.decodeResource(getResources(), i));
        }
    }
}
