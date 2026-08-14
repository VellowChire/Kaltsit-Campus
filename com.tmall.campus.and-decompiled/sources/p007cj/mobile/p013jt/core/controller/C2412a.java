package p007cj.mobile.p013jt.core.controller;

import java.util.ArrayList;
import java.util.Iterator;
import p007cj.mobile.p013jt.core.interfaces.AbstractC2437m;
import p007cj.mobile.p013jt.core.modle.C2468g0;

/* JADX INFO: renamed from: cj.mobile.jt.core.controller.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2412a {

    /* JADX INFO: renamed from: a */
    public ArrayList f3527a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public C2468g0 f3528b;

    /* JADX INFO: renamed from: a */
    public final void m1624a() {
        this.f3528b = null;
        try {
            ArrayList arrayList = this.f3527a;
            this.f3527a = null;
            if (arrayList == null || arrayList.size() <= 0) {
                return;
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((AbstractC2437m) it.next()).mo1656i();
            }
            arrayList.clear();
        } catch (Throwable unused) {
        }
    }
}
