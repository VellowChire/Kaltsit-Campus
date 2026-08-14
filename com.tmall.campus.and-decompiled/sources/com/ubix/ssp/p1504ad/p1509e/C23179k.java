package com.ubix.ssp.p1504ad.p1509e;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.view.View;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23326q;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.k */
/* JADX INFO: loaded from: classes7.dex */
public class C23179k extends View {

    /* JADX INFO: renamed from: a */
    int f72162a;

    /* JADX INFO: renamed from: b */
    int f72163b;

    /* JADX INFO: renamed from: c */
    int f72164c;

    /* JADX INFO: renamed from: d */
    boolean f72165d;

    /* JADX INFO: renamed from: e */
    private int f72166e;

    /* JADX INFO: renamed from: f */
    private int f72167f;

    /* JADX INFO: renamed from: g */
    private int f72168g;

    /* JADX INFO: renamed from: h */
    private float f72169h;

    /* JADX INFO: renamed from: i */
    Matrix f72170i;

    /* JADX INFO: renamed from: j */
    Paint f72171j;

    /* JADX INFO: renamed from: k */
    float f72172k;

    /* JADX INFO: renamed from: l */
    float f72173l;

    /* JADX INFO: renamed from: m */
    private Bitmap f72174m;

    /* JADX INFO: renamed from: n */
    private Bitmap f72175n;

    /* JADX INFO: renamed from: o */
    int f72176o;

    /* JADX INFO: renamed from: p */
    Matrix f72177p;

    /* JADX INFO: renamed from: q */
    Matrix f72178q;

    /* JADX INFO: renamed from: r */
    Matrix f72179r;

    /* JADX INFO: renamed from: s */
    Matrix f72180s;

    /* JADX INFO: renamed from: t */
    int f72181t;

    /* JADX INFO: renamed from: u */
    boolean f72182u;

    /* JADX INFO: renamed from: v */
    float f72183v;

    /* JADX INFO: renamed from: w */
    int f72184w;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.k$a */
    public class a implements Runnable {
        public a() {
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x006d A[Catch: all -> 0x0023, TryCatch #0 {all -> 0x0023, blocks: (B:2:0x0000, B:17:0x004e, B:19:0x006d, B:20:0x0072, B:22:0x007a, B:24:0x0084, B:25:0x008a, B:26:0x008f, B:28:0x009a, B:29:0x00a1, B:31:0x00aa, B:32:0x00b4, B:9:0x0019, B:13:0x002f, B:12:0x0026, B:14:0x0035, B:16:0x0048, B:15:0x003f), top: B:36:0x0000 }] */
        /* JADX WARN: Removed duplicated region for block: B:22:0x007a A[Catch: all -> 0x0023, TryCatch #0 {all -> 0x0023, blocks: (B:2:0x0000, B:17:0x004e, B:19:0x006d, B:20:0x0072, B:22:0x007a, B:24:0x0084, B:25:0x008a, B:26:0x008f, B:28:0x009a, B:29:0x00a1, B:31:0x00aa, B:32:0x00b4, B:9:0x0019, B:13:0x002f, B:12:0x0026, B:14:0x0035, B:16:0x0048, B:15:0x003f), top: B:36:0x0000 }] */
        /* JADX WARN: Removed duplicated region for block: B:28:0x009a A[Catch: all -> 0x0023, TryCatch #0 {all -> 0x0023, blocks: (B:2:0x0000, B:17:0x004e, B:19:0x006d, B:20:0x0072, B:22:0x007a, B:24:0x0084, B:25:0x008a, B:26:0x008f, B:28:0x009a, B:29:0x00a1, B:31:0x00aa, B:32:0x00b4, B:9:0x0019, B:13:0x002f, B:12:0x0026, B:14:0x0035, B:16:0x0048, B:15:0x003f), top: B:36:0x0000 }] */
        /* JADX WARN: Removed duplicated region for block: B:31:0x00aa A[Catch: all -> 0x0023, TryCatch #0 {all -> 0x0023, blocks: (B:2:0x0000, B:17:0x004e, B:19:0x006d, B:20:0x0072, B:22:0x007a, B:24:0x0084, B:25:0x008a, B:26:0x008f, B:28:0x009a, B:29:0x00a1, B:31:0x00aa, B:32:0x00b4, B:9:0x0019, B:13:0x002f, B:12:0x0026, B:14:0x0035, B:16:0x0048, B:15:0x003f), top: B:36:0x0000 }] */
        /* JADX WARN: Removed duplicated region for block: B:32:0x00b4 A[Catch: all -> 0x0023, TRY_LEAVE, TryCatch #0 {all -> 0x0023, blocks: (B:2:0x0000, B:17:0x004e, B:19:0x006d, B:20:0x0072, B:22:0x007a, B:24:0x0084, B:25:0x008a, B:26:0x008f, B:28:0x009a, B:29:0x00a1, B:31:0x00aa, B:32:0x00b4, B:9:0x0019, B:13:0x002f, B:12:0x0026, B:14:0x0035, B:16:0x0048, B:15:0x003f), top: B:36:0x0000 }] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            C23179k c23179k;
            int i;
            float f;
            C23179k c23179k2;
            int i2;
            C23179k c23179k3;
            C23179k c23179k4;
            int i3;
            try {
                C23179k c23179k5 = C23179k.this;
                float f2 = c23179k5.f72172k;
                float f3 = c23179k5.f72173l;
                int i4 = c23179k5.f72168g;
                if (i4 == 1) {
                    c23179k = C23179k.this;
                    float f4 = c23179k.f72172k;
                    i = c23179k.f72162a;
                    f2 = f4 - (i / 1.0f);
                } else if (i4 != 2) {
                    if (i4 == 3) {
                        c23179k4 = C23179k.this;
                        float f5 = c23179k4.f72172k;
                        i3 = c23179k4.f72162a;
                        f2 = f5 - (i3 / 1.0f);
                    } else {
                        if (i4 != 4) {
                            C23179k c23179k6 = C23179k.this;
                            c23179k6.f72171j.setAlpha(Math.max(0, 255 - c23179k6.f72163b));
                            C23179k.this.f72170i.setTranslate(f2, f3);
                            C23179k c23179k7 = C23179k.this;
                            f = c23179k7.f72183v;
                            if (f != 1.0f) {
                                c23179k7.f72170i.preScale(f, f);
                            }
                            c23179k2 = C23179k.this;
                            if (c23179k2.f72162a == 180) {
                                c23179k2.f72163b = 0;
                                c23179k2.f72162a = 0;
                                if (c23179k2.f72168g == 4) {
                                    C23179k.this.f72168g = 1;
                                } else {
                                    C23179k.m79241b(C23179k.this);
                                }
                            }
                            C23179k c23179k8 = C23179k.this;
                            i2 = c23179k8.f72162a + 3;
                            c23179k8.f72162a = i2;
                            if (i2 > 65) {
                                c23179k8.f72163b += c23179k8.f72164c;
                            }
                            c23179k8.invalidate();
                            c23179k3 = C23179k.this;
                            if (!c23179k3.f72165d) {
                                c23179k3.postDelayed(this, 16L);
                                return;
                            } else {
                                c23179k3.postDelayed(this, 500L);
                                C23179k.this.f72165d = false;
                                return;
                            }
                        }
                        c23179k4 = C23179k.this;
                        float f6 = c23179k4.f72172k;
                        i3 = c23179k4.f72162a;
                        f2 = f6 + (i3 / 1.0f);
                    }
                    f3 = (i3 / 1.0f) + c23179k4.f72173l;
                    C23179k c23179k62 = C23179k.this;
                    c23179k62.f72171j.setAlpha(Math.max(0, 255 - c23179k62.f72163b));
                    C23179k.this.f72170i.setTranslate(f2, f3);
                    C23179k c23179k72 = C23179k.this;
                    f = c23179k72.f72183v;
                    if (f != 1.0f) {
                    }
                    c23179k2 = C23179k.this;
                    if (c23179k2.f72162a == 180) {
                    }
                    C23179k c23179k82 = C23179k.this;
                    i2 = c23179k82.f72162a + 3;
                    c23179k82.f72162a = i2;
                    if (i2 > 65) {
                    }
                    c23179k82.invalidate();
                    c23179k3 = C23179k.this;
                    if (!c23179k3.f72165d) {
                    }
                } else {
                    c23179k = C23179k.this;
                    float f7 = c23179k.f72172k;
                    i = c23179k.f72162a;
                    f2 = f7 + (i / 1.0f);
                }
                f3 = c23179k.f72173l - (i / 1.0f);
                C23179k c23179k622 = C23179k.this;
                c23179k622.f72171j.setAlpha(Math.max(0, 255 - c23179k622.f72163b));
                C23179k.this.f72170i.setTranslate(f2, f3);
                C23179k c23179k722 = C23179k.this;
                f = c23179k722.f72183v;
                if (f != 1.0f) {
                }
                c23179k2 = C23179k.this;
                if (c23179k2.f72162a == 180) {
                }
                C23179k c23179k822 = C23179k.this;
                i2 = c23179k822.f72162a + 3;
                c23179k822.f72162a = i2;
                if (i2 > 65) {
                }
                c23179k822.invalidate();
                c23179k3 = C23179k.this;
                if (!c23179k3.f72165d) {
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public C23179k(Context context, boolean z) {
        super(context);
        this.f72162a = 0;
        this.f72163b = 0;
        this.f72164c = 28;
        this.f72168g = 1;
        this.f72169h = 1.0f;
        this.f72170i = new Matrix();
        this.f72171j = new Paint(1);
        this.f72174m = null;
        this.f72175n = null;
        this.f72177p = new Matrix();
        this.f72178q = new Matrix();
        this.f72179r = new Matrix();
        this.f72180s = new Matrix();
        this.f72181t = 60;
        this.f72182u = false;
        this.f72183v = 1.0f;
        this.f72184w = 0;
        this.f72174m = C23180l.m79243a(context, "ubix/ic_slide_right_down.webp");
        this.f72175n = C23180l.m79244a(context, "ubix/ic_slide_hand2.webp", -45, false);
        if (!z) {
            this.f72181t = (int) (C23326q.m80161a().m80168a(context) * 20.0f);
            int iM80168a = (int) (C23326q.m80161a().m80168a(context) * 180.0f);
            this.f72166e = iM80168a;
            this.f72167f = iM80168a;
            this.f72176o = (iM80168a - (this.f72174m.getWidth() * 2)) / 2;
            this.f72169h = (this.f72167f / 2.0f) / this.f72174m.getWidth();
            this.f72172k = this.f72167f / 2;
            float width = (this.f72166e - this.f72174m.getWidth()) / 2;
            this.f72173l = width;
            this.f72170i.setTranslate(this.f72172k, width);
            return;
        }
        this.f72182u = true;
        this.f72183v = 0.7f;
        this.f72164c = 60;
        int iM80168a2 = (int) (C23326q.m80161a().m80168a(getContext()) * 120.0f);
        this.f72166e = iM80168a2;
        this.f72167f = iM80168a2;
        this.f72176o = (iM80168a2 - (this.f72174m.getWidth() * 2)) / 2;
        this.f72169h = (this.f72167f / 2.0f) / this.f72174m.getWidth();
        float f = this.f72167f / 2;
        this.f72172k = f;
        float f2 = this.f72166e / 2;
        this.f72173l = f2;
        int i = this.f72176o;
        this.f72184w = i;
        this.f72176o = i * 2;
        this.f72170i.setTranslate(f, f2);
        Matrix matrix = this.f72170i;
        float f3 = this.f72183v;
        matrix.preScale(f3, f3);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ int m79241b(C23179k c23179k) {
        int i = c23179k.f72168g;
        c23179k.f72168g = i + 1;
        return i;
    }

    /* JADX INFO: renamed from: a */
    public void m79242a() {
        setWillNotDraw(false);
        postDelayed(new a(), 16L);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.rotate(45.0f, this.f72167f / 2, this.f72166e / 2);
        this.f72177p.setRotate(180.0f);
        Matrix matrix = this.f72177p;
        float f = this.f72183v;
        matrix.preScale(f, f);
        this.f72177p.postTranslate(this.f72174m.getWidth() + this.f72181t, this.f72174m.getHeight() + this.f72181t);
        canvas.drawBitmap(this.f72174m, this.f72177p, null);
        this.f72178q.setRotate(90.0f);
        Matrix matrix2 = this.f72178q;
        float f2 = this.f72183v;
        matrix2.preScale(f2, f2);
        this.f72178q.postTranslate((this.f72174m.getWidth() - this.f72184w) + this.f72181t, (this.f72176o + (this.f72174m.getHeight() * this.f72169h)) - this.f72181t);
        canvas.drawBitmap(this.f72174m, this.f72178q, null);
        this.f72179r.setRotate(270.0f);
        Matrix matrix3 = this.f72179r;
        float f3 = this.f72183v;
        matrix3.preScale(f3, f3);
        this.f72179r.postTranslate((this.f72176o + (this.f72174m.getWidth() * this.f72169h)) - this.f72181t, (this.f72174m.getHeight() - this.f72184w) + this.f72181t);
        canvas.drawBitmap(this.f72174m, this.f72179r, null);
        this.f72180s.setRotate(0.0f);
        Matrix matrix4 = this.f72180s;
        float f4 = this.f72183v;
        matrix4.preScale(f4, f4);
        this.f72180s.postTranslate((this.f72176o + (this.f72174m.getWidth() * this.f72169h)) - this.f72181t, (this.f72176o + (this.f72174m.getHeight() * this.f72169h)) - this.f72181t);
        canvas.drawBitmap(this.f72174m, this.f72180s, null);
        canvas.drawBitmap(this.f72175n, this.f72170i, this.f72171j);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(this.f72167f, this.f72166e);
    }
}
