package com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.prefab;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.beizi.fusion.AbstractC6318jn;
import com.beizi.fusion.C5985R;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class ScopeBackArrowView extends View {

    /* JADX INFO: renamed from: a */
    private int f22922a;

    /* JADX INFO: renamed from: b */
    private int f22923b;

    /* JADX INFO: renamed from: c */
    private float f22924c;

    /* JADX INFO: renamed from: d */
    private float f22925d;

    /* JADX INFO: renamed from: e */
    private int f22926e;

    /* JADX INFO: renamed from: f */
    private float f22927f;

    /* JADX INFO: renamed from: g */
    private int f22928g;

    /* JADX INFO: renamed from: h */
    private Paint f22929h;

    /* JADX INFO: renamed from: i */
    private Path f22930i;

    public ScopeBackArrowView(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: a */
    private void m19704a(Context context, AttributeSet attributeSet, int i) {
        m19705b(context, attributeSet, i);
        Paint paint = new Paint();
        this.f22929h = paint;
        paint.setColor(this.f22926e);
        this.f22929h.setStyle(Paint.Style.STROKE);
        this.f22929h.setAntiAlias(true);
        this.f22929h.setStrokeWidth(this.f22927f);
        this.f22929h.setStrokeJoin(Paint.Join.ROUND);
    }

    /* JADX INFO: renamed from: b */
    private void m19705b(Context context, AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5985R.styleable.adscope_back_arrow_view, i, 0);
        this.f22926e = typedArrayObtainStyledAttributes.getColor(C5985R.styleable.adscope_back_arrow_view_adscope_bav_color, Color.argb(255, 0, 0, 0));
        this.f22927f = typedArrayObtainStyledAttributes.getDimension(C5985R.styleable.adscope_back_arrow_view_adscope_bav_stroke_width, AbstractC6318jn.a.m22449a(context, 2.0f));
        this.f22928g = typedArrayObtainStyledAttributes.getInt(C5985R.styleable.adscope_back_arrow_view_adscope_bav_arrow_style, 1);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.translate((this.f22922a / 2.0f) - this.f22924c, this.f22923b / 2.0f);
        canvas.rotate(45.0f);
        if (this.f22930i == null) {
            this.f22930i = new Path();
        }
        this.f22930i.reset();
        this.f22930i.lineTo(0.0f, this.f22925d);
        this.f22930i.moveTo(0.0f, 0.0f);
        this.f22930i.lineTo(-this.f22925d, 0.0f);
        if (this.f22928g == 1) {
            this.f22930i.moveTo(0.0f, 0.0f);
            Path path = this.f22930i;
            float f = this.f22925d;
            path.lineTo(f, -f);
        }
        this.f22930i.close();
        canvas.drawPath(this.f22930i, this.f22929h);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(m19703a(i), m19703a(i2));
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f22922a = i;
        this.f22923b = i2;
        float fMin = Math.min(i, i2) / 2.0f;
        int i5 = this.f22928g;
        if (i5 == 1) {
            this.f22924c = fMin / 3.0f;
        } else if (i5 == 2) {
            this.f22924c = fMin / 4.0f;
        }
        this.f22925d = fMin * 0.63f;
    }

    public void setViewColor(int i) {
        Paint paint = this.f22929h;
        if (paint != null) {
            paint.setColor(i);
            invalidate();
        }
    }

    public ScopeBackArrowView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ScopeBackArrowView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m19704a(context, attributeSet, i);
    }

    /* JADX INFO: renamed from: a */
    private int m19703a(int i) {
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
