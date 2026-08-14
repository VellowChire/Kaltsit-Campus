package com.ubix.ssp.p1504ad.p1509e;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import android.graphics.Shader;
import android.text.TextUtils;
import android.view.View;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23326q;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.m */
/* JADX INFO: loaded from: classes7.dex */
public class C23181m extends View {

    /* JADX INFO: renamed from: a */
    private String f72187a;

    /* JADX INFO: renamed from: b */
    private String f72188b;

    /* JADX INFO: renamed from: c */
    Path f72189c;

    /* JADX INFO: renamed from: d */
    Path f72190d;

    /* JADX INFO: renamed from: e */
    Paint f72191e;

    /* JADX INFO: renamed from: f */
    Paint f72192f;

    /* JADX INFO: renamed from: g */
    Paint f72193g;

    /* JADX INFO: renamed from: h */
    Paint f72194h;

    /* JADX INFO: renamed from: i */
    int f72195i;

    /* JADX INFO: renamed from: j */
    boolean f72196j;

    /* JADX INFO: renamed from: k */
    boolean f72197k;

    /* JADX INFO: renamed from: l */
    private int f72198l;

    /* JADX INFO: renamed from: m */
    private int f72199m;

    /* JADX INFO: renamed from: n */
    private int f72200n;

    /* JADX INFO: renamed from: o */
    RectF f72201o;

    /* JADX INFO: renamed from: p */
    private String[] f72202p;

    /* JADX INFO: renamed from: q */
    private Path f72203q;

    /* JADX INFO: renamed from: r */
    private String f72204r;

    /* JADX INFO: renamed from: s */
    private Bitmap f72205s;

    /* JADX INFO: renamed from: t */
    private Matrix f72206t;

    /* JADX INFO: renamed from: u */
    private float f72207u;

    /* JADX INFO: renamed from: v */
    boolean f72208v;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.m$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C23181m c23181m = C23181m.this;
                if (!c23181m.f72208v) {
                    c23181m.postDelayed(this, 16L);
                    return;
                }
                c23181m.m79250c();
                C23181m.this.invalidate();
                C23181m c23181m2 = C23181m.this;
                if (!c23181m2.f72197k) {
                    c23181m2.postDelayed(this, 16L);
                } else {
                    c23181m2.postDelayed(this, 1000L);
                    C23181m.this.f72197k = false;
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public C23181m(Context context) {
        super(context);
        this.f72187a = "左滑或点击";
        this.f72188b = "跳转详情页或第三方应用";
        this.f72189c = null;
        this.f72190d = null;
        this.f72191e = new Paint(1);
        this.f72192f = new Paint(1);
        this.f72193g = new Paint(1);
        this.f72194h = new Paint(1);
        this.f72195i = 0;
        this.f72196j = true;
        this.f72198l = 160;
        this.f72202p = null;
        this.f72203q = new Path();
        this.f72204r = this.f72187a + this.f72188b;
        this.f72205s = null;
        this.f72206t = new Matrix();
        this.f72207u = C23326q.m80161a().m80168a(context);
        this.f72205s = C23180l.m79244a(getContext(), "ubix/ic_full_slide_arrow.webp", 0, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m79250c() {
        RectF rectF = new RectF(this.f72201o);
        this.f72195i = this.f72196j ? this.f72195i + 2 : this.f72195i - 8;
        int i = this.f72195i;
        int i2 = this.f72198l / 2;
        if (i > i2) {
            this.f72195i = i2;
            this.f72197k = false;
            this.f72196j = false;
        }
        if (this.f72195i < 0) {
            this.f72195i = 0;
            this.f72196j = true;
            this.f72197k = true;
        }
        this.f72189c.reset();
        rectF.left -= this.f72195i;
        this.f72189c.addRect(rectF, Path.Direction.CW);
        this.f72189c.moveTo(this.f72200n - this.f72195i, 0.0f);
        Path path = this.f72189c;
        int i3 = this.f72200n - this.f72198l;
        int i4 = this.f72195i;
        path.quadTo(i3 - i4, this.f72199m, r1 - i4, getMeasuredHeight());
        this.f72203q.reset();
        this.f72203q.moveTo(this.f72200n, 0.0f);
        this.f72203q.quadTo(r1 - this.f72198l, this.f72199m, this.f72200n, getMeasuredHeight());
    }

    /* JADX INFO: renamed from: a */
    public void m79251a() {
        this.f72191e.setShader(new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), 0.0f, Color.parseColor("#66ffffff"), Color.parseColor("#40ffffff"), Shader.TileMode.CLAMP));
        this.f72191e.setStrokeWidth(1.0f);
        this.f72191e.setStyle(Paint.Style.FILL);
        this.f72198l = (this.f72200n / 5) * 4;
        this.f72189c = new Path();
        RectF rectF = new RectF(this.f72200n, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        this.f72201o = rectF;
        this.f72189c.addRect(rectF, Path.Direction.CW);
        this.f72189c.moveTo(this.f72200n, 0.0f);
        this.f72189c.quadTo(r1 - this.f72198l, this.f72199m, this.f72200n, getMeasuredHeight());
    }

    /* JADX INFO: renamed from: a */
    public void m79252a(int i, int i2) {
        if (this.f72200n == i && this.f72199m == i2) {
            return;
        }
        this.f72200n = i / 2;
        this.f72199m = i2 / 2;
        m79251a();
        this.f72208v = true;
    }

    /* JADX INFO: renamed from: a */
    public void m79253a(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            this.f72187a = str;
        }
        if (!TextUtils.isEmpty(str2)) {
            this.f72188b = str2;
        }
        this.f72204r = this.f72187a + this.f72188b;
        invalidate();
    }

    /* JADX INFO: renamed from: a */
    public boolean m79254a(float f, float f2) {
        C23329t.m80222e("isInside pos=" + f + ";;" + f2);
        PathMeasure pathMeasure = new PathMeasure(this.f72203q, false);
        float[] fArr = new float[2];
        for (float f3 = f2 - 10.0f; f3 < pathMeasure.getLength(); f3 += 1.0f) {
            pathMeasure.getPosTan(f3, fArr, null);
            C23329t.m80222e("pos=" + fArr[0] + ";" + fArr[1] + ";" + f2);
            float f4 = fArr[1];
            if (((int) f4) <= f2 && f4 + 1.0f >= f2) {
                C23329t.m80222e("getTargetX=" + fArr[0] + "；realX=" + f);
                return f >= fArr[0] - ((float) this.f72195i);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public void m79255b() {
        setWillNotDraw(false);
        m79251a();
        if (this.f72201o == null) {
            return;
        }
        postDelayed(new a(), 16L);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f72189c != null) {
            this.f72206t.setScale(1.0f, 1.0f);
            this.f72206t.postTranslate((this.f72200n - (this.f72198l / 5)) - this.f72195i, this.f72199m);
            canvas.drawBitmap(this.f72205s, this.f72206t, null);
            canvas.drawPath(this.f72189c, this.f72191e);
        }
        Path path = this.f72190d;
        if (path != null) {
            canvas.drawPath(path, this.f72192f);
        }
        Paint paint = this.f72193g;
        if (paint != null) {
            Paint.Align align = Paint.Align.CENTER;
            paint.setTextAlign(align);
            this.f72193g.setTextSize(this.f72207u * 14.0f);
            this.f72193g.setColor(-1);
            this.f72194h.setTextAlign(align);
            this.f72194h.setTextSize(this.f72207u * 14.0f);
            this.f72194h.setColor(-16777216);
            int i = 0;
            while (i < this.f72204r.length()) {
                float fMeasureText = this.f72193g.measureText(this.f72204r, 0, 1);
                Paint.FontMetrics fontMetrics = this.f72193g.getFontMetrics();
                float f = (-fontMetrics.top) + fontMetrics.bottom;
                int i2 = (int) (((this.f72200n * 2) - (this.f72207u * 14.0f)) - (fMeasureText / 2.0f));
                String str = this.f72204r.charAt(i) + "";
                float f2 = i2;
                float f3 = this.f72207u;
                int i3 = i + 1;
                float length = ((int) (this.f72199m - ((this.f72204r.length() * f) / 2.0f))) + (f * i3);
                canvas.drawText(str, f2 + f3, f3 + length, this.f72194h);
                canvas.drawText(this.f72204r.charAt(i) + "", f2, length, this.f72193g);
                i = i3;
            }
        }
    }
}
