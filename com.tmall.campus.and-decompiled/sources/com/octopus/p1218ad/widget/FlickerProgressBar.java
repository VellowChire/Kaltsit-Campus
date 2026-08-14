package com.octopus.p1218ad.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import com.octopus.p1218ad.C17080R;
import com.octopus.p1218ad.internal.utilities.ViewUtil;

/* JADX INFO: loaded from: classes6.dex */
public class FlickerProgressBar extends View {

    /* JADX INFO: renamed from: a */
    private final PorterDuffXfermode f64336a;

    /* JADX INFO: renamed from: b */
    private int f64337b;

    /* JADX INFO: renamed from: c */
    private final float f64338c;

    /* JADX INFO: renamed from: d */
    private Paint f64339d;

    /* JADX INFO: renamed from: e */
    private Paint f64340e;

    /* JADX INFO: renamed from: f */
    private Paint f64341f;

    /* JADX INFO: renamed from: g */
    private String f64342g;

    /* JADX INFO: renamed from: h */
    private Rect f64343h;

    /* JADX INFO: renamed from: i */
    private RectF f64344i;

    /* JADX INFO: renamed from: j */
    private Canvas f64345j;

    /* JADX INFO: renamed from: k */
    private boolean f64346k;

    /* JADX INFO: renamed from: l */
    private boolean f64347l;

    /* JADX INFO: renamed from: m */
    private int f64348m;

    /* JADX INFO: renamed from: n */
    private int f64349n;

    /* JADX INFO: renamed from: o */
    private Bitmap f64350o;

    /* JADX INFO: renamed from: p */
    private float f64351p;

    /* JADX INFO: renamed from: q */
    private int f64352q;

    /* JADX INFO: renamed from: r */
    private int f64353r;

    /* JADX INFO: renamed from: s */
    private int f64354s;

    public FlickerProgressBar(Context context) {
        this(context, null, 0);
    }

    public FlickerProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FlickerProgressBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f64336a = new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP);
        this.f64338c = 100.0f;
        m75727a(attributeSet);
    }

    /* JADX INFO: renamed from: a */
    private void m75727a(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C17080R.styleable.OctFlickerProgressBar);
        try {
            this.f64348m = (int) typedArrayObtainStyledAttributes.getDimension(C17080R.styleable.OctFlickerProgressBar_octTextSize, 12.0f);
            this.f64352q = typedArrayObtainStyledAttributes.getColor(C17080R.styleable.OctFlickerProgressBar_octLoadingColor, Color.parseColor("#40c4ff"));
            this.f64353r = typedArrayObtainStyledAttributes.getColor(C17080R.styleable.OctFlickerProgressBar_octStopColor, Color.parseColor("#ff9800"));
            this.f64349n = (int) typedArrayObtainStyledAttributes.getDimension(C17080R.styleable.OctFlickerProgressBar_octRadius, 0.0f);
            this.f64337b = (int) typedArrayObtainStyledAttributes.getDimension(C17080R.styleable.OctFlickerProgressBar_octBorderWidth, 2.0f);
            this.f64342g = "立即下载";
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: c */
    private void m75729c() {
        Paint paint = new Paint(5);
        this.f64340e = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.f64340e.setStrokeWidth(this.f64337b);
        Paint paint2 = new Paint(1);
        this.f64341f = paint2;
        paint2.setStyle(Paint.Style.FILL);
        Paint paint3 = new Paint(1);
        this.f64339d = paint3;
        paint3.setTextSize(this.f64348m);
        this.f64343h = new Rect();
        int i = this.f64337b;
        this.f64344i = new RectF(i, i, getMeasuredWidth() - this.f64337b, getMeasuredHeight() - this.f64337b);
        if (this.f64347l) {
            this.f64354s = this.f64353r;
        } else {
            this.f64354s = this.f64352q;
        }
        m75731d();
    }

    /* JADX INFO: renamed from: d */
    private void m75731d() {
        this.f64350o = Bitmap.createBitmap(getMeasuredWidth() - this.f64337b, getMeasuredHeight() - this.f64337b, Bitmap.Config.ARGB_8888);
        this.f64345j = new Canvas(this.f64350o);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode == Integer.MIN_VALUE) {
            size2 = ViewUtil.dip2px(getContext(), 36.0f);
        } else if (mode != 0 && mode != 1073741824) {
            size2 = 0;
        }
        setMeasuredDimension(size, size2);
        if (this.f64350o == null) {
            m75729c();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        m75726a(canvas);
        m75728b(canvas);
        m75730c(canvas);
        m75732d(canvas);
    }

    /* JADX INFO: renamed from: a */
    private void m75726a(Canvas canvas) {
        this.f64340e.setColor(this.f64354s);
        RectF rectF = this.f64344i;
        int i = this.f64349n;
        canvas.drawRoundRect(rectF, i, i, this.f64340e);
    }

    /* JADX INFO: renamed from: b */
    private void m75728b(Canvas canvas) {
        this.f64341f.setColor(this.f64354s);
        float measuredWidth = (this.f64351p / 100.0f) * getMeasuredWidth();
        this.f64345j.save();
        this.f64345j.clipRect(0.0f, 0.0f, measuredWidth, getMeasuredHeight());
        this.f64345j.drawColor(this.f64354s);
        this.f64345j.restore();
        if (!this.f64347l) {
            this.f64341f.setXfermode(this.f64336a);
            this.f64341f.setXfermode(null);
        }
        Bitmap bitmap = this.f64350o;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.f64341f.setShader(new BitmapShader(bitmap, tileMode, tileMode));
        RectF rectF = this.f64344i;
        int i = this.f64349n;
        canvas.drawRoundRect(rectF, i, i, this.f64341f);
    }

    /* JADX INFO: renamed from: c */
    private void m75730c(Canvas canvas) {
        this.f64339d.setColor(this.f64354s);
        Paint paint = this.f64339d;
        String str = this.f64342g;
        paint.getTextBounds(str, 0, str.length(), this.f64343h);
        int iWidth = this.f64343h.width();
        int iHeight = this.f64343h.height();
        canvas.drawText(this.f64342g, (getMeasuredWidth() - iWidth) / 2.0f, (getMeasuredHeight() + iHeight) / 2.0f, this.f64339d);
    }

    /* JADX INFO: renamed from: d */
    private void m75732d(Canvas canvas) {
        this.f64339d.setColor(-1);
        int iWidth = this.f64343h.width();
        int iHeight = this.f64343h.height();
        float measuredWidth = (getMeasuredWidth() - iWidth) / 2.0f;
        float measuredHeight = (getMeasuredHeight() + iHeight) / 2.0f;
        float measuredWidth2 = (this.f64351p / 100.0f) * getMeasuredWidth();
        if (measuredWidth2 > measuredWidth) {
            canvas.save();
            canvas.clipRect(measuredWidth, 0.0f, Math.min(measuredWidth2, (iWidth * 1.1f) + measuredWidth), getMeasuredHeight());
            canvas.drawText(this.f64342g, measuredWidth, measuredHeight, this.f64339d);
            canvas.restore();
        }
    }

    public void setProgress(float f) {
        if (this.f64347l) {
            return;
        }
        if (f < 100.0f) {
            this.f64351p = f;
        } else {
            this.f64351p = 100.0f;
            m75733a();
        }
        invalidate();
    }

    public void setStop(boolean z) {
        this.f64347l = z;
        if (z) {
            this.f64354s = this.f64353r;
        } else {
            this.f64354s = this.f64352q;
        }
        invalidate();
    }

    /* JADX INFO: renamed from: a */
    public void m75733a() {
        this.f64342g = "点击安装";
        this.f64346k = true;
        setStop(true);
    }

    /* JADX INFO: renamed from: b */
    public void m75734b() {
        setStop(true);
        this.f64351p = 0.0f;
        this.f64346k = false;
        this.f64347l = false;
        this.f64354s = this.f64352q;
        this.f64342g = "立即下载";
        m75731d();
    }

    public float getProgress() {
        return this.f64351p;
    }

    public void setStatus(int i) {
        if (i == 2) {
            this.f64347l = false;
            this.f64342g = "下载中" + this.f64351p + "%";
        } else if (i == 4) {
            this.f64347l = true;
            this.f64342g = "继续下载";
        } else if (i == 8) {
            this.f64346k = true;
            this.f64342g = "点击安装";
        } else if (i == 16) {
            this.f64342g = "下载失败";
        }
        invalidate();
    }
}
