package p007cj.mobile.adsdk.lib.doodle;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.concurrent.FutureTask;
import p007cj.mobile._b0;
import p007cj.mobile.adsdk.lib.doodle.C1941_d;

/* JADX INFO: renamed from: cj.mobile.adsdk.lib.doodle._e */
/* JADX INFO: loaded from: classes.dex */
public final class C1942_e extends C1941_d._c {

    /* JADX INFO: renamed from: _c */
    public final /* synthetic */ _b0 f2535_c;

    /* JADX INFO: renamed from: _d */
    public final /* synthetic */ C1941_d._b f2536_d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1942_e(C1941_d._b _bVar, FutureTask futureTask, boolean z, _b0 _b0Var) {
        super(futureTask, z);
        this.f2536_d = _bVar;
        this.f2535_c = _b0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f2533_a.run();
            C1941_d._b _bVar = this.f2536_d;
            _b0 _b0Var = this.f2535_c;
            synchronized (_bVar) {
                try {
                    HashSet hashSet = C1941_d._b.f2531_a;
                    hashSet.remove(_b0Var);
                    HashMap map = C1941_d._b.f2532_b;
                    LinkedList linkedList = (LinkedList) map.get(_b0Var);
                    if (linkedList != null) {
                        C1941_d._c _cVar = (C1941_d._c) linkedList.poll();
                        if (_cVar == null) {
                            map.remove(_b0Var);
                        } else {
                            hashSet.add(_b0Var);
                            (_cVar.f2534_b ? C1941_d.f2522_b : C1941_d.f2521_a).execute(_cVar);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            C1941_d._b _bVar2 = this.f2536_d;
            _b0 _b0Var2 = this.f2535_c;
            synchronized (_bVar2) {
                try {
                    HashSet hashSet2 = C1941_d._b.f2531_a;
                    hashSet2.remove(_b0Var2);
                    HashMap map2 = C1941_d._b.f2532_b;
                    LinkedList linkedList2 = (LinkedList) map2.get(_b0Var2);
                    if (linkedList2 != null) {
                        C1941_d._c _cVar2 = (C1941_d._c) linkedList2.poll();
                        if (_cVar2 != null) {
                            hashSet2.add(_b0Var2);
                            (_cVar2.f2534_b ? C1941_d.f2522_b : C1941_d.f2521_a).execute(_cVar2);
                        } else {
                            map2.remove(_b0Var2);
                        }
                    }
                    throw th2;
                } finally {
                }
            }
        }
    }
}
