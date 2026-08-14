package com.ubix.ssp.p1504ad.p1509e.p1515o.p1516a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;
import java.io.InputStream;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.o.a.e */
/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"AppCompatCustomView"})
public class C23200e extends ImageView implements InterfaceC23197b {

    /* JADX INFO: renamed from: a */
    private C23198c f72307a;

    /* JADX INFO: renamed from: b */
    private Bitmap f72308b;

    /* JADX INFO: renamed from: c */
    private boolean f72309c;

    /* JADX INFO: renamed from: d */
    private boolean f72310d;

    /* JADX INFO: renamed from: e */
    private int f72311e;

    /* JADX INFO: renamed from: f */
    private int f72312f;

    /* JADX INFO: renamed from: g */
    private Rect f72313g;

    /* JADX INFO: renamed from: h */
    public boolean f72314h;

    /* JADX INFO: renamed from: i */
    public boolean f72315i;

    /* JADX INFO: renamed from: j */
    private c f72316j;

    /* JADX INFO: renamed from: k */
    private d f72317k;

    /* JADX INFO: renamed from: l */
    private Paint f72318l;

    /* JADX INFO: renamed from: m */
    private RectF f72319m;

    /* JADX INFO: renamed from: n */
    private boolean f72320n;

    /* JADX INFO: renamed from: o */
    private PorterDuffXfermode f72321o;

    /* JADX INFO: renamed from: p */
    private Rect f72322p;

    /* JADX INFO: renamed from: q */
    float f72323q;

    /* JADX INFO: renamed from: r */
    float f72324r;

    /* JADX INFO: renamed from: s */
    float f72325s;

    /* JADX INFO: renamed from: t */
    float f72326t;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.o.a.e$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C23200e.this.requestLayout();
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.o.a.e$b */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f72328a;

        /* JADX INFO: renamed from: b */
        static final /* synthetic */ int[] f72329b;

        static {
            int[] iArr = new int[d.values().length];
            f72329b = iArr;
            try {
                iArr[d.WAIT_FINISH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f72329b[d.COVER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f72329b[d.SYNC_DECODER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            f72328a = iArr2;
            try {
                iArr2[ImageView.ScaleType.FIT_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f72328a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f72328a[ImageView.ScaleType.FIT_XY.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.o.a.e$c */
    public class c extends Thread {
        private c() {
        }

        public /* synthetic */ c(C23200e c23200e, a aVar) {
            this();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            if (C23200e.this.f72307a == null) {
                return;
            }
            while (C23200e.this.f72309c) {
                if (C23200e.this.f72310d) {
                    SystemClock.sleep(10L);
                } else {
                    try {
                        C23199d c23199dM79373g = C23200e.this.f72307a.m79373g();
                        C23200e.this.f72308b = c23199dM79373g.f72304a;
                        long j = c23199dM79373g.f72305b;
                        if (j <= 0) {
                            j = 100;
                        }
                        C23200e.this.m79376a();
                        SystemClock.sleep(j);
                    } catch (Throwable th) {
                        th.printStackTrace();
                        return;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.o.a.e$d */
    public enum d {
        WAIT_FINISH(0),
        SYNC_DECODER(1),
        COVER(2);


        /* JADX INFO: renamed from: e */
        final int f72335e;

        d(int i) {
            this.f72335e = i;
        }
    }

    public C23200e(Context context) {
        super(context);
        this.f72307a = null;
        this.f72308b = null;
        this.f72309c = true;
        this.f72310d = false;
        this.f72311e = -1;
        this.f72312f = -1;
        this.f72313g = null;
        this.f72314h = false;
        this.f72315i = false;
        this.f72316j = null;
        this.f72317k = d.SYNC_DECODER;
        this.f72318l = new Paint(1);
        this.f72319m = new RectF();
        this.f72320n = false;
        this.f72321o = new PorterDuffXfermode(PorterDuff.Mode.SRC_IN);
        this.f72322p = new Rect();
        this.f72323q = 0.0f;
        this.f72324r = 0.0f;
        this.f72325s = 0.0f;
        this.f72326t = 0.0f;
    }

    public C23200e(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C23200e(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f72307a = null;
        this.f72308b = null;
        this.f72309c = true;
        this.f72310d = false;
        this.f72311e = -1;
        this.f72312f = -1;
        this.f72313g = null;
        this.f72314h = false;
        this.f72315i = false;
        this.f72316j = null;
        this.f72317k = d.SYNC_DECODER;
        this.f72318l = new Paint(1);
        this.f72319m = new RectF();
        this.f72320n = false;
        this.f72321o = new PorterDuffXfermode(PorterDuff.Mode.SRC_IN);
        this.f72322p = new Rect();
        this.f72323q = 0.0f;
        this.f72324r = 0.0f;
        this.f72325s = 0.0f;
        this.f72326t = 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m79376a() {
        postInvalidate();
    }

    private void setGifDecoderImage(InputStream inputStream) {
        C23198c c23198c = this.f72307a;
        if (c23198c != null) {
            c23198c.m79370c();
            this.f72307a = null;
        }
        C23198c c23198c2 = new C23198c(inputStream, this);
        this.f72307a = c23198c2;
        c23198c2.start();
        setBackgroundColor(0);
    }

    private void setGifDecoderImage(byte[] bArr) {
        C23198c c23198c = this.f72307a;
        if (c23198c != null) {
            c23198c.m79370c();
            this.f72307a = null;
        }
        C23198c c23198c2 = new C23198c(bArr, this);
        this.f72307a = c23198c2;
        c23198c2.start();
        setBackgroundColor(0);
    }

    /* JADX INFO: renamed from: a */
    public void m79380a(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return;
        }
        this.f72311e = i;
        this.f72312f = i2;
        Rect rect = new Rect();
        this.f72313g = rect;
        rect.left = 0;
        rect.top = 0;
        rect.right = i;
        rect.bottom = i2;
        this.f72319m = new RectF(0.0f, 0.0f, i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0033  */
    @Override // com.ubix.ssp.p1504ad.p1509e.p1515o.p1516a.InterfaceC23197b
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo79348a(boolean z, int i) {
        c cVar;
        if (z) {
            if (this.f72307a == null) {
                C23329t.m80220d("gif parse error");
                return;
            }
            int i2 = b.f72329b[this.f72317k.ordinal()];
            a aVar = null;
            if (i2 == 1) {
                if (i == -1) {
                    if (this.f72307a.m79371d() > 1) {
                        cVar = new c(this, aVar);
                        cVar.start();
                        return;
                    }
                    m79376a();
                }
                return;
            }
            if (i2 == 2) {
                if (i != 1) {
                    if (i != -1) {
                        return;
                    }
                    if (this.f72307a.m79371d() > 1) {
                        if (this.f72316j == null) {
                            cVar = new c(this, aVar);
                            this.f72316j = cVar;
                            cVar.start();
                            return;
                        }
                        return;
                    }
                }
                m79376a();
            }
            if (i2 != 3) {
                return;
            }
            if (i == 1) {
                this.f72308b = this.f72307a.m79372e();
            } else if (i != -1) {
                if (this.f72316j == null) {
                    cVar = new c(this, aVar);
                    this.f72316j = cVar;
                    cVar.start();
                    return;
                }
                return;
            }
            m79376a();
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1515o.p1516a.InterfaceC23197b
    /* JADX INFO: renamed from: a */
    public void mo79349a(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        setImageBitmap(BitmapFactory.decodeByteArray(bArr, 0, bArr.length));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x01cc A[Catch: Exception -> 0x020b, TryCatch #0 {Exception -> 0x020b, blocks: (B:2:0x0000, B:4:0x0007, B:5:0x000f, B:8:0x0014, B:12:0x0071, B:13:0x0080, B:23:0x01c6, B:24:0x01c8, B:26:0x01cc, B:29:0x01dd, B:31:0x01f0, B:33:0x0200, B:32:0x01f9, B:28:0x01d5, B:14:0x0087, B:16:0x0090, B:18:0x012b, B:17:0x00de, B:19:0x012f, B:21:0x0137, B:22:0x017d), top: B:36:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01d5 A[Catch: Exception -> 0x020b, TryCatch #0 {Exception -> 0x020b, blocks: (B:2:0x0000, B:4:0x0007, B:5:0x000f, B:8:0x0014, B:12:0x0071, B:13:0x0080, B:23:0x01c6, B:24:0x01c8, B:26:0x01cc, B:29:0x01dd, B:31:0x01f0, B:33:0x0200, B:32:0x01f9, B:28:0x01d5, B:14:0x0087, B:16:0x0090, B:18:0x012b, B:17:0x00de, B:19:0x012f, B:21:0x0137, B:22:0x017d), top: B:36:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x01f0 A[Catch: Exception -> 0x020b, TryCatch #0 {Exception -> 0x020b, blocks: (B:2:0x0000, B:4:0x0007, B:5:0x000f, B:8:0x0014, B:12:0x0071, B:13:0x0080, B:23:0x01c6, B:24:0x01c8, B:26:0x01cc, B:29:0x01dd, B:31:0x01f0, B:33:0x0200, B:32:0x01f9, B:28:0x01d5, B:14:0x0087, B:16:0x0090, B:18:0x012b, B:17:0x00de, B:19:0x012f, B:21:0x0137, B:22:0x017d), top: B:36:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x01f9 A[Catch: Exception -> 0x020b, TryCatch #0 {Exception -> 0x020b, blocks: (B:2:0x0000, B:4:0x0007, B:5:0x000f, B:8:0x0014, B:12:0x0071, B:13:0x0080, B:23:0x01c6, B:24:0x01c8, B:26:0x01cc, B:29:0x01dd, B:31:0x01f0, B:33:0x0200, B:32:0x01f9, B:28:0x01d5, B:14:0x0087, B:16:0x0090, B:18:0x012b, B:17:0x00de, B:19:0x012f, B:21:0x0137, B:22:0x017d), top: B:36:0x0000 }] */
    @Override // android.widget.ImageView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onDraw(Canvas canvas) {
        RectF rectF;
        float width;
        Paint paint;
        float f;
        RectF rectF2;
        Bitmap bitmap;
        RectF rectF3;
        Paint paint2;
        Rect rect;
        Rect rect2;
        int height;
        try {
            super.onDraw(canvas);
            if (this.f72308b == null) {
                this.f72308b = this.f72307a.m79372e();
            }
            if (this.f72308b == null) {
                return;
            }
            this.f72323q = (r0.getWidth() * 1.0f) / this.f72308b.getHeight();
            this.f72324r = (getWidth() * 1.0f) / getHeight();
            this.f72325s = 0.0f;
            this.f72326t = 0.0f;
            int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
            canvas.save();
            canvas.translate(getPaddingLeft(), getPaddingTop());
            int i = b.f72328a[getScaleType().ordinal()];
            if (i != 1) {
                if (i == 2) {
                    if (this.f72323q > this.f72324r) {
                        float height2 = ((this.f72308b.getHeight() * 1.0f) / getHeight()) * getWidth();
                        this.f72325s = height2;
                        this.f72322p.left = (int) (Math.abs(height2 - this.f72308b.getWidth()) / 2.0f);
                        Rect rect3 = this.f72322p;
                        rect3.top = 0;
                        rect3.right = this.f72308b.getWidth() - ((int) (Math.abs(this.f72325s - this.f72308b.getWidth()) / 2.0f));
                        rect2 = this.f72322p;
                        height = this.f72308b.getHeight();
                    } else {
                        float width2 = ((this.f72308b.getWidth() * 1.0f) / getWidth()) * getHeight();
                        this.f72326t = width2;
                        Rect rect4 = this.f72322p;
                        rect4.left = 0;
                        rect4.top = (int) (Math.abs(width2 - this.f72308b.getHeight()) / 2.0f);
                        this.f72322p.right = this.f72308b.getWidth();
                        rect2 = this.f72322p;
                        height = this.f72308b.getHeight() - ((int) (Math.abs(this.f72326t - this.f72308b.getHeight()) / 2.0f));
                    }
                    rect2.bottom = height;
                    if (this.f72320n) {
                        rectF2 = this.f72319m;
                        f = 8.0f;
                        paint = this.f72318l;
                    } else {
                        RectF rectF4 = this.f72319m;
                        paint = this.f72318l;
                        f = 0.0f;
                        rectF2 = rectF4;
                    }
                    canvas.drawRoundRect(rectF2, f, f, paint);
                    this.f72318l.setXfermode(this.f72321o);
                    if (this.f72322p.isEmpty()) {
                        bitmap = this.f72308b;
                        rectF3 = this.f72319m;
                        paint2 = this.f72318l;
                        rect = null;
                    } else {
                        bitmap = this.f72308b;
                        rect = this.f72322p;
                        rectF3 = this.f72319m;
                        paint2 = this.f72318l;
                    }
                    canvas.drawBitmap(bitmap, rect, rectF3, paint2);
                    this.f72318l.setXfermode(null);
                    canvas.restoreToCount(iSaveLayer);
                }
                RectF rectF5 = this.f72319m;
                rectF5.top = 0.0f;
                rectF5.bottom = getHeight();
                rectF = this.f72319m;
                rectF.left = 0.0f;
            } else {
                if (this.f72323q <= this.f72324r) {
                    this.f72325s = ((getHeight() * 1.0f) / this.f72308b.getHeight()) * this.f72308b.getWidth();
                    RectF rectF6 = this.f72319m;
                    rectF6.top = 0.0f;
                    rectF6.bottom = getHeight();
                    this.f72319m.left = Math.abs(getWidth() - this.f72325s) / 2.0f;
                    rectF = this.f72319m;
                    width = getWidth() - (Math.abs(getWidth() - this.f72325s) / 2.0f);
                    rectF.right = width;
                    if (this.f72320n) {
                    }
                    canvas.drawRoundRect(rectF2, f, f, paint);
                    this.f72318l.setXfermode(this.f72321o);
                    if (this.f72322p.isEmpty()) {
                    }
                    canvas.drawBitmap(bitmap, rect, rectF3, paint2);
                    this.f72318l.setXfermode(null);
                    canvas.restoreToCount(iSaveLayer);
                }
                this.f72326t = ((getWidth() * 1.0f) / this.f72308b.getWidth()) * this.f72308b.getHeight();
                this.f72319m.top = Math.abs(getHeight() - this.f72326t) / 2.0f;
                this.f72319m.bottom = getHeight() - (Math.abs(getHeight() - this.f72326t) / 2.0f);
                rectF = this.f72319m;
                rectF.left = 0.0f;
            }
            width = getWidth();
            rectF.right = width;
            if (this.f72320n) {
            }
            canvas.drawRoundRect(rectF2, f, f, paint);
            this.f72318l.setXfermode(this.f72321o);
            if (this.f72322p.isEmpty()) {
            }
            canvas.drawBitmap(bitmap, rect, rectF3, paint2);
            this.f72318l.setXfermode(null);
            canvas.restoreToCount(iSaveLayer);
        } catch (Exception unused) {
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int size;
        int size2;
        if (this.f72314h) {
            super.onMeasure(i, i2);
        } else {
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            int paddingTop = getPaddingTop();
            int paddingBottom = getPaddingBottom();
            C23198c c23198c = this.f72307a;
            if (c23198c == null) {
                i4 = 1;
                i3 = 1;
            } else {
                int i5 = c23198c.f72278a;
                i3 = c23198c.f72279b;
                i4 = i5;
            }
            int iMax = Math.max(i4 + paddingLeft + paddingRight, getSuggestedMinimumWidth());
            int iMax2 = Math.max(i3 + paddingTop + paddingBottom, getSuggestedMinimumHeight());
            int iResolveSize = View.resolveSize(iMax, i);
            int iResolveSize2 = View.resolveSize(iMax2, i2);
            if (iResolveSize == 0 || iResolveSize2 == 0) {
                super.onMeasure(i, i2);
                postDelayed(new a(), 500L);
            } else if (this.f72315i) {
                double dMax = 1.0d / Math.max((View.MeasureSpec.getMode(i) == 0 || iMax <= (size2 = View.MeasureSpec.getSize(i))) ? 1.0d : ((double) iMax) / ((double) size2), (View.MeasureSpec.getMode(i2) == 0 || iMax2 <= (size = View.MeasureSpec.getSize(i2))) ? 1.0d : ((double) iMax2) / ((double) size));
                iResolveSize = (int) (((double) iMax) * dMax);
                iResolveSize2 = (int) (((double) iMax2) * dMax);
                m79380a(iResolveSize, iResolveSize2);
            }
            setMeasuredDimension(iResolveSize, iResolveSize2);
        }
        this.f72319m = new RectF(0.0f, 0.0f, getWidth(), getHeight());
    }

    public void setGifImage(int i) {
        setGifDecoderImage(getResources().openRawResource(i));
    }

    public void setGifImage(InputStream inputStream) {
        setGifDecoderImage(inputStream);
    }

    public void setGifImage(byte[] bArr) {
        setGifDecoderImage(bArr);
    }

    public void setGifImageType(d dVar) {
        if (this.f72307a == null) {
            this.f72317k = dVar;
        }
    }

    public void setRoundImageBitmap(Bitmap bitmap) {
        if (!this.f72320n) {
            setImageBitmap(bitmap);
            return;
        }
        setBackgroundColor(0);
        this.f72308b = bitmap;
        m79380a(getMeasuredWidth(), getMeasuredHeight());
        invalidate();
    }

    public void setSupportRound(boolean z) {
        this.f72320n = z;
    }
}
