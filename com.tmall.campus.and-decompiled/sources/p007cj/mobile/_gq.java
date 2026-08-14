package p007cj.mobile;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.utils.C1973_a;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public final class _gq {

    /* JADX INFO: renamed from: _a */
    public final Context f1210_a;

    /* JADX INFO: renamed from: _b */
    public final AdSlot f1211_b;

    /* JADX INFO: renamed from: _c */
    public final C1522_f f1212_c;

    /* JADX INFO: renamed from: _d */
    public final String f1213_d;

    /* JADX INFO: renamed from: _e */
    public PtgNativeExpressAd.AdInteractionListener f1214_e;

    /* JADX INFO: renamed from: _f */
    public boolean f1215_f;

    /* JADX INFO: renamed from: _g */
    public ViewGroup f1216_g;

    /* JADX INFO: renamed from: _h */
    public List<View> f1217_h;

    /* JADX INFO: renamed from: _i */
    public C1587_i f1218_i;

    /* JADX INFO: renamed from: _j */
    public boolean f1219_j;

    /* JADX INFO: renamed from: _k */
    public boolean f1220_k;

    /* JADX INFO: renamed from: _l */
    public boolean f1221_l;

    /* JADX INFO: renamed from: _m */
    public boolean f1222_m;

    /* JADX INFO: renamed from: _n */
    public boolean f1223_n;

    /* JADX INFO: renamed from: _o */
    public int f1224_o;

    /* JADX INFO: renamed from: _p */
    public boolean f1225_p;

    /* JADX INFO: renamed from: _q */
    public long f1226_q;

    /* JADX INFO: renamed from: _r */
    public boolean f1227_r = true;

    /* JADX INFO: renamed from: _s */
    public final AtomicBoolean f1228_s = new AtomicBoolean(false);

    /* JADX INFO: renamed from: _t */
    public final AtomicBoolean f1229_t = new AtomicBoolean(false);

    /* JADX INFO: renamed from: _u */
    public final AtomicBoolean f1230_u = new AtomicBoolean(false);

    /* JADX INFO: renamed from: _v */
    public final AtomicBoolean f1231_v = new AtomicBoolean(false);

    /* JADX INFO: renamed from: _w */
    public final Handler f1232_w = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: _x */
    public final RunnableC1566_a f1233_x = new RunnableC1566_a();

    /* JADX INFO: renamed from: _y */
    public final ViewOnTouchListenerC1567_b f1234_y = new ViewOnTouchListenerC1567_b();

    /* JADX INFO: renamed from: _z */
    public final ViewOnTouchListenerC1568_c f1235_z = new ViewOnTouchListenerC1568_c();

    /* JADX INFO: renamed from: _A */
    public final AtomicBoolean f1209_A = new AtomicBoolean(false);

    /* JADX INFO: renamed from: cj.mobile._gq$_a */
    public class RunnableC1566_a implements Runnable {
        public RunnableC1566_a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                _gq _gqVar = _gq.this;
                List<View> list = _gqVar.f1217_h;
                View view = (list == null || list.isEmpty()) ? null : _gqVar.f1217_h.get(0);
                if (view != null && view.hasWindowFocus() && _gq.this.m722_a(true)) {
                    _gq.this.f1228_s.set(true);
                    _ox.m1074_a(view, 6);
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: cj.mobile._gq$_b */
    public class ViewOnTouchListenerC1567_b implements View.OnTouchListener {
        public ViewOnTouchListenerC1567_b() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            _gq.this.f1235_z.onTouch(view, motionEvent);
            return false;
        }
    }

    /* JADX INFO: renamed from: cj.mobile._gq$_c */
    public class ViewOnTouchListenerC1568_c implements View.OnTouchListener {

        /* JADX INFO: renamed from: _a */
        public long f1238_a = 0;

        /* JADX INFO: renamed from: _b */
        public long f1239_b = 0;

        /* JADX INFO: renamed from: _c */
        public int f1240_c;

        /* JADX INFO: renamed from: _d */
        public int f1241_d;

        /* JADX INFO: renamed from: _e */
        public int f1242_e;

        /* JADX INFO: renamed from: _f */
        public int f1243_f;

        /* JADX INFO: renamed from: _g */
        public int f1244_g;

        /* JADX INFO: renamed from: _h */
        public int f1245_h;

        /* JADX INFO: renamed from: _i */
        public int f1246_i;

        /* JADX INFO: renamed from: _j */
        public int f1247_j;

        /* JADX INFO: renamed from: cj.mobile._gq$_c$_a */
        public class _a implements Runnable {

            /* JADX INFO: renamed from: _a */
            public final /* synthetic */ View f1249_a;

            public _a(View view) {
                this.f1249_a = view;
            }

            @Override // java.lang.Runnable
            public final void run() {
                View view = this.f1249_a;
                if (view != null) {
                    _gq.this.m720_a(view);
                }
            }
        }

        public ViewOnTouchListenerC1568_c() {
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x008a  */
        @Override // android.view.View.OnTouchListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            _gq _gqVar = _gq.this;
            if (_gqVar.f1216_g == null || _gq.m716_a(_gqVar, view)) {
                return true;
            }
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action == 1 && _gq.m717_a(_gq.this, view, motionEvent)) {
                    this.f1239_b = System.currentTimeMillis();
                    this.f1242_e = (int) motionEvent.getRawX();
                    this.f1243_f = (int) motionEvent.getRawY();
                    int[] iArr = new int[2];
                    _gq.this.f1216_g.getLocationOnScreen(iArr);
                    this.f1246_i = this.f1242_e - iArr[0];
                    this.f1247_j = this.f1243_f - iArr[1];
                    Object tag = view.getTag(C1244R.id.fw_native_view_tag);
                    if (tag instanceof _oc) {
                        _oc _ocVar = (_oc) tag;
                        if (_ocVar.f2246_k > 0) {
                            _gq.this.f1229_t.set(true);
                            _oc _ocVar2 = new _oc(this.f1244_g, this.f1245_h, this.f1238_a);
                            _ocVar2.f2241_f = this.f1239_b;
                            _ocVar2.f2239_d = this.f1246_i;
                            _ocVar2.f2240_e = this.f1247_j;
                            _ocVar2.f2246_k = _ocVar.f2246_k;
                            view.setTag(C1244R.id.fw_native_view_tag, _ocVar2);
                            _gq.this.m720_a(view);
                        } else {
                            _gq.this.f1229_t.set(true);
                            _oc _ocVar3 = new _oc(this.f1244_g, this.f1245_h, this.f1238_a);
                            _ocVar3.f2241_f = this.f1239_b;
                            _ocVar3.f2239_d = this.f1246_i;
                            _ocVar3.f2240_e = this.f1247_j;
                            _ocVar3.f2246_k = 0;
                            view.setTag(C1244R.id.fw_native_view_tag, _ocVar3);
                            _gq.this.m720_a(view);
                        }
                    }
                }
                return true;
            }
            if (_gq.m717_a(_gq.this, view, motionEvent)) {
                this.f1238_a = System.currentTimeMillis();
                this.f1240_c = (int) motionEvent.getRawX();
                this.f1241_d = (int) motionEvent.getRawY();
                int[] iArr2 = new int[2];
                _gq.this.f1216_g.getLocationOnScreen(iArr2);
                this.f1244_g = this.f1240_c - iArr2[0];
                this.f1245_h = this.f1241_d - iArr2[1];
                _gq _gqVar2 = _gq.this;
                if (_gqVar2.f1219_j && !_gqVar2.f1229_t.get() && _gqVar2.f1225_p && _il.m795_a(_gqVar2.f1213_d) && !_gq.this.m722_a(true)) {
                    _gq.this.getClass();
                    if (_ox.m1073_a(view) != 6) {
                        _gq.this.f1229_t.set(true);
                        _gq _gqVar3 = _gq.this;
                        int i = this.f1244_g;
                        int i2 = this.f1245_h;
                        _gqVar3.getClass();
                        _oc _ocVar4 = new _oc(i, i2, System.currentTimeMillis());
                        _ocVar4.f2246_k = 2;
                        _gq.this.getClass();
                        long jNextInt = C1973_a.f2665_d.nextInt(31) + 50;
                        int i3 = _ocVar4.f2242_g;
                        if (i3 <= 0 && (i3 = _ocVar4.f2236_a) == 0) {
                            i3 = -999;
                        }
                        _ocVar4.f2239_d = i3;
                        int i4 = _ocVar4.f2243_h;
                        _ocVar4.f2240_e = (i4 > 0 || (i4 = _ocVar4.f2237_b) != 0) ? i4 : -999;
                        _ocVar4.f2241_f = _ocVar4.f2238_c + jNextInt;
                        view.setTag(C1244R.id.fw_native_view_tag, _ocVar4);
                        view.postDelayed(new _a(view), jNextInt);
                    }
                }
            }
            return true;
        }
    }

    public _gq(Context context, C1522_f c1522_f, AdSlot adSlot) {
        this.f1210_a = context;
        this.f1211_b = adSlot;
        this.f1212_c = c1522_f;
        this.f1213_d = c1522_f.m637_a();
        m718_a();
    }

    /* JADX INFO: renamed from: _a */
    public static boolean m716_a(_gq _gqVar, View view) {
        boolean z = false;
        if (view == null) {
            _gqVar.getClass();
            return false;
        }
        ViewGroup viewGroup = _gqVar.f1216_g;
        if (viewGroup == null || view != viewGroup || _gqVar.f1227_r) {
            return false;
        }
        if (_gqVar.f1219_j && !_gqVar.f1229_t.get() && _gqVar.f1225_p && _il.m795_a(_gqVar.f1213_d)) {
            z = true;
        }
        return !z;
    }

    /* JADX INFO: renamed from: _a */
    public final boolean m722_a(boolean z) {
        return z ? this.f1219_j && !this.f1228_s.get() && this.f1223_n && _il.m795_a(this.f1213_d) : this.f1219_j && !this.f1228_s.get() && this.f1223_n;
    }

    /* JADX INFO: renamed from: _b */
    public final void m723_b() {
        List<View> list;
        ViewGroup viewGroup = this.f1216_g;
        this.f1227_r = (viewGroup == null || (list = this.f1217_h) == null || !list.contains(viewGroup)) ? false : true;
        ViewGroup viewGroup2 = this.f1216_g;
        if (viewGroup2 != null && (this.f1222_m || this.f1225_p)) {
            viewGroup2.setEnabled(true);
            this.f1216_g.setClickable(true);
            this.f1216_g.setOnTouchListener(this.f1234_y);
        }
        List<View> list2 = this.f1217_h;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        for (View view : this.f1217_h) {
            view.setTag(C1244R.id.fw_native_view_tag, new _oc(view));
            view.setEnabled(true);
            view.setClickable(true);
            view.setOnTouchListener(this.f1234_y);
        }
    }

    /* JADX INFO: renamed from: _b */
    public final void m724_b(View view, int i, _ob _obVar, PtgNativeExpressAd.AdInteractionListener adInteractionListener) {
        ViewGroup viewGroup;
        RunnableC1566_a runnableC1566_a;
        if (_il.m795_a(this.f1213_d)) {
            Handler handler = this.f1232_w;
            if (handler != null && (runnableC1566_a = this.f1233_x) != null) {
                handler.removeCallbacks(runnableC1566_a);
            }
            String str = this.f1213_d;
            if (!TextUtils.isEmpty(str)) {
                _il.f1406_a.remove(str);
            }
            _n8.m999_a(this.f1213_d);
        }
        _de.m560_a(this.f1212_c);
        _kj.m844_a(this.f1219_j, this.f1223_n);
        this.f1219_j = false;
        this.f1223_n = false;
        this.f1220_k = false;
        this.f1222_m = false;
        this.f1225_p = false;
        this.f1229_t.set(true);
        this.f1228_s.set(true);
        this.f1230_u.set(true);
        if (!this.f1227_r && (viewGroup = this.f1216_g) != null) {
            viewGroup.setOnTouchListener(null);
        }
        m721_a(view, i, _obVar, adInteractionListener);
        List<View> list = this.f1217_h;
        if (list != null) {
            for (View view2 : list) {
                view2.setTag(C1244R.id.fw_native_view_tag, new _oc(view2));
            }
        }
    }

    /* JADX INFO: renamed from: _b */
    public final boolean m725_b(boolean z) {
        if (z) {
            if (!this.f1219_j || this.f1230_u.get()) {
                return false;
            }
            return (this.f1220_k || this.f1223_n) && _il.m795_a(this.f1213_d);
        }
        if (!this.f1219_j || this.f1230_u.get()) {
            return false;
        }
        return this.f1220_k || this.f1223_n;
    }

    /* JADX INFO: renamed from: _a */
    public static boolean m717_a(_gq _gqVar, View view, MotionEvent motionEvent) {
        _gqVar.getClass();
        if (motionEvent.getX() >= 0.0f && motionEvent.getX() <= view.getWidth() && motionEvent.getY() >= 0.0f && motionEvent.getY() <= view.getHeight()) {
            return true;
        }
        view.getLocationOnScreen(new int[2]);
        if (motionEvent.getX() >= r5[0]) {
            if (motionEvent.getX() <= view.getWidth() + r5[0] && motionEvent.getY() >= r5[1]) {
                if (motionEvent.getY() <= view.getHeight() + r5[1]) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: _a */
    public final void m720_a(View view) {
        int iM1073_a = _ox.m1073_a(view);
        if (iM1073_a == 0 || iM1073_a == 1) {
            m721_a(view, 0, null, this.f1214_e);
        } else {
            m724_b(view, _ox.m1073_a(view), null, this.f1214_e);
        }
    }

    /* JADX INFO: renamed from: _a */
    public final void m721_a(View view, int i, _ob _obVar, PtgNativeExpressAd.AdInteractionListener adInteractionListener) {
        ViewGroup viewGroup;
        if (C1973_a.m1224_f() || this.f1211_b == null || this.f1212_c == null || view == null) {
            return;
        }
        this.f1219_j = false;
        this.f1223_n = false;
        this.f1220_k = false;
        this.f1222_m = false;
        this.f1225_p = false;
        this.f1229_t.set(true);
        this.f1228_s.set(true);
        this.f1230_u.set(true);
        if (!this.f1227_r && (viewGroup = this.f1216_g) != null) {
            viewGroup.setOnTouchListener(null);
        }
        this.f1215_f = true;
        this.f1211_b.mo1123_e(i);
        C1522_f c1522_f = this.f1212_c;
        c1522_f.f913_v = _obVar;
        boolean zM653_q = c1522_f.m653_q();
        C1522_f c1522_f2 = this.f1212_c;
        if (zM653_q) {
            i = 0;
        }
        _mt.m977_a(view, c1522_f2, i);
        if (this.f1212_c.f869_A && adInteractionListener != null) {
            adInteractionListener.onAdClicked();
        }
        _b3.m448_a(view.getContext(), this.f1212_c, this.f1211_b);
    }

    /* JADX INFO: renamed from: _a */
    public final void m718_a() {
        List<Integer> list;
        C1522_f c1522_f = this.f1212_c;
        if (c1522_f == null) {
            return;
        }
        C1587_i c1587_i = c1522_f.f910_s;
        this.f1218_i = c1587_i;
        if (c1587_i == null) {
            return;
        }
        boolean zM769_d = c1587_i.m769_d();
        this.f1219_j = zM769_d;
        this.f1220_k = this.f1218_i.m766_b(zM769_d);
        List<Integer> list2 = this.f1218_i.f1347_g;
        boolean z = false;
        this.f1221_l = list2 != null && list2.contains(5);
        this.f1218_i.getClass();
        this.f1222_m = this.f1218_i.m770_d(this.f1219_j);
        this.f1223_n = this.f1218_i.m768_c(this.f1219_j);
        C1587_i c1587_i2 = this.f1218_i;
        this.f1224_o = c1587_i2.f1350_j;
        if (this.f1219_j && (list = c1587_i2.f1347_g) != null && list.contains(4)) {
            z = true;
        }
        this.f1225_p = z;
    }

    /* JADX INFO: renamed from: _a */
    public final void m719_a(Context context, boolean z) {
        if (m725_b(true)) {
            _n7 _n7VarM997_a = _n7.m997_a(this.f1213_d, z, this.f1218_i);
            this.f1209_A.set(true);
            _n8.m998_a(context, new _gr(this, _n7VarM997_a, true), _n7VarM997_a);
            return;
        }
        if (this.f1221_l) {
            C1587_i c1587_i = this.f1218_i;
            if (c1587_i == null || c1587_i.f1354_n || !this.f1231_v.get()) {
                C1587_i c1587_i2 = this.f1218_i;
                if ((c1587_i2 == null || !c1587_i2.f1354_n) && !(!this.f1215_f)) {
                    return;
                }
                _n7 _n7VarM996_a = _n7.m996_a(this.f1213_d, c1587_i2);
                this.f1209_A.set(true);
                _n8.m998_a(context, new _gr(this, _n7VarM996_a, false), _n7VarM996_a);
                return;
            }
            return;
        }
        _n8.m999_a(this.f1213_d);
    }
}
