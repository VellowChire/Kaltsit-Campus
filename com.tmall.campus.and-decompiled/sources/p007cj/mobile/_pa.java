package p007cj.mobile;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import p007cj.mobile.adsdk.lib.interf.PtgAd;
import p007cj.mobile.adsdk.lib.model.AdSlot;

/* JADX INFO: loaded from: classes.dex */
public final class _pa {

    /* JADX INFO: renamed from: _e */
    public static final _pa f2348_e = new _pa();

    /* JADX INFO: renamed from: _a */
    public final WeakHashMap f2349_a = new WeakHashMap();

    /* JADX INFO: renamed from: _b */
    public final WeakHashMap f2350_b = new WeakHashMap();

    /* JADX INFO: renamed from: _c */
    public final WeakHashMap f2351_c = new WeakHashMap();

    /* JADX INFO: renamed from: _d */
    public final _a8 f2352_d = new _a8();

    /* JADX INFO: renamed from: _a */
    public final void m1096_a(AdSlot adSlot, PtgAd ptgAd) {
        if (adSlot == null || ptgAd == null) {
            return;
        }
        C1697_x c1697_xM1098_b = m1098_b(adSlot);
        ArrayList arrayList = new ArrayList();
        synchronized (this.f2349_a) {
            try {
                List list = (List) this.f2349_a.get(c1697_xM1098_b);
                if (list != null) {
                    arrayList.addAll(list);
                }
            } finally {
            }
        }
        _if _ifVar = null;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                _if _ifVar2 = (_if) it.next();
                WeakReference<PtgAd> weakReference = _ifVar2.f1395_c;
                if ((weakReference != null ? weakReference.get() : null) == ptgAd) {
                    _ifVar = _ifVar2;
                    break;
                }
            }
        }
        if (_ifVar == null) {
            _if _ifVar3 = new _if(c1697_xM1098_b, ptgAd);
            synchronized (this.f2349_a) {
                try {
                    List arrayList2 = (List) this.f2349_a.get(c1697_xM1098_b);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(_ifVar3);
                    this.f2349_a.put(c1697_xM1098_b, arrayList2);
                } finally {
                }
            }
            synchronized (this.f2350_b) {
                this.f2350_b.put(ptgAd, c1697_xM1098_b);
            }
        }
    }

    /* JADX INFO: renamed from: _a */
    public final boolean m1097_a(AdSlot adSlot) {
        synchronized (this.f2351_c) {
            if (adSlot != null) {
                try {
                    if (this.f2351_c.containsKey(adSlot)) {
                        return true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: _b */
    public final C1697_x m1098_b(AdSlot adSlot) {
        C1697_x c1697_x;
        if (adSlot instanceof C1697_x) {
            C1697_x c1697_x2 = (C1697_x) adSlot;
            c1697_x = c1697_x2;
            adSlot = c1697_x2.f2438_X.get();
        } else {
            c1697_x = null;
        }
        synchronized (this.f2351_c) {
            if (adSlot != null) {
                try {
                    if (!this.f2351_c.containsKey(adSlot)) {
                        c1697_x = new C1697_x(this.f2352_d, adSlot, new _p7());
                        this.f2351_c.put(adSlot, c1697_x);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c1697_x;
    }
}
