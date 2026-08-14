package p007cj.mobile;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import p007cj.mobile._bu;
import p007cj.mobile.adsdk.lib.core.model.AdErrorImpl;
import p007cj.mobile.adsdk.lib.interf.PtgAppDownloadListener;
import p007cj.mobile.adsdk.lib.interf.PtgSplashAd;
import p007cj.mobile.adsdk.lib.interf.PtgVideoAdListener;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.provider.PtgAdNative;
import p007cj.mobile.adsdk.lib.tracking.ActionTrackManager;
import p007cj.mobile.adsdk.lib.utils.C1973_a;
import p007cj.mobile.adsdk.lib.utils.TextUtil;
import p007cj.mobile.p012fw.component.widgets.PtgLogoView;
import p007cj.mobile.p012fw.widget.PtgRoundLinearLayout;
import p007cj.mobile.p012fw.widget.web.AdTemplateWebView;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public final class _np extends RelativeLayout implements _hl<C1617_k> {

    /* JADX INFO: renamed from: _a */
    public long f2128_a;

    /* JADX INFO: renamed from: _b */
    public long f2129_b;

    /* JADX INFO: renamed from: _c */
    public _an f2130_c;

    /* JADX INFO: renamed from: _d */
    public PtgLogoView f2131_d;

    /* JADX INFO: renamed from: _e */
    public TextView f2132_e;

    /* JADX INFO: renamed from: _f */
    public FrameLayout f2133_f;

    /* JADX INFO: renamed from: _g */
    public PtgRoundLinearLayout f2134_g;

    /* JADX INFO: renamed from: _h */
    public PtgAdNative.SplashAdListener f2135_h;

    /* JADX INFO: renamed from: _i */
    public PtgSplashAd.AdInteractionListener f2136_i;

    /* JADX INFO: renamed from: _j */
    public PtgVideoAdListener f2137_j;

    /* JADX INFO: renamed from: _k */
    public PtgAppDownloadListener f2138_k;

    /* JADX INFO: renamed from: _l */
    public String f2139_l;

    /* JADX INFO: renamed from: _m */
    public C1522_f f2140_m;

    /* JADX INFO: renamed from: _n */
    public AdSlot f2141_n;

    /* JADX INFO: renamed from: _o */
    public AtomicBoolean f2142_o;

    /* JADX INFO: renamed from: _p */
    public boolean f2143_p;

    /* JADX INFO: renamed from: _q */
    public boolean f2144_q;

    /* JADX INFO: renamed from: _r */
    public volatile boolean f2145_r;

    /* JADX INFO: renamed from: _s */
    public volatile boolean f2146_s;

    /* JADX INFO: renamed from: _t */
    public volatile boolean f2147_t;

    /* JADX INFO: renamed from: _u */
    public _bu f2148_u;

    /* JADX INFO: renamed from: _v */
    public final C1679_b f2149_v;

    /* JADX INFO: renamed from: _w */
    public final C1680_c f2150_w;

    /* JADX INFO: renamed from: _x */
    public final C1681_d f2151_x;

    /* JADX INFO: renamed from: cj.mobile._np$_a */
    public class ViewOnClickListenerC1678_a implements View.OnClickListener {
        public ViewOnClickListenerC1678_a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (C1973_a.m1224_f()) {
                return;
            }
            _np _npVar = _np.this;
            ActionTrackManager.m1198_a().m1200_a(_hr.m757_a(_np.this.f2140_m), (_npVar.f2128_a - _npVar.f2129_b) / 1000);
            PtgSplashAd.AdInteractionListener adInteractionListener = _np.this.f2136_i;
            if (adInteractionListener != null) {
                adInteractionListener.onAdSkip();
            }
            PtgSplashAd.AdInteractionListener adInteractionListener2 = _np.this.f2136_i;
            if (adInteractionListener2 != null) {
                adInteractionListener2.onDismiss(1);
            }
            _np.this.m1004_a();
        }
    }

    /* JADX INFO: renamed from: cj.mobile._np$_c */
    public class C1680_c implements PtgVideoAdListener {
        public C1680_c() {
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgVideoAdListener
        public final void onVideoComplete() {
            PtgVideoAdListener ptgVideoAdListener = _np.this.f2137_j;
            if (ptgVideoAdListener != null) {
                ptgVideoAdListener.onVideoComplete();
            }
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgVideoAdListener
        public final void onVideoError(int i, String str) {
            PtgVideoAdListener ptgVideoAdListener = _np.this.f2137_j;
            if (ptgVideoAdListener != null) {
                ptgVideoAdListener.onVideoError(i, str);
            }
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgVideoAdListener
        public final void onVideoPause() {
            PtgVideoAdListener ptgVideoAdListener = _np.this.f2137_j;
            if (ptgVideoAdListener != null) {
                ptgVideoAdListener.onVideoPause();
            }
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgVideoAdListener
        public final void onVideoProgressUpdate(long j, long j2) {
            PtgVideoAdListener ptgVideoAdListener = _np.this.f2137_j;
            if (ptgVideoAdListener != null) {
                ptgVideoAdListener.onVideoProgressUpdate(j, j2);
            }
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgVideoAdListener
        public final void onVideoResume() {
            PtgVideoAdListener ptgVideoAdListener = _np.this.f2137_j;
            if (ptgVideoAdListener != null) {
                ptgVideoAdListener.onVideoResume();
            }
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgVideoAdListener
        public final void onVideoStart() {
            PtgVideoAdListener ptgVideoAdListener = _np.this.f2137_j;
            if (ptgVideoAdListener != null) {
                ptgVideoAdListener.onVideoStart();
            }
        }
    }

    /* JADX INFO: renamed from: cj.mobile._np$_d */
    public class C1681_d implements InterfaceC1577_h {
        public C1681_d() {
        }
    }

    /* JADX INFO: renamed from: cj.mobile._np$_e */
    public class RunnableC1682_e implements Runnable {
        public RunnableC1682_e() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            PtgSplashAd.AdInteractionListener adInteractionListener;
            _np _npVar = _np.this;
            _mt.m976_a(_npVar, _npVar.f2140_m);
            if (!_np.this.f2142_o.compareAndSet(false, true) || (adInteractionListener = _np.this.f2136_i) == null) {
                return;
            }
            adInteractionListener.onAdShow();
        }
    }

    public _np(Context context) {
        super(context);
        this.f2128_a = 5000L;
        this.f2129_b = 5000L;
        this.f2142_o = new AtomicBoolean(false);
        this.f2143_p = true;
        this.f2144_q = false;
        this.f2149_v = new C1679_b();
        this.f2150_w = new C1680_c();
        this.f2151_x = new C1681_d();
        m1006_b();
    }

    /* JADX INFO: renamed from: _a */
    public final void m1004_a() {
        _an _anVar = this.f2130_c;
        if (_anVar != null) {
            _anVar.mo408_c();
        }
        _bu _buVar = this.f2148_u;
        if (_buVar != null && this.f2143_p) {
            if (_buVar.f415_c) {
                _buVar.f415_c = false;
                _buVar.f416_d.removeMessages(1);
            }
            this.f2148_u.f416_d.removeMessages(1);
        }
        _fn _fnVar = _fn.f1027_b;
        _fnVar.getClass();
        if (!TextUtil.isEmpty("splashAdDismiss")) {
            CopyOnWriteArrayList<_hl<C1617_k>> copyOnWriteArrayList = _fnVar.f1028_a.get("splashAdDismiss");
            if (!TextUtil.isEmpty(copyOnWriteArrayList)) {
                copyOnWriteArrayList.remove(this);
            }
        }
        try {
            _n8.m999_a(this.f2139_l);
        } catch (Exception unused) {
        }
        if (this.f2135_h != null) {
            this.f2135_h = null;
        }
        if (this.f2136_i != null) {
            this.f2136_i = null;
        }
        if (this.f2137_j != null) {
            this.f2137_j = null;
        }
        if (this.f2138_k != null) {
            this.f2138_k = null;
        }
    }

    /* JADX INFO: renamed from: _b */
    public final void m1006_b() {
        setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        View viewInflate = View.inflate(getContext(), C1244R.layout.fw_splash_view, this);
        this.f2131_d = (PtgLogoView) viewInflate.findViewById(C1244R.id.ptg_ad_logo);
        this.f2134_g = (PtgRoundLinearLayout) viewInflate.findViewById(C1244R.id.ptgSkipLayout);
        this.f2132_e = (TextView) viewInflate.findViewById(C1244R.id.ptgSplashSec);
        this.f2133_f = (FrameLayout) viewInflate.findViewById(C1244R.id.ptgSplashSkipFl);
        this.f2134_g.setOnClickListener(new ViewOnClickListenerC1678_a());
    }

    /* JADX INFO: renamed from: _c */
    public final void m1007_c() {
        _bu _buVar;
        AdTemplateWebView adTemplateWebView;
        if (this.f2145_r && this.f2146_s && !this.f2147_t) {
            this.f2147_t = true;
            PtgLogoView ptgLogoView = this.f2131_d;
            if (ptgLogoView != null) {
                ptgLogoView.setVisibility(0);
            }
            if (this.f2144_q) {
                _an _anVar = this.f2130_c;
                if ((_anVar instanceof _nu) && (adTemplateWebView = ((_nu) _anVar).f2163_g) != null) {
                    adTemplateWebView.post(new RunnableC1441_2(adTemplateWebView, "startTime", null));
                }
            } else if (this.f2130_c != null && (_buVar = this.f2148_u) != null && this.f2143_p && !_buVar.f415_c && _buVar.f414_b == _buVar.f413_a) {
                _buVar.f415_c = true;
                _buVar.f416_d.sendEmptyMessage(1);
            }
            _fn _fnVar = _fn.f1027_b;
            _fnVar.getClass();
            if (!TextUtil.isEmpty("splashAdDismiss")) {
                CopyOnWriteArrayList<_hl<C1617_k>> copyOnWriteArrayList = _fnVar.f1028_a.get("splashAdDismiss");
                if (copyOnWriteArrayList == null) {
                    copyOnWriteArrayList = new CopyOnWriteArrayList<>();
                    _fnVar.f1028_a.put("splashAdDismiss", copyOnWriteArrayList);
                }
                copyOnWriteArrayList.add(this);
            }
            _fv.f1043_a.post(new RunnableC1682_e());
        }
    }

    public PtgSplashAd.AdInteractionListener getAdInteractionListener() {
        return this.f2136_i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f2145_r = true;
        m1007_c();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f2145_r = false;
        _bu _buVar = this.f2148_u;
        if (_buVar != null && this.f2143_p) {
            if (_buVar.f415_c) {
                _buVar.f415_c = false;
                _buVar.f416_d.removeMessages(1);
            }
            this.f2148_u.f416_d.removeMessages(1);
        }
        _fn _fnVar = _fn.f1027_b;
        _fnVar.getClass();
        if (TextUtil.isEmpty("splashAdDismiss")) {
            return;
        }
        CopyOnWriteArrayList<_hl<C1617_k>> copyOnWriteArrayList = _fnVar.f1028_a.get("splashAdDismiss");
        if (TextUtil.isEmpty(copyOnWriteArrayList)) {
            return;
        }
        copyOnWriteArrayList.remove(this);
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        _bu.InterfaceC1473_a interfaceC1473_a;
        super.onWindowFocusChanged(z);
        if (this.f2144_q) {
            _an _anVar = this.f2130_c;
            if (_anVar instanceof _nu) {
                _nu _nuVar = (_nu) _anVar;
                if (z) {
                    AdTemplateWebView adTemplateWebView = _nuVar.f2163_g;
                    if (adTemplateWebView != null) {
                        adTemplateWebView.post(new RunnableC1441_2(adTemplateWebView, "startTime", null));
                        return;
                    }
                    return;
                }
                AdTemplateWebView adTemplateWebView2 = _nuVar.f2163_g;
                if (adTemplateWebView2 != null) {
                    adTemplateWebView2.post(new RunnableC1441_2(adTemplateWebView2, "stopTime", null));
                    return;
                }
                return;
            }
            return;
        }
        _bu _buVar = this.f2148_u;
        if (_buVar == null || !this.f2143_p) {
            return;
        }
        if (!z) {
            if (_buVar.f415_c) {
                _buVar.f415_c = false;
                _buVar.f416_d.removeMessages(1);
                return;
            }
            return;
        }
        long j = _buVar.f414_b;
        if (j > 0 && !_buVar.f415_c) {
            _buVar.f415_c = true;
            _buVar.f416_d.sendEmptyMessage(1);
        } else {
            if (j != 0 || _buVar.f415_c || (interfaceC1473_a = _buVar.f417_e) == null) {
                return;
            }
            ((_nq) interfaceC1473_a).m1008_a();
        }
    }

    public void setAdInteractionListener(PtgSplashAd.AdInteractionListener adInteractionListener) {
        this.f2136_i = adInteractionListener;
    }

    public void setAdListener(PtgAdNative.SplashAdListener splashAdListener) {
        this.f2135_h = splashAdListener;
    }

    public void setAdSlot(AdSlot adSlot) {
        this.f2141_n = adSlot;
        this.f2143_p = adSlot != null ? adSlot.isCountdownVisibility() : true;
    }

    public void setAdvertInfo(C1522_f c1522_f) {
        this.f2140_m = c1522_f;
    }

    public void setDownloadListener(PtgAppDownloadListener ptgAppDownloadListener) {
        this.f2138_k = ptgAppDownloadListener;
    }

    @Override // android.view.View
    public final void setOnClickListener(View.OnClickListener onClickListener) {
    }

    @Override // android.view.View
    public final void setOnTouchListener(View.OnTouchListener onTouchListener) {
    }

    public void setVideoAdListener(PtgVideoAdListener ptgVideoAdListener) {
        this.f2137_j = ptgVideoAdListener;
    }

    /* JADX INFO: renamed from: cj.mobile._np$_b */
    public class C1679_b implements InterfaceC1695_v {
        public C1679_b() {
        }

        @Override // p007cj.mobile.InterfaceC1695_v
        /* JADX INFO: renamed from: _a */
        public final void mo416_a(View view, int i, Exception exc) {
            _np _npVar = _np.this;
            FrameLayout frameLayout = _npVar.f2133_f;
            if (frameLayout != null) {
                frameLayout.setVisibility(_npVar.f2143_p ? 0 : 8);
            }
            PtgSplashAd.AdInteractionListener adInteractionListener = _np.this.f2136_i;
            if (adInteractionListener != null) {
                adInteractionListener.onRenderError(new AdErrorImpl(i, exc.getMessage(), (Object) null));
            }
        }

        @Override // p007cj.mobile.InterfaceC1695_v
        /* JADX INFO: renamed from: _a */
        public final void mo415_a() {
            _np _npVar = _np.this;
            C1522_f c1522_f = _npVar.f2140_m;
            if (c1522_f != null) {
                c1522_f.f878_J = true;
            }
            if (_npVar.f2136_i != null && !_npVar.f2146_s) {
                _np.this.f2136_i.onRenderSuccess();
            }
            _np.this.f2146_s = true;
            _np.this.m1007_c();
        }
    }

    @Override // p007cj.mobile._hl
    /* JADX INFO: renamed from: _a */
    public final void mo754_a(C1617_k c1617_k) {
        _fv.f1043_a.post(new _nr(this, c1617_k));
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0079 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0096  */
    /* JADX INFO: renamed from: _a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m1005_a(C1522_f c1522_f, ViewGroup viewGroup, Activity activity) {
        ViewGroup.LayoutParams layoutParams;
        C1679_b c1679_b;
        Exception exc;
        PtgSplashAd.AdInteractionListener adInteractionListener;
        if (viewGroup == null) {
            return;
        }
        this.f2140_m = c1522_f;
        if (c1522_f == null) {
            C1679_b c1679_b2 = this.f2149_v;
            if (c1679_b2 != null) {
                c1679_b2.mo416_a(this, 10016, new Exception("ad is null."));
            }
        } else {
            this.f2139_l = String.valueOf(c1522_f.hashCode());
            if (this.f2141_n == null) {
                c1679_b = this.f2149_v;
                if (c1679_b != null) {
                    exc = new Exception("adSlot is null.");
                    c1679_b.mo416_a(this, 10016, exc);
                }
            } else {
                layoutParams = getLayoutParams();
                if (layoutParams == null) {
                    c1679_b = this.f2149_v;
                    if (c1679_b != null) {
                        exc = new Exception("layoutParams is null.");
                        c1679_b.mo416_a(this, 10016, exc);
                    }
                } else {
                    ViewGroup.LayoutParams layoutParams2 = viewGroup.getLayoutParams();
                    if (layoutParams2 == null) {
                        c1679_b = this.f2149_v;
                        if (c1679_b != null) {
                            exc = new Exception("container layoutParams is null.");
                            c1679_b.mo416_a(this, 10016, exc);
                        }
                    } else {
                        try {
                            int i = layoutParams2.width;
                            if (i == 0) {
                                layoutParams.width = -1;
                            } else {
                                layoutParams.width = i;
                            }
                            int i2 = layoutParams2.height;
                            if (i2 == 0) {
                                layoutParams.height = -1;
                            } else {
                                layoutParams.height = i2;
                            }
                        } catch (Exception e) {
                            C1679_b c1679_b3 = this.f2149_v;
                            if (c1679_b3 != null) {
                                c1679_b3.mo416_a(this, 10016, e);
                            }
                            layoutParams = null;
                        }
                    }
                }
            }
            if (layoutParams != null) {
                return;
            }
            setLayoutParams(layoutParams);
            Context context = activity;
            if (!(viewGroup.getContext() instanceof Activity)) {
                if (activity == null) {
                    context = getContext() instanceof Activity ? getContext() : viewGroup.getContext();
                }
            }
            if (C1973_a.m1215_a(this.f2140_m, this.f2142_o) && (adInteractionListener = this.f2136_i) != null) {
                adInteractionListener.onAdShow();
            }
            if (c1522_f.m656_t()) {
                _nk _nkVar = new _nk(context);
                this.f2130_c = _nkVar;
                _nkVar.setVideoAdListener(this.f2150_w);
            } else if (TextUtil.isNotEmpty(c1522_f.f881_M)) {
                this.f2144_q = true;
                _nu _nuVar = new _nu(context);
                this.f2130_c = _nuVar;
                _nuVar.setAdSlot(this.f2141_n);
            } else {
                this.f2130_c = new _nj(context);
            }
            if (!this.f2144_q) {
                FrameLayout frameLayout = this.f2133_f;
                if (frameLayout != null) {
                    frameLayout.setVisibility(this.f2143_p ? 0 : 8);
                }
                long jM794_a = _il.m794_a(c1522_f, this.f2141_n);
                if (this.f2143_p) {
                    this.f2128_a = jM794_a;
                    this.f2129_b = jM794_a;
                    this.f2148_u = new _bu(jM794_a, new _nq(this));
                }
            }
            this.f2130_c.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            this.f2130_c.setAdClickListener(this.f2151_x);
            this.f2130_c.setAdRenderListener(this.f2149_v);
            this.f2130_c.setAd(c1522_f);
            addView(this.f2130_c, 0);
            return;
        }
        layoutParams = null;
        if (layoutParams != null) {
        }
    }
}
