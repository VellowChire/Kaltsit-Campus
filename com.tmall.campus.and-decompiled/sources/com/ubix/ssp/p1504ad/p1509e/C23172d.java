package com.ubix.ssp.p1504ad.p1509e;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import android.graphics.Shader;
import android.text.TextUtils;
import android.view.View;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.d */
/* JADX INFO: loaded from: classes7.dex */
public class C23172d extends View {

    /* JADX INFO: renamed from: a */
    private String f72055a;

    /* JADX INFO: renamed from: b */
    private String f72056b;

    /* JADX INFO: renamed from: c */
    Path f72057c;

    /* JADX INFO: renamed from: d */
    Path f72058d;

    /* JADX INFO: renamed from: e */
    Paint f72059e;

    /* JADX INFO: renamed from: f */
    Paint f72060f;

    /* JADX INFO: renamed from: g */
    int f72061g;

    /* JADX INFO: renamed from: h */
    boolean f72062h;

    /* JADX INFO: renamed from: i */
    boolean f72063i;

    /* JADX INFO: renamed from: j */
    private int f72064j;

    /* JADX INFO: renamed from: k */
    private int f72065k;

    /* JADX INFO: renamed from: l */
    private int f72066l;

    /* JADX INFO: renamed from: m */
    private Path f72067m;

    /* JADX INFO: renamed from: n */
    RectF f72068n;

    /* JADX INFO: renamed from: o */
    private String[] f72069o;

    /* JADX INFO: renamed from: p */
    boolean f72070p;

    /* JADX INFO: renamed from: q */
    private Bitmap f72071q;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.d$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C23172d c23172d = C23172d.this;
                if (!c23172d.f72070p) {
                    c23172d.postDelayed(this, 16L);
                    return;
                }
                c23172d.m79156b();
                C23172d.this.invalidate();
                C23172d c23172d2 = C23172d.this;
                if (!c23172d2.f72063i) {
                    c23172d2.postDelayed(this, 16L);
                } else {
                    c23172d2.postDelayed(this, 1000L);
                    C23172d.this.f72063i = false;
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public C23172d(Context context) {
        super(context);
        this.f72055a = "";
        this.f72056b = "跳转详情页或第三方应用";
        this.f72057c = null;
        this.f72058d = null;
        this.f72059e = new Paint(1);
        this.f72060f = new Paint(1);
        this.f72061g = 0;
        this.f72062h = true;
        this.f72064j = 300;
        this.f72067m = new Path();
        this.f72069o = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m79156b() {
        RectF rectF = new RectF(this.f72068n);
        this.f72061g = this.f72062h ? this.f72061g + 3 : this.f72061g - 4;
        int i = this.f72061g;
        int i2 = this.f72064j / 4;
        if (i > i2) {
            this.f72061g = i2;
            this.f72063i = false;
            this.f72062h = false;
        }
        if (this.f72061g < 0) {
            this.f72061g = 0;
            this.f72062h = true;
            this.f72063i = true;
        }
        this.f72058d.reset();
        this.f72057c.reset();
        rectF.top -= this.f72061g;
        this.f72057c.addRect(rectF, Path.Direction.CW);
        this.f72057c.moveTo(0.0f, this.f72065k - this.f72061g);
        Path path = this.f72057c;
        int i3 = this.f72066l;
        int i4 = this.f72065k - this.f72064j;
        int i5 = this.f72061g;
        path.quadTo(i3, i4 - i5, i3 * 2, r4 - i5);
        this.f72058d.moveTo(0.0f, this.f72065k - this.f72061g);
        Path path2 = this.f72058d;
        int i6 = this.f72066l;
        int i7 = this.f72065k - this.f72064j;
        int i8 = this.f72061g;
        path2.quadTo(i6, i7 - i8, i6 * 2, r4 - i8);
        this.f72067m.reset();
        this.f72067m.moveTo(0.0f, this.f72065k);
        this.f72067m.quadTo(this.f72066l, r3 - this.f72064j, r1 * 2, this.f72065k);
    }

    /* JADX INFO: renamed from: a */
    public void m79157a() {
        this.f72059e.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, getMeasuredHeight(), Color.parseColor("#80020202"), Color.parseColor("#00d9d9d9"), Shader.TileMode.CLAMP));
        this.f72059e.setStrokeWidth(1.0f);
        this.f72059e.setStyle(Paint.Style.FILL);
        this.f72060f.setColor(-1);
        this.f72060f.setStrokeWidth(4.0f);
        this.f72060f.setStyle(Paint.Style.STROKE);
        this.f72057c = new Path();
        RectF rectF = new RectF(0.0f, this.f72065k, this.f72066l * 2, getMeasuredHeight());
        this.f72068n = rectF;
        this.f72057c.addRect(rectF, Path.Direction.CW);
        this.f72057c.moveTo(0.0f, this.f72065k);
        this.f72057c.quadTo(this.f72066l, r3 - this.f72064j, r1 * 2, this.f72065k);
        Path path = new Path();
        this.f72058d = path;
        path.moveTo(0.0f, this.f72065k);
        this.f72058d.quadTo(this.f72066l, r3 - this.f72064j, r1 * 2, this.f72065k);
    }

    /* JADX INFO: renamed from: a */
    public void m79158a(int i, int i2) {
        if (this.f72066l == i && this.f72065k == i2) {
            return;
        }
        this.f72066l = i / 2;
        this.f72065k = i2 / 2;
        this.f72064j = (int) (((double) Math.min(i, i2)) * 0.25d);
        m79157a();
        this.f72070p = true;
    }

    /* JADX INFO: renamed from: a */
    public void m79159a(boolean z) {
        if (z) {
            this.f72071q = C23180l.m79244a(getContext(), "ubix/ic_full_slide_arrow.webp", 90, true);
        }
        setWillNotDraw(false);
        m79157a();
        if (this.f72068n == null) {
            return;
        }
        postDelayed(new a(), 16L);
    }

    /* JADX INFO: renamed from: a */
    public boolean m79160a(float f, float f2) {
        C23329t.m80222e("inside 1 x=" + f + ";y=" + f2);
        boolean z = false;
        PathMeasure pathMeasure = new PathMeasure(this.f72067m, false);
        float[] fArr = new float[2];
        float f3 = f - 10.0f;
        C23329t.m80222e("inside 2");
        while (true) {
            if (f3 >= pathMeasure.getLength()) {
                break;
            }
            pathMeasure.getPosTan(f3, fArr, null);
            C23329t.m80222e("pos=" + fArr[0] + ";" + fArr[1] + ";" + f);
            float f4 = fArr[0];
            if (((int) f4) > f || f4 + 1.0f < f) {
                f3 += 1.0f;
            } else {
                C23329t.m80222e("getTargetX=" + fArr[1] + "；realX=" + f2);
                if (f2 >= fArr[1] - this.f72061g) {
                    z = true;
                }
            }
        }
        C23329t.m80222e("inside 3");
        return z;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Path path = this.f72057c;
        if (path != null) {
            canvas.drawPath(path, this.f72059e);
        }
        Bitmap bitmap = this.f72071q;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, this.f72066l - (bitmap.getWidth() / 2), (float) ((((double) this.f72065k) - (((double) this.f72064j) * 0.4d)) - ((double) this.f72061g)), (Paint) null);
        }
        Path path2 = this.f72058d;
        if (path2 != null) {
            canvas.drawPath(path2, this.f72060f);
        }
    }

    public void setSubTitle(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f72056b = str;
        invalidate();
    }

    public void setTitle(String str) {
        this.f72055a = str;
        invalidate();
    }
}
