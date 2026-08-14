package p007cj.mobile.p012fw.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Checkable;
import android.widget.FrameLayout;
import java.util.ArrayList;
import p007cj.mobile._ms;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public class PtgRoundFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: _a */
    public C2098_a f2937_a;

    /* JADX INFO: renamed from: cj.mobile.fw.widget.PtgRoundFrameLayout$_a */
    public static class C2098_a {

        /* JADX INFO: renamed from: _a */
        public float[] f2938_a;

        /* JADX INFO: renamed from: _b */
        public Path f2939_b;

        /* JADX INFO: renamed from: _c */
        public Paint f2940_c;

        /* JADX INFO: renamed from: _d */
        public boolean f2941_d;

        /* JADX INFO: renamed from: _e */
        public int f2942_e;

        /* JADX INFO: renamed from: _f */
        public int f2943_f;

        /* JADX INFO: renamed from: _g */
        public ColorStateList f2944_g;

        /* JADX INFO: renamed from: _h */
        public int f2945_h;

        /* JADX INFO: renamed from: _i */
        public boolean f2946_i;

        /* JADX INFO: renamed from: _j */
        public boolean f2947_j;

        /* JADX INFO: renamed from: _k */
        public RectF f2948_k;

        /* JADX INFO: renamed from: _l */
        public RectF f2949_l;

        /* JADX INFO: renamed from: _m */
        public PointF f2950_m;

        /* JADX INFO: renamed from: _n */
        public PorterDuffXfermode f2951_n;

        /* JADX INFO: renamed from: _o */
        public PorterDuffXfermode f2952_o;

        /* JADX INFO: renamed from: _p */
        public PorterDuffXfermode f2953_p;

        public C2098_a() {
            this.f2938_a = new float[8];
            this.f2941_d = false;
        }

        public /* synthetic */ C2098_a(int i) {
            this();
        }

        /* JADX INFO: renamed from: _b */
        public static void m1291_b(View view) {
            view.setLayerType(2, null);
        }

        /* JADX INFO: renamed from: _a */
        public final void m1292_a(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1244R.styleable.FwRoundFrameLayoutStyle);
            this.f2941_d = typedArrayObtainStyledAttributes.getBoolean(C1244R.styleable.FwRoundFrameLayoutStyle_fw_round_as_circle, false);
            ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(C1244R.styleable.FwRoundFrameLayoutStyle_fw_round_stroke_color);
            this.f2944_g = colorStateList;
            if (colorStateList != null) {
                this.f2943_f = colorStateList.getDefaultColor();
                this.f2942_e = this.f2944_g.getDefaultColor();
            } else {
                this.f2943_f = -1;
                this.f2942_e = -1;
            }
            this.f2945_h = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1244R.styleable.FwRoundFrameLayoutStyle_fw_round_stroke_width, 0);
            this.f2946_i = typedArrayObtainStyledAttributes.getBoolean(C1244R.styleable.FwRoundFrameLayoutStyle_fw_clip_background, true);
            this.f2947_j = typedArrayObtainStyledAttributes.getBoolean(C1244R.styleable.FwRoundFrameLayoutStyle_fw_clip_padding, false);
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1244R.styleable.FwRoundFrameLayoutStyle_fw_round_corner, 0);
            int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1244R.styleable.FwRoundFrameLayoutStyle_fw_round_corner_top_left, dimensionPixelSize);
            int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1244R.styleable.FwRoundFrameLayoutStyle_fw_round_corner_top_right, dimensionPixelSize);
            int dimensionPixelSize4 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1244R.styleable.FwRoundFrameLayoutStyle_fw_round_corner_bottom_left, dimensionPixelSize);
            int dimensionPixelSize5 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1244R.styleable.FwRoundFrameLayoutStyle_fw_round_corner_bottom_right, dimensionPixelSize);
            typedArrayObtainStyledAttributes.recycle();
            float[] fArr = this.f2938_a;
            float f = dimensionPixelSize2;
            fArr[0] = f;
            fArr[1] = f;
            float f2 = dimensionPixelSize3;
            fArr[2] = f2;
            fArr[3] = f2;
            float f3 = dimensionPixelSize5;
            fArr[4] = f3;
            fArr[5] = f3;
            float f4 = dimensionPixelSize4;
            fArr[6] = f4;
            fArr[7] = f4;
            this.f2948_k = new RectF();
            this.f2939_b = new Path();
            Paint paint = new Paint();
            this.f2940_c = paint;
            paint.setColor(-1);
            this.f2940_c.setAntiAlias(true);
            this.f2940_c.setDither(true);
            this.f2940_c.setStrokeCap(Paint.Cap.ROUND);
            this.f2940_c.setStrokeJoin(Paint.Join.ROUND);
            this.f2949_l = new RectF();
            this.f2950_m = new PointF(0.0f, 0.0f);
            this.f2951_n = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
            this.f2952_o = new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER);
            this.f2953_p = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: _a */
        public final void m1293_a(View view) {
            ColorStateList colorStateList;
            if ((view instanceof _ms) && (colorStateList = this.f2944_g) != null && colorStateList.isStateful()) {
                ArrayList arrayList = new ArrayList();
                if (view instanceof Checkable) {
                    arrayList.add(Integer.valueOf(R.attr.state_checkable));
                    if (((Checkable) view).isChecked()) {
                        arrayList.add(Integer.valueOf(R.attr.state_checked));
                    }
                }
                if (view.isEnabled()) {
                    arrayList.add(Integer.valueOf(R.attr.state_enabled));
                }
                if (view.isFocused()) {
                    arrayList.add(Integer.valueOf(R.attr.state_focused));
                }
                if (view.isPressed()) {
                    arrayList.add(Integer.valueOf(R.attr.state_pressed));
                }
                if (view.isHovered()) {
                    arrayList.add(Integer.valueOf(R.attr.state_hovered));
                }
                if (view.isSelected()) {
                    arrayList.add(Integer.valueOf(R.attr.state_selected));
                }
                if (view.isActivated()) {
                    arrayList.add(Integer.valueOf(R.attr.state_activated));
                }
                if (view.hasWindowFocus()) {
                    arrayList.add(Integer.valueOf(R.attr.state_window_focused));
                }
                int[] iArr = new int[arrayList.size()];
                for (int i = 0; i < arrayList.size(); i++) {
                    iArr[i] = ((Integer) arrayList.get(i)).intValue();
                }
                ((PtgRoundFrameLayout) view).setStrokeColor(this.f2944_g.getColorForState(iArr, this.f2942_e));
            }
        }

        /* JADX INFO: renamed from: _c */
        public final void m1294_c(View view) {
            int iWidth = (int) this.f2948_k.width();
            int iHeight = (int) this.f2948_k.height();
            if (this.f2947_j) {
                this.f2949_l.left = view.getPaddingLeft();
                this.f2949_l.top = view.getPaddingTop();
                this.f2949_l.right = iWidth - view.getPaddingRight();
                this.f2949_l.bottom = iHeight - view.getPaddingBottom();
            } else {
                RectF rectF = this.f2949_l;
                rectF.left = 0.0f;
                rectF.top = 0.0f;
                rectF.right = iWidth;
                rectF.bottom = iHeight;
            }
            this.f2939_b.reset();
            if (!this.f2941_d) {
                this.f2939_b.addRoundRect(this.f2949_l, this.f2938_a, Path.Direction.CW);
                return;
            }
            float fMin = Math.min(this.f2949_l.width(), this.f2949_l.height()) / 2.0f;
            PointF pointF = this.f2950_m;
            float f = iWidth / 2;
            pointF.x = f;
            float f2 = iHeight / 2;
            pointF.y = f2;
            this.f2939_b.addCircle(f, f2, fMin, Path.Direction.CW);
        }
    }

    public PtgRoundFrameLayout(Context context) {
        super(context);
        C2098_a c2098_a = new C2098_a(0);
        this.f2937_a = c2098_a;
        c2098_a.m1292_a(context, null);
    }

    public PtgRoundFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C2098_a c2098_a = new C2098_a(0);
        this.f2937_a = c2098_a;
        c2098_a.m1292_a(context, attributeSet);
    }

    public PtgRoundFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C2098_a c2098_a = new C2098_a(0);
        this.f2937_a = c2098_a;
        c2098_a.m1292_a(context, attributeSet);
    }

    public PtgRoundFrameLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        C2098_a c2098_a = new C2098_a(0);
        this.f2937_a = c2098_a;
        c2098_a.m1292_a(context, attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.saveLayer(this.f2937_a.f2948_k, null, 31);
        super.dispatchDraw(canvas);
        this.f2937_a.getClass();
        C2098_a.m1291_b(this);
        C2098_a c2098_a = this.f2937_a;
        if (!c2098_a.f2941_d) {
            float[] fArr = c2098_a.f2938_a;
            if (fArr[0] <= 0.0f && fArr[2] <= 0.0f && fArr[4] <= 0.0f) {
                float f = fArr[6];
            }
        }
        if (c2098_a.f2945_h > 0) {
            c2098_a.f2940_c.setXfermode(c2098_a.f2951_n);
            c2098_a.f2940_c.setColor(-1);
            c2098_a.f2940_c.setStrokeWidth(c2098_a.f2945_h);
            Paint paint = c2098_a.f2940_c;
            Paint.Style style = Paint.Style.STROKE;
            paint.setStyle(style);
            canvas.drawPath(c2098_a.f2939_b, c2098_a.f2940_c);
            c2098_a.f2940_c.setXfermode(c2098_a.f2952_o);
            c2098_a.f2940_c.setColor(c2098_a.f2943_f);
            c2098_a.f2940_c.setStyle(style);
            canvas.drawPath(c2098_a.f2939_b, c2098_a.f2940_c);
        }
        c2098_a.f2940_c.setXfermode(c2098_a.f2953_p);
        c2098_a.f2940_c.setColor(-1);
        c2098_a.f2940_c.setStyle(Paint.Style.FILL);
        canvas.drawPath(c2098_a.f2939_b, c2098_a.f2940_c);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        this.f2937_a.m1294_c(this);
        if (!this.f2937_a.f2946_i) {
            super.draw(canvas);
            return;
        }
        canvas.save();
        canvas.clipPath(this.f2937_a.f2939_b);
        super.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        this.f2937_a.m1293_a(this);
    }

    public float getBottomLeftRadius() {
        return this.f2937_a.f2938_a[4];
    }

    public float getBottomRightRadius() {
        return this.f2937_a.f2938_a[6];
    }

    public int getStrokeColor() {
        return this.f2937_a.f2943_f;
    }

    public int getStrokeWidth() {
        return this.f2937_a.f2945_h;
    }

    public float getTopLeftRadius() {
        return this.f2937_a.f2938_a[0];
    }

    public float getTopRightRadius() {
        return this.f2937_a.f2938_a[2];
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        C2098_a c2098_a = this.f2937_a;
        c2098_a.f2948_k.set(0.0f, 0.0f, i, i2);
        c2098_a.m1294_c(this);
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
        super.refreshDrawableState();
        this.f2937_a.m1293_a(this);
    }

    public void setBottomLeftRadius(int i) {
        float[] fArr = this.f2937_a.f2938_a;
        float f = i;
        fArr[4] = f;
        fArr[5] = f;
        invalidate();
    }

    public void setBottomRightRadius(int i) {
        float[] fArr = this.f2937_a.f2938_a;
        float f = i;
        fArr[6] = f;
        fArr[7] = f;
        invalidate();
    }

    public void setClipBackground(boolean z) {
        this.f2937_a.f2946_i = z;
        invalidate();
    }

    public void setRadius(int i) {
        int i2 = 0;
        while (true) {
            float[] fArr = this.f2937_a.f2938_a;
            if (i2 >= fArr.length) {
                invalidate();
                return;
            } else {
                fArr[i2] = i;
                i2++;
            }
        }
    }

    public void setRoundAsCircle(boolean z) {
        this.f2937_a.f2941_d = z;
        invalidate();
    }

    public void setStrokeColor(int i) {
        this.f2937_a.f2943_f = i;
        invalidate();
    }

    public void setStrokeWidth(int i) {
        this.f2937_a.f2945_h = i;
        invalidate();
    }

    public void setTopLeftRadius(int i) {
        float[] fArr = this.f2937_a.f2938_a;
        float f = i;
        fArr[0] = f;
        fArr[1] = f;
        invalidate();
    }

    public void setTopRightRadius(int i) {
        float[] fArr = this.f2937_a.f2938_a;
        float f = i;
        fArr[2] = f;
        fArr[3] = f;
        invalidate();
    }
}
