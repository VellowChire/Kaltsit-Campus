package com.kwad.components.core.innerEc.live.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.p1151g.AbstractC15342b;

/* JADX INFO: loaded from: classes5.dex */
public class LiveGradientBackgroundView extends View {

    /* JADX INFO: renamed from: ZN */
    private static final float[] f59208ZN = {0.0f, 1.0f};

    /* JADX INFO: renamed from: ZO */
    private Path f59209ZO;

    /* JADX INFO: renamed from: ZP */
    private LinearGradient f59210ZP;

    /* JADX INFO: renamed from: ZQ */
    private int[] f59211ZQ;

    /* JADX INFO: renamed from: ZR */
    private float[] f59212ZR;

    /* JADX INFO: renamed from: ZS */
    private Paint f59213ZS;

    /* JADX INFO: renamed from: ZU */
    private float f59214ZU;

    /* JADX INFO: renamed from: ZV */
    private LinearGradient f59215ZV;

    /* JADX INFO: renamed from: ZW */
    private int[] f59216ZW;

    /* JADX INFO: renamed from: ZX */
    private float[] f59217ZX;

    /* JADX INFO: renamed from: ZY */
    private float f59218ZY;

    /* JADX INFO: renamed from: ZZ */
    private AbstractC15342b<RectF, RectF> f59219ZZ;
    private Paint mPaint;

    public LiveGradientBackgroundView(Context context) {
        this(context, null);
    }

    public LiveGradientBackgroundView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LiveGradientBackgroundView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f59214ZU = C14445a.m66635a(getContext(), 1.0f) + 0.0f;
        this.f59218ZY = 100.0f;
        this.f59219ZZ = new AbstractC15342b<RectF, RectF>() { // from class: com.kwad.components.core.innerEc.live.widget.LiveGradientBackgroundView.1
            /* JADX INFO: renamed from: a */
            private static RectF m63804a(RectF rectF) {
                return rectF;
            }

            @Override // com.kwad.sdk.p1151g.AbstractC15342b
            public final /* synthetic */ RectF apply(RectF rectF) {
                return m63804a(rectF);
            }
        };
        init();
    }

    private void init() {
        this.mPaint = new Paint();
        this.f59213ZS = new Paint();
        this.mPaint.setAntiAlias(true);
        this.f59213ZS.setAntiAlias(true);
        this.f59211ZQ = new int[]{1716650237, 859570429};
        this.f59212ZR = f59208ZN;
    }

    public void setBackgroundCornerRadius(float f) {
        this.f59218ZY = f;
        m63802te();
    }

    public void setGradientRectFMapper(AbstractC15342b<RectF, RectF> abstractC15342b) {
        this.f59219ZZ = abstractC15342b;
        m63802te();
    }

    public void setBorderWidth(float f) {
        this.f59214ZU = f;
        m63802te();
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        m63802te();
    }

    /* JADX INFO: renamed from: te */
    private void m63802te() {
        this.f59209ZO = null;
        postInvalidateDelayed(20L);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f59209ZO == null) {
            m63803tf();
        }
        canvas.save();
        this.mPaint.setShader(this.f59210ZP);
        this.mPaint.setStyle(Paint.Style.FILL);
        canvas.clipPath(this.f59209ZO);
        canvas.drawPath(this.f59209ZO, this.mPaint);
        LinearGradient linearGradient = this.f59215ZV;
        if (linearGradient != null) {
            this.f59213ZS.setShader(linearGradient);
            this.f59213ZS.setStyle(Paint.Style.STROKE);
            this.f59213ZS.setStrokeWidth(this.f59214ZU);
            canvas.drawPath(this.f59209ZO, this.f59213ZS);
        }
        canvas.restore();
    }

    /* JADX INFO: renamed from: tf */
    private void m63803tf() {
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = (width - getPaddingLeft()) - getPaddingRight();
        int paddingTop = (height - getPaddingTop()) - getPaddingBottom();
        if (this.f59209ZO == null) {
            RectF rectF = new RectF(0.0f, 0.0f, paddingLeft, paddingTop);
            Path path = new Path();
            this.f59209ZO = path;
            float f = this.f59218ZY;
            path.addRoundRect(rectF, f, f, Path.Direction.CCW);
            RectF rectFApply = this.f59219ZZ.apply(rectF);
            float f2 = rectFApply.left;
            float f3 = rectFApply.top;
            float f4 = rectFApply.right;
            float f5 = rectFApply.bottom;
            int[] iArr = this.f59211ZQ;
            float[] fArr = this.f59212ZR;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.f59210ZP = new LinearGradient(f2, f3, f4, f5, iArr, fArr, tileMode);
            if (this.f59216ZW != null && this.f59217ZX != null) {
                this.f59215ZV = new LinearGradient(rectFApply.left, rectFApply.top, rectFApply.right, rectFApply.bottom, this.f59216ZW, this.f59217ZX, tileMode);
            } else {
                this.f59215ZV = null;
            }
        }
    }
}
