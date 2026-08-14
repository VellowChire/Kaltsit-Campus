package p007cj.mobile;

import android.util.SparseArray;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedList;
import p007cj.mobile.adsdk.lib.doodle.AbstractC1940_c;
import p007cj.mobile.adsdk.lib.doodle.C1941_d;

/* JADX INFO: loaded from: classes.dex */
public final class _fm {

    /* JADX INFO: renamed from: _a */
    public static final SparseArray<C1532_a> f1025_a = new SparseArray<>();

    /* JADX INFO: renamed from: cj.mobile._fm$_a */
    public static class C1532_a {

        /* JADX INFO: renamed from: _a */
        public final LinkedList<WeakReference<AbstractC1940_c>> f1026_a = new LinkedList<>();

        /* JADX INFO: renamed from: _a */
        public final void m685_a(AbstractC1940_c abstractC1940_c) {
            Iterator<WeakReference<AbstractC1940_c>> itDescendingIterator = this.f1026_a.descendingIterator();
            while (itDescendingIterator.hasNext()) {
                AbstractC1940_c abstractC1940_c2 = itDescendingIterator.next().get();
                if (abstractC1940_c2 == null || abstractC1940_c2 == abstractC1940_c) {
                    itDescendingIterator.remove();
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: _a */
    public static synchronized void m684_a(Object obj, int i) {
        C1941_d._a _aVar;
        if (obj == null) {
            return;
        }
        try {
            int iIdentityHashCode = System.identityHashCode(obj);
            SparseArray<C1532_a> sparseArray = f1025_a;
            int iIndexOfKey = sparseArray.indexOfKey(iIdentityHashCode);
            if (iIndexOfKey >= 0) {
                C1532_a c1532_aValueAt = sparseArray.valueAt(iIndexOfKey);
                if (i == 3) {
                    sparseArray.removeAt(iIndexOfKey);
                }
                Iterator<WeakReference<AbstractC1940_c>> it = c1532_aValueAt.f1026_a.iterator();
                while (it.hasNext()) {
                    AbstractC1940_c abstractC1940_c = it.next().get();
                    if (abstractC1940_c != null && !abstractC1940_c.f2516_d.get() && abstractC1940_c.f2515_c != 3) {
                        if (i == 1) {
                            _aVar = abstractC1940_c.f2519_g ? C1941_d.f2522_b : C1941_d.f2521_a;
                            AbstractC1940_c._a _aVar2 = abstractC1940_c.f2513_a;
                            synchronized (_aVar) {
                                try {
                                    LinkedList<Runnable> linkedList = _aVar.f2526_a;
                                    LinkedList<Runnable> linkedList2 = _aVar.f2527_b;
                                    if (!linkedList.isEmpty()) {
                                        Iterator<Runnable> it2 = linkedList.iterator();
                                        while (it2.hasNext()) {
                                            Runnable next = it2.next();
                                            if (next != _aVar2 && (!(next instanceof C1941_d._c) || ((C1941_d._c) next).f2533_a != _aVar2)) {
                                            }
                                            it2.remove();
                                            linkedList2.offer(next);
                                        }
                                    }
                                } finally {
                                }
                            }
                        } else if (i == 2) {
                            _aVar = abstractC1940_c.f2519_g ? C1941_d.f2522_b : C1941_d.f2521_a;
                            AbstractC1940_c._a _aVar3 = abstractC1940_c.f2513_a;
                            synchronized (_aVar) {
                                try {
                                    LinkedList<Runnable> linkedList3 = _aVar.f2527_b;
                                    LinkedList<Runnable> linkedList4 = _aVar.f2526_a;
                                    if (!linkedList3.isEmpty()) {
                                        Iterator<Runnable> it3 = linkedList3.iterator();
                                        while (it3.hasNext()) {
                                            Runnable next2 = it3.next();
                                            if (next2 != _aVar3 && (!(next2 instanceof C1941_d._c) || ((C1941_d._c) next2).f2533_a != _aVar3)) {
                                            }
                                            it3.remove();
                                            linkedList4.offer(next2);
                                        }
                                    }
                                } finally {
                                }
                            }
                        } else if (i == 3) {
                            abstractC1940_c.f2518_f = 0;
                            abstractC1940_c.f2516_d.set(true);
                            try {
                                abstractC1940_c.f2513_a.cancel(true);
                            } catch (Throwable unused) {
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
