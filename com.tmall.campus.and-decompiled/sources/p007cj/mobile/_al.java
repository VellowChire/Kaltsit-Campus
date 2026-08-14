package p007cj.mobile;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import p007cj.mobile.InterfaceC1693_t;

/* JADX INFO: loaded from: classes.dex */
public final class _al implements InterfaceC1693_t {

    /* JADX INFO: renamed from: _a */
    public final ArrayList f272_a = new ArrayList();

    /* JADX INFO: renamed from: _b */
    public final ArrayList f273_b = new ArrayList();

    /* JADX INFO: renamed from: _c */
    public final ArrayList f274_c = new ArrayList();

    /* JADX INFO: renamed from: _d */
    public final AtomicBoolean f275_d = new AtomicBoolean();

    /* JADX INFO: renamed from: _e */
    public volatile boolean f276_e = false;

    /* JADX INFO: renamed from: _a */
    public final void m403_a() {
        if (this.f276_e || this.f275_d.get()) {
            return;
        }
        this.f276_e = true;
        this.f275_d.compareAndSet(false, true);
    }

    /* JADX INFO: renamed from: _b */
    public final void m404_b() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        synchronized (this.f274_c) {
            arrayList.addAll(this.f274_c);
        }
        synchronized (this.f273_b) {
            arrayList2.addAll(this.f273_b);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC1693_t._a) it.next()).m1102_a();
        }
    }
}
