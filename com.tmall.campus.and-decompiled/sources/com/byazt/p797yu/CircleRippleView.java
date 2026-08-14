package com.byazt.p797yu;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.internal.view.SupportMenu;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 151, 1551})
public class CircleRippleView extends View {

    /* JADX INFO: renamed from: a */
    public int f50131a;

    /* JADX INFO: renamed from: dt */
    public int f50132dt;

    /* JADX INFO: renamed from: fo */
    public Paint f50133fo;

    /* JADX INFO: renamed from: g */
    public List<Integer> f50134g;

    /* JADX INFO: renamed from: h */
    public int f50135h;

    /* JADX INFO: renamed from: i */
    public float f50136i;

    /* JADX INFO: renamed from: ju */
    public float f50137ju;

    /* JADX INFO: renamed from: l */
    public float f50138l;

    /* JADX INFO: renamed from: mj */
    public boolean f50139mj;

    /* JADX INFO: renamed from: t */
    public float f50140t;

    /* JADX INFO: renamed from: vf */
    public int f50141vf;

    /* JADX INFO: renamed from: w */
    public int f50142w;

    /* JADX INFO: renamed from: y */
    public List<Integer> f50143y;

    /* JADX INFO: renamed from: z */
    public Paint f50144z;

    public CircleRippleView(Context context) {
        this(context, null);
    }

    public CircleRippleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public CircleRippleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f50141vf = -1;
        this.f50131a = SupportMenu.CATEGORY_MASK;
        this.f50140t = 18.0f;
        this.f50132dt = 3;
        this.f50136i = 50.0f;
        this.f50142w = 2;
        this.f50139mj = false;
        this.f50143y = new ArrayList();
        this.f50134g = new ArrayList();
        this.f50135h = 24;
        m53587t();
    }

    /* JADX INFO: renamed from: t */
    private void m53587t() {
        Paint paint = new Paint();
        this.f50133fo = paint;
        paint.setAntiAlias(true);
        this.f50133fo.setStrokeWidth(this.f50135h);
        this.f50143y.add(255);
        this.f50134g.add(0);
        Paint paint2 = new Paint();
        this.f50144z = paint2;
        paint2.setAntiAlias(true);
        this.f50144z.setColor(Color.parseColor("#0FFFFFFF"));
        this.f50144z.setStyle(Paint.Style.FILL);
    }

    @Override // android.view.View
    public void invalidate() {
        if (hasWindowFocus()) {
            super.invalidate();
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            invalidate();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float f = i / 2.0f;
        this.f50138l = f;
        this.f50137ju = i2 / 2.0f;
        float f2 = f - (this.f50135h / 2.0f);
        this.f50136i = f2;
        this.f50140t = f2 / 4.0f;
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(Math.min(size, size2), Math.min(size, size2));
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.f50133fo.setShader(new LinearGradient(this.f50138l, 0.0f, this.f50137ju, getMeasuredHeight(), -1, 16777215, Shader.TileMode.CLAMP));
        int i = 0;
        while (true) {
            if (i >= this.f50143y.size()) {
                break;
            }
            Integer num = this.f50143y.get(i);
            this.f50133fo.setAlpha(num.intValue());
            Integer num2 = this.f50134g.get(i);
            if (this.f50140t + num2.intValue() < this.f50136i) {
                canvas.drawCircle(this.f50138l, this.f50137ju, this.f50140t + num2.intValue(), this.f50133fo);
            }
            if (num.intValue() > 0 && num2.intValue() < this.f50136i) {
                this.f50143y.set(i, Integer.valueOf(num.intValue() - this.f50142w > 0 ? num.intValue() - (this.f50142w * 3) : 1));
                this.f50134g.set(i, Integer.valueOf(num2.intValue() + this.f50142w));
            }
            i++;
        }
        List<Integer> list = this.f50134g;
        if (list.get(list.size() - 1).intValue() >= this.f50136i / this.f50132dt) {
            this.f50143y.add(255);
            this.f50134g.add(0);
        }
        if (this.f50134g.size() >= 3) {
            this.f50134g.remove(0);
            this.f50143y.remove(0);
        }
        this.f50133fo.setAlpha(255);
        this.f50133fo.setColor(this.f50131a);
        canvas.drawCircle(this.f50138l, this.f50137ju, this.f50140t, this.f50144z);
        if (this.f50139mj) {
            invalidate();
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m53589vf() {
        this.f50139mj = true;
        invalidate();
    }

    /* JADX INFO: renamed from: a */
    public void m53588a() {
        this.f50139mj = false;
        this.f50134g.clear();
        this.f50143y.clear();
        this.f50143y.add(255);
        this.f50134g.add(0);
        invalidate();
    }

    public void setColor(int i) {
        this.f50141vf = i;
    }

    public void setCoreColor(int i) {
        this.f50131a = i;
    }

    public void setCoreRadius(int i) {
        this.f50140t = i;
    }

    public void setDiffuseWidth(int i) {
        this.f50132dt = i;
    }

    public void setMaxWidth(int i) {
        this.f50136i = i;
    }

    public void setDiffuseSpeed(int i) {
        this.f50142w = i;
    }
}
