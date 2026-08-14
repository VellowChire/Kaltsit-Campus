package p007cj.mobile;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import p007cj.mobile.adsdk.lib.utils.TextUtil;

/* JADX INFO: loaded from: classes.dex */
public final class _ja {

    /* JADX INFO: renamed from: _a */
    public final C1522_f f1467_a;

    /* JADX INFO: renamed from: _b */
    public String f1468_b;

    /* JADX INFO: renamed from: _c */
    public View f1469_c;

    /* JADX INFO: renamed from: _d */
    public View f1470_d;

    /* JADX INFO: renamed from: _e */
    public long f1471_e;

    /* JADX INFO: renamed from: _f */
    public C1587_i f1472_f;

    /* JADX INFO: renamed from: _g */
    public boolean f1473_g;

    /* JADX INFO: renamed from: _h */
    public boolean f1474_h;

    /* JADX INFO: renamed from: _i */
    public boolean f1475_i;

    /* JADX INFO: renamed from: _j */
    public boolean f1476_j;

    /* JADX INFO: renamed from: _k */
    public boolean f1477_k;

    /* JADX INFO: renamed from: _l */
    public boolean f1478_l;

    /* JADX INFO: renamed from: _m */
    public boolean f1479_m;

    /* JADX INFO: renamed from: _n */
    public int f1480_n;

    /* JADX INFO: renamed from: _o */
    public InterfaceC1602_b f1481_o;

    /* JADX INFO: renamed from: _t */
    public boolean f1486_t;

    /* JADX INFO: renamed from: _p */
    public final AtomicBoolean f1482_p = new AtomicBoolean(false);

    /* JADX INFO: renamed from: _q */
    public final AtomicBoolean f1483_q = new AtomicBoolean(false);

    /* JADX INFO: renamed from: _r */
    public final AtomicBoolean f1484_r = new AtomicBoolean(false);

    /* JADX INFO: renamed from: _s */
    public final AtomicBoolean f1485_s = new AtomicBoolean(false);

    /* JADX INFO: renamed from: _u */
    public final Handler f1487_u = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: _v */
    public final RunnableC1601_a f1488_v = new RunnableC1601_a();

    /* JADX INFO: renamed from: cj.mobile._ja$_a */
    public class RunnableC1601_a implements Runnable {
        public RunnableC1601_a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            View view = _ja.this.f1470_d;
            if (view != null && view.hasWindowFocus() && _ja.this.m811_b()) {
                _ja.this.f1482_p.set(true);
                _ox.m1074_a(_ja.this.f1470_d, 6);
            }
        }
    }

    /* JADX INFO: renamed from: cj.mobile._ja$_b */
    public interface InterfaceC1602_b {
        /* JADX INFO: renamed from: _a */
        void mo663_a(View view, int i, _ob _obVar);

        /* JADX INFO: renamed from: _a */
        void mo664_a(boolean z);

        /* JADX INFO: renamed from: _b */
        void mo665_b(View view, int i, _ob _obVar);
    }

    public _ja(C1522_f c1522_f, InterfaceC1602_b interfaceC1602_b) {
        this.f1467_a = c1522_f;
        this.f1481_o = interfaceC1602_b;
        if (c1522_f != null) {
            this.f1468_b = c1522_f.m637_a();
        }
    }

    /* JADX INFO: renamed from: _a */
    public final boolean m810_a() {
        C1587_i c1587_i = this.f1472_f;
        if (c1587_i != null && !c1587_i.f1354_n && this.f1485_s.get()) {
            return false;
        }
        C1587_i c1587_i2 = this.f1472_f;
        if (c1587_i2 == null || !c1587_i2.f1354_n) {
            return !this.f1486_t;
        }
        return true;
    }

    /* JADX INFO: renamed from: _b */
    public final boolean m811_b() {
        return _il.m795_a(this.f1468_b) && this.f1476_j && !this.f1482_p.get() && this.f1478_l;
    }

    /* JADX INFO: renamed from: _c */
    public final void m812_c() {
        RunnableC1601_a runnableC1601_a;
        this.f1482_p.set(true);
        this.f1483_q.set(true);
        this.f1484_r.set(true);
        this.f1476_j = false;
        this.f1473_g = false;
        this.f1478_l = false;
        this.f1477_k = false;
        this.f1479_m = false;
        Handler handler = this.f1487_u;
        if (handler != null && (runnableC1601_a = this.f1488_v) != null) {
            handler.removeCallbacks(runnableC1601_a);
        }
        String str = this.f1468_b;
        ConcurrentHashMap<String, Long> concurrentHashMap = _il.f1406_a;
        if (!TextUtils.isEmpty(str)) {
            _il.f1406_a.remove(str);
        }
        _n8.m999_a(this.f1468_b);
    }

    /* JADX INFO: renamed from: _a */
    public final void m808_a(Activity activity) {
        C1522_f c1522_f;
        _n7 _n7VarM997_a;
        _jc _jcVar;
        List<Integer> list;
        if (activity == null || (c1522_f = this.f1467_a) == null) {
            return;
        }
        this.f1471_e = c1522_f.f879_K;
        try {
            ConcurrentHashMap<String, Long> concurrentHashMap = _il.f1406_a;
            if (!(!concurrentHashMap.isEmpty())) {
                C1587_i c1587_i = c1522_f.f910_s;
                this.f1472_f = c1587_i;
                if (c1587_i != null) {
                    boolean zM769_d = c1587_i.m769_d();
                    this.f1476_j = zM769_d;
                    this.f1473_g = this.f1472_f.m770_d(zM769_d);
                    this.f1474_h = this.f1472_f.m767_c();
                    List<Integer> list2 = this.f1472_f.f1347_g;
                    this.f1475_i = list2 != null && list2.contains(5);
                    this.f1477_k = this.f1472_f.m766_b(this.f1476_j);
                    this.f1478_l = this.f1472_f.m768_c(this.f1476_j);
                    C1587_i c1587_i2 = this.f1472_f;
                    this.f1480_n = c1587_i2.f1350_j;
                    this.f1479_m = this.f1476_j && (list = c1587_i2.f1347_g) != null && list.contains(4);
                }
            }
            View view = this.f1469_c;
            if (view != null) {
                view.setEnabled(this.f1473_g || this.f1478_l);
                if (this.f1473_g || this.f1478_l) {
                    this.f1469_c.setOnClickListener(new _j9(this));
                }
            }
            InterfaceC1602_b interfaceC1602_b = this.f1481_o;
            if (interfaceC1602_b != null) {
                interfaceC1602_b.mo664_a(this.f1474_h && m810_a());
            }
            if (this.f1472_f != null && this.f1476_j) {
                String str = this.f1468_b;
                if (!TextUtils.isEmpty(str)) {
                    concurrentHashMap.put(str, Long.valueOf(System.currentTimeMillis()));
                }
                if (m811_b()) {
                    if (1 == this.f1480_n) {
                        _n7VarM997_a = _n7.m997_a(this.f1468_b, true, this.f1472_f);
                        _jcVar = new _jc(this, _n7VarM997_a);
                        _n8.m998_a(activity, _jcVar, _n7VarM997_a);
                    } else if (TextUtil.isEmpty(c1522_f.f881_M)) {
                        long jM763_a = this.f1472_f.m763_a();
                        this.f1487_u.removeCallbacks(this.f1488_v);
                        this.f1487_u.postDelayed(this.f1488_v, jM763_a);
                    }
                } else if (_il.m795_a(this.f1468_b) && this.f1476_j && !this.f1484_r.get() && (this.f1477_k || this.f1478_l)) {
                    _n7VarM997_a = _n7.m997_a(this.f1468_b, false, this.f1472_f);
                    _jcVar = new _jc(this, _n7VarM997_a);
                    _n8.m998_a(activity, _jcVar, _n7VarM997_a);
                } else if (this.f1475_i && m810_a()) {
                    _n7 _n7VarM996_a = _n7.m996_a(this.f1468_b, this.f1472_f);
                    _n8.m998_a(activity, new _jc(this, _n7VarM996_a), _n7VarM996_a);
                }
                if (_il.m795_a(this.f1468_b) && this.f1476_j && !this.f1483_q.get() && this.f1479_m && this.f1470_d != null && _il.m795_a(this.f1468_b) && this.f1476_j && !this.f1483_q.get() && this.f1479_m && !m811_b()) {
                    this.f1470_d.setOnTouchListener(new _jb(this, activity));
                    return;
                }
                return;
            }
            if (this.f1475_i && m810_a()) {
                _n7 _n7VarM996_a2 = _n7.m996_a(this.f1468_b, this.f1472_f);
                _n8.m998_a(activity, new _jc(this, _n7VarM996_a2), _n7VarM996_a2);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: _a */
    public final void m809_a(boolean z) {
        Context context;
        _n7 _n7VarM997_a;
        _jc _jcVar;
        this.f1486_t = z;
        try {
            InterfaceC1602_b interfaceC1602_b = this.f1481_o;
            if (interfaceC1602_b != null) {
                interfaceC1602_b.mo664_a(this.f1474_h && m810_a());
            }
            View view = this.f1469_c;
            if (view == null || view.getContext() == null) {
                return;
            }
            if (m811_b()) {
                if (1 != this.f1480_n) {
                    return;
                }
                context = this.f1469_c.getContext();
                _n7VarM997_a = _n7.m997_a(this.f1468_b, true, this.f1472_f);
                _jcVar = new _jc(this, _n7VarM997_a);
            } else {
                if (!_il.m795_a(this.f1468_b) || !this.f1476_j || this.f1484_r.get() || (!this.f1477_k && !this.f1478_l)) {
                    if (this.f1475_i && m810_a()) {
                        Context context2 = this.f1469_c.getContext();
                        _n7 _n7VarM996_a = _n7.m996_a(this.f1468_b, this.f1472_f);
                        _n8.m998_a(context2, new _jc(this, _n7VarM996_a), _n7VarM996_a);
                        return;
                    }
                    return;
                }
                context = this.f1469_c.getContext();
                _n7VarM997_a = _n7.m997_a(this.f1468_b, false, this.f1472_f);
                _jcVar = new _jc(this, _n7VarM997_a);
            }
            _n8.m998_a(context, _jcVar, _n7VarM997_a);
        } catch (Exception unused) {
        }
    }
}
