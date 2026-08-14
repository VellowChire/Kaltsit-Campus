package com.byazt.opg;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.byazt.p361fa.InterfaceC7740g;
import com.byazt.p374fr.C7870a;
import com.byazt.p374fr.C7871vf;
import com.byazt.p427hz.C8194t;
import com.byazt.p427hz.C8196w;
import com.byazt.p427hz.InterfaceC8191a;
import com.byazt.p433if.C8300c;
import com.byazt.p433if.C8304g;
import com.byazt.p433if.InterfaceC8302dt;
import com.byazt.p433if.LottieAnimationView;
import com.byazt.p505ln.C8826qa;
import com.byazt.p605qh.C9579a;
import com.byazt.p605qh.C9580vf;
import com.byazt.p611qp.InterfaceC9639ju;
import com.byazt.p611qp.InterfaceC9641mj;
import com.byazt.p611qp.InterfaceC9642t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p716vd.InterfaceC10317a;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.opg.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_VIDEO_PROBESIZE, 16})
public class C9342vf implements InterfaceC9641mj {

    /* JADX INFO: renamed from: a */
    public final String f41385a;

    /* JADX INFO: renamed from: c */
    public boolean f41387c;

    /* JADX INFO: renamed from: cp */
    public boolean f41388cp;

    /* JADX INFO: renamed from: cz */
    public boolean f41389cz;

    /* JADX INFO: renamed from: dt */
    public final int f41390dt;

    /* JADX INFO: renamed from: e */
    public boolean f41391e;

    /* JADX INFO: renamed from: fo */
    public LottieAnimationView f41393fo;

    /* JADX INFO: renamed from: g */
    public String f41394g;

    /* JADX INFO: renamed from: gn */
    public long f41395gn;

    /* JADX INFO: renamed from: h */
    public final String f41396h;

    /* JADX INFO: renamed from: i */
    public final int f41397i;

    /* JADX INFO: renamed from: jq */
    public InterfaceC9641mj.vf f41398jq;

    /* JADX INFO: renamed from: lg */
    public final JSONObject f41401lg;

    /* JADX INFO: renamed from: mg */
    public int f41402mg;

    /* JADX INFO: renamed from: mj */
    public final Context f41403mj;

    /* JADX INFO: renamed from: ot */
    public boolean f41406ot;

    /* JADX INFO: renamed from: p */
    public boolean f41407p;

    /* JADX INFO: renamed from: po */
    public vf f41408po;

    /* JADX INFO: renamed from: pw */
    public boolean f41409pw;

    /* JADX INFO: renamed from: qa */
    public final InterfaceC9641mj f41410qa;

    /* JADX INFO: renamed from: r */
    public boolean f41411r;

    /* JADX INFO: renamed from: t */
    public final long f41413t;

    /* JADX INFO: renamed from: td */
    public boolean f41414td;

    /* JADX INFO: renamed from: w */
    public final InterfaceC10317a f41417w;

    /* JADX INFO: renamed from: ww */
    public boolean f41418ww;

    /* JADX INFO: renamed from: y */
    public final InterfaceC8191a f41420y;

    /* JADX INFO: renamed from: z */
    public Bitmap f41422z;

    /* JADX INFO: renamed from: vf */
    public final String f41416vf = "TTLottieFakeVideoPlayer";

    /* JADX INFO: renamed from: l */
    public final Map<String, Bitmap> f41400l = new HashMap();

    /* JADX INFO: renamed from: ju */
    public final Map<String, Integer> f41399ju = new HashMap();

    /* JADX INFO: renamed from: tn */
    public final Set<InterfaceC9641mj.vf> f41415tn = new HashSet();

    /* JADX INFO: renamed from: yz */
    public volatile int f41421yz = 200;

    /* JADX INFO: renamed from: n */
    public float f41405n = 1.0f;

    /* JADX INFO: renamed from: s */
    public int f41412s = 0;

    /* JADX INFO: renamed from: xj */
    public int f41419xj = 0;

    /* JADX INFO: renamed from: ab */
    public final Handler f41386ab = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: mp */
    public final Runnable f41404mp = new Runnable() { // from class: com.byazt.opg.vf.5
        @Override // java.lang.Runnable
        public void run() {
            Iterator it = C9342vf.this.f41415tn.iterator();
            while (it.hasNext()) {
                ((InterfaceC9641mj.vf) it.next()).onPlayPositionUpdate(C9342vf.this, r3.f41402mg, C9342vf.this.getVideoDuration());
            }
            C8826qa.m41136vf("TTLottieFakeVideoPlayer", "--==--play curr: " + C9342vf.this.f41402mg);
            if (C9342vf.this.f41402mg >= C9342vf.this.getVideoDuration()) {
                if (C9342vf.this.f41393fo != null) {
                    C9342vf.this.f41393fo.m37940w();
                }
                if (C9342vf.this.f41388cp && !C9342vf.this.f41391e && C9342vf.this.f41410qa != null && C9342vf.this.f41410qa.isPlaying()) {
                    C9342vf.this.f41410qa.pause();
                }
                C9342vf.this.f41406ot = false;
                C9342vf.this.f41407p = true;
                C9342vf.this.m44188w();
                Iterator it2 = C9342vf.this.f41415tn.iterator();
                while (it2.hasNext()) {
                    ((InterfaceC9641mj.vf) it2.next()).onCompletion(C9342vf.this);
                }
                return;
            }
            C9342vf.this.f41402mg += C9342vf.this.f41421yz;
            C9342vf.this.f41386ab.postDelayed(C9342vf.this.f41404mp, C9342vf.this.f41421yz);
        }
    };

    /* JADX INFO: renamed from: fj */
    public long f41392fj = SystemClock.elapsedRealtime();

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public SurfaceHolder getSurfaceHolder() {
        return null;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public SurfaceTexture getSurfaceTexture() {
        return null;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void setDisplay(SurfaceHolder surfaceHolder) {
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void setSurface(SurfaceTexture surfaceTexture) {
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void setSurfaceValid(boolean z) {
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ int m44156p(C9342vf c9342vf) {
        int i = c9342vf.f41419xj;
        c9342vf.f41419xj = i + 1;
        return i;
    }

    /* JADX INFO: renamed from: pw */
    public static /* synthetic */ int m44158pw(C9342vf c9342vf) {
        int i = c9342vf.f41412s;
        c9342vf.f41412s = i + 1;
        return i;
    }

    /* JADX INFO: renamed from: com.byazt.opg.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_VIDEO_PROBESIZE, 303})
    public class vf implements ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: a */
        public final ViewGroup f41452a;

        /* JADX INFO: renamed from: t */
        public int f41453t;

        private vf(ViewGroup viewGroup) {
            this.f41453t = 10;
            this.f41452a = viewGroup;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            int width = this.f41452a.getWidth();
            int height = this.f41452a.getHeight();
            this.f41452a.removeAllViews();
            int i = this.f41453t;
            this.f41453t = i - 1;
            if (i < 0) {
                this.f41452a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
            if (width <= 0 || height <= 0) {
                this.f41452a.addView(C9342vf.this.f41393fo);
            } else {
                this.f41452a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                float f = width;
                float f2 = height;
                float f3 = f / f2;
                float f4 = C9342vf.this.f41397i > 0 ? C9342vf.this.f41390dt / C9342vf.this.f41397i : f3;
                if (f4 <= 0.0f || f4 < f3) {
                    width = (int) (f2 * f4);
                } else {
                    height = (int) (f / f4);
                }
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(width, height);
                layoutParams.gravity = 17;
                this.f41452a.addView(C9342vf.this.f41393fo, layoutParams);
            }
            if (!C9342vf.this.f41387c || C9342vf.this.f41393fo.m37928i()) {
                return;
            }
            C9342vf.this.f41393fo.m37932vf();
        }
    }

    public C9342vf(InterfaceC10317a interfaceC10317a, C7871vf c7871vf, InterfaceC9641mj interfaceC9641mj, C8196w c8196w, InterfaceC8191a interfaceC8191a) {
        this.f41403mj = interfaceC10317a.getView().getContext();
        this.f41417w = interfaceC10317a;
        this.f41420y = interfaceC8191a;
        this.f41413t = c7871vf.m34724w();
        this.f41390dt = c7871vf.m34719dt();
        this.f41397i = c7871vf.m34720i();
        String strM34722t = c7871vf.m34722t();
        this.f41396h = strM34722t;
        String strM34723vf = c7871vf.m34723vf();
        this.f41385a = strM34723vf;
        String strM34718a = c7871vf.m34718a();
        this.f41401lg = c7871vf.m34721mj();
        m44182vf(strM34723vf);
        m44125a(strM34722t);
        this.f41410qa = interfaceC9641mj;
        m44184vf(strM34718a, c8196w);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m44173vf() {
        final ViewGroup viewGroup = (ViewGroup) this.f41417w.getView();
        viewGroup.removeAllViews();
        viewGroup.addView(this.f41393fo);
        this.f41408po = new vf(viewGroup);
        viewGroup.getViewTreeObserver().addOnGlobalLayoutListener(this.f41408po);
        viewGroup.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.byazt.opg.vf.1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                ViewGroup viewGroup2 = viewGroup;
                if (viewGroup2 == view) {
                    viewGroup2.getViewTreeObserver().removeOnGlobalLayoutListener(C9342vf.this.f41408po);
                    viewGroup.removeOnAttachStateChangeListener(this);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m44122a() {
        C9579a.m45926vf(new Runnable() { // from class: com.byazt.opg.vf.9
            @Override // java.lang.Runnable
            public void run() {
                if (C9342vf.this.f41422z == null || C9342vf.this.f41394g == null || !C9342vf.this.f41389cz || C9342vf.this.f41393fo != null) {
                    return;
                }
                C9342vf.this.f41393fo = new LottieAnimationView(C9342vf.this.f41403mj);
                C9342vf.this.f41393fo.setVideoStats(C9342vf.this.f41420y);
                C9342vf.this.f41393fo.setRepeatCount(-1);
                C9342vf.this.f41393fo.setSpeed(C9342vf.this.f41405n);
                C9342vf.this.f41393fo.setImageAssetDelegate(new InterfaceC8302dt() { // from class: com.byazt.opg.vf.9.1
                    @Override // com.byazt.p433if.InterfaceC8302dt
                    /* JADX INFO: renamed from: vf */
                    public Bitmap mo30619vf(C8304g c8304g) {
                        if (c8304g != null) {
                            String strM37956ju = c8304g.m37956ju();
                            if (!TextUtils.isEmpty(strM37956ju)) {
                                if (strM37956ju.startsWith("${") && strM37956ju.endsWith(C3781i.f5608d)) {
                                    strM37956ju = C9580vf.m45927vf(strM37956ju, C9342vf.this.f41401lg);
                                    if (TextUtils.isEmpty(strM37956ju)) {
                                        return null;
                                    }
                                    if (!strM37956ju.startsWith("http") || TextUtils.equals(strM37956ju, C9342vf.this.f41396h)) {
                                        Bitmap bitmap = C9342vf.this.f41422z;
                                        if (bitmap != null && (bitmap.getWidth() != c8304g.m37962vf() || bitmap.getHeight() != c8304g.m37950a())) {
                                            C9342vf.this.f41422z = Bitmap.createScaledBitmap(bitmap, c8304g.m37962vf(), c8304g.m37950a(), false);
                                        }
                                        return C9342vf.this.f41422z;
                                    }
                                }
                                Bitmap bitmap2 = (Bitmap) C9342vf.this.f41400l.get(strM37956ju);
                                if (bitmap2 != null) {
                                    return bitmap2;
                                }
                                C9342vf.this.m44183vf(strM37956ju, c8304g.m37962vf(), c8304g.m37950a());
                            }
                        }
                        return null;
                    }
                });
                C9342vf.this.f41393fo.setTextDelegate(new C8300c(C9342vf.this.f41393fo) { // from class: com.byazt.opg.vf.9.2
                    @Override // com.byazt.p433if.C8300c
                    /* JADX INFO: renamed from: vf */
                    public String mo30647vf(String str) {
                        return C9580vf.m45927vf(str, C9342vf.this.f41401lg != null ? C9342vf.this.f41401lg : null);
                    }
                });
                C9342vf.this.f41393fo.m37937vf(C9342vf.this.f41394g, C9342vf.this.f41385a);
                C9342vf.this.m44173vf();
                C9342vf.this.f41388cp = true;
                C8826qa.m41136vf("TTLottieFakeVideoPlayer", "--==--onPrepared");
                C9342vf.this.f41392fj = SystemClock.elapsedRealtime() - C9342vf.this.f41392fj;
                for (InterfaceC9641mj.vf vfVar : C9342vf.this.f41415tn) {
                    vfVar.onPrepared(C9342vf.this);
                    C9342vf c9342vf = C9342vf.this;
                    vfVar.onVideoSizeChanged(c9342vf, c9342vf.f41390dt, C9342vf.this.f41397i);
                }
                if (C9342vf.this.f41387c) {
                    C9342vf.this.f41410qa.setQuietPlay(C9342vf.this.f41411r);
                    C9342vf.this.f41410qa.setLoop(true);
                    if (C9342vf.this.f41395gn > 0) {
                        C9342vf c9342vf2 = C9342vf.this;
                        c9342vf2.m44175vf(c9342vf2.f41395gn);
                    } else {
                        C9342vf.this.play();
                    }
                }
                for (InterfaceC9641mj.vf vfVar2 : C9342vf.this.f41415tn) {
                    C9342vf c9342vf3 = C9342vf.this;
                    vfVar2.onRenderStart(c9342vf3, c9342vf3.f41392fj);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m44182vf(final String str) {
        if (TextUtils.isEmpty(str)) {
            m44177vf(new C8194t(60008, 10000, "lottieJsonUrl为空"));
        } else {
            C9579a.m45925t(new Runnable() { // from class: com.byazt.opg.vf.10
                @Override // java.lang.Runnable
                public void run() {
                    String strM34705vf = C7870a.m34700vf().m34705vf(str);
                    if (!TextUtils.isEmpty(strM34705vf)) {
                        C9342vf.this.f41394g = strM34705vf;
                        C9342vf.this.m44122a();
                    } else {
                        C7870a.m34700vf().m34708vf(str, new C7870a.vf<String>() { // from class: com.byazt.opg.vf.10.1
                            @Override // com.byazt.p374fr.C7870a.vf
                            /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                            public void mo34710vf(String str2) {
                                C8826qa.m41136vf("TTLottieFakeVideoPlayer", "--==-- lottie jsonStr ok");
                                C9342vf.this.f41394g = str2;
                                C9342vf.this.m44122a();
                            }

                            @Override // com.byazt.p374fr.C7870a.vf
                            /* JADX INFO: renamed from: vf */
                            public void mo34709vf(int i, String str2) {
                                C8826qa.m41136vf("TTLottieFakeVideoPlayer", "--==-- lottie jsonStr load fail: " + i + ", " + str2);
                                if (i == 10006) {
                                    C9342vf.this.m44177vf(new C8194t(60008, i, str2));
                                    return;
                                }
                                C9342vf.m44156p(C9342vf.this);
                                if (C9342vf.this.f41419xj <= 3) {
                                    AnonymousClass10 anonymousClass10 = AnonymousClass10.this;
                                    C9342vf.this.m44182vf(str);
                                } else {
                                    C9342vf.this.m44177vf(new C8194t(60008, i, str2));
                                }
                            }
                        });
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m44125a(final String str) {
        if (TextUtils.isEmpty(str)) {
            m44177vf(new C8194t(60008, 10002, "广告主图url为空"));
        } else {
            C7870a.m34700vf().m34703a(str, new C7870a.vf<Bitmap>() { // from class: com.byazt.opg.vf.11
                @Override // com.byazt.p374fr.C7870a.vf
                /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo34710vf(Bitmap bitmap) {
                    C9342vf.this.f41422z = bitmap;
                    C9342vf.this.m44122a();
                }

                @Override // com.byazt.p374fr.C7870a.vf
                /* JADX INFO: renamed from: vf */
                public void mo34709vf(int i, String str2) {
                    C9342vf.m44158pw(C9342vf.this);
                    if (C9342vf.this.f41412s <= 3) {
                        C9342vf.this.m44125a(str);
                    } else {
                        C9342vf.this.m44177vf(new C8194t(60008, 10003, "广告主图url加载失败"));
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m44183vf(final String str, final int i, final int i2) {
        Integer num = this.f41399ju.get(str);
        if (num == null || num.intValue() != 1) {
            this.f41399ju.put(str, 1);
            this.f41393fo.m37936vf(str, new InterfaceC7740g() { // from class: com.byazt.opg.vf.12
                @Override // com.byazt.p361fa.InterfaceC7740g
                /* JADX INFO: renamed from: vf */
                public void mo30621vf(Bitmap bitmap) {
                    C9342vf.this.m44176vf(bitmap, str, i, i2);
                }

                @Override // com.byazt.p361fa.InterfaceC7740g
                /* JADX INFO: renamed from: vf */
                public void mo30620vf() {
                    C7870a.m34700vf().m34707vf(C9342vf.this.f41403mj, str, new C7870a.vf<Bitmap>() { // from class: com.byazt.opg.vf.12.1
                        @Override // com.byazt.p374fr.C7870a.vf
                        /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                        public void mo34710vf(Bitmap bitmap) {
                            AnonymousClass12 anonymousClass12 = AnonymousClass12.this;
                            C9342vf.this.m44176vf(bitmap, str, i, i2);
                        }

                        @Override // com.byazt.p374fr.C7870a.vf
                        /* JADX INFO: renamed from: vf */
                        public void mo34709vf(int i3, String str2) {
                            C9342vf.this.f41399ju.put(str, 2);
                        }
                    });
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m44176vf(Bitmap bitmap, String str, int i, int i2) {
        if (bitmap != null) {
            if (bitmap.getWidth() != i || bitmap.getHeight() != i2) {
                bitmap = Bitmap.createScaledBitmap(bitmap, i, i2, false);
            }
            this.f41400l.put(str, bitmap);
            C9579a.m45926vf(new Runnable() { // from class: com.byazt.opg.vf.13
                @Override // java.lang.Runnable
                public void run() {
                    if (C9342vf.this.f41393fo != null) {
                        C9342vf.this.f41393fo.invalidate();
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m44177vf(final C8194t c8194t) {
        C9579a.m45924a(new Runnable() { // from class: com.byazt.opg.vf.14
            @Override // java.lang.Runnable
            public void run() {
                if (!C9342vf.this.f41418ww) {
                    C8826qa.m41136vf("TTLottieFakeVideoPlayer", "--==--play err, code: " + c8194t.getCode() + ", extra: " + c8194t.getExtraCode() + ", msg: " + c8194t.getMsg());
                    Iterator it = C9342vf.this.f41415tn.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC9641mj.vf) it.next()).onError(C9342vf.this, c8194t);
                    }
                }
                C9342vf.this.f41418ww = true;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public void m44163t() {
        C9579a.m45924a(new Runnable() { // from class: com.byazt.opg.vf.15
            @Override // java.lang.Runnable
            public void run() {
                if (!C9342vf.this.f41414td) {
                    C8826qa.m41136vf("TTLottieFakeVideoPlayer", "--==--audio buffering start");
                    if (C9342vf.this.isPlaying()) {
                        C9342vf.this.m44192y();
                    }
                    Iterator it = C9342vf.this.f41415tn.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC9641mj.vf) it.next()).onBufferStart(C9342vf.this, -1, -1, -1);
                    }
                }
                C9342vf.this.f41414td = true;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m44174vf(final int i) {
        C9579a.m45924a(new Runnable() { // from class: com.byazt.opg.vf.16
            @Override // java.lang.Runnable
            public void run() {
                Iterator it = C9342vf.this.f41415tn.iterator();
                while (it.hasNext()) {
                    ((InterfaceC9641mj.vf) it.next()).onBufferingUpdate(C9342vf.this, i);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dt */
    public void m44131dt() {
        C9579a.m45924a(new Runnable() { // from class: com.byazt.opg.vf.2
            @Override // java.lang.Runnable
            public void run() {
                C8826qa.m41136vf("TTLottieFakeVideoPlayer", "--==--audio buffering end");
                C9342vf.this.f41414td = false;
                if (C9342vf.this.isPaused()) {
                    C9342vf.this.m44152mj();
                }
                Iterator it = C9342vf.this.f41415tn.iterator();
                while (it.hasNext()) {
                    ((InterfaceC9641mj.vf) it.next()).onBufferEnd(C9342vf.this, -1);
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    private void m44185vf(final boolean z) {
        C9579a.m45924a(new Runnable() { // from class: com.byazt.opg.vf.3
            @Override // java.lang.Runnable
            public void run() {
                C8826qa.m41136vf("TTLottieFakeVideoPlayer", "--==--seek completed");
                Iterator it = C9342vf.this.f41415tn.iterator();
                while (it.hasNext()) {
                    ((InterfaceC9641mj.vf) it.next()).onSeekCompletion(C9342vf.this, z);
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    private void m44184vf(String str, C8196w c8196w) {
        if (TextUtils.isEmpty(str)) {
            m44177vf(new C8194t(60008, 10004, "lottie音频url为空"));
            return;
        }
        InterfaceC9641mj.vf vfVar = new InterfaceC9641mj.vf() { // from class: com.byazt.opg.vf.4
            @Override // com.byazt.p611qp.InterfaceC9641mj.vf
            public void onCompletion(InterfaceC9641mj interfaceC9641mj) {
            }

            @Override // com.byazt.p611qp.InterfaceC9641mj.vf
            public void onMonitorLog(InterfaceC9641mj interfaceC9641mj, JSONObject jSONObject, String str2) {
            }

            @Override // com.byazt.p611qp.InterfaceC9641mj.vf
            public void onPause(InterfaceC9641mj interfaceC9641mj) {
            }

            @Override // com.byazt.p611qp.InterfaceC9641mj.vf
            public void onPlayPositionUpdate(InterfaceC9641mj interfaceC9641mj, long j, long j2) {
            }

            @Override // com.byazt.p611qp.InterfaceC9641mj.vf
            public void onRelease(InterfaceC9641mj interfaceC9641mj) {
            }

            @Override // com.byazt.p611qp.InterfaceC9641mj.vf
            public void onRenderStart(InterfaceC9641mj interfaceC9641mj, long j) {
            }

            @Override // com.byazt.p611qp.InterfaceC9641mj.vf
            public void onResume(InterfaceC9641mj interfaceC9641mj) {
            }

            @Override // com.byazt.p611qp.InterfaceC9641mj.vf
            public void onSeekCompletion(InterfaceC9641mj interfaceC9641mj, boolean z) {
            }

            @Override // com.byazt.p611qp.InterfaceC9641mj.vf
            public void onVideoSizeChanged(InterfaceC9641mj interfaceC9641mj, int i, int i2) {
            }

            @Override // com.byazt.p611qp.InterfaceC9641mj.vf
            public void onPrepared(InterfaceC9641mj interfaceC9641mj) {
                C9342vf.this.f41389cz = true;
                C9342vf.this.m44122a();
            }

            @Override // com.byazt.p611qp.InterfaceC9641mj.vf
            public void onError(InterfaceC9641mj interfaceC9641mj, InterfaceC9642t interfaceC9642t) {
                int code;
                String msg;
                int extraCode;
                if (interfaceC9642t == null) {
                    code = -1;
                    msg = "";
                    extraCode = -1;
                } else {
                    code = interfaceC9642t.getCode();
                    extraCode = interfaceC9642t.getExtraCode();
                    msg = interfaceC9642t.getMsg();
                }
                C9342vf.this.m44177vf(new C8194t(code, extraCode, "lottie音频播放失败:".concat(String.valueOf(msg))));
            }

            @Override // com.byazt.p611qp.InterfaceC9641mj.vf
            public void onBufferStart(InterfaceC9641mj interfaceC9641mj, int i, int i2, int i3) {
                C9342vf.this.m44163t();
            }

            @Override // com.byazt.p611qp.InterfaceC9641mj.vf
            public void onBufferEnd(InterfaceC9641mj interfaceC9641mj, int i) {
                C9342vf.this.m44131dt();
            }

            @Override // com.byazt.p611qp.InterfaceC9641mj.vf
            public void onBufferingUpdate(InterfaceC9641mj interfaceC9641mj, int i) {
                C9342vf.this.m44174vf(i);
            }

            @Override // com.byazt.p611qp.InterfaceC9641mj.vf
            public void onStart(InterfaceC9641mj interfaceC9641mj) {
                for (InterfaceC9641mj.vf vfVar2 : C9342vf.this.f41415tn) {
                    if (vfVar2 != null) {
                        vfVar2.onStart(C9342vf.this);
                    }
                }
            }
        };
        this.f41398jq = vfVar;
        this.f41410qa.addIVideoPlayerCallback(vfVar);
        this.f41410qa.setDataSource(c8196w);
    }

    /* JADX INFO: renamed from: i */
    private void m44142i() {
        this.f41386ab.removeCallbacksAndMessages(null);
        this.f41386ab.post(this.f41404mp);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public void m44188w() {
        this.f41386ab.removeCallbacksAndMessages(null);
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void setDataSource(InterfaceC9639ju interfaceC9639ju) {
        C8826qa.m41136vf("TTLottieFakeVideoPlayer", "--==--setDataSource: ".concat(String.valueOf(interfaceC9639ju)));
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void setQuietPlay(boolean z) {
        C8826qa.m41136vf("TTLottieFakeVideoPlayer", "--==--setQuietPlay: ".concat(String.valueOf(z)));
        this.f41411r = z;
        InterfaceC9641mj interfaceC9641mj = this.f41410qa;
        if (interfaceC9641mj != null) {
            interfaceC9641mj.setQuietPlay(z);
        }
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void seekTo(long j) {
        C8826qa.m41136vf("TTLottieFakeVideoPlayer", "--==--seekTo: ".concat(String.valueOf(j)));
        this.f41402mg = (int) j;
        LottieAnimationView lottieAnimationView = this.f41393fo;
        if (lottieAnimationView != null) {
            long duration = lottieAnimationView.getDuration();
            if (duration <= 0) {
                duration = getVideoDuration();
            }
            if (duration > 0) {
                this.f41393fo.setProgress((j % duration) / duration);
            }
        }
        InterfaceC9641mj interfaceC9641mj = this.f41410qa;
        if (interfaceC9641mj != null && interfaceC9641mj.getVideoDuration() > 0) {
            this.f41410qa.seekTo((int) (j % this.f41410qa.getVideoDuration()));
        }
        m44185vf(true);
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void setSeekMode(int i) {
        C8826qa.m41136vf("TTLottieFakeVideoPlayer", "--==--setSeekMode: ".concat(String.valueOf(i)));
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void start(boolean z, long j, boolean z2) {
        C8826qa.m41136vf("TTLottieFakeVideoPlayer", "--==--start: " + z + ", " + j + ", " + z2);
        this.f41411r = z2;
        this.f41387c = true;
        this.f41395gn = j;
        this.f41410qa.start(z, j, z2);
        if (this.f41388cp) {
            this.f41410qa.setQuietPlay(z2);
            this.f41410qa.setLoop(true);
            if (j > 0) {
                m44175vf(j);
            } else {
                play();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m44175vf(long j) {
        LottieAnimationView lottieAnimationView = this.f41393fo;
        if (lottieAnimationView != null) {
            lottieAnimationView.m37932vf();
        }
        seekTo(j);
        InterfaceC9641mj interfaceC9641mj = this.f41410qa;
        if (interfaceC9641mj != null) {
            interfaceC9641mj.play();
        }
        this.f41406ot = true;
        m44142i();
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void restart() {
        C8826qa.m41136vf("TTLottieFakeVideoPlayer", "--==--reStart");
        m44188w();
        this.f41402mg = 0;
        this.f41388cp = true;
        this.f41407p = false;
        this.f41391e = false;
        LottieAnimationView lottieAnimationView = this.f41393fo;
        if (lottieAnimationView != null) {
            lottieAnimationView.m37940w();
            this.f41393fo.setProgress(0.0f);
        }
        play();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: mj */
    public void m44152mj() {
        InterfaceC9641mj interfaceC9641mj;
        C8826qa.m41136vf("TTLottieFakeVideoPlayer", "--==--play");
        LottieAnimationView lottieAnimationView = this.f41393fo;
        if (lottieAnimationView != null && this.f41388cp && !lottieAnimationView.m37928i()) {
            C8826qa.m41136vf("TTLottieFakeVideoPlayer", "--==--play --- enter");
            if (this.f41402mg > 0) {
                this.f41393fo.m37923a();
            } else {
                this.f41393fo.m37932vf();
            }
        }
        if (this.f41388cp && !this.f41391e && (interfaceC9641mj = this.f41410qa) != null && !interfaceC9641mj.isPlaying()) {
            C8826qa.m41136vf("TTLottieFakeVideoPlayer", "--==--audio play --- enter");
            if (this.f41402mg > 0) {
                this.f41410qa.play();
            } else {
                this.f41410qa.seekTo(0L);
                this.f41410qa.play();
            }
        }
        this.f41406ot = true;
        m44142i();
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void play() {
        m44152mj();
        if (this.f41402mg > 0) {
            C9579a.m45924a(new Runnable() { // from class: com.byazt.opg.vf.6
                @Override // java.lang.Runnable
                public void run() {
                    Iterator it = C9342vf.this.f41415tn.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC9641mj.vf) it.next()).onResume(C9342vf.this);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public void m44192y() {
        InterfaceC9641mj interfaceC9641mj;
        C8826qa.m41136vf("TTLottieFakeVideoPlayer", "--==--pause");
        LottieAnimationView lottieAnimationView = this.f41393fo;
        if (lottieAnimationView != null && this.f41388cp && lottieAnimationView.m37928i()) {
            C8826qa.m41136vf("TTLottieFakeVideoPlayer", "--==--pause --- enter");
            this.f41393fo.m37929mj();
        }
        if (this.f41388cp && !this.f41391e && (interfaceC9641mj = this.f41410qa) != null && interfaceC9641mj.isPlaying()) {
            C8826qa.m41136vf("TTLottieFakeVideoPlayer", "--==--audio pause --- enter");
            this.f41410qa.pause();
        }
        this.f41406ot = false;
        m44188w();
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void pause() {
        m44192y();
        C9579a.m45924a(new Runnable() { // from class: com.byazt.opg.vf.7
            @Override // java.lang.Runnable
            public void run() {
                Iterator it = C9342vf.this.f41415tn.iterator();
                while (it.hasNext()) {
                    ((InterfaceC9641mj.vf) it.next()).onPause(C9342vf.this);
                }
            }
        });
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void stop() {
        InterfaceC9641mj interfaceC9641mj;
        C8826qa.m41136vf("TTLottieFakeVideoPlayer", "--==--stop");
        LottieAnimationView lottieAnimationView = this.f41393fo;
        if (lottieAnimationView != null) {
            lottieAnimationView.m37940w();
            this.f41387c = false;
        }
        if (this.f41388cp && !this.f41391e && (interfaceC9641mj = this.f41410qa) != null && interfaceC9641mj.isPlaying()) {
            this.f41410qa.pause();
        }
        m44188w();
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void reset() {
        InterfaceC9641mj interfaceC9641mj;
        C8826qa.m41136vf("TTLottieFakeVideoPlayer", "--==--reset");
        this.f41402mg = 0;
        m44188w();
        LottieAnimationView lottieAnimationView = this.f41393fo;
        if (lottieAnimationView != null) {
            lottieAnimationView.m37940w();
            this.f41393fo.setProgress(0.0f);
        }
        if (!this.f41388cp || this.f41391e || (interfaceC9641mj = this.f41410qa) == null) {
            return;
        }
        if (interfaceC9641mj.isPlaying()) {
            this.f41410qa.pause();
        }
        this.f41410qa.seekTo(0L);
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void release() {
        C8826qa.m41136vf("TTLottieFakeVideoPlayer", "--==--release");
        this.f41391e = true;
        m44188w();
        this.f41400l.clear();
        this.f41422z = null;
        InterfaceC9641mj interfaceC9641mj = this.f41410qa;
        if (interfaceC9641mj != null) {
            if (this.f41388cp) {
                interfaceC9641mj.stop();
            }
            this.f41410qa.release();
        }
        C9579a.m45924a(new Runnable() { // from class: com.byazt.opg.vf.8
            @Override // java.lang.Runnable
            public void run() {
                ViewGroup viewGroup = (ViewGroup) C9342vf.this.f41417w.getView();
                if (viewGroup != null) {
                    viewGroup.getViewTreeObserver().removeOnGlobalLayoutListener(C9342vf.this.f41408po);
                }
                Iterator it = C9342vf.this.f41415tn.iterator();
                while (it.hasNext()) {
                    ((InterfaceC9641mj.vf) it.next()).onRelease(C9342vf.this);
                }
            }
        });
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public boolean isFirstFrameSuccess() {
        C8826qa.m41136vf("TTLottieFakeVideoPlayer", "--==--isFirstFrameSuccess: " + this.f41388cp);
        return this.f41388cp;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public boolean isCompleted() {
        C8826qa.m41136vf("TTLottieFakeVideoPlayer", "--==--isCompleted: " + this.f41407p);
        return this.f41407p;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public boolean isPrepared() {
        C8826qa.m41136vf("TTLottieFakeVideoPlayer", "--==--isPrepared: " + this.f41388cp);
        return this.f41388cp;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public boolean isStarted() {
        C8826qa.m41136vf("TTLottieFakeVideoPlayer", "--==--isStarted: " + this.f41387c);
        return this.f41387c;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public boolean isPlaying() {
        C8826qa.m41136vf("TTLottieFakeVideoPlayer", "--==--isPlaying: " + this.f41406ot);
        return this.f41406ot;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public boolean isPaused() {
        boolean z = (this.f41406ot || this.f41407p || this.f41391e || !this.f41388cp) ? false : true;
        C8826qa.m41136vf("TTLottieFakeVideoPlayer", "--==--isPaused: ".concat(String.valueOf(z)));
        return z;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public boolean isReleased() {
        C8826qa.m41136vf("TTLottieFakeVideoPlayer", "--==--isReleased: " + this.f41391e);
        return this.f41391e;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public int getVideoWidth() {
        C8826qa.m41136vf("TTLottieFakeVideoPlayer", "--==--getVideoWidth: " + this.f41390dt);
        return this.f41390dt;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public int getVideoHeight() {
        C8826qa.m41136vf("TTLottieFakeVideoPlayer", "--==--getVideoHeight: " + this.f41397i);
        return this.f41397i;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public long getTotalBufferTime() {
        if (this.f41388cp) {
            C8826qa.m41136vf("TTLottieFakeVideoPlayer", "--==--getTotalBufferTime: " + this.f41392fj);
            return this.f41392fj;
        }
        C8826qa.m41136vf("TTLottieFakeVideoPlayer", "--==--is not prepared, getTotalBufferTime: 0");
        return 0L;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public int getBufferCount() {
        C8826qa.m41136vf("TTLottieFakeVideoPlayer", "--==--getBufferCount: 1");
        return 1;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public long getVideoDuration() {
        return this.f41413t;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public long getCurrentPosition() {
        C8826qa.m41136vf("TTLottieFakeVideoPlayer", "--==--getCurrentPosition: " + this.f41402mg);
        return this.f41402mg;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void setLoop(boolean z) {
        C8826qa.m41136vf("TTLottieFakeVideoPlayer", "--==--setLoop:".concat(String.valueOf(z)));
        this.f41409pw = z;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public boolean isLooping() {
        return this.f41409pw;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void addIVideoPlayerCallback(InterfaceC9641mj.vf vfVar) {
        this.f41415tn.add(vfVar);
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void removeIVideoPlayerCallback(InterfaceC9641mj.vf vfVar) {
        this.f41415tn.remove(vfVar);
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void setUpdateProgressInterval(int i) {
        this.f41421yz = i;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public int getUpdateProgressInterval() {
        return this.f41421yz;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void setPlaySpeedRatio(float f) {
        this.f41405n = f;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public String getCodec() {
        return "";
    }
}
