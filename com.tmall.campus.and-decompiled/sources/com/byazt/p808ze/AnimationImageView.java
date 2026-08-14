package com.byazt.p808ze;

import android.content.Context;
import android.graphics.Canvas;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.byazt.p265ar.C7043mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.TTAdConstant;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.STYLE_SIZE_RADIO_2_3, 667})
public class AnimationImageView extends ImageView implements InterfaceC11058a {

    /* JADX INFO: renamed from: a */
    public float f50717a;

    /* JADX INFO: renamed from: dt */
    public float f50718dt;

    /* JADX INFO: renamed from: i */
    public float f50719i;

    /* JADX INFO: renamed from: t */
    public float f50720t;

    /* JADX INFO: renamed from: vf */
    public C11059vf f50721vf;

    /* JADX INFO: renamed from: w */
    public C7043mj f50722w;

    public C7043mj getBrickNativeValue() {
        return this.f50722w;
    }

    public void setBrickNativeValue(C7043mj c7043mj) {
        this.f50722w = c7043mj;
    }

    @Override // com.byazt.p808ze.InterfaceC11058a
    public float getShineValue() {
        return this.f50720t;
    }

    public void setShineValue(float f) {
        this.f50720t = f;
        postInvalidate();
    }

    @Override // com.byazt.p808ze.InterfaceC11058a
    public float getRippleValue() {
        return this.f50717a;
    }

    public void setRippleValue(float f) {
        this.f50717a = f;
        postInvalidate();
    }

    @Override // com.byazt.p808ze.InterfaceC11058a
    public float getMarqueeValue() {
        return this.f50718dt;
    }

    public void setMarqueeValue(float f) {
        this.f50718dt = f;
        postInvalidate();
    }

    public float getStretchValue() {
        return this.f50719i;
    }

    public void setStretchValue(float f) {
        this.f50719i = f;
        this.f50721vf.m53972vf(this, f);
    }

    public AnimationImageView(Context context) {
        super(context);
        this.f50721vf = new C11059vf();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        C7043mj c7043mj;
        super.onDraw(canvas);
        this.f50721vf.m53971vf(canvas, this, this);
        if (getRippleValue() == 0.0f || (c7043mj = this.f50722w) == null || c7043mj.m27124a() <= 0) {
            return;
        }
        ((ViewGroup) getParent()).setClipChildren(false);
        ((ViewGroup) getParent().getParent()).setClipChildren(false);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f50721vf.m53973vf(this, i, i2);
    }
}
