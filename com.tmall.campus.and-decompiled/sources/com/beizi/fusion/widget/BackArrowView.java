package com.beizi.fusion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.beizi.fusion.C5985R;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class BackArrowView extends View {

    /* JADX INFO: renamed from: a */
    private int f27183a;

    /* JADX INFO: renamed from: b */
    private int f27184b;

    /* JADX INFO: renamed from: c */
    private float f27185c;

    /* JADX INFO: renamed from: d */
    private float f27186d;

    /* JADX INFO: renamed from: e */
    private int f27187e;

    /* JADX INFO: renamed from: f */
    private float f27188f;

    /* JADX INFO: renamed from: g */
    private int f27189g;

    /* JADX INFO: renamed from: h */
    private Paint f27190h;

    /* JADX INFO: renamed from: i */
    private Path f27191i;

    public BackArrowView(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: a */
    private void m25404a(Context context, AttributeSet attributeSet, int i) {
        m25405b(context, attributeSet, i);
        Paint paint = new Paint();
        this.f27190h = paint;
        paint.setColor(this.f27187e);
        this.f27190h.setStyle(Paint.Style.STROKE);
        this.f27190h.setAntiAlias(true);
        this.f27190h.setStrokeWidth(this.f27188f);
        this.f27190h.setStrokeJoin(Paint.Join.ROUND);
    }

    /* JADX INFO: renamed from: b */
    private void m25405b(Context context, AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5985R.styleable.BeiZi_BackArrowView, i, 0);
        this.f27187e = typedArrayObtainStyledAttributes.getColor(C5985R.styleable.BeiZi_BackArrowView_beizi_bav_color, Color.argb(255, 0, 0, 0));
        this.f27188f = typedArrayObtainStyledAttributes.getDimension(C5985R.styleable.BeiZi_BackArrowView_beizi_bav_stroke_width, dip2px(context, 2.0f));
        this.f27189g = typedArrayObtainStyledAttributes.getInt(C5985R.styleable.BeiZi_BackArrowView_beizi_bav_arrow_style, 1);
        typedArrayObtainStyledAttributes.recycle();
    }

    public static int dip2px(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.translate((this.f27183a / 2.0f) - this.f27185c, this.f27184b / 2);
        canvas.rotate(45.0f);
        if (this.f27191i == null) {
            this.f27191i = new Path();
        }
        this.f27191i.reset();
        this.f27191i.lineTo(0.0f, this.f27186d);
        this.f27191i.moveTo(0.0f, 0.0f);
        this.f27191i.lineTo(-this.f27186d, 0.0f);
        if (this.f27189g == 1) {
            this.f27191i.moveTo(0.0f, 0.0f);
            Path path = this.f27191i;
            float f = this.f27186d;
            path.lineTo(f, -f);
        }
        this.f27191i.close();
        canvas.drawPath(this.f27191i, this.f27190h);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(m25403a(i), m25403a(i2));
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f27183a = i;
        this.f27184b = i2;
        float fMin = Math.min(i, i2) / 2.0f;
        int i5 = this.f27189g;
        if (i5 == 1) {
            this.f27185c = fMin / 3.0f;
        } else if (i5 == 2) {
            this.f27185c = fMin / 4.0f;
        }
        this.f27186d = fMin * 0.63f;
    }

    public void setViewColor(int i) {
        Paint paint = this.f27190h;
        if (paint != null) {
            paint.setColor(i);
            invalidate();
        }
    }

    public BackArrowView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BackArrowView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m25404a(context, attributeSet, i);
    }

    /* JADX INFO: renamed from: a */
    private int m25403a(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == 1073741824) {
            return size;
        }
        if (mode == Integer.MIN_VALUE) {
            return Math.min(150, size);
        }
        return 150;
    }
}
