package com.byazt.p635rq;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.widget.TextView;
import com.byazt.p283bm.InterfaceC7246dt;
import com.byazt.p537nb.InterfaceC9094i;
import com.byazt.p654sj.C9941y;
import com.byazt.p654sj.InterfaceC9937mj;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 74, 896})
public class UGTextView extends TextView implements InterfaceC9094i, InterfaceC9937mj {

    /* JADX INFO: renamed from: a */
    public float f44110a;

    /* JADX INFO: renamed from: dt */
    public float f44111dt;

    /* JADX INFO: renamed from: i */
    public float f44112i;

    /* JADX INFO: renamed from: mj */
    public float f44113mj;

    /* JADX INFO: renamed from: t */
    public C9941y f44114t;

    /* JADX INFO: renamed from: vf */
    public InterfaceC7246dt f44115vf;

    /* JADX INFO: renamed from: w */
    public float f44116w;

    public UGTextView(Context context) {
        super(context);
        this.f44111dt = -1.0f;
        this.f44116w = 1.0f;
        this.f44113mj = 0.0f;
        this.f44114t = new C9941y(this);
    }

    /* JADX INFO: renamed from: vf */
    public void m47239vf(InterfaceC7246dt interfaceC7246dt) {
        this.f44115vf = interfaceC7246dt;
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        InterfaceC7246dt interfaceC7246dt = this.f44115vf;
        if (interfaceC7246dt != null) {
            int[] iArrMo29955vf = interfaceC7246dt.mo29955vf(i, i2);
            super.onMeasure(iArrMo29955vf[0], iArrMo29955vf[1]);
        } else {
            super.onMeasure(i, i2);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        InterfaceC7246dt interfaceC7246dt = this.f44115vf;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29950vf(i, i2, i3, i4);
        }
        if (z && this.f44111dt > 0.0f) {
            m47238vf(((i3 - i) - getCompoundPaddingLeft()) - getCompoundPaddingRight(), ((i4 - i2) - getCompoundPaddingBottom()) - getCompoundPaddingTop());
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // com.byazt.p537nb.InterfaceC9094i, com.byazt.p654sj.InterfaceC9937mj
    public float getRipple() {
        return this.f44110a;
    }

    public void setShine(float f) {
        C9941y c9941y = this.f44114t;
        if (c9941y != null) {
            c9941y.m47979t(f);
        }
    }

    @Override // com.byazt.p654sj.InterfaceC9937mj
    public float getShine() {
        return this.f44114t.getShine();
    }

    public void setStretch(float f) {
        C9941y c9941y = this.f44114t;
        if (c9941y != null) {
            c9941y.m47977dt(f);
        }
    }

    @Override // com.byazt.p654sj.InterfaceC9937mj
    public float getStretch() {
        return this.f44114t.getStretch();
    }

    public void setRubIn(float f) {
        C9941y c9941y = this.f44114t;
        if (c9941y != null) {
            c9941y.m47978i(f);
        }
    }

    @Override // com.byazt.p654sj.InterfaceC9937mj
    public float getRubIn() {
        return this.f44114t.getRubIn();
    }

    public void setRipple(float f) {
        this.f44110a = f;
        C9941y c9941y = this.f44114t;
        if (c9941y != null) {
            c9941y.m47976a(f);
        }
        postInvalidate();
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        InterfaceC7246dt interfaceC7246dt = this.f44115vf;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29952vf(canvas, this);
            this.f44115vf.mo29951vf(canvas);
        }
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        InterfaceC7246dt interfaceC7246dt = this.f44115vf;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29946a(canvas);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        InterfaceC7246dt interfaceC7246dt = this.f44115vf;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29945a(i, i2, i3, i3);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC7246dt interfaceC7246dt = this.f44115vf;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29948i();
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC7246dt interfaceC7246dt = this.f44115vf;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29956w();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        InterfaceC7246dt interfaceC7246dt = this.f44115vf;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29954vf(z);
        }
    }

    public void setBorderRadius(float f) {
        C9941y c9941y = this.f44114t;
        if (c9941y != null) {
            c9941y.m47981vf(f);
        }
    }

    public float getBorderRadius() {
        return this.f44114t.m47980vf();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.f44114t.m47982vf(i);
    }

    @Override // android.widget.TextView
    public void setTextSize(float f) {
        super.setTextSize(f);
        this.f44112i = getTextSize();
    }

    @Override // android.widget.TextView
    public void setTextSize(int i, float f) {
        super.setTextSize(i, f);
        this.f44112i = getTextSize();
    }

    public void setMinTextSize(float f) {
        this.f44111dt = f;
    }

    /* JADX INFO: renamed from: vf */
    private void m47238vf(int i, int i2) {
        CharSequence text = getText();
        if (text == null || text.length() == 0 || i2 <= 0 || i <= 0 || this.f44112i == 0.0f) {
            return;
        }
        TextPaint paint = getPaint();
        float fMax = this.f44112i;
        int iM47237vf = m47237vf(text, paint, i, fMax);
        while (iM47237vf > i2) {
            float f = this.f44111dt;
            if (fMax <= f) {
                break;
            }
            fMax = Math.max(fMax - 1.0f, f);
            iM47237vf = m47237vf(text, paint, i, fMax);
        }
        setTextSize(0, fMax);
        setLineSpacing(this.f44113mj, this.f44116w);
    }

    /* JADX INFO: renamed from: vf */
    private int m47237vf(CharSequence charSequence, TextPaint textPaint, int i, float f) {
        TextPaint textPaint2 = new TextPaint(textPaint);
        textPaint2.setTextSize(f);
        return new StaticLayout(charSequence, textPaint2, i, Layout.Alignment.ALIGN_NORMAL, this.f44116w, this.f44113mj, true).getHeight();
    }

    @Override // android.widget.TextView
    public void setLineSpacing(float f, float f2) {
        super.setLineSpacing(f, f2);
        this.f44116w = f2;
        this.f44113mj = f;
    }
}
