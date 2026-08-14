package com.ubix.ssp.p1504ad.p1509e;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23326q;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.b */
/* JADX INFO: loaded from: classes7.dex */
public class C23170b extends RelativeLayout {

    /* JADX INFO: renamed from: A */
    private final int f71997A;

    /* JADX INFO: renamed from: B */
    private Rect f71998B;

    /* JADX INFO: renamed from: a */
    private String f71999a;

    /* JADX INFO: renamed from: b */
    private String f72000b;

    /* JADX INFO: renamed from: c */
    private int f72001c;

    /* JADX INFO: renamed from: d */
    private int f72002d;

    /* JADX INFO: renamed from: e */
    private Paint f72003e;

    /* JADX INFO: renamed from: f */
    private int f72004f;

    /* JADX INFO: renamed from: g */
    private int f72005g;

    /* JADX INFO: renamed from: h */
    private Paint f72006h;

    /* JADX INFO: renamed from: i */
    private Paint f72007i;

    /* JADX INFO: renamed from: j */
    private Paint f72008j;

    /* JADX INFO: renamed from: k */
    private Paint f72009k;

    /* JADX INFO: renamed from: l */
    private boolean f72010l;

    /* JADX INFO: renamed from: m */
    private double f72011m;

    /* JADX INFO: renamed from: n */
    int f72012n;

    /* JADX INFO: renamed from: o */
    private boolean f72013o;

    /* JADX INFO: renamed from: p */
    private boolean f72014p;

    /* JADX INFO: renamed from: q */
    private Handler f72015q;

    /* JADX INFO: renamed from: r */
    HandlerThread f72016r;

    /* JADX INFO: renamed from: s */
    Paint f72017s;

    /* JADX INFO: renamed from: t */
    RectF f72018t;

    /* JADX INFO: renamed from: u */
    int f72019u;

    /* JADX INFO: renamed from: v */
    int f72020v;

    /* JADX INFO: renamed from: w */
    long f72021w;

    /* JADX INFO: renamed from: x */
    long f72022x;

    /* JADX INFO: renamed from: y */
    private int f72023y;

    /* JADX INFO: renamed from: z */
    private final int f72024z;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.b$a */
    public class a extends Drawable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Drawable f72025a;

        public a(Drawable drawable) {
            this.f72025a = drawable;
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            Drawable drawable = this.f72025a;
            if (drawable != null) {
                drawable.setBounds(C23170b.this.f72023y, C23170b.this.f72023y, C23170b.this.f72001c + C23170b.this.f72023y, C23170b.this.f72002d + C23170b.this.f72023y);
                this.f72025a.draw(canvas);
            }
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -3;
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
            Drawable drawable = this.f72025a;
            if (drawable != null) {
                drawable.setAlpha(i);
            }
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
            Drawable drawable = this.f72025a;
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.b$b */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C23170b.this.postInvalidate();
                C23170b.this.postDelayed(this, 16L);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public C23170b(Context context, boolean z) {
        super(context);
        this.f71999a = "";
        this.f72000b = "跳转详情页或第三方应用";
        this.f72003e = new Paint(1);
        this.f72004f = 16;
        this.f72005g = 12;
        this.f72006h = new Paint(1);
        this.f72007i = new Paint(1);
        this.f72008j = new Paint(1);
        this.f72009k = new Paint(1);
        this.f72010l = true;
        this.f72011m = 4.0d;
        this.f72012n = 0;
        this.f72013o = false;
        this.f72014p = false;
        this.f72016r = new HandlerThread("ButtonDraw");
        this.f72017s = null;
        this.f72018t = null;
        this.f72019u = 2;
        this.f72020v = 9;
        this.f72023y = 0;
        this.f72024z = 500;
        this.f71997A = 16;
        this.f71998B = new Rect();
        this.f72010l = !z;
        this.f72011m = C23326q.m80161a().m80168a(context);
        this.f72006h.setFakeBoldText(true);
        this.f72006h.setTextSize(C23326q.m80165d(this.f72004f));
        this.f72006h.setColor(-1);
        Paint paint = this.f72006h;
        Paint.Align align = Paint.Align.CENTER;
        paint.setTextAlign(align);
        this.f72007i.setTextSize(C23326q.m80165d(this.f72005g));
        this.f72007i.setColor(-1);
        this.f72007i.setTextAlign(align);
        this.f72008j.setColor(1711276032);
        this.f72008j.setTextAlign(align);
        this.f72009k.setColor(1711276032);
        this.f72009k.setTextAlign(align);
        this.f72006h.setLetterSpacing(0.14f);
        this.f72007i.setLetterSpacing(0.14f);
        this.f72008j.setLetterSpacing(0.14f);
        this.f72009k.setLetterSpacing(0.14f);
    }

    /* JADX INFO: renamed from: a */
    private void m79144a() {
        int i;
        if (this.f72012n != getDisplay().getRotation()) {
            this.f72012n = getDisplay().getRotation();
            if (this.f72013o) {
                this.f72004f = 14;
                i = 10;
            } else {
                this.f72004f = 16;
                i = 12;
            }
            this.f72005g = i;
            this.f72006h.setTextSize(C23326q.m80165d(this.f72004f));
            this.f72007i.setTextSize(C23326q.m80165d(this.f72005g));
            invalidate();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m79145a(Canvas canvas) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.f72022x;
        if (j <= 0 || jCurrentTimeMillis - j >= 1000) {
            this.f72022x = 0L;
            this.f72021w = jCurrentTimeMillis;
            Paint paint = this.f72017s;
            paint.setAlpha(Math.max(paint.getAlpha() - this.f72020v, 0));
            RectF rectF = this.f72018t;
            float f = rectF.left;
            if (f >= 0.0f) {
                float f2 = rectF.top;
                if (f2 >= 0.0f) {
                    float f3 = this.f72019u;
                    rectF.left = f - f3;
                    rectF.top = f2 - f3;
                    rectF.right += f3;
                    rectF.bottom += f3;
                    canvas.drawRoundRect(rectF, 288.0f, 288.0f, this.f72017s);
                    return;
                }
            }
            float f4 = this.f72023y;
            rectF.left = f4;
            rectF.top = f4;
            rectF.right = this.f72001c + r9;
            rectF.bottom = this.f72002d + r9;
            this.f72017s.setAlpha(255);
            this.f72022x = jCurrentTimeMillis;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m79148a(int i, int i2) {
        int i3 = (int) ((this.f72011m * 25.0d) / 2.0d);
        this.f72023y = i3;
        int i4 = i3 * 2;
        int i5 = i - i4;
        if (i5 == this.f72001c && i2 - i4 == this.f72002d) {
            return;
        }
        this.f72019u = (i3 / 31) + 1;
        this.f72020v = 9;
        this.f72001c = i5;
        this.f72002d = i2 - i4;
        setLayoutParams(new RelativeLayout.LayoutParams(i, i2));
        m79144a();
    }

    /* JADX INFO: renamed from: b */
    public void m79149b() {
        this.f72013o = true;
        this.f72004f = 14;
        this.f72005g = 10;
        this.f72006h.setTextSize(C23326q.m80165d(14));
        this.f72007i.setTextSize(C23326q.m80165d(this.f72005g));
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Bitmap bitmapM79243a;
        super.onDraw(canvas);
        try {
            Paint.FontMetrics fontMetrics = this.f72006h.getFontMetrics();
            Paint.FontMetrics fontMetrics2 = this.f72007i.getFontMetrics();
            int i = 0;
            int i2 = 0;
            while ((-fontMetrics.top) + fontMetrics.bottom > this.f72002d / 2.5f && i2 < 12) {
                this.f72004f = this.f72004f - 1;
                i2++;
                this.f72006h.setTextSize(C23326q.m80165d(r2));
                fontMetrics = this.f72006h.getFontMetrics();
            }
            while ((-fontMetrics2.top) + fontMetrics2.bottom > this.f72002d / 3.0f && i < 10) {
                this.f72005g = this.f72005g - 1;
                i++;
                this.f72007i.setTextSize(C23326q.m80165d(r3));
                fontMetrics2 = this.f72007i.getFontMetrics();
            }
            this.f72008j.setTextSize(C23326q.m80165d(this.f72004f));
            this.f72009k.setTextSize(C23326q.m80165d(this.f72005g));
            if (this.f72010l) {
                String str = this.f71999a;
                float f = this.f72023y;
                float f2 = this.f72002d;
                float f3 = -fontMetrics.top;
                float f4 = fontMetrics.bottom;
                canvas.drawText(str, (r8 / 2) + (((int) ((this.f72001c - r8) - (f2 / 4.0f))) / 2.0f) + f, f + ((((f2 / 2.0f) / 2.0f) + ((f3 + f4) / 2.0f)) - f4) + (r8 / 16), this.f72006h);
                String str2 = this.f72000b;
                float f5 = this.f72023y;
                float f6 = (r8 / 2) + (((int) ((this.f72001c - r8) - (r11 / 4.0f))) / 2.0f) + f5;
                float f7 = this.f72002d / 2.0f;
                canvas.drawText(str2, f6, f5 + ((((f7 + (f7 / 2.0f)) + (((-fontMetrics2.top) + fontMetrics2.bottom) / 2.0f)) - fontMetrics.bottom) - (r8 / 16)), this.f72007i);
            } else {
                String str3 = this.f71999a;
                float f8 = this.f72023y;
                int i3 = this.f72002d;
                float f9 = -fontMetrics.top;
                float f10 = fontMetrics.bottom;
                canvas.drawText(str3, (this.f72001c / 2.0f) + f8 + 4.0f, f8 + ((((i3 / 2.0f) / 2.0f) + ((f9 + f10) / 2.0f)) - f10) + (i3 / 16) + 4.0f, this.f72008j);
                String str4 = this.f72000b;
                float f11 = this.f72023y;
                float f12 = this.f72002d / 2.0f;
                canvas.drawText(str4, (this.f72001c / 2.0f) + f11 + 4.0f, f11 + ((((f12 + (f12 / 2.0f)) + (((-fontMetrics2.top) + fontMetrics2.bottom) / 2.0f)) - fontMetrics.bottom) - (r9 / 16)) + 4.0f, this.f72009k);
                String str5 = this.f71999a;
                float f13 = this.f72023y;
                int i4 = this.f72002d;
                float f14 = -fontMetrics.top;
                float f15 = fontMetrics.bottom;
                canvas.drawText(str5, (this.f72001c / 2.0f) + f13, f13 + ((((i4 / 2.0f) / 2.0f) + ((f14 + f15) / 2.0f)) - f15) + (i4 / 16), this.f72006h);
                String str6 = this.f72000b;
                float f16 = this.f72023y;
                float f17 = this.f72002d / 2.0f;
                canvas.drawText(str6, (this.f72001c / 2.0f) + f16, f16 + ((((f17 + (f17 / 2.0f)) + (((-fontMetrics2.top) + fontMetrics2.bottom) / 2.0f)) - fontMetrics.bottom) - (r9 / 16)), this.f72007i);
            }
            if (this.f72010l && (bitmapM79243a = C23180l.m79243a(getContext(), "ubix/ic_bottom_right_arrow.webp")) != null) {
                Rect rect = this.f71998B;
                int i5 = this.f72023y;
                double d = this.f72001c;
                int i6 = this.f72002d;
                double d2 = i6 / 2;
                boolean z = this.f72013o;
                double d3 = 1.5d;
                int i7 = ((int) (d - (d2 * (z ? 1.5d : 1.2d)))) + i5;
                float f18 = i6;
                float f19 = f18 / 2.0f;
                float f20 = f18 / 4.0f;
                float f21 = f20 / 2.0f;
                int i8 = ((int) (f19 - f21)) + i5;
                double d4 = i6 / 2;
                if (!z) {
                    d3 = 1.2d;
                }
                rect.set(i7, i8, ((int) ((d - (d4 * d3)) + ((double) f20))) + i5, i5 + ((int) (f19 + f21)));
                canvas.drawBitmap(bitmapM79243a, (Rect) null, this.f71998B, this.f72003e);
            }
            if (this.f72014p) {
                m79145a(canvas);
            }
        } catch (Exception unused) {
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 0) && motionEvent.getX() > this.f72023y && motionEvent.getX() < this.f72001c + this.f72023y && motionEvent.getY() > this.f72023y && motionEvent.getY() < this.f72002d + this.f72023y) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        super.setBackground(new a(drawable));
    }

    public void setNeedWave(boolean z) {
        try {
            if (z == this.f72014p) {
                return;
            }
            this.f72014p = z;
            if (!z || this.f72016r.isAlive()) {
                return;
            }
            b bVar = new b();
            this.f72016r.start();
            Handler handler = new Handler(this.f72016r.getLooper());
            this.f72015q = handler;
            handler.postDelayed(bVar, 16L);
            if (this.f72017s == null) {
                Paint paint = new Paint(1);
                this.f72017s = paint;
                paint.setColor(-1);
                this.f72017s.setAlpha(255);
                this.f72017s.setStrokeWidth((float) this.f72011m);
                this.f72017s.setStyle(Paint.Style.STROKE);
                float f = this.f72023y;
                this.f72018t = new RectF(f, f, this.f72001c + r0, this.f72002d + r0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setSubTitle(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f72000b = str;
        invalidate();
    }

    public void setTitle(String str) {
        this.f71999a = str;
        invalidate();
    }
}
