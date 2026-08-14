package p007cj.mobile;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class _p7 {

    /* JADX INFO: renamed from: _a */
    public final WeakHashMap f2345_a = new WeakHashMap();

    /* JADX INFO: renamed from: _b */
    public final WeakHashMap f2346_b = new WeakHashMap();

    /* JADX INFO: renamed from: _c */
    public WeakReference<_p6<?>> f2347_c;

    /* JADX INFO: renamed from: cj.mobile._p7$_a */
    public static class C1689_a {
    }

    /* JADX INFO: renamed from: _a */
    public final void m1090_a(_p6<?> _p6Var, _p6<?> _p6Var2) {
        WeakReference<_p6<?>> weakReference = this.f2347_c;
        if (weakReference == null || weakReference.get() == null || this.f2347_c.get() == _p6Var) {
            if (this.f2347_c == null) {
                this.f2347_c = new WeakReference<>(_p6Var);
            }
            if (_p6Var != null && _p6Var.mo384_r() != null) {
                _p7 _p7VarMo384_r = _p6Var.mo384_r();
                if (_p6Var2 != null) {
                    synchronized (_p7VarMo384_r.f2345_a) {
                        try {
                            if (!_p7VarMo384_r.f2345_a.containsKey(_p6Var2)) {
                                _p7VarMo384_r.f2345_a.put(_p6Var2, new C1689_a());
                            }
                        } finally {
                        }
                    }
                } else {
                    _p7VarMo384_r.getClass();
                }
            }
            synchronized (this.f2346_b) {
                try {
                    if (!this.f2346_b.containsKey(_p6Var2)) {
                        this.f2346_b.put(_p6Var2, new C1689_a());
                    }
                } finally {
                }
            }
        }
    }

    /* JADX INFO: renamed from: _a */
    public final void m1091_a(_p8 _p8Var) {
        ArrayList arrayList = new ArrayList();
        synchronized (this.f2345_a) {
            arrayList.addAll(this.f2345_a.keySet());
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((_p6) it.next()).mo383_a(_p8Var);
        }
    }
}
