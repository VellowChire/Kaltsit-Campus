package p007cj.mobile;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import p007cj.mobile.adsdk.lib.interf.PtgAd;

/* JADX INFO: loaded from: classes.dex */
public final class _if implements _p6<PtgAd> {

    /* JADX INFO: renamed from: _a */
    public final _p7 f1393_a;

    /* JADX INFO: renamed from: _b */
    public ArrayList f1394_b = new ArrayList();

    /* JADX INFO: renamed from: _c */
    public WeakReference<PtgAd> f1395_c;

    public _if(C1697_x c1697_x, PtgAd ptgAd) {
        new WeakReference(c1697_x);
        this.f1395_c = new WeakReference<>(ptgAd);
        _p7 _p7Var = new _p7();
        this.f1393_a = _p7Var;
        _p7Var.m1090_a(c1697_x, this);
    }

    @Override // p007cj.mobile._p6
    /* JADX INFO: renamed from: _a */
    public final _p6 mo383_a(_p8 _p8Var) {
        synchronized (this.f1394_b) {
            try {
                if (!this.f1394_b.contains(_p8Var)) {
                    this.f1394_b.add(_p8Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f1393_a.m1091_a(_p8Var);
        return this;
    }

    @Override // p007cj.mobile._p6
    /* JADX INFO: renamed from: _r */
    public final _p7 mo384_r() {
        return this.f1393_a;
    }
}
