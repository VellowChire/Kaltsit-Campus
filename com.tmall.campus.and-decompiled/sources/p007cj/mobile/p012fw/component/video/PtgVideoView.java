package p007cj.mobile.p012fw.component.video;

import android.content.Context;
import android.media.MediaPlayer;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import p007cj.mobile.C1522_f;
import p007cj.mobile._ba;
import p007cj.mobile._d0;
import p007cj.mobile._eb;
import p007cj.mobile._ev;
import p007cj.mobile._ex;
import p007cj.mobile._i2;
import p007cj.mobile._i6;
import p007cj.mobile._it;
import p007cj.mobile._iu;
import p007cj.mobile._j5;
import p007cj.mobile._j6;
import p007cj.mobile._ku;
import p007cj.mobile._kv;
import p007cj.mobile._kw;
import p007cj.mobile._ky;
import p007cj.mobile._kz;
import p007cj.mobile._l1;
import p007cj.mobile._l2;
import p007cj.mobile._l3;
import p007cj.mobile._l5;
import p007cj.mobile._l6;
import p007cj.mobile._l7;
import p007cj.mobile._l9;
import p007cj.mobile.adsdk.lib.utils.C1976_d;
import p007cj.mobile.adsdk.lib.utils.TextUtil;
import p007cj.mobile.p012fw.component.base.AdvertRatioLayout;
import p007cj.mobile.p012fw.component.videoplayer.NiceVideoPlayer;
import p007cj.mobile.p012fw.component.videoplayer2.PtgCoreVideo;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public class PtgVideoView extends _ku {

    /* JADX INFO: renamed from: _v */
    public static final /* synthetic */ int f2771_v = 0;

    /* JADX INFO: renamed from: _b */
    public int f2772_b;

    /* JADX INFO: renamed from: _c */
    public int f2773_c;

    /* JADX INFO: renamed from: _d */
    public boolean f2774_d;

    /* JADX INFO: renamed from: _e */
    public boolean f2775_e;

    /* JADX INFO: renamed from: _f */
    public AdvertRatioLayout f2776_f;

    /* JADX INFO: renamed from: _g */
    public ImageView f2777_g;

    /* JADX INFO: renamed from: _h */
    public ImageView f2778_h;

    /* JADX INFO: renamed from: _i */
    public ImageView f2779_i;

    /* JADX INFO: renamed from: _j */
    public PtgCoreVideo f2780_j;

    /* JADX INFO: renamed from: _k */
    public final _l9 f2781_k;

    /* JADX INFO: renamed from: _l */
    public C1522_f f2782_l;

    /* JADX INFO: renamed from: _m */
    public final _ky f2783_m;

    /* JADX INFO: renamed from: _n */
    public boolean f2784_n;

    /* JADX INFO: renamed from: _o */
    public int f2785_o;

    /* JADX INFO: renamed from: _p */
    public int f2786_p;

    /* JADX INFO: renamed from: _q */
    public final AtomicBoolean f2787_q;

    /* JADX INFO: renamed from: _r */
    public _kz f2788_r;

    /* JADX INFO: renamed from: _s */
    public MediaPlayer.OnCompletionListener f2789_s;

    /* JADX INFO: renamed from: _t */
    public _i6 f2790_t;

    /* JADX INFO: renamed from: _u */
    public AdvertRatioLayout.InterfaceC2071_a f2791_u;

    /* JADX INFO: renamed from: cj.mobile.fw.component.video.PtgVideoView$_a */
    public class C2072_a implements _kw.InterfaceC1633_b {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ C1522_f f2792_a;

        /* JADX INFO: renamed from: _b */
        public final /* synthetic */ _kw.InterfaceC1633_b f2793_b;

        public C2072_a(C1522_f c1522_f, _kw.InterfaceC1633_b interfaceC1633_b) {
            this.f2792_a = c1522_f;
            this.f2793_b = interfaceC1633_b;
        }

        @Override // p007cj.mobile._kw.InterfaceC1633_b
        /* JADX INFO: renamed from: _a */
        public final void mo661_a(long j, long j2) {
            PtgVideoView ptgVideoView = PtgVideoView.this;
            C1522_f c1522_f = this.f2792_a;
            _ky _kyVar = ptgVideoView.f2783_m;
            if (_kyVar != null) {
                _kyVar.m869_a(c1522_f, j2);
            }
            _kw.InterfaceC1633_b interfaceC1633_b = this.f2793_b;
            if (interfaceC1633_b != null) {
                interfaceC1633_b.mo661_a(j, j2);
            }
        }
    }

    public PtgVideoView(Context context) {
        super(context);
        this.f2772_b = 0;
        this.f2773_c = 0;
        this.f2774_d = true;
        this.f2775_e = true;
        this.f2784_n = true;
        this.f2785_o = 51;
        this.f2786_p = 0;
        this.f2787_q = new AtomicBoolean();
        this.f2783_m = new _ky();
        this.f2781_k = new _l9(this);
    }

    public PtgVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2772_b = 0;
        this.f2773_c = 0;
        this.f2774_d = true;
        this.f2775_e = true;
        this.f2784_n = true;
        this.f2785_o = 51;
        this.f2786_p = 0;
        this.f2787_q = new AtomicBoolean();
        this.f2783_m = new _ky();
        this.f2781_k = new _l9(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSoundMute(boolean z) {
        PtgCoreVideo ptgCoreVideo = this.f2780_j;
        if (ptgCoreVideo != null) {
            this.f2784_n = z;
            ptgCoreVideo.setVolume(z ? 0 : 7);
            ImageView imageView = this.f2779_i;
            if (imageView == null || !this.f2775_e) {
                return;
            }
            imageView.setImageResource(z ? C1244R.drawable.fw_ic_player_mute : C1244R.drawable.fw_ic_player_unmute);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00e5  */
    /* JADX INFO: renamed from: _a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m1250_a(C1522_f c1522_f, float f, _kw.InterfaceC1633_b interfaceC1633_b) {
        String strM604_a;
        this.f2782_l = c1522_f;
        if (c1522_f == null) {
            return;
        }
        _ba _baVar = c1522_f.f875_G;
        if (_baVar != null) {
            this.f2772_b = _baVar.f350_a;
            this.f2773_c = _baVar.f351_b;
        } else {
            this.f2773_c = 0;
        }
        _l9 _l9Var = this.f2781_k;
        if (_l9Var != null) {
            _l9Var.f1760_i = this.f2772_b != 0;
        }
        View viewInflate = LayoutInflater.from(getContext()).inflate(C1244R.layout.fw_native_view_video, (ViewGroup) null);
        this.f2780_j = (PtgCoreVideo) viewInflate.findViewById(C1244R.id.myvideo);
        this.f2777_g = (ImageView) viewInflate.findViewById(C1244R.id.ptgImgCover);
        this.f2778_h = (ImageView) viewInflate.findViewById(C1244R.id.playButton);
        this.f2779_i = (ImageView) viewInflate.findViewById(C1244R.id.soundButton);
        AdvertRatioLayout advertRatioLayout = (AdvertRatioLayout) viewInflate.findViewById(C1244R.id.advertMaxLayout);
        this.f2776_f = advertRatioLayout;
        advertRatioLayout.setRatio(f);
        this.f2776_f.addOnLayoutChangeListener(new _l1(this));
        this.f2777_g.setVisibility(4);
        setSoundGravity(this.f2785_o);
        setSoundMarginTop(this.f2786_p);
        addView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
        this.f2778_h.setOnClickListener(new _l2(this));
        this.f2779_i.setOnClickListener(new _l3(this));
        setShowSoundButton(this.f2773_c == 1);
        setSoundMute(this.f2773_c == 0);
        C2072_a c2072_a = new C2072_a(c1522_f, interfaceC1633_b);
        C1522_f c1522_f2 = this.f2782_l;
        if (c1522_f2 == null) {
            return;
        }
        _kv _kvVarM649_m = c1522_f2.m649_m();
        String str = _kvVarM649_m != null ? _kvVarM649_m.f1716_a : "";
        Context context = getContext();
        if (str == null || str.length() == 0) {
            strM604_a = str;
        } else {
            try {
                _eb _ebVarM773_a = _i2.m773_a(context);
                if (_ebVarM773_a != null && (strM604_a = _ebVarM773_a.m604_a(str, true)) != null) {
                    if (strM604_a.length() == 0) {
                    }
                }
            } catch (Throwable unused) {
            }
        }
        _j6.C1600_a c1600_a = new _j6.C1600_a();
        c1600_a.f1461_a = strM604_a;
        c1600_a.f1462_b = str;
        c1600_a.f1463_c = true;
        _j6 _j6Var = new _j6(c1600_a);
        _j5 _j5Var = new _j5(getContext());
        _j5Var.setPlayerListener(new _l5(this, c2072_a));
        _j5Var.setInfo(_j6Var);
        this.f2780_j.setHeartVideoContent(_j5Var);
        this.f2780_j.setFrameListener(new _l6(this));
    }

    /* JADX INFO: renamed from: _a */
    public final void m1251_a(boolean z) {
        ImageView imageView = this.f2778_h;
        if (imageView != null) {
            int i = 8;
            if (this.f2774_d && z) {
                i = 0;
            }
            imageView.setVisibility(i);
        }
    }

    /* JADX INFO: renamed from: _b */
    public final void m1252_b() {
        _l9 _l9Var = this.f2781_k;
        if (_l9Var != null) {
            _l9Var.m875_c();
            ViewGroup viewGroup = this.f2781_k.f1753_b;
            if (viewGroup != null) {
                ConcurrentHashMap concurrentHashMap = _l9.f1751_p;
                synchronized (concurrentHashMap) {
                    concurrentHashMap.remove(Integer.valueOf(System.identityHashCode(viewGroup)));
                }
            }
        }
        PtgCoreVideo ptgCoreVideo = this.f2780_j;
        if (ptgCoreVideo != null) {
            PtgCoreVideo.m1263_a(new _iu(ptgCoreVideo));
            this.f2780_j.m1265_a(false);
            this.f2780_j = null;
        }
        try {
            ImageView imageView = this.f2777_g;
            if (imageView != null) {
                imageView.setImageDrawable(null);
            }
            this.f2791_u = null;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: _c */
    public final void m1253_c() {
        if (this.f2780_j == null || getWindowVisibility() != 0) {
            return;
        }
        if (this.f2780_j.getCurrStatus() != 4) {
            this.f2780_j.m1267_c();
            return;
        }
        PtgCoreVideo ptgCoreVideo = this.f2780_j;
        ptgCoreVideo.getClass();
        PtgCoreVideo.m1263_a(new _it(ptgCoreVideo));
    }

    public int getLastState() {
        _l9 _l9Var = this.f2781_k;
        if (_l9Var != null) {
            return _l9Var.f1765_n.get();
        }
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        _l9 _l9Var = this.f2781_k;
        if (_l9Var != null) {
            _l9Var.m874_b();
            PtgCoreVideo ptgCoreVideo = this.f2780_j;
            if (ptgCoreVideo != null) {
                ptgCoreVideo.setInScrollView(this.f2781_k.f1753_b != null);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        _l9 _l9Var = this.f2781_k;
        if (_l9Var != null) {
            _l9Var.m875_c();
        }
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        _l9 _l9Var = this.f2781_k;
        if (_l9Var != null) {
            _l9Var.m871_a();
        }
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        _l9 _l9Var = this.f2781_k;
        if (_l9Var != null) {
            _l9Var.f1757_f = z;
            PtgVideoView ptgVideoView = _l9Var.f1752_a;
            if (ptgVideoView != null) {
                if (!z) {
                    if (2 != ptgVideoView.getLastState()) {
                        ptgVideoView.setLastState(2);
                        ptgVideoView.m1248_a();
                        return;
                    }
                    return;
                }
                ViewGroup viewGroup = _l9Var.f1753_b;
                if (viewGroup != null) {
                    _l9Var.m872_a(viewGroup);
                } else if (_l9Var.f1754_c) {
                    _l9Var.m873_a(ptgVideoView);
                }
            }
        }
    }

    public void setLastState(int i) {
        _l9 _l9Var = this.f2781_k;
        if (_l9Var != null) {
            _l9Var.f1765_n.set(i);
        }
    }

    public void setOnCompletionListener(MediaPlayer.OnCompletionListener onCompletionListener) {
        this.f2789_s = onCompletionListener;
    }

    public void setOnErrorListener(NiceVideoPlayer.InterfaceC2080_h interfaceC2080_h) {
        PtgCoreVideo ptgCoreVideo = this.f2780_j;
        if (ptgCoreVideo != null) {
            ptgCoreVideo.setOnErrorListener(interfaceC2080_h);
        }
    }

    public void setShowPlayButton(boolean z) {
        this.f2774_d = z;
        m1251_a(z);
    }

    public void setShowSoundButton(boolean z) {
        ImageView imageView;
        this.f2775_e = z;
        if (z || (imageView = this.f2779_i) == null || imageView.getVisibility() != 0) {
            return;
        }
        this.f2779_i.setVisibility(8);
    }

    public void setSizeCallback(AdvertRatioLayout.InterfaceC2071_a interfaceC2071_a) {
        this.f2791_u = interfaceC2071_a;
    }

    public void setSoundGravity(int i) {
        this.f2785_o = i;
        ImageView imageView = this.f2779_i;
        if (imageView == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.gravity = i;
            this.f2779_i.setLayoutParams(layoutParams2);
        }
    }

    public void setSoundMarginTop(int i) {
        this.f2786_p = i;
        ImageView imageView = this.f2779_i;
        if (imageView == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.topMargin = i;
            this.f2779_i.setLayoutParams(layoutParams2);
        }
    }

    public void setVideoLayoutParams(FrameLayout.LayoutParams layoutParams) {
        PtgCoreVideo ptgCoreVideo = this.f2780_j;
        if (ptgCoreVideo != null) {
            ptgCoreVideo.setLayoutParams(layoutParams);
        }
    }

    public void setVideoRatio(float f) {
        AdvertRatioLayout advertRatioLayout = this.f2776_f;
        if (advertRatioLayout != null) {
            advertRatioLayout.setRatio(f);
        }
    }

    public void setVideoStateListener(_kz _kzVar) {
        this.f2788_r = _kzVar;
    }

    /* JADX INFO: renamed from: _a */
    public final void m1248_a() {
        PtgCoreVideo ptgCoreVideo = this.f2780_j;
        if (ptgCoreVideo != null) {
            PtgCoreVideo.m1263_a(new _iu(ptgCoreVideo));
        }
    }

    /* JADX INFO: renamed from: _a */
    public final void m1249_a(_d0 _d0Var) {
        String str;
        this.f1715_a = _d0Var;
        C1522_f c1522_f = this.f2782_l;
        if (c1522_f == null) {
            _d0Var.mo398_a(new Exception("广告信息异常"));
            return;
        }
        String strM650_n = c1522_f.m650_n();
        if (!TextUtils.isEmpty(strM650_n)) {
            _l7 _l7Var = new _l7(this);
            AtomicBoolean atomicBoolean = _ev.f853_a;
            if (TextUtil.isEmpty(strM650_n)) {
                return;
            }
            C1976_d.m1230_b(new _ex(strM650_n, _l7Var));
            return;
        }
        _kv _kvVarM649_m = this.f2782_l.m649_m();
        if (_kvVarM649_m != null) {
            str = _kvVarM649_m.f1716_a;
        } else {
            str = "";
        }
        _l7 _l7Var2 = new _l7(this);
        AtomicBoolean atomicBoolean2 = _ev.f853_a;
        if (TextUtil.isEmpty(str)) {
            return;
        }
        C1976_d.m1230_b(new _ex(str, _l7Var2));
    }
}
