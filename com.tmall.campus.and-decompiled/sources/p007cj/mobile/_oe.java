package p007cj.mobile;

import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;
import p007cj.mobile.adsdk.lib.C1928_e;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.utils.C1976_d;
import p007cj.mobile.adsdk.lib.utils.TextUtil;

/* JADX INFO: loaded from: classes.dex */
public final class _oe implements _hw, Runnable, _a5, _hl<C1617_k> {

    /* JADX INFO: renamed from: _b */
    public final _hw f2249_b;

    /* JADX INFO: renamed from: _c */
    public final _cf f2250_c;

    /* JADX INFO: renamed from: _d */
    public final AtomicLong f2251_d = new AtomicLong(0);

    /* JADX INFO: renamed from: _e */
    public final AtomicLong f2252_e = new AtomicLong(0);

    /* JADX INFO: renamed from: _a */
    public final Handler f2248_a = new Handler(Looper.getMainLooper());

    public _oe(_cf _cfVar, C1928_e c1928_e) {
        this.f2250_c = _cfVar;
        this.f2249_b = c1928_e;
        m1016_c();
    }

    @Override // p007cj.mobile._hl
    /* JADX INFO: renamed from: _a */
    public final void mo754_a(C1617_k c1617_k) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.f2252_e.get();
        if (jCurrentTimeMillis - j >= 2000 && this.f2252_e.compareAndSet(j, jCurrentTimeMillis)) {
            C1976_d.m1230_b(new _od(this));
        }
    }

    @Override // p007cj.mobile._hw
    /* JADX INFO: renamed from: _a */
    public final void mo504_a(String str) {
        this.f2249_b.mo504_a(str);
    }

    @Override // p007cj.mobile._a5
    /* JADX INFO: renamed from: _b */
    public final void mo381_b() {
        _fn _fnVar = _fn.f1027_b;
        _fnVar.getClass();
        if (TextUtil.isEmpty("configUpdate")) {
            return;
        }
        CopyOnWriteArrayList<_hl<C1617_k>> copyOnWriteArrayList = _fnVar.f1028_a.get("configUpdate");
        if (TextUtil.isEmpty(copyOnWriteArrayList)) {
            return;
        }
        copyOnWriteArrayList.remove(this);
    }

    @Override // p007cj.mobile._hw
    /* JADX INFO: renamed from: _b */
    public final void mo505_b(String str) {
        this.f2249_b.mo505_b(str);
    }

    /* JADX INFO: renamed from: _c */
    public final void m1016_c() {
        PtgAdSdk.getAppLifecycleListener().f1044_a.add(this);
        _fn _fnVar = _fn.f1027_b;
        _fnVar.getClass();
        if (TextUtil.isEmpty("configUpdate")) {
            return;
        }
        CopyOnWriteArrayList<_hl<C1617_k>> copyOnWriteArrayList = _fnVar.f1028_a.get("configUpdate");
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            _fnVar.f1028_a.put("configUpdate", copyOnWriteArrayList);
        }
        copyOnWriteArrayList.add(this);
    }

    @Override // p007cj.mobile._hw
    /* JADX INFO: renamed from: _c */
    public final void mo506_c(String str) {
        this.f2249_b.mo506_c(str);
    }

    @Override // java.lang.Runnable
    public final void run() {
        _cf _cfVar = this.f2250_c;
        if (_cfVar != null) {
            _cfVar.f489_a.mo599_a(new _ce(_cfVar, _cfVar, this));
        }
    }

    @Override // p007cj.mobile._a5
    /* JADX INFO: renamed from: _a */
    public final void mo380_a() {
        if (this.f2250_c == null) {
            return;
        }
        try {
            _fn _fnVar = _fn.f1027_b;
            _fnVar.getClass();
            if (!TextUtil.isEmpty("configUpdate")) {
                CopyOnWriteArrayList<_hl<C1617_k>> copyOnWriteArrayList = _fnVar.f1028_a.get("configUpdate");
                if (copyOnWriteArrayList == null) {
                    copyOnWriteArrayList = new CopyOnWriteArrayList<>();
                    _fnVar.f1028_a.put("configUpdate", copyOnWriteArrayList);
                }
                copyOnWriteArrayList.add(this);
            }
            ConcurrentHashMap<String, SharedPreferences> concurrentHashMap = _kj.f1635_a;
            long jM846_b = _kj.m846_b(PtgAdSdk.getContext(), "c_u_t");
            if (jM846_b > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis() - jM846_b;
                if (this.f2251_d.get() > 0 && jCurrentTimeMillis > this.f2251_d.get()) {
                    _cf _cfVar = this.f2250_c;
                    _cfVar.f489_a.mo599_a(new _ce(_cfVar, _cfVar, this));
                    return;
                }
                this.f2251_d.set(this.f2251_d.get() > jCurrentTimeMillis ? this.f2251_d.get() - jCurrentTimeMillis : this.f2251_d.get());
                this.f2248_a.removeCallbacks(this);
                if (this.f2251_d.get() > 0) {
                    this.f2248_a.postDelayed(this, this.f2251_d.get());
                }
            }
        } catch (Exception unused) {
        }
    }

    @Override // p007cj.mobile._hw
    /* JADX INFO: renamed from: _a */
    public final void mo503_a(_cg _cgVar, _ck _ckVar) {
        this.f2249_b.mo503_a(_cgVar, _ckVar);
        if (_ckVar != null) {
            long j = _ckVar.f608_l * 1000;
            if (j == this.f2251_d.get()) {
                return;
            }
            if (j > 0) {
                ConcurrentHashMap<String, SharedPreferences> concurrentHashMap = _kj.f1635_a;
                long jM846_b = _kj.m846_b(PtgAdSdk.getContext(), "c_u_t");
                if (jM846_b > 0) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - jM846_b;
                    if (j > jCurrentTimeMillis) {
                        j -= jCurrentTimeMillis;
                    }
                }
                this.f2251_d.set(j);
            } else {
                this.f2251_d.set(0L);
            }
        }
        this.f2248_a.removeCallbacks(this);
        if (this.f2251_d.get() > 0) {
            this.f2248_a.postDelayed(this, this.f2251_d.get());
        }
    }
}
