package com.ubix.ssp.p1504ad.p1509e;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextUtils;
import android.view.View;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23326q;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.c */
/* JADX INFO: loaded from: classes7.dex */
public class C23171c extends View {

    /* JADX INFO: renamed from: a */
    Paint f72028a;

    /* JADX INFO: renamed from: b */
    Paint f72029b;

    /* JADX INFO: renamed from: c */
    private Paint f72030c;

    /* JADX INFO: renamed from: d */
    private Paint f72031d;

    /* JADX INFO: renamed from: e */
    private Paint f72032e;

    /* JADX INFO: renamed from: f */
    private Paint f72033f;

    /* JADX INFO: renamed from: g */
    int f72034g;

    /* JADX INFO: renamed from: h */
    int f72035h;

    /* JADX INFO: renamed from: i */
    boolean f72036i;

    /* JADX INFO: renamed from: j */
    boolean f72037j;

    /* JADX INFO: renamed from: k */
    private int f72038k;

    /* JADX INFO: renamed from: l */
    private int f72039l;

    /* JADX INFO: renamed from: m */
    private int f72040m;

    /* JADX INFO: renamed from: n */
    private float f72041n;

    /* JADX INFO: renamed from: o */
    boolean f72042o;

    /* JADX INFO: renamed from: p */
    private String f72043p;

    /* JADX INFO: renamed from: q */
    private String f72044q;

    /* JADX INFO: renamed from: r */
    private int f72045r;

    /* JADX INFO: renamed from: s */
    private int f72046s;

    /* JADX INFO: renamed from: t */
    float f72047t;

    /* JADX INFO: renamed from: u */
    float f72048u;

    /* JADX INFO: renamed from: v */
    private int f72049v;

    /* JADX INFO: renamed from: w */
    private int f72050w;

    /* JADX INFO: renamed from: x */
    private Bitmap f72051x;

    /* JADX INFO: renamed from: y */
    private boolean f72052y;

    /* JADX INFO: renamed from: z */
    private float f72053z;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.c$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C23171c c23171c = C23171c.this;
                if (c23171c.f72036i) {
                    c23171c.f72035h -= 3;
                    c23171c.f72034g++;
                } else {
                    c23171c.f72034g -= 2;
                    c23171c.f72035h += 3;
                }
                c23171c.f72028a.setAlpha(c23171c.f72035h);
                C23171c c23171c2 = C23171c.this;
                c23171c2.f72029b.setAlpha(c23171c2.f72035h - 100);
                C23171c c23171c3 = C23171c.this;
                if (c23171c3.f72034g > c23171c3.f72038k) {
                    C23171c c23171c4 = C23171c.this;
                    c23171c4.f72034g = c23171c4.f72038k;
                    C23171c c23171c5 = C23171c.this;
                    c23171c5.f72037j = false;
                    c23171c5.f72036i = false;
                }
                C23171c c23171c6 = C23171c.this;
                if (c23171c6.f72034g < 0) {
                    c23171c6.f72034g = 0;
                    c23171c6.f72035h = 255;
                    c23171c6.f72029b.setAlpha(100);
                    C23171c c23171c7 = C23171c.this;
                    c23171c7.f72036i = true;
                    c23171c7.f72037j = true;
                }
                C23171c.this.invalidate();
                C23171c c23171c8 = C23171c.this;
                if (!c23171c8.f72037j) {
                    c23171c8.postDelayed(this, 16L);
                } else {
                    c23171c8.postDelayed(this, 1000L);
                    C23171c.this.f72037j = false;
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public C23171c(Context context, boolean z) {
        super(context);
        this.f72028a = new Paint(1);
        this.f72029b = new Paint(1);
        this.f72030c = new Paint(1);
        this.f72031d = new Paint(1);
        this.f72032e = new Paint(1);
        this.f72033f = new Paint(1);
        this.f72034g = 0;
        this.f72035h = 255;
        this.f72036i = true;
        this.f72038k = 30;
        this.f72041n = 0.0f;
        this.f72043p = "向上滑动或点击";
        this.f72044q = "跳转详情页或第三方应用";
        this.f72045r = 16;
        this.f72046s = 12;
        this.f72049v = 0;
        this.f72050w = 0;
        this.f72053z = 3.0f;
        this.f72052y = z;
        this.f72030c.setFakeBoldText(true);
        this.f72030c.setTextSize(C23326q.m80165d(this.f72045r));
        this.f72030c.setColor(-1);
        Paint paint = this.f72030c;
        Paint.Align align = Paint.Align.CENTER;
        paint.setTextAlign(align);
        this.f72031d.setTextSize(C23326q.m80165d(this.f72046s));
        this.f72031d.setColor(-1);
        this.f72031d.setTextAlign(align);
        this.f72032e.setColor(1711276032);
        this.f72033f.setColor(1711276032);
        this.f72032e.setTextAlign(align);
        this.f72033f.setTextAlign(align);
        this.f72032e.setTextSize(C23326q.m80165d(this.f72045r));
        this.f72033f.setTextSize(C23326q.m80165d(this.f72046s));
        this.f72053z = C23326q.m80161a().m80168a(context);
    }

    /* JADX INFO: renamed from: a */
    public void m79151a() {
        this.f72028a.setColor(-1);
        this.f72028a.setStrokeWidth(15.0f);
        Paint paint = this.f72028a;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.f72029b.setAlpha(100);
        this.f72029b.setColor(-1);
        this.f72029b.setStrokeWidth(15.0f);
        this.f72029b.setStyle(style);
    }

    /* JADX INFO: renamed from: a */
    public void m79152a(boolean z) {
        if (z) {
            this.f72051x = C23180l.m79244a(getContext(), "ubix/ic_full_slide_arrow.webp", 90, true);
        }
        setWillNotDraw(false);
        m79151a();
        postDelayed(new a(), 16L);
    }

    /* JADX INFO: renamed from: a */
    public void m79153a(boolean z, int i, int i2) {
        if (this.f72040m == i && this.f72039l == i2) {
            return;
        }
        this.f72040m = i;
        this.f72039l = i2;
        int i3 = i / 2;
        float f = (float) (((double) i3) * 0.8d);
        this.f72041n = f;
        this.f72047t = i3;
        double d = f;
        this.f72048u = (float) (((double) i2) - (0.1d * d));
        this.f72050w = (int) (d * (z ? 1.1d : 0.9d));
        m79151a();
        this.f72042o = true;
    }

    /* JADX INFO: renamed from: a */
    public boolean m79154a(float f, float f2) {
        C23329t.m80222e("isInside x=" + f + " ; " + f2);
        double dSqrt = Math.sqrt(Math.pow((double) (f - this.f72047t), 2.0d) + Math.pow((double) (f2 - (this.f72048u + ((float) this.f72049v))), 2.0d));
        C23329t.m80222e("length=" + dSqrt + " ; " + (this.f72041n + 30.0f + this.f72034g));
        return dSqrt < ((double) ((this.f72041n + 30.0f) + ((float) this.f72034g)));
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        try {
            Paint.FontMetrics fontMetrics = this.f72030c.getFontMetrics();
            Paint.FontMetrics fontMetrics2 = this.f72031d.getFontMetrics();
            int i = 0;
            int i2 = 0;
            while ((-fontMetrics.top) + fontMetrics.bottom > this.f72039l / 8.0f && i2 < 12) {
                this.f72045r = this.f72045r - 1;
                i2++;
                this.f72030c.setTextSize(C23326q.m80165d(r0));
                fontMetrics = this.f72030c.getFontMetrics();
            }
            while ((-fontMetrics2.top) + fontMetrics2.bottom > this.f72039l / 9.0f && i < 10) {
                this.f72046s = this.f72046s - 1;
                i++;
                this.f72031d.setTextSize(C23326q.m80165d(r0));
                fontMetrics2 = this.f72031d.getFontMetrics();
            }
            this.f72032e.setTextSize(C23326q.m80165d(this.f72045r));
            this.f72033f.setTextSize(C23326q.m80165d(this.f72046s));
            Paint paint = this.f72028a;
            if (paint != null) {
                canvas.drawCircle(this.f72047t, this.f72048u + this.f72049v, this.f72041n + this.f72034g, paint);
                canvas.drawCircle(this.f72047t, this.f72048u + this.f72049v, this.f72041n + 30.0f + this.f72034g, this.f72029b);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        Bitmap bitmap = this.f72051x;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, this.f72047t - (bitmap.getWidth() / 2), (float) (((((double) this.f72039l) - (((double) this.f72041n) * 0.95d)) - ((double) (this.f72051x.getHeight() / 2))) - ((double) this.f72034g)), (Paint) null);
        }
        canvas.drawText(this.f72043p, this.f72047t + 4.0f, (((this.f72039l - this.f72050w) + (this.f72041n / 3.0f)) - 10.0f) + 4.0f, this.f72032e);
        canvas.drawText(this.f72044q, this.f72047t + 4.0f, (this.f72039l - this.f72050w) + (this.f72053z * 20.0f) + (this.f72041n / 3.0f) + 4.0f, this.f72033f);
        canvas.drawText(this.f72043p, this.f72047t, ((this.f72039l - this.f72050w) + (this.f72041n / 3.0f)) - 10.0f, this.f72030c);
        canvas.drawText(this.f72044q, this.f72047t, (this.f72039l - this.f72050w) + (this.f72053z * 20.0f) + (this.f72041n / 3.0f), this.f72031d);
    }

    public void setSubTitle(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f72044q = str;
        invalidate();
    }

    public void setTitle(String str) {
        this.f72043p = str;
        invalidate();
    }
}
