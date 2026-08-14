package p007cj.mobile;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.UUID;
import p007cj.mobile.adsdk.lib.model.AdSlot;

/* JADX INFO: renamed from: cj.mobile._x */
/* JADX INFO: loaded from: classes.dex */
public final class C1697_x extends C1696_w implements _p6<AdSlot> {

    /* JADX INFO: renamed from: _U */
    public final _p7 f2435_U;

    /* JADX INFO: renamed from: _V */
    public final LinkedHashSet f2436_V;

    /* JADX INFO: renamed from: _W */
    public final _p6<?> f2437_W;

    /* JADX INFO: renamed from: _X */
    public WeakReference<AdSlot> f2438_X;

    public C1697_x() {
        throw null;
    }

    public C1697_x(_p6<?> _p6Var, AdSlot adSlot, _p7 _p7Var) {
        super(0);
        this.f2436_V = new LinkedHashSet();
        this.f2437_W = _p6Var;
        UUID.randomUUID().toString();
        this.f2435_U = _p7Var;
        adSlot.mo1105_a(this);
        this.f2438_X = new WeakReference<>(adSlot);
        _p7Var.m1090_a(_p6Var, this);
    }

    @Override // p007cj.mobile.C1696_w, p007cj.mobile.adsdk.lib.model.AdSlot
    /* JADX INFO: renamed from: _a */
    public final AdSlot mo1105_a(AdSlot adSlot) {
        super.mo1105_a(adSlot);
        if (adSlot instanceof C1697_x) {
            C1697_x c1697_x = (C1697_x) adSlot;
            c1697_x.getClass();
            c1697_x.f2438_X = this.f2438_X;
            c1697_x.f2436_V.clear();
            c1697_x.f2436_V.addAll(this.f2436_V);
        }
        return adSlot;
    }

    @Override // p007cj.mobile.C1696_w, p007cj.mobile.adsdk.lib.model.AdSlot
    /* JADX INFO: renamed from: _b */
    public final AdSlot mo1113_b(_ci _ciVar) {
        C1697_x c1697_x = new C1697_x(this.f2437_W, super.mo1113_b(_ciVar), this.f2435_U);
        c1697_x.f2438_X = this.f2438_X;
        c1697_x.f2436_V.clear();
        c1697_x.f2436_V.addAll(this.f2436_V);
        return c1697_x;
    }

    @Override // p007cj.mobile._p6
    /* JADX INFO: renamed from: _r */
    public final _p7 mo384_r() {
        return this.f2435_U;
    }

    @Override // p007cj.mobile._p6
    /* JADX INFO: renamed from: _b, reason: merged with bridge method [inline-methods] */
    public final C1697_x mo383_a(_p8 _p8Var) {
        boolean zAdd;
        synchronized (this.f2436_V) {
            try {
                zAdd = !this.f2436_V.contains(_p8Var) ? this.f2436_V.add(_p8Var) : false;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zAdd) {
            boolean z = _p8Var instanceof _pc;
            boolean z2 = _p8Var instanceof _pb;
            _p7 _p7Var = this.f2435_U;
            _p7Var.getClass();
            ArrayList arrayList = new ArrayList();
            synchronized (_p7Var.f2346_b) {
                arrayList.addAll(_p7Var.f2346_b.keySet());
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((_p6) it.next()).mo383_a(_p8Var);
            }
            this.f2435_U.m1091_a(_p8Var);
        }
        return this;
    }
}
