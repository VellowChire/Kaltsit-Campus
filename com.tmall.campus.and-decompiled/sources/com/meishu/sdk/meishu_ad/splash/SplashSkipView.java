package com.meishu.sdk.meishu_ad.splash;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.platform.p1179ms.splash.ShakeUtil;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public class SplashSkipView extends View {

    /* JADX INFO: renamed from: a */
    public Paint f60792a;

    /* JADX INFO: renamed from: b */
    public Paint f60793b;

    /* JADX INFO: renamed from: c */
    public Paint f60794c;

    /* JADX INFO: renamed from: d */
    public float f60795d;

    /* JADX INFO: renamed from: e */
    public float f60796e;

    /* JADX INFO: renamed from: f */
    public float f60797f;

    /* JADX INFO: renamed from: g */
    public float f60798g;

    /* JADX INFO: renamed from: h */
    public float f60799h;

    /* JADX INFO: renamed from: i */
    public RectF f60800i;

    /* JADX INFO: renamed from: j */
    public float f60801j;

    /* JADX INFO: renamed from: k */
    public int f60802k;

    /* JADX INFO: renamed from: l */
    public int f60803l;

    /* JADX INFO: renamed from: m */
    public int f60804m;

    /* JADX INFO: renamed from: n */
    public Handler f60805n;

    /* JADX INFO: renamed from: o */
    public InterfaceC16261b f60806o;

    /* JADX INFO: renamed from: p */
    public boolean f60807p;

    /* JADX INFO: renamed from: q */
    public boolean f60808q;

    /* JADX INFO: renamed from: r */
    public boolean f60809r;

    /* JADX INFO: renamed from: s */
    public Runnable f60810s;

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.splash.SplashSkipView$a */
    public class C16260a extends RunnableC16036l {
        public C16260a() {
        }

        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            SplashSkipView splashSkipView = SplashSkipView.this;
            splashSkipView.f60802k += 100;
            splashSkipView.invalidate();
            SplashSkipView splashSkipView2 = SplashSkipView.this;
            int i = splashSkipView2.f60802k;
            int i2 = splashSkipView2.f60803l;
            if (i > i2) {
                splashSkipView2.m72128a(false);
                return;
            }
            int i3 = i2 - i;
            splashSkipView2.f60805n.postDelayed(splashSkipView2.f60810s, 100L);
            InterfaceC16261b interfaceC16261b = SplashSkipView.this.f60806o;
            if (interfaceC16261b != null) {
                interfaceC16261b.onTick(i3);
            }
            SplashSkipView splashSkipView3 = SplashSkipView.this;
            if (i3 >= splashSkipView3.f60803l - splashSkipView3.f60804m || splashSkipView3.getVisibility() == 0) {
                return;
            }
            SplashSkipView splashSkipView4 = SplashSkipView.this;
            if (splashSkipView4.f60808q) {
                splashSkipView4.setVisibility(0);
            }
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.splash.SplashSkipView$b */
    public interface InterfaceC16261b {
        void onSkip();

        void onTick(long j);

        void onTimeOver();
    }

    public SplashSkipView(Context context) {
        super(context);
        this.f60795d = 2.2f;
        this.f60796e = 12.1f;
        this.f60797f = 10.0f;
        this.f60798g = 18.0f;
        this.f60802k = 0;
        this.f60803l = 5000;
        this.f60804m = 100;
        this.f60807p = false;
        this.f60808q = true;
        new AtomicInteger(0);
        this.f60810s = new C16260a();
    }

    /* JADX INFO: renamed from: a */
    public final void m72127a() {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        float f = this.f60795d;
        float f2 = displayMetrics.density;
        this.f60795d = f * f2;
        this.f60796e *= f2;
        this.f60797f *= f2;
        this.f60798g *= f2;
        Paint paint = new Paint();
        this.f60792a = paint;
        paint.setTextSize(this.f60796e);
        this.f60792a.setColor(-1);
        this.f60792a.setAntiAlias(true);
        this.f60792a.setShadowLayer(displayMetrics.density * 3.0f, 0.0f, 0.0f, -7829368);
        Paint paint2 = new Paint();
        this.f60793b = paint2;
        paint2.setColor(Color.parseColor("#b7ffffff"));
        this.f60793b.setAntiAlias(true);
        this.f60793b.setStrokeWidth(this.f60795d);
        Paint paint3 = this.f60793b;
        Paint.Style style = Paint.Style.STROKE;
        paint3.setStyle(style);
        Paint paint4 = new Paint();
        this.f60794c = paint4;
        paint4.setColor(Color.parseColor("#42c1f0"));
        this.f60794c.setAntiAlias(true);
        this.f60794c.setStrokeWidth(this.f60795d);
        this.f60794c.setStyle(style);
        this.f60801j = this.f60792a.measureText("跳过");
        this.f60799h = this.f60798g;
        float f3 = this.f60795d / 2.0f;
        float f4 = 0.0f + f3 + 1.0f;
        float f5 = ((this.f60799h * 2.0f) - f3) - 1.0f;
        this.f60800i = new RectF(f4, f4, f5, f5);
        if (this.f60805n != null) {
            return;
        }
        this.f60805n = new Handler();
    }

    /* JADX INFO: renamed from: b */
    public void m72129b() {
        try {
            this.f60805n.removeCallbacks(this.f60810s);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: c */
    public void m72130c() {
        this.f60807p = true;
        m72129b();
        this.f60805n.post(this.f60810s);
    }

    public int getShowTime() {
        return this.f60804m;
    }

    public int getTotalTime() {
        return this.f60803l;
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f60809r = true;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f60809r = false;
        ShakeUtil.getInstance().m72279a();
        m72129b();
        this.f60806o = null;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawArc(this.f60800i, 0.0f, 360.0f, false, this.f60793b);
        canvas.save();
        canvas.rotate(-90.0f, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        canvas.drawArc(this.f60800i, 0.0f, this.f60802k > this.f60804m ? (((r0 - r2) * 1.0f) / (this.f60803l - r2)) * 360.0f : 0.0f, false, this.f60794c);
        canvas.restore();
        Paint.FontMetrics fontMetrics = this.f60792a.getFontMetrics();
        canvas.drawText("跳过", (getMeasuredWidth() / 2) - (this.f60801j / 2.0f), (int) ((getMeasuredHeight() / 2) - ((fontMetrics.top + fontMetrics.bottom) / 2.0f)), this.f60792a);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE) {
            size = (int) (this.f60799h * 2.0f);
        }
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = (int) (this.f60799h * 2.0f);
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            setAlpha(0.5f);
        } else if (action == 1) {
            m72128a(true);
        }
        return true;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (this.f60809r && z && this.f60807p && AdSdk.adConfig().splashClickPause()) {
            ShakeUtil.getInstance().m72287a(true);
            ShakeUtil.getInstance().m72294f();
            LogUtil.m71801d("SplashSkipView", "resume");
            m72130c();
            return;
        }
        if (this.f60809r && !z && this.f60807p && AdSdk.adConfig().splashClickPause()) {
            LogUtil.m71801d("SplashSkipView", "pause");
            ShakeUtil.getInstance().m72293e();
            m72129b();
        }
    }

    public void setOnSkipListener(InterfaceC16261b interfaceC16261b) {
        this.f60806o = interfaceC16261b;
    }

    public void setShow(boolean z) {
        this.f60808q = z;
    }

    public void setTotalTime(int i) {
        if (i <= 0) {
            return;
        }
        this.f60803l = i;
    }

    /* JADX INFO: renamed from: a */
    public void m72128a(boolean z) {
        m72129b();
        setAlpha(1.0f);
        InterfaceC16261b interfaceC16261b = this.f60806o;
        if (interfaceC16261b != null) {
            if (z) {
                interfaceC16261b.onSkip();
            } else {
                interfaceC16261b.onTimeOver();
            }
            this.f60806o = null;
        }
    }

    public SplashSkipView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f60795d = 2.2f;
        this.f60796e = 12.1f;
        this.f60797f = 10.0f;
        this.f60798g = 18.0f;
        this.f60802k = 0;
        this.f60803l = 5000;
        this.f60804m = 100;
        this.f60807p = false;
        this.f60808q = true;
        new AtomicInteger(0);
        this.f60810s = new C16260a();
        m72127a();
    }
}
