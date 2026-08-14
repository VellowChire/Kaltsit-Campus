package com.anythink.core.common.p205w;

import com.anythink.core.common.p121h.C4605ad;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.common.p202v.C5197k;
import com.anythink.core.common.p202v.C5201o;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.anythink.core.common.w.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C5243i {

    /* JADX INFO: renamed from: a */
    private List<C4652bx> f18036a;

    public C5243i(List<C4652bx> list) {
        ArrayList arrayList = new ArrayList();
        this.f18036a = arrayList;
        if (list != null) {
            arrayList.addAll(list);
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized List<C4652bx> m14941a() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        arrayList.addAll(this.f18036a);
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m14942a(C4652bx c4652bx) {
        List<C4652bx> list = this.f18036a;
        if (list != null) {
            if (list.size() == 0) {
                c4652bx.m9587L(0);
                this.f18036a.add(c4652bx);
                m14939a(c4652bx, 0, null);
                return;
            }
            for (int i = 0; i < this.f18036a.size(); i++) {
                C4652bx c4652bx2 = this.f18036a.get(i);
                if (C5197k.m14479a(c4652bx, c4652bx2) < 0) {
                    c4652bx.m9587L(i);
                    this.f18036a.add(i, c4652bx);
                    m14939a(c4652bx, i, c4652bx2);
                    int i2 = i + 1;
                    List<C4652bx> list2 = this.f18036a;
                    if (list2 != null && i2 < list2.size()) {
                        while (i2 < list2.size()) {
                            C4652bx c4652bx3 = list2.get(i2);
                            if (c4652bx3 != null) {
                                c4652bx3.m9587L(i2);
                            }
                            i2++;
                        }
                    }
                    return;
                }
            }
            c4652bx.m9587L(this.f18036a.size());
            this.f18036a.add(c4652bx);
            m14939a(c4652bx, this.f18036a.size() - 1, null);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m14938a(int i, List<C4652bx> list) {
        if (list != null && i < list.size()) {
            while (i < list.size()) {
                C4652bx c4652bx = list.get(i);
                if (c4652bx != null) {
                    c4652bx.m9587L(i);
                }
                i++;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m14939a(C4652bx c4652bx, int i, C4652bx c4652bx2) {
        C4605ad c4605adM9612Y;
        C4605ad c4605adM9612Y2;
        if (c4652bx.m9827w() && (c4605adM9612Y2 = c4652bx.m9612Y()) != null) {
            if (c4652bx2 != null) {
                c4605adM9612Y2.m8857a(c4652bx2, C5201o.m14603a(c4652bx2));
            } else {
                c4605adM9612Y2.m8857a(c4652bx, m14940b(c4652bx));
            }
        }
        if (i > 0) {
            C4652bx c4652bx3 = this.f18036a.get(i - 1);
            if (!c4652bx3.m9827w() || (c4605adM9612Y = c4652bx3.m9612Y()) == null) {
                return;
            }
            c4605adM9612Y.m8857a(c4652bx, C5201o.m14603a(c4652bx));
        }
    }

    /* JADX INFO: renamed from: b */
    private static double m14940b(C4652bx c4652bx) {
        if (c4652bx.m9720bh() == 2) {
            return 0.0d;
        }
        return C5201o.m14603a(c4652bx);
    }
}
