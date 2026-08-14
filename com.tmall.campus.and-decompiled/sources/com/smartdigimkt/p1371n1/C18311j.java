package com.smartdigimkt.p1371n1;

import android.view.View;
import com.smartdigimkt.p1308d0.C17630c;
import com.smartdigimkt.p1308d0.C17639l;
import com.smartdigimkt.p1359l1.C18183t;
import com.smartdigimkt.p1359l1.InterfaceC18164a;
import com.smartdigimkt.p1361l3.C18190a;
import com.smartdigimkt.p1377o1.C18395d;
import com.smartdigimkt.p1377o1.RunnableC18394c;
import com.smartdigimkt.p1419v.AbstractC19070p;
import com.smartdigimkt.p1429w3.AbstractC19173a;
import com.smartdigimkt.p1435x3.C19202e;
import java.util.Date;

/* JADX INFO: renamed from: com.smartdigimkt.n1.j */
/* JADX INFO: loaded from: classes6.dex */
public final class C18311j extends AbstractC19173a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18314m f67899a;

    public C18311j(C18314m c18314m) {
        this.f67899a = c18314m;
    }

    @Override // com.smartdigimkt.p1429w3.AbstractC19173a
    public final void recordImpression(View view) {
        C18314m c18314m = this.f67899a;
        if (c18314m.f67906k) {
            return;
        }
        C18313l c18313l = c18314m.f67910o;
        if (c18313l != null) {
            c18313l.m76931a(114);
        }
        c18314m.f67906k = true;
        C18395d c18395dM77391a = C18395d.m77391a(c18314m.f67884a);
        C18190a c18190a = c18314m.f67888e;
        c18395dM77391a.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = c18395dM77391a.f68087b.format(new Date(jCurrentTimeMillis));
        C17630c c17630cM77392a = c18395dM77391a.m77392a(c18190a);
        if (c17630cM77392a.f65388f.equals(str)) {
            c17630cM77392a.f65386d++;
        } else {
            c17630cM77392a.f65386d = 1;
            c17630cM77392a.f65388f = str;
        }
        c17630cM77392a.f65387e = jCurrentTimeMillis;
        C19202e.m78157a().m78165c(new RunnableC18394c(c18395dM77391a, c17630cM77392a));
        AbstractC19070p.m77974a(8, c18314m.f67888e, new C17639l(c18314m.f67885b, ""));
        InterfaceC18164a interfaceC18164a = c18314m.f67902g;
        if (interfaceC18164a != null) {
            interfaceC18164a.onAdShow(new C18183t());
        }
    }
}
