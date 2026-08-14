package com.kwad.components.p890ad.reward.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.RequiresApi;
import com.kwad.components.core.widget.C14209e;
import com.kwad.components.core.widget.InterfaceC14208d;
import com.kwad.sdk.C14385R;

/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"AppCompatCustomView"})
public class KSCouponLabelTextView extends TextView implements InterfaceC14208d {

    /* JADX INFO: renamed from: EX */
    private final Rect f57701EX;

    /* JADX INFO: renamed from: EY */
    private final RectF f57702EY;

    /* JADX INFO: renamed from: Fb */
    private final RectF f57703Fb;

    /* JADX INFO: renamed from: Fd */
    private float f57704Fd;

    /* JADX INFO: renamed from: Fe */
    private float f57705Fe;

    /* JADX INFO: renamed from: Ff */
    private float f57706Ff;

    /* JADX INFO: renamed from: Fg */
    private final RectF f57707Fg;

    /* JADX INFO: renamed from: Fh */
    private final RectF f57708Fh;

    /* JADX INFO: renamed from: Fi */
    private final Path f57709Fi;

    /* JADX INFO: renamed from: Fj */
    private Path f57710Fj;

    /* JADX INFO: renamed from: Fk */
    private Path f57711Fk;

    /* JADX INFO: renamed from: Fl */
    private boolean f57712Fl;
    private final Paint mPaint;

    @ColorInt
    private int strokeColor;

    public KSCouponLabelTextView(Context context) {
        super(context);
        this.mPaint = new Paint();
        this.f57701EX = new Rect();
        this.f57702EY = new RectF();
        this.f57707Fg = new RectF();
        this.f57708Fh = new RectF();
        this.f57709Fi = new Path();
        this.f57703Fb = new RectF();
        this.f57712Fl = true;
        m62165a(context, null, 0);
    }

    public KSCouponLabelTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mPaint = new Paint();
        this.f57701EX = new Rect();
        this.f57702EY = new RectF();
        this.f57707Fg = new RectF();
        this.f57708Fh = new RectF();
        this.f57709Fi = new Path();
        this.f57703Fb = new RectF();
        this.f57712Fl = true;
        m62165a(context, attributeSet, 0);
    }

    public KSCouponLabelTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mPaint = new Paint();
        this.f57701EX = new Rect();
        this.f57702EY = new RectF();
        this.f57707Fg = new RectF();
        this.f57708Fh = new RectF();
        this.f57709Fi = new Path();
        this.f57703Fb = new RectF();
        this.f57712Fl = true;
        m62165a(context, attributeSet, i);
    }

    @SuppressLint({"CustomViewStyleable"})
    /* JADX INFO: renamed from: a */
    private void m62165a(Context context, AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C14385R.styleable.ksad_KSCouponLabelTextView, i, 0);
        int color = context.getResources().getColor(C14385R.color.ksad_reward_main_color);
        this.f57704Fd = typedArrayObtainStyledAttributes.getDimension(C14385R.styleable.ksad_KSCouponLabelTextView_ksad_labelRadius, 8.0f);
        this.f57705Fe = typedArrayObtainStyledAttributes.getDimension(C14385R.styleable.ksad_KSCouponLabelTextView_ksad_strokeSize, 2.0f);
        this.strokeColor = typedArrayObtainStyledAttributes.getColor(C14385R.styleable.ksad_KSCouponLabelTextView_ksad_strokeColor, color);
        this.f57706Ff = typedArrayObtainStyledAttributes.getDimension(C14385R.styleable.ksad_KSCouponLabelTextView_ksad_sideRadius, 16.0f);
        typedArrayObtainStyledAttributes.recycle();
        m62170lI();
    }

    /* JADX INFO: renamed from: lI */
    private void m62170lI() {
        this.mPaint.setColor(this.strokeColor);
        this.mPaint.setStrokeWidth(this.f57705Fe);
        this.mPaint.setStyle(Paint.Style.STROKE);
        this.mPaint.setAntiAlias(true);
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f57712Fl) {
            if (getPaddingLeft() + getPaddingRight() + getPaint().measureText(getText().toString()) <= getMeasuredWidth()) {
                return;
            }
            setVisibility(8);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f57701EX.setEmpty();
        getDrawingRect(this.f57701EX);
        float f = this.f57705Fe / 2.0f;
        this.f57702EY.set(this.f57701EX);
        RectF rectF = this.f57702EY;
        rectF.left += f;
        rectF.top += f;
        rectF.right -= f;
        rectF.bottom -= f;
        m62167a(rectF, this.f57707Fg);
        m62169b(this.f57702EY, this.f57708Fh);
        Path path = this.f57710Fj;
        if (path == null) {
            this.f57710Fj = new Path();
        } else {
            path.reset();
        }
        Path path2 = this.f57711Fk;
        if (path2 == null) {
            this.f57711Fk = new Path();
        } else {
            path2.reset();
        }
        m62166a(this.f57709Fi, this.f57710Fj, this.f57711Fk, this.f57702EY, this.f57707Fg, this.f57708Fh);
        canvas.drawPath(this.f57709Fi, this.mPaint);
    }

    @RequiresApi(api = 19)
    /* JADX INFO: renamed from: a */
    private void m62166a(Path path, Path path2, Path path3, RectF rectF, RectF rectF2, RectF rectF3) {
        path.reset();
        float f = this.f57704Fd;
        path.addRoundRect(rectF, f, f, Path.Direction.CW);
        path2.addArc(rectF2, 90.0f, -180.0f);
        path3.addArc(rectF3, 90.0f, 180.0f);
        Path path4 = this.f57710Fj;
        Path.Op op = Path.Op.DIFFERENCE;
        path.op(path4, op);
        path.op(this.f57711Fk, op);
    }

    /* JADX INFO: renamed from: b */
    private void m62168b(Path path, RectF rectF, RectF rectF2, RectF rectF3) {
        path.reset();
        path.moveTo(rectF.left, rectF.top + this.f57704Fd);
        this.f57703Fb.set(rectF);
        RectF rectF4 = this.f57703Fb;
        float f = rectF4.top;
        float f2 = this.f57704Fd;
        rectF4.bottom = f + (f2 * 2.0f);
        rectF4.right = rectF4.left + (f2 * 2.0f);
        path.arcTo(rectF4, 180.0f, 90.0f);
        path.lineTo(rectF.width() - this.f57704Fd, rectF.top);
        this.f57703Fb.set(rectF);
        RectF rectF5 = this.f57703Fb;
        float f3 = rectF5.right;
        float f4 = this.f57704Fd;
        rectF5.left = f3 - (f4 * 2.0f);
        rectF5.bottom = rectF5.top + (f4 * 2.0f);
        path.arcTo(rectF5, 270.0f, 90.0f);
        path.lineTo(rectF.right, rectF3.top);
        path.arcTo(rectF3, 270.0f, -180.0f);
        path.lineTo(rectF.right, rectF.bottom - this.f57704Fd);
        this.f57703Fb.set(rectF);
        RectF rectF6 = this.f57703Fb;
        float f5 = rectF6.right;
        float f6 = this.f57704Fd;
        rectF6.left = f5 - (f6 * 2.0f);
        rectF6.top = rectF6.bottom - (f6 * 2.0f);
        path.arcTo(rectF6, 0.0f, 90.0f);
        path.lineTo(rectF.left + this.f57704Fd, rectF.bottom);
        this.f57703Fb.set(rectF);
        RectF rectF7 = this.f57703Fb;
        float f7 = rectF7.left;
        float f8 = this.f57704Fd;
        rectF7.right = f7 + (f8 * 2.0f);
        rectF7.top = rectF7.bottom - (f8 * 2.0f);
        path.arcTo(rectF7, 90.0f, 90.0f);
        path.lineTo(rectF.left, rectF2.bottom);
        path.arcTo(rectF2, 90.0f, -180.0f);
        path.close();
    }

    /* JADX INFO: renamed from: a */
    private void m62167a(RectF rectF, RectF rectF2) {
        rectF2.set(rectF);
        float f = rectF2.left;
        float f2 = this.f57706Ff;
        float f3 = f - f2;
        rectF2.left = f3;
        rectF2.right = f3 + (f2 * 2.0f);
        float fHeight = rectF.height();
        float f4 = this.f57706Ff;
        float f5 = rectF2.top + ((fHeight - (f4 * 2.0f)) / 2.0f);
        rectF2.top = f5;
        rectF2.bottom = f5 + (f4 * 2.0f);
    }

    /* JADX INFO: renamed from: b */
    private void m62169b(RectF rectF, RectF rectF2) {
        rectF2.set(rectF);
        float f = rectF2.right;
        float f2 = this.f57706Ff;
        float f3 = f + f2;
        rectF2.right = f3;
        rectF2.left = f3 - (f2 * 2.0f);
        float fHeight = rectF.height();
        float f4 = this.f57706Ff;
        float f5 = rectF2.top + ((fHeight - (f4 * 2.0f)) / 2.0f);
        rectF2.top = f5;
        rectF2.bottom = f5 + (f4 * 2.0f);
    }

    @Override // com.kwad.components.core.widget.InterfaceC14208d
    /* JADX INFO: renamed from: a */
    public final void mo62171a(C14209e c14209e) {
        int color = getResources().getColor(C14385R.color.ksad_reward_main_color);
        this.strokeColor = color;
        setTextColor(color);
        m62170lI();
        invalidate();
    }
}
