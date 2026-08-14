package p007cj.mobile.p012fw.component.videoplayer2;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import android.widget.FrameLayout;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import p007cj.mobile._i2;
import p007cj.mobile._ib;
import p007cj.mobile._ir;
import p007cj.mobile._is;
import p007cj.mobile._iu;
import p007cj.mobile._j2;
import p007cj.mobile._j3;
import p007cj.mobile._j4;
import p007cj.mobile._j7;
import p007cj.mobile._j8;
import p007cj.mobile._jv;
import p007cj.mobile.adsdk.lib.utils.C1973_a;
import p007cj.mobile.adsdk.lib.utils.C1976_d;
import p007cj.mobile.adsdk.lib.utils.Logger;
import p007cj.mobile.p012fw.component.videoplayer.NiceVideoPlayer;

/* JADX INFO: loaded from: classes.dex */
public class PtgCoreVideo extends FrameLayout implements TextureView.SurfaceTextureListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnVideoSizeChangedListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnBufferingUpdateListener {

    /* JADX INFO: renamed from: _t */
    public static final Object f2835_t = new Object();

    /* JADX INFO: renamed from: _u */
    public static HandlerThread f2836_u;

    /* JADX INFO: renamed from: _v */
    public static Handler f2837_v;

    /* JADX INFO: renamed from: _a */
    public int f2838_a;

    /* JADX INFO: renamed from: _b */
    public int f2839_b;

    /* JADX INFO: renamed from: _c */
    public _j8 f2840_c;

    /* JADX INFO: renamed from: _d */
    public FrameLayout f2841_d;

    /* JADX INFO: renamed from: _e */
    public _ir f2842_e;

    /* JADX INFO: renamed from: _f */
    public MediaPlayer f2843_f;

    /* JADX INFO: renamed from: _g */
    public Surface f2844_g;

    /* JADX INFO: renamed from: _h */
    public SurfaceTexture f2845_h;

    /* JADX INFO: renamed from: _i */
    public final Handler f2846_i;

    /* JADX INFO: renamed from: _j */
    public FrameLayout f2847_j;

    /* JADX INFO: renamed from: _k */
    public float f2848_k;

    /* JADX INFO: renamed from: _l */
    public float f2849_l;

    /* JADX INFO: renamed from: _m */
    public boolean f2850_m;

    /* JADX INFO: renamed from: _n */
    public boolean f2851_n;

    /* JADX INFO: renamed from: _o */
    public final C2081_a f2852_o;

    /* JADX INFO: renamed from: _p */
    public Bitmap f2853_p;

    /* JADX INFO: renamed from: _q */
    public NiceVideoPlayer.InterfaceC2080_h f2854_q;

    /* JADX INFO: renamed from: _r */
    public _jv f2855_r;

    /* JADX INFO: renamed from: _s */
    public boolean f2856_s;

    /* JADX INFO: renamed from: cj.mobile.fw.component.videoplayer2.PtgCoreVideo$_a */
    public class C2081_a implements MediaPlayer.OnSeekCompleteListener {
        public C2081_a() {
        }

        @Override // android.media.MediaPlayer.OnSeekCompleteListener
        public final void onSeekComplete(MediaPlayer mediaPlayer) {
            PtgCoreVideo.this.f2840_c.mo799_a();
        }
    }

    /* JADX INFO: renamed from: cj.mobile.fw.component.videoplayer2.PtgCoreVideo$_b */
    public class RunnableC2082_b implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ int f2858_a;

        public RunnableC2082_b(int i) {
            this.f2858_a = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            _j8 _j8Var = PtgCoreVideo.this.f2840_c;
            if (_j8Var != null) {
                _j8Var.mo800_a(this.f2858_a);
            }
        }
    }

    /* JADX INFO: renamed from: cj.mobile.fw.component.videoplayer2.PtgCoreVideo$_c */
    public class RunnableC2083_c implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ MediaPlayer f2860_a;

        /* JADX INFO: renamed from: _b */
        public final /* synthetic */ int f2861_b;

        /* JADX INFO: renamed from: _c */
        public final /* synthetic */ int f2862_c;

        public RunnableC2083_c(MediaPlayer mediaPlayer, int i, int i2) {
            this.f2860_a = mediaPlayer;
            this.f2861_b = i;
            this.f2862_c = i2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            NiceVideoPlayer.InterfaceC2080_h interfaceC2080_h = PtgCoreVideo.this.f2854_q;
            if (interfaceC2080_h != null) {
                interfaceC2080_h.onError(this.f2860_a, this.f2861_b, this.f2862_c);
            }
        }
    }

    /* JADX INFO: renamed from: cj.mobile.fw.component.videoplayer2.PtgCoreVideo$_d */
    public class RunnableC2084_d implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ MediaPlayer f2864_a;

        public RunnableC2084_d(MediaPlayer mediaPlayer) {
            this.f2864_a = mediaPlayer;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f2864_a.start();
        }
    }

    /* JADX INFO: renamed from: cj.mobile.fw.component.videoplayer2.PtgCoreVideo$_e */
    public class RunnableC2085_e implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ MediaPlayer f2865_a;

        public RunnableC2085_e(MediaPlayer mediaPlayer) {
            this.f2865_a = mediaPlayer;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.f2865_a.release();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: cj.mobile.fw.component.videoplayer2.PtgCoreVideo$_f */
    public class CallableC2086_f implements Callable<Integer> {
        public CallableC2086_f() {
        }

        @Override // java.util.concurrent.Callable
        public final Integer call() {
            MediaPlayer mediaPlayer = PtgCoreVideo.this.f2843_f;
            return Integer.valueOf(mediaPlayer != null ? mediaPlayer.getDuration() : 0);
        }
    }

    /* JADX INFO: renamed from: cj.mobile.fw.component.videoplayer2.PtgCoreVideo$_g */
    public class CallableC2087_g implements Callable<Integer> {
        public CallableC2087_g() {
        }

        @Override // java.util.concurrent.Callable
        public final Integer call() {
            MediaPlayer mediaPlayer = PtgCoreVideo.this.f2843_f;
            return Integer.valueOf(mediaPlayer != null ? mediaPlayer.getCurrentPosition() : 0);
        }
    }

    /* JADX INFO: renamed from: cj.mobile.fw.component.videoplayer2.PtgCoreVideo$_h */
    public class RunnableC2088_h implements Runnable {
        public RunnableC2088_h() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            PtgCoreVideo ptgCoreVideo = PtgCoreVideo.this;
            MediaPlayer mediaPlayer = ptgCoreVideo.f2843_f;
            if (mediaPlayer != null) {
                mediaPlayer.setVolume(ptgCoreVideo.f2848_k, ptgCoreVideo.f2849_l);
            }
        }
    }

    public PtgCoreVideo(Context context) {
        this(context, null, 0);
    }

    public PtgCoreVideo(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PtgCoreVideo(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f2838_a = 0;
        this.f2839_b = 8;
        this.f2846_i = new Handler(Looper.getMainLooper());
        this.f2848_k = 0.0f;
        this.f2849_l = 0.0f;
        this.f2852_o = new C2081_a();
        m1266_b();
    }

    /* JADX INFO: renamed from: _a */
    public static Object m1261_a(Callable callable, Object obj) {
        try {
            m1262_a();
            if (Looper.myLooper() == f2836_u.getLooper()) {
                return callable.call();
            }
            FutureTask futureTask = new FutureTask(callable);
            f2837_v.post(futureTask);
            return futureTask.get();
        } catch (Throwable unused) {
            return obj;
        }
    }

    /* JADX INFO: renamed from: _a */
    public static void m1262_a() {
        HandlerThread handlerThread = f2836_u;
        if (handlerThread == null || f2837_v == null || !handlerThread.isAlive()) {
            synchronized (f2835_t) {
                try {
                    HandlerThread handlerThread2 = f2836_u;
                    if (handlerThread2 == null || f2837_v == null || !handlerThread2.isAlive()) {
                        HandlerThread handlerThread3 = new HandlerThread("ptg-media-worker");
                        f2836_u = handlerThread3;
                        handlerThread3.start();
                        f2837_v = new Handler(f2836_u.getLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: _a */
    public static void m1263_a(Runnable runnable) {
        m1262_a();
        if (Looper.myLooper() == f2836_u.getLooper()) {
            runnable.run();
        } else {
            f2837_v.post(runnable);
        }
    }

    /* JADX INFO: renamed from: _a */
    public final void m1264_a(int i) {
        this.f2846_i.post(new RunnableC2082_b(i));
    }

    /* JADX INFO: renamed from: _b */
    public final void m1266_b() {
        this.f2841_d = new FrameLayout(getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        addView(this.f2841_d, layoutParams);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f2847_j = frameLayout;
        this.f2841_d.addView(frameLayout, layoutParams);
        m1262_a();
    }

    /* JADX INFO: renamed from: _c */
    public final void m1267_c() {
        if (this.f2838_a == 0) {
            if (_j7.f1464_b == null) {
                _j7.f1464_b = new _j7();
            }
            _j7 _j7Var = _j7.f1464_b;
            synchronized (_j7Var.f1465_a) {
                try {
                    if (!_j7Var.f1465_a.isEmpty() && _j7Var.f1465_a.size() > 8) {
                        PtgCoreVideo ptgCoreVideo = _j7Var.f1465_a.get(0);
                        ptgCoreVideo.getClass();
                        m1263_a(new _iu(ptgCoreVideo));
                        ptgCoreVideo.m1265_a(true);
                        _j7Var.f1465_a.remove(ptgCoreVideo);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (_j7.f1464_b == null) {
                _j7.f1464_b = new _j7();
            }
            _j7 _j7Var2 = _j7.f1464_b;
            synchronized (_j7Var2.f1465_a) {
                _j7Var2.f1465_a.remove(this);
                _j7Var2.f1465_a.add(this);
            }
            m1261_a(new _j2(this), Boolean.FALSE);
            if (this.f2842_e == null) {
                _ir _irVar = new _ir(getContext());
                this.f2842_e = _irVar;
                _irVar.setSurfaceTextureListener(this);
            }
            this.f2847_j.removeView(this.f2842_e);
            this.f2847_j.addView(this.f2842_e, new FrameLayout.LayoutParams(-1, -1, 17));
        }
    }

    public int getCurrModeStatus() {
        return this.f2839_b;
    }

    public int getCurrStatus() {
        return this.f2838_a;
    }

    public int getCurrentPosition() {
        return ((Integer) m1261_a(new CallableC2087_g(), 0)).intValue();
    }

    public int getDuration() {
        return ((Integer) m1261_a(new CallableC2086_f(), 0)).intValue();
    }

    public int getVolume() {
        return 0;
    }

    @Override // android.media.MediaPlayer.OnBufferingUpdateListener
    public final void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        this.f2838_a = 7;
        m1264_a(7);
        this.f2841_d.setKeepScreenOn(false);
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        if (this.f2838_a != 11) {
            this.f2838_a = -1;
            m1264_a(-1);
        }
        if (this.f2854_q == null) {
            return true;
        }
        this.f2846_i.post(new RunnableC2083_c(mediaPlayer, i, i2));
        return true;
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public final boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
        int i3 = 3;
        if (i == 3) {
            if (this.f2838_a == 3) {
                return true;
            }
            this.f2838_a = 3;
        } else {
            if (i != 701) {
                if (i != 702) {
                    return true;
                }
                if (this.f2838_a == 5) {
                    this.f2838_a = 3;
                    m1264_a(3);
                }
                if (this.f2838_a != 6) {
                    return true;
                }
                this.f2838_a = 4;
                m1264_a(4);
                return true;
            }
            int i4 = this.f2838_a;
            if (i4 == 4 || i4 == 6) {
                this.f2838_a = 6;
            } else {
                this.f2838_a = 5;
            }
            i3 = this.f2838_a;
        }
        m1264_a(i3);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x006d, code lost:
    
        if (r7 < r8) goto L30;
     */
    @Override // android.media.MediaPlayer.OnPreparedListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onPrepared(MediaPlayer mediaPlayer) {
        int[] iArr;
        float f;
        float f2;
        float f3;
        float f4;
        if (mediaPlayer != null) {
            if (this.f2842_e != null && (iArr = (int[]) m1261_a(new _is(this), null)) != null) {
                int i = iArr[0];
                int i2 = iArr[1];
                int width = this.f2842_e.getWidth();
                int height = this.f2842_e.getHeight();
                float f5 = 1.0f;
                if (i > width && i2 > height) {
                    f = i / width;
                    f2 = i2 / height;
                } else if (i < width && i2 < height) {
                    f2 = width / i;
                    f = height / i2;
                } else if (width > i) {
                    f2 = (width / i) / (height / i2);
                    f = 1.0f;
                } else if (height > i2) {
                    f = (height / i2) / (width / i);
                    f2 = 1.0f;
                } else {
                    f = 1.0f;
                    f2 = 1.0f;
                }
                if (i2 <= i) {
                    if (f <= f2) {
                    }
                    f3 = height;
                    f4 = f3 * f2;
                } else if (f > f2) {
                    f3 = height;
                    f4 = f3 * f2;
                } else {
                    f3 = width;
                    f4 = f3 * f;
                }
                f5 = f3 / f4;
                Matrix matrix = new Matrix();
                matrix.setScale(f * f5, f5 * f2, width / 2.0f, height / 2.0f);
                this.f2842_e.setTransform(matrix);
            }
            this.f2850_m = true;
            if (this.f2851_n) {
                this.f2851_n = false;
                return;
            }
            this.f2838_a = 2;
            m1264_a(2);
            m1263_a(new RunnableC2084_d(mediaPlayer));
            if (this.f2840_c.getInfo().f1460_c) {
                StringBuilder sbM779_a = _ib.m779_a(this.f2840_c.getInfo().f1458_a);
                sbM779_a.append(hashCode());
                int i3 = (int) getContext().getSharedPreferences("progress", 0).getLong(C1973_a.m1220_c(sbM779_a.toString()), 0L);
                _j8 _j8Var = this.f2840_c;
                if (_j8Var != null) {
                    _j8Var.mo799_a();
                }
                m1263_a(new _j4(this, i3));
            }
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        SurfaceTexture surfaceTexture2 = this.f2845_h;
        if (surfaceTexture2 != null) {
            this.f2842_e.setSurfaceTexture(surfaceTexture2);
        } else {
            this.f2845_h = surfaceTexture;
            m1263_a(new _j3(this, surfaceTexture));
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public final void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
    }

    public void setFrameListener(_jv _jvVar) {
        this.f2855_r = _jvVar;
    }

    public void setHeartVideoContent(_j8 _j8Var) {
        this.f2841_d.removeView(this.f2840_c);
        this.f2840_c = _j8Var;
        _j8Var.mo801_b();
        _j8Var.setVideoPlayer(this);
        this.f2841_d.addView(this.f2840_c, new FrameLayout.LayoutParams(-1, -1));
    }

    public void setInScrollView(boolean z) {
        this.f2856_s = z;
    }

    public void setOnErrorListener(NiceVideoPlayer.InterfaceC2080_h interfaceC2080_h) {
        this.f2854_q = interfaceC2080_h;
    }

    public void setVolume(int i) {
        if (i < 0) {
            i = 0;
        }
        if (i > 10) {
            i = 7;
        }
        float f = i / 10.0f;
        this.f2848_k = f;
        this.f2849_l = f;
        StringBuilder sbM779_a = _ib.m779_a("mMediaPlayer setVolume: ");
        sbM779_a.append(this.f2843_f != null);
        sbM779_a.append(" volume:");
        sbM779_a.append(i);
        sbM779_a.append(" leftVolume:");
        sbM779_a.append(this.f2848_k);
        sbM779_a.append(" rightVolume:");
        sbM779_a.append(this.f2849_l);
        Logger.m1203d("PtgCoreVideo", sbM779_a.toString());
        m1263_a(new RunnableC2088_h());
    }

    /* JADX INFO: renamed from: _a */
    public final void m1265_a(boolean z) {
        FrameLayout frameLayout;
        _ir _irVar;
        C2091_c c2091_c;
        _j8 _j8Var = this.f2840_c;
        if (_j8Var != null && _j8Var.getInfo().f1460_c) {
            String str = this.f2840_c.getInfo().f1458_a;
            long currentPosition = getCurrentPosition();
            StringBuilder sbM779_a = _ib.m779_a(str);
            sbM779_a.append(hashCode());
            getContext().getSharedPreferences("progress", 0).edit().putLong(C1973_a.m1220_c(sbM779_a.toString()), currentPosition).apply();
        }
        if (z) {
            if (this.f2840_c != null) {
                int currentPosition2 = getCurrentPosition();
                String strM604_a = _i2.m773_a(getContext()).m604_a(this.f2840_c.getInfo().f1459_b, false);
                synchronized (C2091_c.class) {
                    try {
                        if (C2091_c.f2877_a == null) {
                            C2091_c.f2877_a = new C2091_c();
                        }
                        c2091_c = C2091_c.f2877_a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                long j = currentPosition2;
                C2089_a c2089_a = new C2089_a(this);
                c2091_c.getClass();
                C1976_d.m1230_b(new RunnableC2090_b(strM604_a, j, c2089_a));
            }
        } else {
            if (_j7.f1464_b == null) {
                _j7.f1464_b = new _j7();
            }
            _j7 _j7Var = _j7.f1464_b;
            synchronized (_j7Var.f1465_a) {
                _j7Var.f1465_a.remove(this);
            }
        }
        this.f2850_m = false;
        MediaPlayer mediaPlayer = this.f2843_f;
        this.f2843_f = null;
        if (mediaPlayer != null) {
            m1263_a(new RunnableC2085_e(mediaPlayer));
        }
        if ((this.f2856_s || z) && (frameLayout = this.f2847_j) != null && (_irVar = this.f2842_e) != null) {
            frameLayout.removeView(_irVar);
        }
        Surface surface = this.f2844_g;
        if (surface != null) {
            surface.release();
            this.f2844_g = null;
        }
        SurfaceTexture surfaceTexture = this.f2845_h;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            this.f2845_h = null;
        }
        if (!z || this.f2838_a != 7) {
            this.f2838_a = 0;
        }
        this.f2839_b = 8;
        _j8 _j8Var2 = this.f2840_c;
        if (_j8Var2 != null) {
            _j8Var2.mo801_b();
        }
        try {
            Bitmap bitmap = this.f2853_p;
            if (bitmap != null) {
                bitmap.recycle();
                this.f2853_p = null;
            }
        } catch (Exception unused) {
        }
    }
}
