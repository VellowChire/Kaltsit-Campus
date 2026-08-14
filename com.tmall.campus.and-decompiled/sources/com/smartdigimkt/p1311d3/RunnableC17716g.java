package com.smartdigimkt.p1311d3;

import com.smartdigimkt.p1331g3.C17980d;
import com.smartdigimkt.p1331g3.C17987k;
import com.smartdigimkt.p1337h3.C18017b;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19240d;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.smartdigimkt.d3.g */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17716g implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17722m f65578a;

    public RunnableC17716g(C17722m c17722m) {
        this.f65578a = c17722m;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C17722m c17722m = this.f65578a;
        String str = c17722m.f65595a;
        synchronized (c17722m.f65600f) {
            try {
                if (!this.f65578a.f65603i) {
                    C17987k c17987kM76979a = C17987k.m76979a(C17980d.m76955a(C19229g.m78213f().m78225d()));
                    String str2 = this.f65578a.f65595a;
                    c17987kM76979a.m76981c();
                    ArrayList<C18017b> arrayListM76982d = c17987kM76979a.m76982d();
                    if (arrayListM76982d != null) {
                        for (C18017b c18017b : arrayListM76982d) {
                            if (!this.f65578a.f65599e.containsKey(c18017b.f66611a)) {
                                this.f65578a.f65599e.put(c18017b.f66611a, new C17711b(AbstractC19240d.m78247a(c18017b.f66612b), c18017b.f66611a, false, c18017b.f66614d, c18017b.f66613c == 1, null));
                                String str3 = this.f65578a.f65595a;
                                Thread.currentThread().getName();
                                ((C17711b) this.f65578a.f65599e.get(c18017b.f66611a)).toString();
                            }
                        }
                    }
                }
            } finally {
            }
        }
    }
}
