package p007cj.mobile;

import android.content.Context;
import android.media.MediaPlayer;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import p007cj.mobile._kw;
import p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd;
import p007cj.mobile.adsdk.lib.interf.PtgVideoAdListener;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.utils.C1973_a;
import p007cj.mobile.p012fw.component.videoplayer.NiceVideoPlayer;

/* JADX INFO: loaded from: classes.dex */
public abstract class _gc extends FrameLayout {

    /* JADX INFO: renamed from: _A */
    public final AtomicBoolean f1094_A;

    /* JADX INFO: renamed from: _B */
    public final AtomicBoolean f1095_B;

    /* JADX INFO: renamed from: _C */
    public float f1096_C;

    /* JADX INFO: renamed from: _D */
    public float f1097_D;

    /* JADX INFO: renamed from: _E */
    public _oc f1098_E;

    /* JADX INFO: renamed from: _F */
    public final C1547_c f1099_F;

    /* JADX INFO: renamed from: _G */
    public final C1548_d f1100_G;

    /* JADX INFO: renamed from: _H */
    public final C1549_e f1101_H;

    /* JADX INFO: renamed from: _I */
    public final C1550_f f1102_I;

    /* JADX INFO: renamed from: _a */
    public PtgNativeExpressAd.AdInteractionListener f1103_a;

    /* JADX INFO: renamed from: _b */
    public PtgVideoAdListener f1104_b;

    /* JADX INFO: renamed from: _c */
    public C1522_f f1105_c;

    /* JADX INFO: renamed from: _d */
    public AdSlot f1106_d;

    /* JADX INFO: renamed from: _e */
    public String f1107_e;

    /* JADX INFO: renamed from: _f */
    public C1587_i f1108_f;

    /* JADX INFO: renamed from: _g */
    public boolean f1109_g;

    /* JADX INFO: renamed from: _h */
    public boolean f1110_h;

    /* JADX INFO: renamed from: _i */
    public boolean f1111_i;

    /* JADX INFO: renamed from: _j */
    public boolean f1112_j;

    /* JADX INFO: renamed from: _k */
    public int f1113_k;

    /* JADX INFO: renamed from: _l */
    public boolean f1114_l;

    /* JADX INFO: renamed from: _m */
    public boolean f1115_m;

    /* JADX INFO: renamed from: _n */
    public boolean f1116_n;

    /* JADX INFO: renamed from: _o */
    public boolean f1117_o;

    /* JADX INFO: renamed from: _p */
    public boolean f1118_p;

    /* JADX INFO: renamed from: _q */
    public final AtomicBoolean f1119_q;

    /* JADX INFO: renamed from: _r */
    public final AtomicBoolean f1120_r;

    /* JADX INFO: renamed from: _s */
    public long f1121_s;

    /* JADX INFO: renamed from: _t */
    public _ga f1122_t;

    /* JADX INFO: renamed from: _u */
    public boolean f1123_u;

    /* JADX INFO: renamed from: _v */
    public final AtomicBoolean f1124_v;

    /* JADX INFO: renamed from: _w */
    public final AtomicBoolean f1125_w;

    /* JADX INFO: renamed from: _x */
    public final AtomicBoolean f1126_x;

    /* JADX INFO: renamed from: _y */
    public final Handler f1127_y;

    /* JADX INFO: renamed from: _z */
    public final RunnableC1545_a f1128_z;

    /* JADX INFO: renamed from: cj.mobile._gc$_a */
    public class RunnableC1545_a implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ _gc f1129_a;

        public RunnableC1545_a(_do _doVar) {
            this.f1129_a = _doVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            View view;
            if (this.f1129_a.m709_a(true)) {
                this.f1129_a.f1126_x.set(true);
                List<View> advertViews = this.f1129_a.getAdvertViews();
                if (advertViews == null || advertViews.isEmpty() || (view = advertViews.get(0)) == null || !view.hasWindowFocus()) {
                    return;
                }
                _ox.m1074_a(view, 6);
            }
        }
    }

    /* JADX INFO: renamed from: cj.mobile._gc$_b */
    public class RunnableC1546_b implements Runnable {
        public RunnableC1546_b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            _gc _gcVar = _gc.this;
            _gcVar.mo570_b(_gcVar.getCView(), 2, null);
        }
    }

    /* JADX INFO: renamed from: cj.mobile._gc$_c */
    public class C1547_c implements MediaPlayer.OnCompletionListener {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ _gc f1131_a;

        public C1547_c(_do _doVar) {
            this.f1131_a = _doVar;
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public final void onCompletion(MediaPlayer mediaPlayer) {
            PtgVideoAdListener ptgVideoAdListener = this.f1131_a.f1104_b;
            if (ptgVideoAdListener != null) {
                ptgVideoAdListener.onVideoComplete();
            }
        }
    }

    /* JADX INFO: renamed from: cj.mobile._gc$_d */
    public class C1548_d implements NiceVideoPlayer.InterfaceC2080_h {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ _gc f1132_a;

        public C1548_d(_do _doVar) {
            this.f1132_a = _doVar;
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
            PtgVideoAdListener ptgVideoAdListener = this.f1132_a.f1104_b;
            if (ptgVideoAdListener == null) {
                return false;
            }
            ptgVideoAdListener.onVideoError(i, String.valueOf(i2));
            return false;
        }

        @Override // p007cj.mobile.p012fw.component.videoplayer.NiceVideoPlayer.InterfaceC2080_h
        public final void onTimeout() {
            PtgVideoAdListener ptgVideoAdListener = this.f1132_a.f1104_b;
            if (ptgVideoAdListener != null) {
                ptgVideoAdListener.onVideoError(10018, "Video Play Timeout!");
            }
        }
    }

    /* JADX INFO: renamed from: cj.mobile._gc$_e */
    public class C1549_e implements _kw.InterfaceC1633_b {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ _gc f1133_a;

        public C1549_e(_do _doVar) {
            this.f1133_a = _doVar;
        }

        @Override // p007cj.mobile._kw.InterfaceC1633_b
        /* JADX INFO: renamed from: _a */
        public final void mo661_a(long j, long j2) {
            PtgVideoAdListener ptgVideoAdListener = this.f1133_a.f1104_b;
            if (ptgVideoAdListener != null) {
                ptgVideoAdListener.onVideoProgressUpdate(j, j2);
            }
        }
    }

    /* JADX INFO: renamed from: cj.mobile._gc$_f */
    public class C1550_f implements _kz {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ _gc f1134_a;

        public C1550_f(_do _doVar) {
            this.f1134_a = _doVar;
        }

        @Override // p007cj.mobile._kz
        public final void onVideoPause() {
            PtgVideoAdListener ptgVideoAdListener = this.f1134_a.f1104_b;
            if (ptgVideoAdListener != null) {
                ptgVideoAdListener.onVideoPause();
            }
        }

        @Override // p007cj.mobile._kz
        public final void onVideoResume() {
            PtgVideoAdListener ptgVideoAdListener = this.f1134_a.f1104_b;
            if (ptgVideoAdListener != null) {
                ptgVideoAdListener.onVideoResume();
            }
        }

        @Override // p007cj.mobile._kz
        public final void onVideoStart() {
            PtgVideoAdListener ptgVideoAdListener = this.f1134_a.f1104_b;
            if (ptgVideoAdListener != null) {
                ptgVideoAdListener.onVideoStart();
            }
        }
    }

    public _gc(Context context) {
        super(context);
        this.f1119_q = new AtomicBoolean(false);
        this.f1120_r = new AtomicBoolean(false);
        this.f1124_v = new AtomicBoolean(true);
        this.f1125_w = new AtomicBoolean();
        this.f1126_x = new AtomicBoolean(false);
        this.f1127_y = new Handler(Looper.getMainLooper());
        _do _doVar = (_do) this;
        this.f1128_z = new RunnableC1545_a(_doVar);
        this.f1094_A = new AtomicBoolean();
        this.f1095_B = new AtomicBoolean(false);
        this.f1099_F = new C1547_c(_doVar);
        this.f1100_G = new C1548_d(_doVar);
        this.f1101_H = new C1549_e(_doVar);
        this.f1102_I = new C1550_f(_doVar);
        mo571_d();
    }

    private View getRealRootView() {
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0133 A[ORIG_RETURN, RETURN] */
    /* JADX INFO: renamed from: _a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m705_a() {
        C1522_f c1522_f;
        boolean z;
        View shakeLayout;
        C1587_i c1587_i;
        C1587_i c1587_i2;
        View realRootView;
        List<Integer> list;
        this.f1121_s = System.currentTimeMillis();
        ConcurrentHashMap<String, Long> concurrentHashMap = _il.f1406_a;
        if ((!concurrentHashMap.isEmpty()) || (c1522_f = this.f1105_c) == null) {
            return;
        }
        C1587_i c1587_i3 = c1522_f.f910_s;
        this.f1108_f = c1587_i3;
        if (c1587_i3 == null) {
            return;
        }
        String str = this.f1107_e;
        if (!TextUtils.isEmpty(str)) {
            concurrentHashMap.put(str, Long.valueOf(System.currentTimeMillis()));
        }
        this.f1109_g = this.f1108_f.m769_d();
        this.f1111_i = this.f1108_f.m767_c();
        List<Integer> list2 = this.f1108_f.f1347_g;
        int i = 0;
        this.f1117_o = list2 != null && list2.contains(5);
        this.f1110_h = this.f1108_f.m766_b(this.f1109_g);
        this.f1112_j = this.f1108_f.m768_c(this.f1109_g);
        C1587_i c1587_i4 = this.f1108_f;
        this.f1113_k = c1587_i4.f1350_j;
        this.f1114_l = this.f1109_g && (list = c1587_i4.f1347_g) != null && list.contains(3);
        C1587_i c1587_i5 = this.f1108_f;
        if (this.f1109_g) {
            List<Integer> list3 = c1587_i5.f1347_g;
            if (list3 != null && list3.contains(4)) {
                z = true;
            }
            this.f1115_m = z;
            this.f1116_n = this.f1108_f.m770_d(this.f1109_g);
            if (m709_a(true)) {
                m707_a(this.f1108_f, false);
            } else if (1 == this.f1113_k) {
                m707_a(this.f1108_f, true);
            } else {
                long jM763_a = this.f1108_f.m763_a();
                this.f1127_y.removeCallbacks(this.f1128_z);
                this.f1127_y.postDelayed(this.f1128_z, jM763_a);
            }
            if (!this.f1125_w.get() && this.f1116_n && _il.m795_a(this.f1107_e) && (realRootView = getRealRootView()) != null) {
                realRootView.setOnClickListener(new _gb((_do) this));
            }
            shakeLayout = getShakeLayout();
            if (shakeLayout == null) {
                if (!this.f1111_i || (((c1587_i = this.f1108_f) != null && !c1587_i.f1354_n && this.f1119_q.get()) || (((c1587_i2 = this.f1108_f) == null || !c1587_i2.f1354_n) && !(true ^ this.f1118_p)))) {
                    i = 8;
                }
                shakeLayout.setVisibility(i);
                return;
            }
            return;
        }
        c1587_i5.getClass();
        z = false;
        this.f1115_m = z;
        this.f1116_n = this.f1108_f.m770_d(this.f1109_g);
        if (m709_a(true)) {
        }
        if (!this.f1125_w.get()) {
            realRootView.setOnClickListener(new _gb((_do) this));
        }
        shakeLayout = getShakeLayout();
        if (shakeLayout == null) {
        }
    }

    /* JADX INFO: renamed from: _a */
    public void mo569_a(View view, int i, _ob _obVar) {
    }

    /* JADX INFO: renamed from: _a */
    public final boolean m709_a(boolean z) {
        return z ? this.f1109_g && !this.f1126_x.get() && this.f1112_j && _il.m795_a(this.f1107_e) : this.f1109_g && !this.f1126_x.get() && this.f1112_j;
    }

    /* JADX INFO: renamed from: _b */
    public void mo570_b(View view, int i, _ob _obVar) {
        _ga _gaVar;
        RunnableC1545_a runnableC1545_a;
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
        _de.m560_a(this.f1105_c);
        _kj.m844_a(this.f1109_g, this.f1112_j);
        this.f1109_g = false;
        this.f1110_h = false;
        this.f1112_j = false;
        this.f1114_l = false;
        this.f1115_m = false;
        this.f1116_n = false;
        try {
            ViewTreeObserver viewTreeObserver = getViewTreeObserver();
            if (viewTreeObserver == null || !viewTreeObserver.isAlive() || (_gaVar = this.f1122_t) == null) {
                return;
            }
            viewTreeObserver.removeOnScrollChangedListener(_gaVar);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: _b */
    public final boolean m710_b() {
        List<View> advertViews;
        boolean zHasWindowFocus = hasWindowFocus();
        if (zHasWindowFocus || (advertViews = getAdvertViews()) == null || advertViews.isEmpty()) {
            return zHasWindowFocus;
        }
        for (View view : advertViews) {
            if (view != null && view.hasWindowFocus()) {
                return true;
            }
        }
        return zHasWindowFocus;
    }

    /* JADX INFO: renamed from: _b */
    public final boolean m711_b(boolean z) {
        return z ? (this.f1110_h || this.f1112_j) && this.f1120_r.get() && !this.f1094_A.get() && _il.m795_a(this.f1107_e) : (this.f1110_h || this.f1112_j) && this.f1120_r.get() && !this.f1094_A.get();
    }

    /* JADX INFO: renamed from: _c */
    public final boolean m712_c() {
        boolean z = this.f1109_g && this.f1120_r.get() && !this.f1095_B.get() && (this.f1114_l || this.f1115_m) && _il.m795_a(this.f1107_e);
        AdSlot adSlot = this.f1106_d;
        return (adSlot != null && adSlot.mo1140_w() == 8 && this.f1106_d.isSelfRender() && this.f1106_d.mo1132_n() == 1) ? z && this.f1116_n : z;
    }

    /* JADX INFO: renamed from: _d */
    public void mo571_d() {
        setBackgroundColor(-1);
    }

    public abstract List<View> getAdvertViews();

    public View getCView() {
        List<View> advertViews = getAdvertViews();
        return (advertViews == null || advertViews.isEmpty()) ? this : advertViews.get(0);
    }

    public abstract View getShakeLayout();

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f1120_r.set(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        RunnableC1545_a runnableC1545_a;
        super.onDetachedFromWindow();
        this.f1120_r.set(false);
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
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        long jNextInt;
        if (m712_c()) {
            int action = motionEvent.getAction();
            if (action == 0) {
                int rawX = (int) motionEvent.getRawX();
                int rawY = (int) motionEvent.getRawY();
                int[] iArr = new int[2];
                getLocationOnScreen(iArr);
                this.f1098_E = new _oc(rawX - iArr[0], rawY - iArr[1], System.currentTimeMillis());
                this.f1096_C = motionEvent.getRawX();
                float rawY2 = motionEvent.getRawY();
                this.f1097_D = rawY2;
                if (this.f1115_m) {
                    if (m708_a((int) this.f1096_C, (int) rawY2)) {
                        return false;
                    }
                    this.f1095_B.set(true);
                    _oc _ocVar = this.f1098_E;
                    if (_ocVar != null) {
                        jNextInt = C1973_a.f2665_d.nextInt(31) + 50;
                        int i = _ocVar.f2242_g;
                        if (i <= 0 && (i = _ocVar.f2236_a) == 0) {
                            i = -999;
                        }
                        _ocVar.f2239_d = i;
                        int i2 = _ocVar.f2243_h;
                        _ocVar.f2240_e = (i2 > 0 || (i2 = _ocVar.f2237_b) != 0) ? i2 : -999;
                        _ocVar.f2241_f = _ocVar.f2238_c + jNextInt;
                    } else {
                        jNextInt = 0;
                    }
                    setOnTouchAction(this.f1098_E);
                    _fv.f1043_a.postDelayed(new RunnableC1546_b(), jNextInt);
                    return true;
                }
            } else if (action == 3 && this.f1114_l) {
                int iAbs = (int) Math.abs(motionEvent.getRawX() - this.f1096_C);
                int iAbs2 = (int) Math.abs(motionEvent.getRawY() - this.f1097_D);
                if (iAbs > 35 || iAbs2 > 35) {
                    if (m708_a(iAbs, iAbs2)) {
                        return false;
                    }
                    this.f1095_B.set(true);
                    _oc _ocVar2 = this.f1098_E;
                    if (_ocVar2 != null) {
                        long jNextInt2 = C1973_a.f2665_d.nextInt(31) + 50;
                        int i3 = _ocVar2.f2242_g;
                        if (i3 <= 0 && (i3 = _ocVar2.f2236_a) == 0) {
                            i3 = -999;
                        }
                        _ocVar2.f2239_d = i3;
                        int i4 = _ocVar2.f2243_h;
                        _ocVar2.f2240_e = (i4 > 0 || (i4 = _ocVar2.f2237_b) != 0) ? i4 : -999;
                        _ocVar2.f2241_f = _ocVar2.f2238_c + jNextInt2;
                    }
                    setOnTouchAction(this.f1098_E);
                    mo570_b(getCView(), 3, null);
                    return true;
                }
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.f1123_u = i == 0;
        m706_a(i);
    }

    public void setAdvertInfo(C1522_f c1522_f) {
        this.f1105_c = c1522_f;
        if (c1522_f != null) {
            this.f1107_e = String.valueOf(c1522_f.hashCode()) + hashCode();
        }
    }

    public void setAdvertSlot(AdSlot adSlot) {
        this.f1106_d = adSlot;
    }

    public void setExpressInteractionListener(PtgNativeExpressAd.AdInteractionListener adInteractionListener) {
        this.f1103_a = adInteractionListener;
    }

    public void setOnTouchAction(_oc _ocVar) {
    }

    public void setVideoAdListener(PtgVideoAdListener ptgVideoAdListener) {
        this.f1104_b = ptgVideoAdListener;
    }

    /* JADX INFO: renamed from: _a */
    public final boolean m708_a(int i, int i2) {
        try {
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = getChildAt(childCount);
                if (childAt instanceof _aq) {
                    _aq _aqVar = (_aq) childAt;
                    _aqVar.getClass();
                    try {
                        View view = _aqVar.f287_d;
                        if (view != null) {
                            int[] iArr = new int[2];
                            view.getLocationOnScreen(iArr);
                            int i3 = iArr[0];
                            int i4 = iArr[1];
                            int width = _aqVar.f287_d.getWidth() + i3;
                            int height = _aqVar.f287_d.getHeight() + i4;
                            if (i >= i3 && i <= width && i2 >= i4 && i2 <= height) {
                                return true;
                            }
                        } else {
                            continue;
                        }
                    } catch (Exception unused) {
                        continue;
                    }
                }
            }
        } catch (Exception unused2) {
        }
        return false;
    }

    /* JADX INFO: renamed from: _a */
    public final void m706_a(int i) {
        C1587_i c1587_i;
        C1587_i c1587_i2;
        try {
            View shakeLayout = getShakeLayout();
            if (shakeLayout != null) {
                if (!this.f1111_i || (!((c1587_i = this.f1108_f) == null || c1587_i.f1354_n || !this.f1119_q.get()) || (((c1587_i2 = this.f1108_f) == null || !c1587_i2.f1354_n) && !(!this.f1118_p)))) {
                    shakeLayout.setVisibility(8);
                } else {
                    shakeLayout.setVisibility(0);
                }
            }
            if (this.f1124_v.get()) {
                this.f1124_v.set(false);
                return;
            }
            if (i == 0) {
                if (m709_a(false) || m711_b(false)) {
                    ConcurrentHashMap<String, Long> concurrentHashMap = _il.f1406_a;
                    if (!(!concurrentHashMap.isEmpty())) {
                        String str = this.f1107_e;
                        if (!TextUtils.isEmpty(str)) {
                            concurrentHashMap.put(str, Long.valueOf(System.currentTimeMillis()));
                        }
                    }
                }
                if (!m709_a(true)) {
                    m707_a(this.f1108_f, false);
                    return;
                } else {
                    if (1 == this.f1113_k) {
                        m707_a(this.f1108_f, true);
                        return;
                    }
                    return;
                }
            }
            String str2 = this.f1107_e;
            ConcurrentHashMap<String, Long> concurrentHashMap2 = _il.f1406_a;
            if (!TextUtils.isEmpty(str2)) {
                _il.f1406_a.remove(str2);
            }
            _n8.m999_a(this.f1107_e);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: _a */
    public final void m707_a(C1587_i c1587_i, boolean z) {
        if (m711_b(true)) {
            try {
                ViewTreeObserver viewTreeObserver = getViewTreeObserver();
                if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                    if (this.f1122_t == null) {
                        this.f1122_t = new _ga(this);
                    }
                    viewTreeObserver.removeOnScrollChangedListener(this.f1122_t);
                    viewTreeObserver.addOnScrollChangedListener(this.f1122_t);
                }
            } catch (Exception unused) {
            }
            _n7 _n7VarM997_a = _n7.m997_a(this.f1107_e, z, c1587_i);
            _n8.m998_a(getContext(), new _gd(this, _n7VarM997_a), _n7VarM997_a);
            return;
        }
        if (this.f1117_o) {
            try {
                ViewTreeObserver viewTreeObserver2 = getViewTreeObserver();
                if (viewTreeObserver2 != null && viewTreeObserver2.isAlive()) {
                    if (this.f1122_t == null) {
                        this.f1122_t = new _ga(this);
                    }
                    viewTreeObserver2.removeOnScrollChangedListener(this.f1122_t);
                    viewTreeObserver2.addOnScrollChangedListener(this.f1122_t);
                }
            } catch (Exception unused2) {
            }
            C1587_i c1587_i2 = this.f1108_f;
            if (c1587_i2 == null || c1587_i2.f1354_n || !this.f1119_q.get()) {
                C1587_i c1587_i3 = this.f1108_f;
                if ((c1587_i3 == null || !c1587_i3.f1354_n) && !(!this.f1118_p)) {
                    return;
                }
                _n7 _n7VarM996_a = _n7.m996_a(this.f1107_e, c1587_i);
                _n8.m998_a(getContext(), new _gd(this, _n7VarM996_a), _n7VarM996_a);
                return;
            }
            return;
        }
        _n8.m999_a(this.f1107_e);
    }
}
