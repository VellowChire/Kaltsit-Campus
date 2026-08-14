package com.byazt.p274bb;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.EditText;
import com.byazt.p283bm.InterfaceC7246dt;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 500, 2170})
public class UGEditText extends EditText {

    /* JADX INFO: renamed from: vf */
    public InterfaceC7246dt f29845vf;

    public UGEditText(Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: vf */
    public void m29256vf(InterfaceC7246dt interfaceC7246dt) {
        this.f29845vf = interfaceC7246dt;
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        InterfaceC7246dt interfaceC7246dt = this.f29845vf;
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
        InterfaceC7246dt interfaceC7246dt = this.f29845vf;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29950vf(i, i2, i3, i4);
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC7246dt interfaceC7246dt = this.f29845vf;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29948i();
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC7246dt interfaceC7246dt = this.f29845vf;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29956w();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        InterfaceC7246dt interfaceC7246dt = this.f29845vf;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29954vf(z);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        InterfaceC7246dt interfaceC7246dt = this.f29845vf;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29945a(i, i2, i3, i4);
        }
    }
}
