package com.byazt.p808ze;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.TTAdConstant;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.STYLE_SIZE_RADIO_2_3, 1996})
public class AnimationButton extends TextView implements InterfaceC11058a {

    /* JADX INFO: renamed from: a */
    public float f50712a;

    /* JADX INFO: renamed from: dt */
    public float f50713dt;

    /* JADX INFO: renamed from: i */
    public float f50714i;

    /* JADX INFO: renamed from: t */
    public float f50715t;

    /* JADX INFO: renamed from: vf */
    public C11059vf f50716vf;

    @Override // com.byazt.p808ze.InterfaceC11058a
    public float getShineValue() {
        return this.f50715t;
    }

    public void setShineValue(float f) {
        this.f50715t = f;
        postInvalidate();
    }

    @Override // com.byazt.p808ze.InterfaceC11058a
    public float getRippleValue() {
        return this.f50712a;
    }

    public void setRippleValue(float f) {
        this.f50712a = f;
        postInvalidate();
    }

    @Override // com.byazt.p808ze.InterfaceC11058a
    public float getMarqueeValue() {
        return this.f50713dt;
    }

    public void setMarqueeValue(float f) {
        this.f50713dt = f;
        postInvalidate();
    }

    public float getStretchValue() {
        return this.f50714i;
    }

    public void setStretchValue(float f) {
        this.f50714i = f;
        this.f50716vf.m53972vf(this, f);
    }

    public AnimationButton(Context context) {
        super(context);
        this.f50716vf = new C11059vf();
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f50716vf.m53971vf(canvas, this, this);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f50716vf.m53973vf(this, i, i2);
    }
}
