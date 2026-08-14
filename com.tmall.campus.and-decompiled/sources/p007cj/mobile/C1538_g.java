package p007cj.mobile;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: cj.mobile._g */
/* JADX INFO: loaded from: classes.dex */
public final class C1538_g implements _a5 {

    /* JADX INFO: renamed from: _a */
    public final CopyOnWriteArraySet f1044_a = new CopyOnWriteArraySet();

    @Override // p007cj.mobile._a5
    /* JADX INFO: renamed from: _a */
    public final void mo380_a() {
        Iterator it = this.f1044_a.iterator();
        while (it.hasNext()) {
            ((_a5) it.next()).mo380_a();
        }
    }

    @Override // p007cj.mobile._a5
    /* JADX INFO: renamed from: _b */
    public final void mo381_b() {
        Iterator it = this.f1044_a.iterator();
        while (it.hasNext()) {
            ((_a5) it.next()).mo381_b();
        }
    }
}
