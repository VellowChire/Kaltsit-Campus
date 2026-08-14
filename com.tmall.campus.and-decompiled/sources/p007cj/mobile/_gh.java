package p007cj.mobile;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.util.concurrent.atomic.AtomicBoolean;
import p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd;
import p007cj.mobile.adsdk.lib.interf.PtgVideoAdListener;

/* JADX INFO: loaded from: classes.dex */
public final class _gh implements _en {

    /* JADX INFO: renamed from: _a */
    public final AtomicBoolean f1154_a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: _b */
    public final AtomicBoolean f1155_b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: _c */
    public C1522_f f1156_c;

    /* JADX INFO: renamed from: _d */
    public ViewGroup f1157_d;

    /* JADX INFO: renamed from: _e */
    public Boolean f1158_e;

    /* JADX INFO: renamed from: _f */
    public boolean f1159_f;

    /* JADX INFO: renamed from: _g */
    public PtgNativeExpressAd.AdInteractionListener f1160_g;

    /* JADX INFO: renamed from: _h */
    public ViewOnAttachStateChangeListenerC1554_a f1161_h;

    /* JADX INFO: renamed from: _i */
    public ViewTreeObserverOnGlobalLayoutListenerC1555_b f1162_i;

    /* JADX INFO: renamed from: _j */
    public ViewTreeObserverOnScrollChangedListenerC1556_c f1163_j;

    /* JADX INFO: renamed from: _k */
    public ViewTreeObserverOnWindowFocusChangeListenerC1557_d f1164_k;

    /* JADX INFO: renamed from: _l */
    public _g9 f1165_l;

    /* JADX INFO: renamed from: _m */
    public AtomicBoolean f1166_m;

    /* JADX INFO: renamed from: cj.mobile._gh$_a */
    public class ViewOnAttachStateChangeListenerC1554_a implements View.OnAttachStateChangeListener {
        public ViewOnAttachStateChangeListenerC1554_a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            if (_gh.this.f1155_b.get()) {
                return;
            }
            _gh _ghVar = _gh.this;
            if (_ghVar.m714_b(_ghVar.f1157_d)) {
                _gh.this.f1155_b.set(true);
                _gh _ghVar2 = _gh.this;
                _ghVar2.getClass();
                _fv.f1043_a.post(new _gg(_ghVar2));
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
        }
    }

    /* JADX INFO: renamed from: cj.mobile._gh$_b */
    public class ViewTreeObserverOnGlobalLayoutListenerC1555_b implements ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ ViewTreeObserver f1168_a;

        public ViewTreeObserverOnGlobalLayoutListenerC1555_b(ViewTreeObserver viewTreeObserver) {
            this.f1168_a = viewTreeObserver;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            if (_gh.this.f1155_b.get()) {
                ViewTreeObserver viewTreeObserver = this.f1168_a;
                if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                    this.f1168_a.removeOnGlobalLayoutListener(this);
                }
                _gh _ghVar = _gh.this;
                _ghVar.f1158_e = _kk.m850_a(_ghVar.f1157_d);
                return;
            }
            _gh _ghVar2 = _gh.this;
            if (_ghVar2.m714_b(_ghVar2.f1157_d)) {
                ViewTreeObserver viewTreeObserver2 = this.f1168_a;
                if (viewTreeObserver2 != null && viewTreeObserver2.isAlive()) {
                    this.f1168_a.removeOnGlobalLayoutListener(this);
                }
                _gh _ghVar3 = _gh.this;
                _ghVar3.f1158_e = _kk.m850_a(_ghVar3.f1157_d);
                if (_gh.this.f1155_b.get()) {
                    return;
                }
                _gh _ghVar4 = _gh.this;
                if (_ghVar4.m714_b(_ghVar4.f1157_d)) {
                    _gh.this.f1155_b.set(true);
                    _gh _ghVar5 = _gh.this;
                    _ghVar5.getClass();
                    _fv.f1043_a.post(new _gg(_ghVar5));
                }
            }
        }
    }

    /* JADX INFO: renamed from: cj.mobile._gh$_c */
    public class ViewTreeObserverOnScrollChangedListenerC1556_c implements ViewTreeObserver.OnScrollChangedListener {

        /* JADX INFO: renamed from: _a */
        public long f1170_a = 0;

        public ViewTreeObserverOnScrollChangedListenerC1556_c() {
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0052 A[PHI: r1
  0x0052: PHI (r1v6 cj.mobile._gh) = (r1v5 cj.mobile._gh), (r1v12 cj.mobile._gh) binds: [B:21:0x0050, B:16:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0059  */
        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void onScrollChanged() {
            Boolean bool;
            _gh _ghVar;
            int windowVisibility;
            if (System.currentTimeMillis() - this.f1170_a < 200) {
                return;
            }
            this.f1170_a = System.currentTimeMillis();
            _gh _ghVar2 = _gh.this;
            if (_ghVar2.f1157_d != null && _ghVar2.f1165_l != null && (bool = _ghVar2.f1158_e) != null) {
                if (bool.booleanValue()) {
                    boolean globalVisibleRect = _gh.this.f1157_d.getGlobalVisibleRect(new Rect());
                    _ghVar = _gh.this;
                    if (_ghVar.f1159_f != globalVisibleRect) {
                        _ghVar.f1159_f = globalVisibleRect;
                        windowVisibility = globalVisibleRect ? _ghVar.f1157_d.getWindowVisibility() : 8;
                    }
                } else {
                    boolean zHasWindowFocus = _gh.this.f1157_d.hasWindowFocus();
                    _ghVar = _gh.this;
                    if (_ghVar.f1159_f != zHasWindowFocus) {
                        _ghVar.f1159_f = zHasWindowFocus;
                        if (zHasWindowFocus) {
                        }
                    }
                }
                ((_dj) _gh.this.f1165_l).m567_a(windowVisibility);
            }
            if (_gh.this.f1155_b.get()) {
                return;
            }
            _gh _ghVar3 = _gh.this;
            if (_ghVar3.m714_b(_ghVar3.f1157_d)) {
                _gh.this.f1155_b.set(true);
                _gh _ghVar4 = _gh.this;
                _ghVar4.getClass();
                _fv.f1043_a.post(new _gg(_ghVar4));
            }
        }
    }

    /* JADX INFO: renamed from: cj.mobile._gh$_d */
    public class ViewTreeObserverOnWindowFocusChangeListenerC1557_d implements ViewTreeObserver.OnWindowFocusChangeListener {
        public ViewTreeObserverOnWindowFocusChangeListenerC1557_d() {
        }

        @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
        public final void onWindowFocusChanged(boolean z) {
            if (_gh.this.f1154_a.get()) {
                _gh _ghVar = _gh.this;
                _ghVar.f1159_f = z;
                ViewGroup viewGroup = _ghVar.f1157_d;
                if (viewGroup == null || _ghVar.f1165_l == null) {
                    return;
                }
                ((_dj) _gh.this.f1165_l).m567_a(z ? viewGroup.getWindowVisibility() : 8);
            }
        }
    }

    @Override // p007cj.mobile._en
    /* JADX INFO: renamed from: _a */
    public final void mo617_a() {
        try {
            ViewGroup viewGroup = this.f1157_d;
            if (viewGroup != null) {
                ViewOnAttachStateChangeListenerC1554_a viewOnAttachStateChangeListenerC1554_a = this.f1161_h;
                if (viewOnAttachStateChangeListenerC1554_a != null) {
                    try {
                        viewGroup.removeOnAttachStateChangeListener(viewOnAttachStateChangeListenerC1554_a);
                    } catch (Exception unused) {
                    }
                }
                try {
                    ViewTreeObserver viewTreeObserver = this.f1157_d.getViewTreeObserver();
                    if (viewTreeObserver.isAlive()) {
                        ViewTreeObserverOnGlobalLayoutListenerC1555_b viewTreeObserverOnGlobalLayoutListenerC1555_b = this.f1162_i;
                        if (viewTreeObserverOnGlobalLayoutListenerC1555_b != null) {
                            viewTreeObserver.removeOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC1555_b);
                        }
                        ViewTreeObserverOnScrollChangedListenerC1556_c viewTreeObserverOnScrollChangedListenerC1556_c = this.f1163_j;
                        if (viewTreeObserverOnScrollChangedListenerC1556_c != null) {
                            viewTreeObserver.removeOnScrollChangedListener(viewTreeObserverOnScrollChangedListenerC1556_c);
                        }
                        ViewTreeObserverOnWindowFocusChangeListenerC1557_d viewTreeObserverOnWindowFocusChangeListenerC1557_d = this.f1164_k;
                        if (viewTreeObserverOnWindowFocusChangeListenerC1557_d != null) {
                            viewTreeObserver.removeOnWindowFocusChangeListener(viewTreeObserverOnWindowFocusChangeListenerC1557_d);
                        }
                    }
                } catch (Exception unused2) {
                }
                this.f1157_d = null;
            }
        } catch (Exception unused3) {
        }
    }

    @Override // p007cj.mobile._en
    /* JADX INFO: renamed from: _a */
    public final void mo618_a(Context context, C1522_f c1522_f, AtomicBoolean atomicBoolean) {
        this.f1156_c = c1522_f;
        this.f1166_m = atomicBoolean;
    }

    @Override // p007cj.mobile._en
    /* JADX INFO: renamed from: _a */
    public final void mo619_a(ViewGroup viewGroup) {
        this.f1157_d = viewGroup;
    }

    @Override // p007cj.mobile._en
    /* JADX INFO: renamed from: _a */
    public final void mo620_a(_dj _djVar) {
        this.f1165_l = _djVar;
    }

    @Override // p007cj.mobile._en
    /* JADX INFO: renamed from: _a */
    public final void mo621_a(PtgNativeExpressAd.AdInteractionListener adInteractionListener) {
        this.f1160_g = adInteractionListener;
    }

    /* JADX INFO: renamed from: _b */
    public final boolean m714_b(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return false;
        }
        C1522_f c1522_f = this.f1156_c;
        return viewGroup.getWindowVisibility() == 0 && _lx.m918_a(viewGroup, c1522_f != null ? c1522_f.f889_U : 0.1f);
    }

    @Override // p007cj.mobile._en
    /* JADX INFO: renamed from: _c */
    public final View mo623_c() {
        return null;
    }

    @Override // p007cj.mobile._en
    public final PtgNativeExpressAd.CustomizeVideo getCustomizeVideo() {
        return null;
    }

    @Override // p007cj.mobile._en
    public final void pauseVideo() {
    }

    @Override // p007cj.mobile._en
    public final void setVideoAdListener(PtgVideoAdListener ptgVideoAdListener) {
    }

    @Override // p007cj.mobile._en
    public final void startVideo() {
    }

    @Override // p007cj.mobile._en
    /* JADX INFO: renamed from: _b */
    public final void mo622_b() {
        ViewTreeObserver viewTreeObserver;
        C1522_f c1522_f = this.f1156_c;
        if (c1522_f == null || c1522_f.m655_s()) {
            if (!this.f1154_a.get()) {
                this.f1154_a.set(true);
                PtgNativeExpressAd.AdInteractionListener adInteractionListener = this.f1160_g;
                if (adInteractionListener != null) {
                    adInteractionListener.onRenderSuccess(this.f1157_d);
                }
            }
            if (!this.f1155_b.get() && m714_b(this.f1157_d)) {
                this.f1155_b.set(true);
                _fv.f1043_a.post(new _gg(this));
            }
            if (this.f1155_b.get()) {
                return;
            }
            if (this.f1161_h == null) {
                this.f1161_h = new ViewOnAttachStateChangeListenerC1554_a();
            }
            this.f1157_d.removeOnAttachStateChangeListener(this.f1161_h);
            this.f1157_d.addOnAttachStateChangeListener(this.f1161_h);
            if (m714_b(this.f1157_d) || (viewTreeObserver = this.f1157_d.getViewTreeObserver()) == null || !viewTreeObserver.isAlive()) {
                return;
            }
            if (this.f1162_i == null) {
                this.f1162_i = new ViewTreeObserverOnGlobalLayoutListenerC1555_b(viewTreeObserver);
            }
            viewTreeObserver.removeOnGlobalLayoutListener(this.f1162_i);
            viewTreeObserver.addOnGlobalLayoutListener(this.f1162_i);
            if (this.f1163_j == null) {
                this.f1163_j = new ViewTreeObserverOnScrollChangedListenerC1556_c();
            }
            viewTreeObserver.removeOnScrollChangedListener(this.f1163_j);
            viewTreeObserver.addOnScrollChangedListener(this.f1163_j);
            if (this.f1164_k == null) {
                this.f1164_k = new ViewTreeObserverOnWindowFocusChangeListenerC1557_d();
            }
            viewTreeObserver.removeOnWindowFocusChangeListener(this.f1164_k);
            viewTreeObserver.addOnWindowFocusChangeListener(this.f1164_k);
        }
    }
}
