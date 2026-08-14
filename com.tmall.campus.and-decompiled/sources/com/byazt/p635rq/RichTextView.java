package com.byazt.p635rq;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Html;
import android.widget.TextView;
import com.byazt.p283bm.InterfaceC7246dt;
import com.byazt.p654sj.C9941y;
import com.byazt.p654sj.InterfaceC9937mj;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 74, 1775})
public class RichTextView extends TextView implements InterfaceC9937mj {

    /* JADX INFO: renamed from: a */
    public C9941y f44108a;

    /* JADX INFO: renamed from: vf */
    public InterfaceC7246dt f44109vf;

    public RichTextView(Context context) {
        super(context);
        this.f44108a = new C9941y(this);
    }

    public void setRichText(String str) {
        setText(Html.fromHtml(str, 0));
    }

    /* JADX INFO: renamed from: vf */
    public void m47236vf(InterfaceC7246dt interfaceC7246dt) {
        this.f44109vf = interfaceC7246dt;
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        InterfaceC7246dt interfaceC7246dt = this.f44109vf;
        if (interfaceC7246dt != null) {
            int[] iArrMo29955vf = interfaceC7246dt.mo29955vf(i, i2);
            super.onMeasure(iArrMo29955vf[0], iArrMo29955vf[1]);
        } else {
            super.onMeasure(i, i2);
        }
        super.onMeasure(i, i2);
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        InterfaceC7246dt interfaceC7246dt = this.f44109vf;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29950vf(i, i2, i3, i4);
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        InterfaceC7246dt interfaceC7246dt = this.f44109vf;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29951vf(canvas);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC7246dt interfaceC7246dt = this.f44109vf;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29948i();
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC7246dt interfaceC7246dt = this.f44109vf;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29956w();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        InterfaceC7246dt interfaceC7246dt = this.f44109vf;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29954vf(z);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        InterfaceC7246dt interfaceC7246dt = this.f44109vf;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29945a(i, i2, i3, i4);
        }
    }

    public void setBorderRadius(float f) {
        C9941y c9941y = this.f44108a;
        if (c9941y != null) {
            c9941y.m47981vf(f);
        }
    }

    public float getBorderRadius() {
        return this.f44108a.m47980vf();
    }

    public void setRipple(float f) {
        C9941y c9941y = this.f44108a;
        if (c9941y != null) {
            c9941y.m47976a(f);
        }
    }

    @Override // com.byazt.p654sj.InterfaceC9937mj
    public float getRipple() {
        return this.f44108a.getRipple();
    }

    public void setShine(float f) {
        C9941y c9941y = this.f44108a;
        if (c9941y != null) {
            c9941y.m47979t(f);
        }
    }

    @Override // com.byazt.p654sj.InterfaceC9937mj
    public float getShine() {
        return this.f44108a.getShine();
    }

    public void setStretch(float f) {
        C9941y c9941y = this.f44108a;
        if (c9941y != null) {
            c9941y.m47977dt(f);
        }
    }

    @Override // com.byazt.p654sj.InterfaceC9937mj
    public float getStretch() {
        return this.f44108a.getStretch();
    }

    public void setRubIn(float f) {
        C9941y c9941y = this.f44108a;
        if (c9941y != null) {
            c9941y.m47978i(f);
        }
    }

    @Override // com.byazt.p654sj.InterfaceC9937mj
    public float getRubIn() {
        return this.f44108a.getRubIn();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.f44108a.m47982vf(i);
    }
}
