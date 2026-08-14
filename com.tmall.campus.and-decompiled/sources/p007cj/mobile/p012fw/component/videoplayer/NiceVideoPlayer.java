package p007cj.mobile.p012fw.component.videoplayer;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import p007cj.mobile._eo;
import p007cj.mobile._h0;
import p007cj.mobile._h1;
import p007cj.mobile._h2;
import p007cj.mobile._ha;
import p007cj.mobile._hc;
import p007cj.mobile._hf;

/* JADX INFO: loaded from: classes.dex */
public class NiceVideoPlayer extends FrameLayout implements _eo, TextureView.SurfaceTextureListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnVideoSizeChangedListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnInfoListener {

    /* JADX INFO: renamed from: _A */
    public static Handler f2795_A;

    /* JADX INFO: renamed from: _y */
    public static final Object f2796_y = new Object();

    /* JADX INFO: renamed from: _z */
    public static HandlerThread f2797_z;

    /* JADX INFO: renamed from: _a */
    public _h1 f2798_a;

    /* JADX INFO: renamed from: _b */
    public FrameLayout f2799_b;

    /* JADX INFO: renamed from: _c */
    public SurfaceTexture f2800_c;

    /* JADX INFO: renamed from: _d */
    public MediaPlayer f2801_d;

    /* JADX INFO: renamed from: _e */
    public Surface f2802_e;

    /* JADX INFO: renamed from: _f */
    public AudioManager f2803_f;

    /* JADX INFO: renamed from: _g */
    public TextureView f2804_g;

    /* JADX INFO: renamed from: _h */
    public final Handler f2805_h;

    /* JADX INFO: renamed from: _i */
    public int f2806_i;

    /* JADX INFO: renamed from: _j */
    public int f2807_j;

    /* JADX INFO: renamed from: _k */
    public String f2808_k;

    /* JADX INFO: renamed from: _l */
    public Map<String, String> f2809_l;

    /* JADX INFO: renamed from: _m */
    public int f2810_m;

    /* JADX INFO: renamed from: _n */
    public MediaPlayer.OnPreparedListener f2811_n;

    /* JADX INFO: renamed from: _o */
    public MediaPlayer.OnCompletionListener f2812_o;

    /* JADX INFO: renamed from: _p */
    public InterfaceC2080_h f2813_p;

    /* JADX INFO: renamed from: _q */
    public final Handler f2814_q;

    /* JADX INFO: renamed from: _r */
    public final RunnableC2077_e f2815_r;

    /* JADX INFO: renamed from: _s */
    public boolean f2816_s;

    /* JADX INFO: renamed from: _t */
    public boolean f2817_t;

    /* JADX INFO: renamed from: _u */
    public int f2818_u;

    /* JADX INFO: renamed from: _v */
    public int f2819_v;

    /* JADX INFO: renamed from: _w */
    public int f2820_w;

    /* JADX INFO: renamed from: _x */
    public FrameLayout.LayoutParams f2821_x;

    /* JADX INFO: renamed from: cj.mobile.fw.component.videoplayer.NiceVideoPlayer$_a */
    public class CallableC2073_a implements Callable<Long> {
        public CallableC2073_a() {
        }

        @Override // java.util.concurrent.Callable
        public final Long call() {
            return Long.valueOf(NiceVideoPlayer.this.f2801_d != null ? r0.getCurrentPosition() : 0L);
        }
    }

    /* JADX INFO: renamed from: cj.mobile.fw.component.videoplayer.NiceVideoPlayer$_b */
    public class RunnableC2074_b implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ int f2823_a;

        public RunnableC2074_b(int i) {
            this.f2823_a = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            MediaPlayer mediaPlayer = NiceVideoPlayer.this.f2801_d;
            if (mediaPlayer != null) {
                float f = this.f2823_a / 10.0f;
                mediaPlayer.setVolume(f, f);
            }
        }
    }

    /* JADX INFO: renamed from: cj.mobile.fw.component.videoplayer.NiceVideoPlayer$_c */
    public class CallableC2075_c implements Callable<Long> {
        public CallableC2075_c() {
        }

        @Override // java.util.concurrent.Callable
        public final Long call() {
            return Long.valueOf(NiceVideoPlayer.this.f2801_d != null ? r0.getDuration() : 0L);
        }
    }

    /* JADX INFO: renamed from: cj.mobile.fw.component.videoplayer.NiceVideoPlayer$_d */
    public class RunnableC2076_d implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ MediaPlayer f2826_a;

        /* JADX INFO: renamed from: _b */
        public final /* synthetic */ int f2827_b;

        /* JADX INFO: renamed from: _c */
        public final /* synthetic */ int f2828_c;

        public RunnableC2076_d(MediaPlayer mediaPlayer, int i, int i2) {
            this.f2826_a = mediaPlayer;
            this.f2827_b = i;
            this.f2828_c = i2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            InterfaceC2080_h interfaceC2080_h = NiceVideoPlayer.this.f2813_p;
            if (interfaceC2080_h != null) {
                interfaceC2080_h.onError(this.f2826_a, this.f2827_b, this.f2828_c);
            }
        }
    }

    /* JADX INFO: renamed from: cj.mobile.fw.component.videoplayer.NiceVideoPlayer$_e */
    public class RunnableC2077_e implements Runnable {
        public RunnableC2077_e() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            NiceVideoPlayer.this.m1259_c();
            InterfaceC2080_h interfaceC2080_h = NiceVideoPlayer.this.f2813_p;
            if (interfaceC2080_h != null) {
                interfaceC2080_h.onTimeout();
            }
        }
    }

    /* JADX INFO: renamed from: cj.mobile.fw.component.videoplayer.NiceVideoPlayer$_f */
    public class RunnableC2078_f implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ int f2831_a;

        public RunnableC2078_f(int i) {
            this.f2831_a = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            _h1 _h1Var = NiceVideoPlayer.this.f2798_a;
            if (_h1Var != null) {
                _h1Var.mo733_a(this.f2831_a);
            }
        }
    }

    /* JADX INFO: renamed from: cj.mobile.fw.component.videoplayer.NiceVideoPlayer$_g */
    public class RunnableC2079_g implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ MediaPlayer f2833_a;

        public RunnableC2079_g(MediaPlayer mediaPlayer) {
            this.f2833_a = mediaPlayer;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f2833_a.start();
            this.f2833_a.setLooping(false);
            NiceVideoPlayer niceVideoPlayer = NiceVideoPlayer.this;
            Object obj = NiceVideoPlayer.f2796_y;
            niceVideoPlayer.getClass();
        }
    }

    /* JADX INFO: renamed from: cj.mobile.fw.component.videoplayer.NiceVideoPlayer$_h */
    public interface InterfaceC2080_h extends MediaPlayer.OnErrorListener {
        void onTimeout();
    }

    public NiceVideoPlayer(Context context) {
        super(context);
        this.f2805_h = new Handler(Looper.getMainLooper());
        this.f2806_i = 0;
        this.f2807_j = 10;
        this.f2814_q = new Handler();
        this.f2815_r = new RunnableC2077_e();
        m1258_b();
    }

    public NiceVideoPlayer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2805_h = new Handler(Looper.getMainLooper());
        this.f2806_i = 0;
        this.f2807_j = 10;
        this.f2814_q = new Handler();
        this.f2815_r = new RunnableC2077_e();
        m1258_b();
    }

    /* JADX INFO: renamed from: _a */
    public static Object m1254_a(Callable callable, Object obj) {
        try {
            m1255_a();
            if (Looper.myLooper() == f2797_z.getLooper()) {
                return callable.call();
            }
            FutureTask futureTask = new FutureTask(callable);
            f2795_A.post(futureTask);
            return futureTask.get();
        } catch (Throwable unused) {
            return obj;
        }
    }

    /* JADX INFO: renamed from: _a */
    public static void m1255_a() {
        HandlerThread handlerThread = f2797_z;
        if (handlerThread == null || f2795_A == null || !handlerThread.isAlive()) {
            synchronized (f2796_y) {
                try {
                    HandlerThread handlerThread2 = f2797_z;
                    if (handlerThread2 == null || f2795_A == null || !handlerThread2.isAlive()) {
                        HandlerThread handlerThread3 = new HandlerThread("nice-video-media-worker");
                        f2797_z = handlerThread3;
                        handlerThread3.start();
                        f2795_A = new Handler(f2797_z.getLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: _a */
    public static void m1256_a(Runnable runnable) {
        m1255_a();
        if (Looper.myLooper() == f2797_z.getLooper()) {
            runnable.run();
        } else {
            f2795_A.post(runnable);
        }
    }

    /* JADX INFO: renamed from: _a */
    public final void m1257_a(int i) {
        this.f2805_h.post(new RunnableC2078_f(i));
    }

    /* JADX INFO: renamed from: _b */
    public final void m1258_b() {
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f2799_b = frameLayout;
        frameLayout.setBackgroundColor(0);
        addView(this.f2799_b, new FrameLayout.LayoutParams(-1, -1));
        m1255_a();
    }

    /* JADX INFO: renamed from: _c */
    public final void m1259_c() {
        RunnableC2077_e runnableC2077_e;
        Activity activityM730_b;
        int i = this.f2807_j;
        if (i == 11 && i == 11) {
            _h0.m731_c(getContext());
            Activity activityM730_b2 = _h0.m730_b(getContext());
            if (activityM730_b2 != null) {
                activityM730_b2.setRequestedOrientation(1);
                ((ViewGroup) activityM730_b2.findViewById(R.id.content)).removeView(this.f2799_b);
                addView(this.f2799_b, new FrameLayout.LayoutParams(-1, -1));
                this.f2807_j = 10;
                this.f2798_a.mo734_b();
            }
        }
        int i2 = this.f2807_j;
        if (i2 == 12 && i2 == 12 && (activityM730_b = _h0.m730_b(getContext())) != null) {
            ((ViewGroup) activityM730_b.findViewById(R.id.content)).removeView(this.f2799_b);
            addView(this.f2799_b, (FrameLayout.LayoutParams) new ViewGroup.LayoutParams(-1, -1));
            this.f2807_j = 10;
            this.f2798_a.mo734_b();
        }
        this.f2807_j = 10;
        AudioManager audioManager = this.f2803_f;
        if (audioManager != null) {
            audioManager.abandonAudioFocus(null);
            this.f2803_f = null;
        }
        MediaPlayer mediaPlayer = this.f2801_d;
        this.f2801_d = null;
        if (mediaPlayer != null) {
            m1256_a(new _hf(mediaPlayer));
        }
        Surface surface = this.f2802_e;
        this.f2802_e = null;
        if (surface != null) {
            m1256_a(new _h2(surface));
        }
        SurfaceTexture surfaceTexture = this.f2800_c;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            this.f2800_c = null;
        }
        this.f2806_i = 0;
        _h1 _h1Var = this.f2798_a;
        if (_h1Var != null) {
            _h1Var.mo735_c();
        }
        Handler handler = this.f2814_q;
        if (handler == null || (runnableC2077_e = this.f2815_r) == null) {
            return;
        }
        handler.removeCallbacks(runnableC2077_e);
    }

    /* JADX INFO: renamed from: _d */
    public final void m1260_d() {
        TextureView textureView;
        int i;
        int i2;
        hasWindowFocus();
        if (this.f2806_i == 0) {
            if (this.f2803_f == null) {
                this.f2803_f = (AudioManager) getContext().getSystemService("audio");
            }
            this.f2803_f.requestAudioFocus(null, 3, 1);
            m1254_a(new _ha(this), Boolean.FALSE);
            if (this.f2804_g == null) {
                TextureView textureView2 = new TextureView(getContext());
                this.f2804_g = textureView2;
                textureView2.setLayerType(1, null);
                this.f2804_g.setSurfaceTextureListener(this);
            }
            FrameLayout frameLayout = this.f2799_b;
            if (frameLayout == null || (textureView = this.f2804_g) == null) {
                return;
            }
            frameLayout.removeView(textureView);
            FrameLayout.LayoutParams layoutParams = this.f2821_x;
            if (layoutParams != null) {
                this.f2799_b.addView(this.f2804_g, 0, layoutParams);
                return;
            }
            Context context = getContext();
            int i3 = this.f2818_u;
            int i4 = this.f2819_v;
            int i5 = this.f2820_w;
            if (i4 <= 0 || i5 <= 0) {
                i = -1;
                i2 = -1;
            } else if (i3 == 1) {
                i = context.getResources().getDisplayMetrics().heightPixels;
                i2 = (int) (((double) i) * (((double) i4) / ((double) i5)));
            } else {
                i2 = context.getResources().getDisplayMetrics().widthPixels;
                i = (int) (((double) i2) * (((double) i5) / ((double) i4)));
            }
            int[] iArr = {i2, i};
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(iArr[0], iArr[1]);
            layoutParams2.gravity = 17;
            this.f2799_b.addView(this.f2804_g, 0, layoutParams2);
        }
    }

    public int getBufferPercentage() {
        return this.f2810_m;
    }

    @Override // p007cj.mobile._eo
    public long getCurrentPosition() {
        return ((Long) m1254_a(new CallableC2073_a(), 0L)).longValue();
    }

    @Override // p007cj.mobile._eo
    public long getDuration() {
        return ((Long) m1254_a(new CallableC2075_c(), 0L)).longValue();
    }

    public int getMaxVolume() {
        AudioManager audioManager = this.f2803_f;
        if (audioManager != null) {
            return audioManager.getStreamMaxVolume(3);
        }
        return 0;
    }

    @Override // p007cj.mobile._eo
    public int getVolume() {
        AudioManager audioManager = this.f2803_f;
        if (audioManager != null) {
            return audioManager.getStreamVolume(3);
        }
        return 0;
    }

    @Override // android.media.MediaPlayer.OnBufferingUpdateListener
    public final void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
        this.f2810_m = i;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        this.f2806_i = 7;
        m1257_a(7);
        this.f2799_b.setKeepScreenOn(false);
        MediaPlayer.OnCompletionListener onCompletionListener = this.f2812_o;
        if (onCompletionListener != null) {
            onCompletionListener.onCompletion(mediaPlayer);
        }
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        if (i == -38 || i == Integer.MIN_VALUE || i2 == -38 || i2 == Integer.MIN_VALUE) {
            return true;
        }
        this.f2806_i = -1;
        m1257_a(-1);
        this.f2814_q.removeCallbacks(this.f2815_r);
        if (this.f2813_p == null) {
            return true;
        }
        this.f2805_h.post(new RunnableC2076_d(mediaPlayer, i, i2));
        return true;
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public final boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
        int i3 = 3;
        if (i == 3) {
            this.f2806_i = 3;
        } else {
            if (701 != i) {
                if (i != 702) {
                    return true;
                }
                if (this.f2806_i == 5) {
                    this.f2806_i = 3;
                    m1257_a(3);
                }
                if (this.f2806_i != 6) {
                    return true;
                }
                this.f2806_i = 4;
                m1257_a(4);
                return true;
            }
            int i4 = this.f2806_i;
            if (i4 == 4 || i4 == 6) {
                this.f2806_i = 6;
            } else {
                this.f2806_i = 5;
            }
            i3 = this.f2806_i;
        }
        m1257_a(i3);
        return true;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        this.f2816_s = true;
        hasWindowFocus();
        this.f2814_q.removeCallbacks(this.f2815_r);
        MediaPlayer.OnPreparedListener onPreparedListener = this.f2811_n;
        if (onPreparedListener != null) {
            onPreparedListener.onPrepared(mediaPlayer);
        }
        if (this.f2817_t) {
            this.f2817_t = false;
            return;
        }
        this.f2806_i = 2;
        m1257_a(2);
        m1256_a(new RunnableC2079_g(mediaPlayer));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        SurfaceTexture surfaceTexture2 = this.f2800_c;
        if (surfaceTexture2 != null) {
            this.f2804_g.setSurfaceTexture(surfaceTexture2);
        } else {
            this.f2800_c = surfaceTexture;
            m1256_a(new _hc(this));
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

    public void setController(_h1 _h1Var) {
        this.f2799_b.removeView(this.f2798_a);
        this.f2798_a = _h1Var;
        _h1Var.mo735_c();
        this.f2798_a.setNiceVideoPlayer(this);
        this.f2799_b.addView(this.f2798_a, new FrameLayout.LayoutParams(-1, -1));
    }

    public void setMediaVolume(int i) {
        m1256_a(new RunnableC2074_b(i));
    }

    public void setOnCompletionListener(MediaPlayer.OnCompletionListener onCompletionListener) {
        this.f2812_o = onCompletionListener;
    }

    public void setOnErrorListener(InterfaceC2080_h interfaceC2080_h) {
        this.f2813_p = interfaceC2080_h;
    }

    public void setOnPreparedListener(MediaPlayer.OnPreparedListener onPreparedListener) {
        this.f2811_n = onPreparedListener;
    }

    public void setVideoLayoutParams(FrameLayout.LayoutParams layoutParams) {
        this.f2821_x = layoutParams;
        TextureView textureView = this.f2804_g;
        if (textureView != null) {
            textureView.setLayoutParams(layoutParams);
        }
    }

    public void setVolume(int i) {
        AudioManager audioManager = this.f2803_f;
        if (audioManager != null) {
            audioManager.setStreamVolume(3, i, 0);
        }
    }
}
