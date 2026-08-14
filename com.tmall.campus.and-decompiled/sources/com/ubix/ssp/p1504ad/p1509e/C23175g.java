package com.ubix.ssp.p1504ad.p1509e;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.taobao.android.weex_framework.util.AtomString;
import com.ubix.ssp.p1504ad.p1509e.p1518q.AbstractC23206e;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.g */
/* JADX INFO: loaded from: classes7.dex */
public class C23175g extends View {

    /* JADX INFO: renamed from: A */
    long f72100A;

    /* JADX INFO: renamed from: B */
    HandlerThread f72101B;

    /* JADX INFO: renamed from: C */
    WindowManager f72102C;

    /* JADX INFO: renamed from: a */
    private Paint f72103a;

    /* JADX INFO: renamed from: b */
    private List<b> f72104b;

    /* JADX INFO: renamed from: c */
    private Random f72105c;

    /* JADX INFO: renamed from: d */
    private long f72106d;

    /* JADX INFO: renamed from: e */
    private int f72107e;

    /* JADX INFO: renamed from: f */
    private int f72108f;

    /* JADX INFO: renamed from: g */
    private SoftReference<Bitmap> f72109g;

    /* JADX INFO: renamed from: h */
    private int f72110h;

    /* JADX INFO: renamed from: i */
    private int f72111i;

    /* JADX INFO: renamed from: j */
    private int f72112j;

    /* JADX INFO: renamed from: k */
    private int f72113k;

    /* JADX INFO: renamed from: l */
    private int f72114l;

    /* JADX INFO: renamed from: m */
    private Matrix f72115m;

    /* JADX INFO: renamed from: n */
    boolean f72116n;

    /* JADX INFO: renamed from: o */
    private long f72117o;

    /* JADX INFO: renamed from: p */
    boolean f72118p;

    /* JADX INFO: renamed from: q */
    final ArrayList<Integer> f72119q;

    /* JADX INFO: renamed from: r */
    private int f72120r;

    /* JADX INFO: renamed from: s */
    int f72121s;

    /* JADX INFO: renamed from: t */
    int f72122t;

    /* JADX INFO: renamed from: u */
    private long f72123u;

    /* JADX INFO: renamed from: v */
    private c f72124v;

    /* JADX INFO: renamed from: w */
    private int f72125w;

    /* JADX INFO: renamed from: x */
    private Handler f72126x;

    /* JADX INFO: renamed from: y */
    boolean f72127y;

    /* JADX INFO: renamed from: z */
    boolean f72128z;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.g$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C23175g c23175g = C23175g.this;
            if (c23175g.f72118p || c23175g.f72109g == null || C23175g.this.f72109g.get() == null || C23175g.this.f72110h == 0) {
                return;
            }
            C23175g.this.postInvalidate();
            if (C23175g.this.f72112j == 0) {
                C23175g c23175g2 = C23175g.this;
                c23175g2.f72112j = c23175g2.getMeasuredWidth();
                C23175g c23175g3 = C23175g.this;
                c23175g3.f72113k = c23175g3.getMeasuredHeight();
                C23175g c23175g4 = C23175g.this;
                c23175g4.f72114l = Math.min(c23175g4.f72112j, C23175g.this.f72113k);
            }
            int i = 0;
            if (C23175g.this.f72112j != 0) {
                int i2 = 0;
                while (i < C23175g.this.f72104b.size()) {
                    b bVar = (b) C23175g.this.f72104b.get(i);
                    if (bVar.m79226c() > C23175g.this.f72113k) {
                        if (C23175g.this.m79199c()) {
                            bVar.f72135f = true;
                        } else {
                            C23175g c23175g5 = C23175g.this;
                            if (!c23175g5.f72128z) {
                                c23175g5.m79196b(bVar);
                            }
                        }
                    }
                    if (!C23175g.this.f72128z) {
                        bVar.m79225b(bVar.m79226c() + bVar.f72132c);
                    }
                    if (bVar.f72135f) {
                        i2++;
                    }
                    i++;
                }
                C23175g c23175g6 = C23175g.this;
                if (!c23175g6.f72128z && !c23175g6.m79199c()) {
                    C23175g.this.m79190a();
                }
                i = i2;
            }
            if (C23175g.this.f72104b.size() != 0 && i == C23175g.this.f72104b.size()) {
                return;
            }
            C23175g.this.f72126x.postDelayed(this, C23175g.this.f72125w);
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.g$b */
    public class b {

        /* JADX INFO: renamed from: a */
        private int f72130a;

        /* JADX INFO: renamed from: b */
        private int f72131b;

        /* JADX INFO: renamed from: c */
        private int f72132c;

        /* JADX INFO: renamed from: d */
        private float f72133d;

        /* JADX INFO: renamed from: e */
        private boolean f72134e;

        /* JADX INFO: renamed from: f */
        private boolean f72135f = false;

        /* JADX INFO: renamed from: g */
        private int f72136g;

        public b(int i) {
            this.f72133d = 4.0f;
            this.f72134e = false;
            this.f72136g = i;
            float f = (float) ((((double) ((C23175g.this.f72114l * 1.0f) / C23175g.this.f72120r)) * 0.8d) / ((double) C23175g.this.f72110h));
            this.f72133d = f;
            this.f72133d = (float) (((double) f) - ((((double) C23175g.this.f72105c.nextInt(3)) * 0.1d) - 0.1d));
            this.f72134e = true;
        }

        /* JADX INFO: renamed from: a */
        public int m79222a() {
            return (int) (C23175g.this.f72110h * this.f72133d);
        }

        /* JADX INFO: renamed from: a */
        public void m79223a(int i) {
            this.f72136g = i;
        }

        /* JADX INFO: renamed from: b */
        public int m79224b() {
            return this.f72136g;
        }

        /* JADX INFO: renamed from: b */
        public void m79225b(int i) {
            this.f72131b = i;
        }

        /* JADX INFO: renamed from: c */
        public int m79226c() {
            return this.f72131b;
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.g$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo78826a();
    }

    public C23175g(Context context) {
        super(context);
        this.f72105c = new Random();
        this.f72106d = 0L;
        this.f72107e = 0;
        this.f72108f = 12;
        this.f72115m = new Matrix();
        this.f72119q = new ArrayList<>();
        this.f72120r = 3;
        this.f72122t = -1;
        this.f72125w = 16;
        this.f72127y = false;
        this.f72128z = false;
        this.f72100A = 0L;
        this.f72101B = new HandlerThread("JoyfulDraw");
        this.f72102C = null;
        this.f72102C = (WindowManager) getContext().getSystemService(AtomString.ATOM_EXT_window);
        setWillNotDraw(true);
        this.f72104b = new ArrayList();
        this.f72103a = new Paint(1);
        this.f72123u = System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m79190a() {
        if (System.currentTimeMillis() - this.f72117o >= 350 && this.f72104b.size() < this.f72108f) {
            this.f72117o = System.currentTimeMillis();
            int randomStage = getRandomStage();
            if (this.f72122t == randomStage) {
                randomStage = getRandomStage();
            }
            b bVar = new b(randomStage);
            m79191a(bVar);
            this.f72104b.add(bVar);
            this.f72122t = randomStage;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m79191a(b bVar) {
        if (bVar == null) {
            return;
        }
        try {
            int i = this.f72112j / this.f72120r;
            int iM79224b = (bVar.m79224b() * i) + this.f72105c.nextInt(i);
            if (iM79224b < 0) {
                iM79224b = 0;
            }
            int iM79222a = bVar.m79222a() + iM79224b;
            int i2 = this.f72112j;
            if (iM79222a > i2) {
                iM79224b = i2 - bVar.m79222a();
            }
            if (bVar.m79222a() + iM79224b > (bVar.m79224b() + 1) * i) {
                iM79224b = ((bVar.m79224b() + 1) * i) - bVar.m79222a();
            }
            bVar.f72130a = iM79224b;
            bVar.f72131b = bVar.m79222a() * (-1);
            bVar.f72132c = Math.max(this.f72105c.nextInt(16), 13);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m79193a(int i, int i2) {
        if (!this.f72116n) {
            return false;
        }
        int size = this.f72104b.size();
        for (int i3 = 0; i3 < size; i3++) {
            b bVar = this.f72104b.get(i3);
            if (new Rect(bVar.f72130a, bVar.f72131b, bVar.f72130a + bVar.m79222a(), bVar.f72131b + bVar.m79222a()).contains(i, i2)) {
                c cVar = this.f72124v;
                if (cVar == null) {
                    return true;
                }
                cVar.mo78826a();
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m79196b(b bVar) {
        if (System.currentTimeMillis() - this.f72117o >= 350 && this.f72104b.size() >= this.f72108f) {
            this.f72117o = System.currentTimeMillis();
            int randomStage = bVar.f72136g;
            if (this.f72122t == randomStage) {
                randomStage = getRandomStage();
            }
            bVar.m79223a(randomStage);
            m79191a(bVar);
            this.f72122t = randomStage;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public boolean m79199c() {
        if (!this.f72127y && (this.f72106d <= 0 || System.currentTimeMillis() - this.f72123u <= this.f72106d)) {
            return false;
        }
        this.f72127y = true;
        return true;
    }

    /* JADX INFO: renamed from: d */
    private void m79201d() {
        int iMin;
        try {
            if (this.f72102C == null) {
                this.f72102C = (WindowManager) getContext().getSystemService(AtomString.ATOM_EXT_window);
            }
            int orientation = this.f72102C.getDefaultDisplay().getOrientation();
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            ViewGroup viewGroup = (ViewGroup) getParent();
            if (viewGroup != null) {
                if (viewGroup.getWidth() != 0) {
                    measuredWidth = viewGroup.getWidth();
                }
                if (viewGroup.getHeight() != 0) {
                    measuredHeight = viewGroup.getHeight();
                }
            }
            if (orientation == 1 || orientation == 3) {
                this.f72112j = Math.max(measuredWidth, measuredHeight);
                iMin = Math.min(measuredWidth, measuredHeight);
            } else {
                this.f72112j = Math.min(measuredWidth, measuredHeight);
                iMin = Math.max(measuredWidth, measuredHeight);
            }
            this.f72113k = iMin;
            this.f72114l = Math.min(this.f72112j, iMin);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private int getRandomStage() {
        if (this.f72122t == -1) {
            Collections.shuffle(this.f72119q);
        }
        if (this.f72121s >= this.f72120r) {
            this.f72121s = 0;
            Collections.shuffle(this.f72119q);
        }
        ArrayList<Integer> arrayList = this.f72119q;
        int i = this.f72121s;
        this.f72121s = i + 1;
        return arrayList.get(i).intValue();
    }

    /* JADX INFO: renamed from: b */
    public void m79210b() {
        this.f72118p = true;
        try {
            HandlerThread handlerThread = this.f72101B;
            if (handlerThread != null) {
                handlerThread.quitSafely();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: e */
    public void m79211e() {
        setWillNotDraw(false);
        this.f72123u = System.currentTimeMillis();
        a aVar = new a();
        this.f72101B.start();
        Handler handler = new Handler(this.f72101B.getLooper());
        this.f72126x = handler;
        handler.postDelayed(aVar, this.f72125w);
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f72118p = false;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m79210b();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        for (int i = 0; i < this.f72104b.size(); i++) {
            try {
                b bVar = this.f72104b.get(i);
                if (!bVar.f72135f && this.f72109g.get() != null && !this.f72109g.get().isRecycled()) {
                    this.f72115m.setScale(bVar.f72133d, bVar.f72133d);
                    this.f72115m.postTranslate(bVar.f72130a, bVar.f72131b);
                    canvas.drawBitmap(this.f72109g.get(), this.f72115m, this.f72103a);
                }
            } catch (Throwable th) {
                th.printStackTrace();
                return;
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        m79201d();
        int i3 = this.f72112j;
        int i4 = this.f72113k;
        if (i3 * i4 != 0) {
            setMeasuredDimension(i3, i4);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        m79201d();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f72116n) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0 || actionMasked == 1) {
            return m79193a((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        return true;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (!z) {
            this.f72128z = true;
            this.f72100A = System.currentTimeMillis();
            return;
        }
        this.f72128z = false;
        if (0 != this.f72100A) {
            this.f72123u += System.currentTimeMillis() - this.f72100A;
        }
    }

    @Override // android.view.View
    public void setClickable(boolean z) {
        this.f72116n = z;
    }

    public void setDuration(int i) {
        if (i <= 0) {
            return;
        }
        this.f72106d = ((long) i) * 1000;
    }

    public void setItemClickListener(c cVar) {
        this.f72124v = cVar;
    }

    public void setMaxStage(int i) {
        this.f72120r = i;
        this.f72119q.clear();
        for (int i2 = 0; i2 < i; i2++) {
            this.f72119q.add(Integer.valueOf(i2));
        }
    }

    public void setResource(int i) {
        this.f72109g = i != 2 ? i != 3 ? new SoftReference<>(C23180l.m79243a(getContext(), "ubix/joy_default.webp")) : new SoftReference<>(C23180l.m79243a(getContext(), "ubix/joy_double_eleven.webp")) : new SoftReference<>(C23180l.m79243a(getContext(), "ubix/joy_six_one_eight.webp"));
        if (this.f72109g.get() != null) {
            this.f72110h = this.f72109g.get().getWidth();
            this.f72111i = this.f72109g.get().getHeight();
        }
    }

    public void setResource(String str) {
        try {
            AbstractC23206e.m79414b().mo79402c(str);
            SoftReference<Bitmap> softReference = new SoftReference<>(AbstractC23206e.m79414b().mo79401b(str));
            this.f72109g = softReference;
            if (softReference.get() != null) {
                this.f72110h = this.f72109g.get().getWidth();
                this.f72111i = this.f72109g.get().getHeight();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
