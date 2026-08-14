package p007cj.mobile;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.util.concurrent.atomic.AtomicBoolean;
import p007cj.mobile.adsdk.lib.core.model.AdErrorImpl;
import p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd;
import p007cj.mobile.adsdk.lib.interf.PtgVideoAdListener;
import p007cj.mobile.p012fw.component.video.PtgVideoView;
import p007cj.mobile.p012fw.provider.PtgApiProvider;

/* JADX INFO: loaded from: classes.dex */
public final class _gl implements _en {

    /* JADX INFO: renamed from: _a */
    public final AtomicBoolean f1176_a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: _b */
    public final AtomicBoolean f1177_b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: _c */
    public C1522_f f1178_c;

    /* JADX INFO: renamed from: _d */
    public ViewGroup f1179_d;

    /* JADX INFO: renamed from: _e */
    public Boolean f1180_e;

    /* JADX INFO: renamed from: _f */
    public boolean f1181_f;

    /* JADX INFO: renamed from: _g */
    public PtgVideoView f1182_g;

    /* JADX INFO: renamed from: _h */
    public PtgVideoAdListener f1183_h;

    /* JADX INFO: renamed from: _i */
    public PtgNativeExpressAd.AdInteractionListener f1184_i;

    /* JADX INFO: renamed from: _j */
    public ViewOnAttachStateChangeListenerC1559_b f1185_j;

    /* JADX INFO: renamed from: _k */
    public ViewTreeObserverOnGlobalLayoutListenerC1560_c f1186_k;

    /* JADX INFO: renamed from: _l */
    public ViewTreeObserverOnScrollChangedListenerC1561_d f1187_l;

    /* JADX INFO: renamed from: _m */
    public ViewTreeObserverOnWindowFocusChangeListenerC1562_e f1188_m;

    /* JADX INFO: renamed from: _n */
    public _g9 f1189_n;

    /* JADX INFO: renamed from: _o */
    public AtomicBoolean f1190_o;

    /* JADX INFO: renamed from: _p */
    public _ky f1191_p;

    /* JADX INFO: renamed from: _q */
    public C1563_f f1192_q;

    /* JADX INFO: renamed from: cj.mobile._gl$_b */
    public class ViewOnAttachStateChangeListenerC1559_b implements View.OnAttachStateChangeListener {
        public ViewOnAttachStateChangeListenerC1559_b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            if (_gl.this.f1177_b.get()) {
                return;
            }
            _gl _glVar = _gl.this;
            if (_glVar.m715_b(_glVar.f1179_d)) {
                _gl.this.f1177_b.set(true);
                _gl _glVar2 = _gl.this;
                _glVar2.getClass();
                _fv.f1043_a.post(new _gk(_glVar2));
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
        }
    }

    /* JADX INFO: renamed from: cj.mobile._gl$_c */
    public class ViewTreeObserverOnGlobalLayoutListenerC1560_c implements ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ ViewTreeObserver f1195_a;

        public ViewTreeObserverOnGlobalLayoutListenerC1560_c(ViewTreeObserver viewTreeObserver) {
            this.f1195_a = viewTreeObserver;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            if (_gl.this.f1177_b.get()) {
                ViewTreeObserver viewTreeObserver = this.f1195_a;
                if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                    this.f1195_a.removeOnGlobalLayoutListener(this);
                }
                _gl _glVar = _gl.this;
                _glVar.f1180_e = _kk.m850_a(_glVar.f1179_d);
                return;
            }
            _gl _glVar2 = _gl.this;
            if (_glVar2.m715_b(_glVar2.f1179_d)) {
                ViewTreeObserver viewTreeObserver2 = this.f1195_a;
                if (viewTreeObserver2 != null && viewTreeObserver2.isAlive()) {
                    this.f1195_a.removeOnGlobalLayoutListener(this);
                }
                _gl _glVar3 = _gl.this;
                _glVar3.f1180_e = _kk.m850_a(_glVar3.f1179_d);
                if (_gl.this.f1177_b.get()) {
                    return;
                }
                _gl _glVar4 = _gl.this;
                if (_glVar4.m715_b(_glVar4.f1179_d)) {
                    _gl.this.f1177_b.set(true);
                    _gl _glVar5 = _gl.this;
                    _glVar5.getClass();
                    _fv.f1043_a.post(new _gk(_glVar5));
                }
            }
        }
    }

    /* JADX INFO: renamed from: cj.mobile._gl$_d */
    public class ViewTreeObserverOnScrollChangedListenerC1561_d implements ViewTreeObserver.OnScrollChangedListener {

        /* JADX INFO: renamed from: _a */
        public long f1197_a = 0;

        public ViewTreeObserverOnScrollChangedListenerC1561_d() {
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0052 A[PHI: r1
  0x0052: PHI (r1v6 cj.mobile._gl) = (r1v5 cj.mobile._gl), (r1v12 cj.mobile._gl) binds: [B:21:0x0050, B:16:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0059  */
        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void onScrollChanged() {
            Boolean bool;
            _gl _glVar;
            int windowVisibility;
            if (System.currentTimeMillis() - this.f1197_a < 200) {
                return;
            }
            this.f1197_a = System.currentTimeMillis();
            _gl _glVar2 = _gl.this;
            if (_glVar2.f1179_d != null && _glVar2.f1189_n != null && (bool = _glVar2.f1180_e) != null) {
                if (bool.booleanValue()) {
                    boolean globalVisibleRect = _gl.this.f1179_d.getGlobalVisibleRect(new Rect());
                    _glVar = _gl.this;
                    if (_glVar.f1181_f != globalVisibleRect) {
                        _glVar.f1181_f = globalVisibleRect;
                        windowVisibility = globalVisibleRect ? _glVar.f1179_d.getWindowVisibility() : 8;
                    }
                } else {
                    boolean zHasWindowFocus = _gl.this.f1179_d.hasWindowFocus();
                    _glVar = _gl.this;
                    if (_glVar.f1181_f != zHasWindowFocus) {
                        _glVar.f1181_f = zHasWindowFocus;
                        if (zHasWindowFocus) {
                        }
                    }
                }
                ((_dj) _gl.this.f1189_n).m567_a(windowVisibility);
            }
            if (_gl.this.f1177_b.get()) {
                return;
            }
            _gl _glVar3 = _gl.this;
            if (_glVar3.m715_b(_glVar3.f1179_d)) {
                _gl.this.f1177_b.set(true);
                _gl _glVar4 = _gl.this;
                _glVar4.getClass();
                _fv.f1043_a.post(new _gk(_glVar4));
            }
        }
    }

    /* JADX INFO: renamed from: cj.mobile._gl$_e */
    public class ViewTreeObserverOnWindowFocusChangeListenerC1562_e implements ViewTreeObserver.OnWindowFocusChangeListener {
        public ViewTreeObserverOnWindowFocusChangeListenerC1562_e() {
        }

        @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
        public final void onWindowFocusChanged(boolean z) {
            if (_gl.this.f1176_a.get()) {
                _gl _glVar = _gl.this;
                _glVar.f1181_f = z;
                ViewGroup viewGroup = _glVar.f1179_d;
                if (viewGroup == null || _glVar.f1189_n == null) {
                    return;
                }
                ((_dj) _gl.this.f1189_n).m567_a(z ? viewGroup.getWindowVisibility() : 8);
            }
        }
    }

    /* JADX INFO: renamed from: cj.mobile._gl$_f */
    public class C1563_f implements PtgNativeExpressAd.CustomizeVideo {
        public C1563_f() {
        }

        @Override // cj.mobile.adsdk.lib.interf.PtgNativeExpressAd.CustomizeVideo
        public final String getCoverUrl() {
            C1522_f c1522_f = _gl.this.f1178_c;
            return c1522_f != null ? c1522_f.m650_n() : "";
        }

        @Override // cj.mobile.adsdk.lib.interf.PtgNativeExpressAd.CustomizeVideo
        public final String getVideoUrl() {
            _kv _kvVarM649_m;
            C1522_f c1522_f = _gl.this.f1178_c;
            return (c1522_f == null || (_kvVarM649_m = c1522_f.m649_m()) == null) ? "" : _kvVarM649_m.f1716_a;
        }

        @Override // cj.mobile.adsdk.lib.interf.PtgNativeExpressAd.CustomizeVideo
        public final void reportVideoComplete() {
            _gl _glVar = _gl.this;
            _ky _kyVar = _glVar.f1191_p;
            if (_kyVar != null) {
                _kyVar.m869_a(_glVar.f1178_c, -1L);
            }
        }

        @Override // cj.mobile.adsdk.lib.interf.PtgNativeExpressAd.CustomizeVideo
        public final void reportVideoError() {
        }

        @Override // cj.mobile.adsdk.lib.interf.PtgNativeExpressAd.CustomizeVideo
        public final void reportVideoPause() {
        }

        @Override // cj.mobile.adsdk.lib.interf.PtgNativeExpressAd.CustomizeVideo
        public final void reportVideoProgress(long j, long j2) {
            _gl _glVar = _gl.this;
            _ky _kyVar = _glVar.f1191_p;
            if (_kyVar != null) {
                _kyVar.m869_a(_glVar.f1178_c, j2);
            }
        }

        @Override // cj.mobile.adsdk.lib.interf.PtgNativeExpressAd.CustomizeVideo
        public final void reportVideoResume() {
        }

        @Override // cj.mobile.adsdk.lib.interf.PtgNativeExpressAd.CustomizeVideo
        public final void reportVideoStart() {
        }
    }

    @Override // p007cj.mobile._en
    /* JADX INFO: renamed from: _a */
    public final void mo617_a() {
        try {
            PtgVideoView ptgVideoView = this.f1182_g;
            if (ptgVideoView != null) {
                ptgVideoView.m1248_a();
                this.f1182_g.m1252_b();
                this.f1182_g = null;
            }
            this.f1183_h = null;
            this.f1191_p = null;
            this.f1192_q = null;
            ViewGroup viewGroup = this.f1179_d;
            if (viewGroup != null) {
                ViewOnAttachStateChangeListenerC1559_b viewOnAttachStateChangeListenerC1559_b = this.f1185_j;
                if (viewOnAttachStateChangeListenerC1559_b != null) {
                    try {
                        viewGroup.removeOnAttachStateChangeListener(viewOnAttachStateChangeListenerC1559_b);
                    } catch (Exception unused) {
                    }
                }
                try {
                    ViewTreeObserver viewTreeObserver = this.f1179_d.getViewTreeObserver();
                    if (viewTreeObserver.isAlive()) {
                        ViewTreeObserverOnGlobalLayoutListenerC1560_c viewTreeObserverOnGlobalLayoutListenerC1560_c = this.f1186_k;
                        if (viewTreeObserverOnGlobalLayoutListenerC1560_c != null) {
                            viewTreeObserver.removeOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC1560_c);
                        }
                        ViewTreeObserverOnScrollChangedListenerC1561_d viewTreeObserverOnScrollChangedListenerC1561_d = this.f1187_l;
                        if (viewTreeObserverOnScrollChangedListenerC1561_d != null) {
                            viewTreeObserver.removeOnScrollChangedListener(viewTreeObserverOnScrollChangedListenerC1561_d);
                        }
                        ViewTreeObserverOnWindowFocusChangeListenerC1562_e viewTreeObserverOnWindowFocusChangeListenerC1562_e = this.f1188_m;
                        if (viewTreeObserverOnWindowFocusChangeListenerC1562_e != null) {
                            viewTreeObserver.removeOnWindowFocusChangeListener(viewTreeObserverOnWindowFocusChangeListenerC1562_e);
                        }
                    }
                } catch (Exception unused2) {
                }
                this.f1179_d = null;
            }
        } catch (Exception unused3) {
        }
    }

    @Override // p007cj.mobile._en
    /* JADX INFO: renamed from: _a */
    public final void mo618_a(Context context, C1522_f c1522_f, AtomicBoolean atomicBoolean) {
        this.f1190_o = atomicBoolean;
        this.f1178_c = c1522_f;
        PtgVideoView ptgVideoView = this.f1182_g;
        PtgVideoView ptgVideoView2 = null;
        if (ptgVideoView != null) {
            ptgVideoView.m1248_a();
            this.f1182_g.m1252_b();
            this.f1182_g = null;
        }
        if (context != null && c1522_f != null && c1522_f.m656_t()) {
            ptgVideoView2 = new PtgVideoView(context);
            ptgVideoView2.m1250_a(c1522_f, 0.0f, new _gm(this));
            ptgVideoView2.setShowPlayButton(true);
            ptgVideoView2.setVideoStateListener(new _gn(this));
            ptgVideoView2.setOnCompletionListener(new _gi(this));
            ptgVideoView2.setOnErrorListener(new _gj(this));
        }
        this.f1182_g = ptgVideoView2;
    }

    @Override // p007cj.mobile._en
    /* JADX INFO: renamed from: _a */
    public final void mo619_a(ViewGroup viewGroup) {
        this.f1179_d = viewGroup;
    }

    @Override // p007cj.mobile._en
    /* JADX INFO: renamed from: _a */
    public final void mo620_a(_dj _djVar) {
        this.f1189_n = _djVar;
    }

    @Override // p007cj.mobile._en
    /* JADX INFO: renamed from: _a */
    public final void mo621_a(PtgNativeExpressAd.AdInteractionListener adInteractionListener) {
        this.f1184_i = adInteractionListener;
    }

    /* JADX INFO: renamed from: _b */
    public final boolean m715_b(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return false;
        }
        C1522_f c1522_f = this.f1178_c;
        return viewGroup.getWindowVisibility() == 0 && _lx.m918_a(viewGroup, c1522_f != null ? c1522_f.f889_U : 0.1f);
    }

    @Override // p007cj.mobile._en
    /* JADX INFO: renamed from: _c */
    public final View mo623_c() {
        return this.f1182_g;
    }

    @Override // p007cj.mobile._en
    public final PtgNativeExpressAd.CustomizeVideo getCustomizeVideo() {
        if (this.f1191_p == null) {
            this.f1191_p = new _ky();
        }
        if (this.f1192_q == null) {
            this.f1192_q = new C1563_f();
        }
        return this.f1192_q;
    }

    @Override // p007cj.mobile._en
    public final void pauseVideo() {
        PtgVideoView ptgVideoView = this.f1182_g;
        if (ptgVideoView != null) {
            ptgVideoView.m1248_a();
        }
    }

    @Override // p007cj.mobile._en
    public final void setVideoAdListener(PtgVideoAdListener ptgVideoAdListener) {
        this.f1183_h = ptgVideoAdListener;
    }

    @Override // p007cj.mobile._en
    public final void startVideo() {
        PtgVideoView ptgVideoView = this.f1182_g;
        if (ptgVideoView != null) {
            ptgVideoView.m1253_c();
        }
    }

    @Override // p007cj.mobile._en
    /* JADX INFO: renamed from: _b */
    public final void mo622_b() {
        ViewTreeObserver viewTreeObserver;
        if (this.f1176_a.get()) {
            return;
        }
        this.f1176_a.set(true);
        PtgVideoView ptgVideoView = this.f1182_g;
        if (ptgVideoView != null) {
            ptgVideoView.m1249_a(new C1558_a());
        }
        if (!this.f1177_b.get() && m715_b(this.f1179_d)) {
            this.f1177_b.set(true);
            _fv.f1043_a.post(new _gk(this));
        }
        if (this.f1177_b.get()) {
            return;
        }
        if (this.f1185_j == null) {
            this.f1185_j = new ViewOnAttachStateChangeListenerC1559_b();
        }
        this.f1179_d.removeOnAttachStateChangeListener(this.f1185_j);
        this.f1179_d.addOnAttachStateChangeListener(this.f1185_j);
        if (m715_b(this.f1179_d) || (viewTreeObserver = this.f1179_d.getViewTreeObserver()) == null || !viewTreeObserver.isAlive()) {
            return;
        }
        if (this.f1186_k == null) {
            this.f1186_k = new ViewTreeObserverOnGlobalLayoutListenerC1560_c(viewTreeObserver);
        }
        viewTreeObserver.removeOnGlobalLayoutListener(this.f1186_k);
        viewTreeObserver.addOnGlobalLayoutListener(this.f1186_k);
        if (this.f1187_l == null) {
            this.f1187_l = new ViewTreeObserverOnScrollChangedListenerC1561_d();
        }
        viewTreeObserver.removeOnScrollChangedListener(this.f1187_l);
        viewTreeObserver.addOnScrollChangedListener(this.f1187_l);
        if (this.f1188_m == null) {
            this.f1188_m = new ViewTreeObserverOnWindowFocusChangeListenerC1562_e();
        }
        viewTreeObserver.removeOnWindowFocusChangeListener(this.f1188_m);
        viewTreeObserver.addOnWindowFocusChangeListener(this.f1188_m);
    }

    /* JADX INFO: renamed from: cj.mobile._gl$_a */
    public class C1558_a implements _d0 {
        public C1558_a() {
        }

        @Override // p007cj.mobile._d0
        /* JADX INFO: renamed from: _a */
        public final void mo398_a(Exception exc) {
            String message = exc.getMessage();
            PtgNativeExpressAd.AdInteractionListener adInteractionListener = _gl.this.f1184_i;
            if (adInteractionListener != null) {
                AdErrorImpl adErrorImpl = new AdErrorImpl();
                adErrorImpl.f2472_c = PtgApiProvider.providerName;
                adErrorImpl.f2473_d = 10016;
                adErrorImpl.f2474_e = message;
                adErrorImpl.f2470_a = 10016;
                adErrorImpl.f2471_b = message;
                adInteractionListener.onRenderFail(adErrorImpl);
            }
        }

        @Override // p007cj.mobile._d0
        /* JADX INFO: renamed from: _a */
        public final void mo397_a() {
            C1522_f c1522_f = _gl.this.f1178_c;
            if (c1522_f == null || c1522_f.m655_s()) {
                _gl _glVar = _gl.this;
                PtgNativeExpressAd.AdInteractionListener adInteractionListener = _glVar.f1184_i;
                if (adInteractionListener != null) {
                    adInteractionListener.onRenderSuccess(_glVar.f1179_d);
                }
                if (_gl.this.f1177_b.get()) {
                    return;
                }
                _gl _glVar2 = _gl.this;
                if (_glVar2.m715_b(_glVar2.f1179_d)) {
                    _gl.this.f1177_b.set(true);
                    _gl _glVar3 = _gl.this;
                    _glVar3.getClass();
                    _fv.f1043_a.post(new _gk(_glVar3));
                }
            }
        }
    }
}
