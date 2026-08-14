package p007cj.mobile;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import p007cj.mobile.adsdk.lib.core.model.AdErrorImpl;
import p007cj.mobile.adsdk.lib.model.AdError;
import p007cj.mobile.adsdk.lib.utils.Logger;

/* JADX INFO: renamed from: cj.mobile._1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1440_1 implements _b4<C1691_r> {

    /* JADX INFO: renamed from: _a */
    public final InterfaceC1693_t f198_a;

    /* JADX INFO: renamed from: _b */
    public AtomicInteger f199_b;

    /* JADX INFO: renamed from: _c */
    public AtomicBoolean f200_c = new AtomicBoolean();

    /* JADX INFO: renamed from: _d */
    public _b4<C1691_r> f201_d;

    public C1440_1(InterfaceC1693_t interfaceC1693_t, int i, _b4 _b4Var) {
        this.f198_a = interfaceC1693_t;
        this.f199_b = new AtomicInteger(i);
        this.f201_d = _b4Var;
    }

    /* JADX INFO: renamed from: _a */
    public final void m368_a(InterfaceC1693_t interfaceC1693_t, AdError adError) {
        boolean z;
        C1691_r c1691_r;
        if (adError != null) {
            _b4<C1691_r> _b4Var = this.f201_d;
            if (_b4Var != null) {
                _b4Var.onError(adError);
                return;
            }
            return;
        }
        _b4<C1691_r> _b4Var2 = this.f201_d;
        if (_b4Var2 != null) {
            _al _alVar = (_al) interfaceC1693_t;
            synchronized (_alVar.f273_b) {
                try {
                    z = false;
                    if (_alVar.f273_b.isEmpty()) {
                        c1691_r = null;
                    } else {
                        c1691_r = (C1691_r) _alVar.f273_b.remove(0);
                        z = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z) {
                _alVar.m404_b();
            }
            _b4Var2.mo369_a(c1691_r);
        }
    }

    @Override // p007cj.mobile._b4
    public final void onError(AdError adError) {
        if (this.f199_b.decrementAndGet() == 0 && this.f200_c.compareAndSet(false, true)) {
            InterfaceC1693_t interfaceC1693_t = this.f198_a;
            if (adError == null) {
                adError = new AdErrorImpl(10001, AdError.ERROR_NO_AD_STR, (Object) null);
            }
            m368_a(interfaceC1693_t, adError);
        }
    }

    @Override // p007cj.mobile._b4
    /* JADX INFO: renamed from: _a */
    public final void mo369_a(C1691_r c1691_r) {
        C1691_r c1691_r2 = c1691_r;
        this.f199_b.decrementAndGet();
        if (c1691_r2 != null) {
            _al _alVar = (_al) this.f198_a;
            if (_alVar.f275_d.get()) {
                synchronized (_alVar.f273_b) {
                    _alVar.f273_b.add(c1691_r2);
                }
                _alVar.m404_b();
            } else {
                synchronized (_alVar.f272_a) {
                    _alVar.f272_a.add(c1691_r2);
                }
                Logger.m1205e("AdPool 初始化未完成");
            }
        }
        if (this.f200_c.compareAndSet(false, true)) {
            m368_a(this.f198_a, null);
        }
    }
}
