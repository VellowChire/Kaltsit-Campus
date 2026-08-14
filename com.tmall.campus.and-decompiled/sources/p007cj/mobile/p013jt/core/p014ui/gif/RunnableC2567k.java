package p007cj.mobile.p013jt.core.p014ui.gif;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.widget.ImageView;
import com.bykv.p828vk.component.ttvideo.player.C11367C;
import p007cj.mobile.p013jt.core.splash.api.C2538d;

/* JADX INFO: renamed from: cj.mobile.jt.core.ui.gif.k */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2567k extends ImageView implements Runnable {

    /* JADX INFO: renamed from: a */
    public C2557a f3992a;

    /* JADX INFO: renamed from: b */
    public Bitmap f3993b;

    /* JADX INFO: renamed from: c */
    public Handler f3994c;

    /* JADX INFO: renamed from: d */
    public boolean f3995d;

    /* JADX INFO: renamed from: e */
    public boolean f3996e;

    /* JADX INFO: renamed from: f */
    public boolean f3997f;

    /* JADX INFO: renamed from: g */
    public Thread f3998g;

    /* JADX INFO: renamed from: h */
    public long f3999h;

    /* JADX INFO: renamed from: i */
    public InterfaceC2565i f4000i;

    /* JADX INFO: renamed from: j */
    public RunnableC2561e f4001j;

    /* JADX INFO: renamed from: k */
    public RunnableC2562f f4002k;

    /* JADX INFO: renamed from: l */
    public boolean f4003l;

    /* JADX INFO: renamed from: m */
    public boolean f4004m;

    /* JADX INFO: renamed from: n */
    public float f4005n;

    /* JADX INFO: renamed from: o */
    public final Path f4006o;

    /* JADX INFO: renamed from: p */
    public final RectF f4007p;

    public RunnableC2567k(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4004m = false;
        this.f4005n = 0.0f;
        this.f4006o = new Path();
        this.f4007p = new RectF();
        m1764c();
    }

    /* JADX INFO: renamed from: b */
    public final void m1763b() {
        C2557a c2557a = this.f3992a;
        if (c2557a.f3951n == 0 || -1 >= c2557a.f3953p.f3975c) {
            return;
        }
        c2557a.f3951n = -1;
        if (this.f3995d) {
            return;
        }
        this.f3996e = true;
        m1765d();
    }

    /* JADX INFO: renamed from: c */
    public final void m1764c() {
        this.f3994c = new Handler(Looper.getMainLooper());
        this.f3999h = -1L;
        this.f4000i = null;
        this.f4001j = new RunnableC2561e(this);
        this.f4002k = new RunnableC2562f(this);
        this.f4003l = true;
    }

    /* JADX INFO: renamed from: d */
    public final void m1765d() {
        if ((this.f3995d || this.f3996e) && this.f3992a != null && this.f3998g == null) {
            Thread thread = new Thread(this);
            this.f3998g = thread;
            thread.start();
        }
    }

    public int getFrameCount() {
        return this.f3992a.f3953p.f3975c;
    }

    public long getFramesDisplayDuration() {
        return this.f3999h;
    }

    public int getGifHeight() {
        return this.f3992a.f3953p.f3979g;
    }

    public int getGifWidth() {
        return this.f3992a.f3953p.f3978f;
    }

    public InterfaceC2565i getOnAnimationStop() {
        return this.f4000i;
    }

    public InterfaceC2566j getOnFrameAvailable() {
        return null;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f4003l) {
            this.f3996e = false;
            this.f3997f = true;
            this.f3995d = false;
            Thread thread = this.f3998g;
            if (thread != null) {
                thread.interrupt();
                this.f3998g = null;
            }
            this.f3994c.post(this.f4002k);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        if (!this.f4004m || this.f4005n <= 0.0f || this.f4006o.isEmpty()) {
            super.onDraw(canvas);
            return;
        }
        int iSave = canvas.save();
        canvas.clipPath(this.f4006o);
        super.onDraw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        m1762a(i, i2);
        m1761a();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0029  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        long jNanoTime;
        int i;
        RunnableC2567k runnableC2567k;
        do {
            if (!this.f3995d && !this.f3996e) {
                break;
            }
            C2557a c2557a = this.f3992a;
            C2559c c2559c = c2557a.f3953p;
            int i2 = c2559c.f3975c;
            int i3 = -1;
            if (i2 > 0) {
                int i4 = c2557a.f3951n;
                z = true;
                if (i4 == i2 - 1) {
                    c2557a.f3952o++;
                }
                int i5 = c2559c.f3984l;
                if (i5 == -1 || c2557a.f3952o <= i5) {
                    c2557a.f3951n = (i4 + 1) % i2;
                }
                long jNanoTime2 = System.nanoTime();
                this.f3993b = this.f3992a.m1753b();
                jNanoTime = (System.nanoTime() - jNanoTime2) / C11367C.MICROS_PER_SECOND;
                this.f3994c.post(this.f4001j);
                this.f3996e = false;
                if (this.f3995d) {
                }
                this.f3995d = false;
                break;
            }
            z = false;
            try {
                long jNanoTime22 = System.nanoTime();
                this.f3993b = this.f3992a.m1753b();
                jNanoTime = (System.nanoTime() - jNanoTime22) / C11367C.MICROS_PER_SECOND;
                try {
                    this.f3994c.post(this.f4001j);
                } catch (ArrayIndexOutOfBoundsException e) {
                    e = e;
                    Log.w("GifImageView", e);
                } catch (IllegalArgumentException e2) {
                    e = e2;
                    Log.w("GifImageView", e);
                }
            } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException e3) {
                e = e3;
                jNanoTime = 0;
            }
            this.f3996e = false;
            if (this.f3995d || !z) {
                this.f3995d = false;
                break;
            }
            try {
                C2557a c2557a2 = this.f3992a;
                C2559c c2559c2 = c2557a2.f3953p;
                int i6 = c2559c2.f3975c;
                if (i6 <= 0 || (i = c2557a2.f3951n) < 0) {
                    i3 = 0;
                } else if (i >= 0 && i < i6) {
                    i3 = ((C2558b) c2559c2.f3977e.get(i)).f3970i;
                }
                int i7 = (int) (((long) i3) - jNanoTime);
                if (i7 > 0) {
                    long j = this.f3999h;
                    if (j <= 0) {
                        j = i7;
                    }
                    Thread.sleep(j);
                }
            } catch (Exception unused) {
            }
        } while (this.f3995d);
        if (this.f3997f) {
            this.f3994c.post(this.f4002k);
        }
        this.f3998g = null;
        InterfaceC2565i interfaceC2565i = this.f4000i;
        if (interfaceC2565i == null || (runnableC2567k = ((C2538d) interfaceC2565i).f3901a) == null) {
            return;
        }
        runnableC2567k.f3992a.f3952o = 0;
        runnableC2567k.m1763b();
    }

    public void setBytes(byte[] bArr) {
        C2557a c2557a = new C2557a(new C2568l());
        this.f3992a = c2557a;
        try {
            c2557a.m1751a(bArr);
            if (this.f3995d) {
                m1765d();
            } else {
                m1763b();
            }
        } catch (Exception e) {
            this.f3992a = null;
            Log.e("GifImageView", e.getMessage(), e);
        }
    }

    public void setCanClear(boolean z) {
        this.f4003l = z;
    }

    public void setCornerRadiusDp(float f) {
        setCornerRadiusPx(TypedValue.applyDimension(1, f, getResources().getDisplayMetrics()));
    }

    public void setCornerRadiusPx(float f) {
        this.f4005n = Math.max(0.0f, f);
        m1762a(getWidth(), getHeight());
        m1761a();
        invalidate();
    }

    public void setFramesDisplayDuration(long j) {
        this.f3999h = j;
    }

    public void setOnAnimationStart(InterfaceC2564h interfaceC2564h) {
    }

    public void setOnAnimationStop(InterfaceC2565i interfaceC2565i) {
        this.f4000i = interfaceC2565i;
    }

    public void setOnFrameAvailable(InterfaceC2566j interfaceC2566j) {
    }

    public void setRoundEnabled(boolean z) {
        this.f4004m = z;
        if (!z && getLayerType() == 1) {
            setLayerType(0, null);
        }
        m1761a();
        invalidate();
    }

    /* JADX INFO: renamed from: a */
    public final void m1761a() {
        setClipToOutline(this.f4004m && this.f4005n > 0.0f);
        if (!this.f4004m || this.f4005n <= 0.0f) {
            setOutlineProvider(null);
        } else {
            setOutlineProvider(new C2563g(this));
        }
        invalidateOutline();
    }

    /* JADX INFO: renamed from: a */
    public final void m1762a(int i, int i2) {
        this.f4007p.set(getPaddingLeft(), getPaddingTop(), Math.max(getPaddingLeft(), i - getPaddingRight()), Math.max(getPaddingTop(), i2 - getPaddingBottom()));
        this.f4006o.reset();
        if (!this.f4004m || this.f4005n <= 0.0f || this.f4007p.width() <= 0.0f || this.f4007p.height() <= 0.0f) {
            return;
        }
        Path path = this.f4006o;
        RectF rectF = this.f4007p;
        float f = this.f4005n;
        path.addRoundRect(rectF, f, f, Path.Direction.CW);
    }

    public RunnableC2567k(Context context) {
        super(context);
        this.f4004m = false;
        this.f4005n = 0.0f;
        this.f4006o = new Path();
        this.f4007p = new RectF();
        m1764c();
    }
}
