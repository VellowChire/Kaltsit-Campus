package com.kwad.components.p890ad.reward.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.kwad.sdk.C14385R;

/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"AppCompatCustomView"})
public class KsShadowImageView extends ImageView {

    /* JADX INFO: renamed from: Fp */
    private Paint f57734Fp;

    /* JADX INFO: renamed from: Fq */
    private BlurMaskFilter f57735Fq;

    /* JADX INFO: renamed from: Fr */
    private int f57736Fr;

    /* JADX INFO: renamed from: Fs */
    private boolean f57737Fs;

    /* JADX INFO: renamed from: Ft */
    private boolean f57738Ft;

    /* JADX INFO: renamed from: Fu */
    private boolean f57739Fu;

    /* JADX INFO: renamed from: Fv */
    private boolean f57740Fv;

    /* JADX INFO: renamed from: Fw */
    private Rect f57741Fw;

    /* JADX INFO: renamed from: Fx */
    @ColorInt
    private int f57742Fx;

    public KsShadowImageView(Context context) {
        super(context);
        this.f57740Fv = true;
        m62180a(context, null, 0);
    }

    public KsShadowImageView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f57740Fv = true;
        m62180a(context, attributeSet, 0);
    }

    public KsShadowImageView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f57740Fv = true;
        m62180a(context, attributeSet, i);
    }

    @RequiresApi(api = 21)
    public KsShadowImageView(Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.f57740Fv = true;
        m62180a(context, attributeSet, i);
    }

    /* JADX INFO: renamed from: a */
    private void m62180a(Context context, @Nullable AttributeSet attributeSet, int i) {
        this.f57734Fp = new Paint();
        this.f57735Fq = new BlurMaskFilter(50.0f, BlurMaskFilter.Blur.OUTER);
        this.f57741Fw = new Rect();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C14385R.styleable.ksad_KsShadowImageView, i, 0);
        this.f57736Fr = typedArrayObtainStyledAttributes.getDimensionPixelSize(C14385R.styleable.ksad_KsShadowImageView_ksad_shadowSize, 20);
        this.f57742Fx = typedArrayObtainStyledAttributes.getColor(C14385R.styleable.ksad_KsShadowImageView_ksad_shadowColor, Color.parseColor("#33000000"));
        this.f57737Fs = typedArrayObtainStyledAttributes.getBoolean(C14385R.styleable.ksad_KsShadowImageView_ksad_enableLeftShadow, true);
        this.f57738Ft = typedArrayObtainStyledAttributes.getBoolean(C14385R.styleable.ksad_KsShadowImageView_ksad_enableRightShadow, true);
        this.f57739Fu = typedArrayObtainStyledAttributes.getBoolean(C14385R.styleable.ksad_KsShadowImageView_ksad_enableTopShadow, true);
        this.f57740Fv = typedArrayObtainStyledAttributes.getBoolean(C14385R.styleable.ksad_KsShadowImageView_ksad_enableBottomShadow, true);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f57734Fp.setMaskFilter(this.f57735Fq);
        this.f57734Fp.setColor(this.f57742Fx);
        this.f57734Fp.setStyle(Paint.Style.FILL);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        Rect rect = this.f57741Fw;
        rect.left = this.f57737Fs ? this.f57736Fr : 0;
        rect.top = this.f57739Fu ? this.f57736Fr : 0;
        rect.right = measuredWidth - (this.f57738Ft ? this.f57736Fr : 0);
        rect.bottom = measuredHeight - (this.f57740Fv ? this.f57736Fr : 0);
        canvas.drawRect(rect, this.f57734Fp);
    }
}
