package p007cj.mobile;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import p007cj.mobile._gc;
import p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.utils.C1973_a;
import p007cj.mobile.p012fw.component.video.PtgVideoView;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public final class _do extends _gc {

    /* JADX INFO: renamed from: _J */
    public _aq f735_J;

    /* JADX INFO: renamed from: _K */
    public volatile boolean f736_K;

    /* JADX INFO: renamed from: _L */
    public volatile boolean f737_L;

    /* JADX INFO: renamed from: _M */
    public volatile boolean f738_M;

    /* JADX INFO: renamed from: _N */
    public volatile boolean f739_N;

    /* JADX INFO: renamed from: _O */
    public AtomicBoolean f740_O;

    /* JADX INFO: renamed from: _P */
    public ViewTreeObserverOnGlobalLayoutListenerC1501_b f741_P;

    /* JADX INFO: renamed from: _Q */
    public ViewTreeObserverOnScrollChangedListenerC1502_c f742_Q;

    /* JADX INFO: renamed from: _R */
    public final C1500_a f743_R;

    /* JADX INFO: renamed from: cj.mobile._do$_a */
    public class C1500_a implements _jt {
        public C1500_a() {
        }
    }

    /* JADX INFO: renamed from: cj.mobile._do$_b */
    public class ViewTreeObserverOnGlobalLayoutListenerC1501_b implements ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ ViewTreeObserver f745_a;

        public ViewTreeObserverOnGlobalLayoutListenerC1501_b(ViewTreeObserver viewTreeObserver) {
            this.f745_a = viewTreeObserver;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            if (_do.this.f739_N) {
                ViewTreeObserver viewTreeObserver = this.f745_a;
                if (viewTreeObserver == null || !viewTreeObserver.isAlive()) {
                    return;
                }
                this.f745_a.removeOnGlobalLayoutListener(this);
                return;
            }
            _do _doVar = _do.this;
            if (_doVar.getWindowVisibility() == 0) {
                C1522_f c1522_f = _doVar.f1105_c;
                if (_lx.m918_a(_doVar, c1522_f != null ? c1522_f.f889_U : 0.1f)) {
                    ViewTreeObserver viewTreeObserver2 = this.f745_a;
                    if (viewTreeObserver2 != null && viewTreeObserver2.isAlive()) {
                        this.f745_a.removeOnGlobalLayoutListener(this);
                    }
                    _do _doVar2 = _do.this;
                    _doVar2.f739_N = true;
                    _fv.f1043_a.post(new _dp(_doVar2));
                }
            }
        }
    }

    /* JADX INFO: renamed from: cj.mobile._do$_c */
    public class ViewTreeObserverOnScrollChangedListenerC1502_c implements ViewTreeObserver.OnScrollChangedListener {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ ViewTreeObserver f747_a;

        public ViewTreeObserverOnScrollChangedListenerC1502_c(ViewTreeObserver viewTreeObserver) {
            this.f747_a = viewTreeObserver;
        }

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public final void onScrollChanged() {
            if (_do.this.f739_N) {
                ViewTreeObserver viewTreeObserver = this.f747_a;
                if (viewTreeObserver == null || !viewTreeObserver.isAlive()) {
                    return;
                }
                this.f747_a.removeOnScrollChangedListener(this);
                return;
            }
            _do _doVar = _do.this;
            if (_doVar.getWindowVisibility() == 0) {
                C1522_f c1522_f = _doVar.f1105_c;
                if (_lx.m918_a(_doVar, c1522_f != null ? c1522_f.f889_U : 0.1f)) {
                    ViewTreeObserver viewTreeObserver2 = this.f747_a;
                    if (viewTreeObserver2 != null && viewTreeObserver2.isAlive()) {
                        this.f747_a.removeOnScrollChangedListener(this);
                    }
                    _do _doVar2 = _do.this;
                    _doVar2.f739_N = true;
                    _fv.f1043_a.post(new _dp(_doVar2));
                }
            }
        }
    }

    public _do(Context context) {
        super(context);
        this.f740_O = new AtomicBoolean(false);
        this.f743_R = new C1500_a();
    }

    @Override // p007cj.mobile._gc
    /* JADX INFO: renamed from: _a */
    public final void mo569_a(View view, int i, _ob _obVar) {
        AdSlot adSlot;
        if (C1973_a.m1224_f() || (adSlot = this.f1106_d) == null || this.f1105_c == null || view == null) {
            return;
        }
        this.f1118_p = true;
        this.f1109_g = false;
        this.f1110_h = false;
        this.f1112_j = false;
        this.f1114_l = false;
        this.f1115_m = false;
        this.f1116_n = false;
        adSlot.mo1123_e(i);
        C1522_f c1522_f = this.f1105_c;
        c1522_f.f913_v = _obVar;
        boolean zM653_q = c1522_f.m653_q();
        C1522_f c1522_f2 = this.f1105_c;
        if (zM653_q) {
            i = 0;
        }
        _mt.m977_a(view, c1522_f2, i);
        PtgNativeExpressAd.AdInteractionListener adInteractionListener = this.f1103_a;
        if (adInteractionListener != null) {
            adInteractionListener.onAdClicked();
        }
        _b3.m448_a(view.getContext(), this.f1105_c, this.f1106_d);
    }

    @Override // p007cj.mobile._gc
    /* JADX INFO: renamed from: _b */
    public final void mo570_b(View view, int i, _ob _obVar) {
        super.mo570_b(view, i, _obVar);
        mo569_a(view, i, _obVar);
        _aq _aqVar = this.f735_J;
        if (_aqVar != null) {
            _mt.m975_a(this, _aqVar.getAdRootView(), (View) null);
        }
    }

    @Override // p007cj.mobile._gc
    /* JADX INFO: renamed from: _d */
    public final void mo571_d() {
        setBackgroundColor(-1);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        View.inflate(getContext(), C1244R.layout.fw_feed_view, this);
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver == null || !viewTreeObserver.isAlive()) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new _dn(this));
    }

    /* JADX INFO: renamed from: _e */
    public final void m572_e() {
        PtgVideoView ptgVideoView;
        _ga _gaVar;
        _gc.RunnableC1545_a runnableC1545_a;
        Handler handler = this.f1127_y;
        if (handler != null && (runnableC1545_a = this.f1128_z) != null) {
            handler.removeCallbacks(runnableC1545_a);
        }
        String str = this.f1107_e;
        ConcurrentHashMap<String, Long> concurrentHashMap = _il.f1406_a;
        if (!TextUtils.isEmpty(str)) {
            _il.f1406_a.remove(str);
        }
        _n8.m999_a(this.f1107_e);
        try {
            ViewTreeObserver viewTreeObserver = getViewTreeObserver();
            if (viewTreeObserver != null && viewTreeObserver.isAlive() && (_gaVar = this.f1122_t) != null) {
                viewTreeObserver.removeOnScrollChangedListener(_gaVar);
            }
        } catch (Exception unused) {
        }
        if (this.f1103_a != null) {
            this.f1103_a = null;
        }
        if (this.f1104_b != null) {
            this.f1104_b = null;
        }
        _aq _aqVar = this.f735_J;
        if (_aqVar != null && (ptgVideoView = _aqVar.f293_j) != null) {
            ptgVideoView.m1252_b();
            _aqVar.f293_j.setOnErrorListener(null);
            _aqVar.f293_j = null;
        }
        this.f1104_b = null;
        try {
            ViewTreeObserver viewTreeObserver2 = getViewTreeObserver();
            if (viewTreeObserver2.isAlive()) {
                ViewTreeObserverOnGlobalLayoutListenerC1501_b viewTreeObserverOnGlobalLayoutListenerC1501_b = this.f741_P;
                if (viewTreeObserverOnGlobalLayoutListenerC1501_b != null) {
                    viewTreeObserver2.removeOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC1501_b);
                }
                ViewTreeObserverOnScrollChangedListenerC1502_c viewTreeObserverOnScrollChangedListenerC1502_c = this.f742_Q;
                if (viewTreeObserverOnScrollChangedListenerC1502_c != null) {
                    viewTreeObserver2.removeOnScrollChangedListener(viewTreeObserverOnScrollChangedListenerC1502_c);
                }
            }
        } catch (Exception unused2) {
        }
    }

    /* JADX INFO: renamed from: _f */
    public final void m573_f() {
        if (this.f736_K && this.f737_L && this.f738_M && !this.f739_N) {
            if (getWindowVisibility() == 0) {
                C1522_f c1522_f = this.f1105_c;
                if (_lx.m918_a(this, c1522_f != null ? c1522_f.f889_U : 0.1f)) {
                    this.f739_N = true;
                    _fv.f1043_a.post(new _dp(this));
                    return;
                }
            }
            ViewTreeObserver viewTreeObserver = getViewTreeObserver();
            if (viewTreeObserver == null || !viewTreeObserver.isAlive()) {
                return;
            }
            if (this.f741_P == null) {
                this.f741_P = new ViewTreeObserverOnGlobalLayoutListenerC1501_b(viewTreeObserver);
            }
            viewTreeObserver.removeOnGlobalLayoutListener(this.f741_P);
            viewTreeObserver.addOnGlobalLayoutListener(this.f741_P);
            if (this.f742_Q == null) {
                this.f742_Q = new ViewTreeObserverOnScrollChangedListenerC1502_c(viewTreeObserver);
            }
            viewTreeObserver.removeOnScrollChangedListener(this.f742_Q);
            viewTreeObserver.addOnScrollChangedListener(this.f742_Q);
        }
    }

    @Override // p007cj.mobile._gc
    public List<View> getAdvertViews() {
        ViewGroup adRootView;
        _aq _aqVar = this.f735_J;
        if (_aqVar == null || (adRootView = _aqVar.getAdRootView()) == null) {
            return null;
        }
        return Collections.singletonList(adRootView);
    }

    @Override // p007cj.mobile._gc
    public View getShakeLayout() {
        _aq _aqVar = this.f735_J;
        if (_aqVar != null) {
            return _aqVar.getShakeLayout();
        }
        return null;
    }

    @Override // p007cj.mobile._gc, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f737_L = true;
        m573_f();
    }

    @Override // p007cj.mobile._gc, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f737_L = false;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        _aq _aqVar;
        super.onSizeChanged(i, i2, i3, i4);
        if (i == i3 || i2 == i4 || (_aqVar = this.f735_J) == null) {
            return;
        }
        _aqVar.mo399_a(i);
    }

    @Override // p007cj.mobile._gc
    public void setAdvertInfo(C1522_f c1522_f) {
        super.setAdvertInfo(c1522_f);
    }

    public void setExpressViewColor(String str) {
        _aq _aqVar = this.f735_J;
        if (_aqVar == null || !(_aqVar instanceof _af)) {
            return;
        }
        ((_af) _aqVar).setAdvertColor(str);
    }

    @Override // p007cj.mobile._gc
    public void setOnTouchAction(_oc _ocVar) {
        View cView;
        super.setOnTouchAction(_ocVar);
        if (_ocVar == null || (cView = getCView()) == null) {
            return;
        }
        cView.setTag(C1244R.id.fw_native_view_tag, _ocVar);
    }
}
