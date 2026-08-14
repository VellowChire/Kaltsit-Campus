package com.smartdigimkt.p1419v;

import android.text.TextUtils;
import com.smartdigimkt.p1308d0.C17628a;
import com.smartdigimkt.p1308d0.C17629b;
import com.smartdigimkt.p1308d0.C17632e;
import com.smartdigimkt.p1308d0.C17639l;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1425w.C19131e;
import com.smartdigimkt.p1425w.C19141o;
import com.smartdigimkt.p1425w.C19144r;
import com.smartdigimkt.p1425w.C19145s;
import com.smartdigimkt.p1437y.AbstractC19210e;

/* JADX INFO: renamed from: com.smartdigimkt.v.s */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC19073s implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17639l f70305a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19078x f70306b;

    public RunnableC19073s(C19078x c19078x, C17639l c17639l) {
        this.f70306b = c19078x;
        this.f70305a = c17639l;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C17639l c17639l;
        C19145s c19145s;
        C19141o c19141o = this.f70306b.f70316g;
        C19144r c19144r = c19141o.f70458e;
        if (c19144r == null || (c17639l = c19144r.f70495b) == null) {
            c19145s = new C19145s(false);
        } else {
            c17639l.f65420i = new C17629b();
            C17632e c17632eM78075a = c19141o.m78075a();
            c17639l.f65420i.f65380a = c17632eM78075a != null ? c17632eM78075a.f65397b : "";
            if (TextUtils.isEmpty(c19141o.f70456c.f66785q)) {
                c19145s = new C19145s(false);
            } else {
                String str = c19141o.f70456c.f66785q;
                String str2 = c19141o.f70457d.f66593f;
                String strReplaceAll = str.replaceAll("\\{req_id\\}", str2 != null ? str2 : "");
                if (AbstractC19210e.m78176a(c19141o.f70455b, c19141o.f70457d, c19141o.f70456c, strReplaceAll).f70286a == 0) {
                    C17628a c17628a = c17639l.f65418g;
                    if (c17628a != null) {
                        c17628a.f65368i = true;
                    }
                    C19144r c19144r2 = c19141o.f70458e;
                    if (c19144r2 != null) {
                        c19144r2.m78084a();
                    }
                    AbstractC19029h.m77917a(c19141o.f70457d, c19141o.f70456c, strReplaceAll, "1", 1, 0, "");
                    C19131e c19131e = c19141o.f70459f;
                    if (c19131e != null) {
                        c19131e.mo77038b();
                        c19141o.f70459f.mo77035a();
                        c19141o.f70459f.mo77036a(true);
                        c19141o.f70459f.mo77039c();
                    }
                    c19145s = new C19145s(true);
                } else {
                    AbstractC19029h.m77917a(c19141o.f70457d, c19141o.f70456c, strReplaceAll, "0", 1, 0, "");
                    c19145s = new C19145s(false);
                }
            }
        }
        if (c19145s.f70499a) {
            return;
        }
        C19078x c19078x = this.f70306b;
        int iM77996f = AbstractC19080z.m77996f(c19078x.f70310a, c19078x.f70313d);
        if (iM77996f == 1) {
            this.f70306b.f70318i.m78078a(4, this.f70306b.f70318i.m78080b());
            C19145s c19145sM78082b = this.f70306b.f70317h.m78082b();
            C19078x c19078x2 = this.f70306b;
            AbstractC19029h.m77922a(c19078x2.f70310a, c19078x2.f70313d, 1, c19145sM78082b.f70499a ? 1 : 2);
            return;
        }
        if (iM77996f > 1) {
            C19078x c19078x3 = this.f70306b;
            AbstractC19029h.m77922a(c19078x3.f70310a, c19078x3.f70313d, iM77996f, 0);
        }
        C17639l c17639l2 = this.f70305a;
        if (!c17639l2.f65422k) {
            C19078x c19078x4 = this.f70306b;
            if (c19078x4.f70322m && AbstractC19080z.m77989a(c19078x4.f70310a, c19078x4.f70313d.f66605r, c17639l2, 1)) {
                C19078x c19078x5 = this.f70306b;
                c19078x5.f70323n.openDataConfirmDialog(c19078x5.f70312c, c19078x5.f70310a, c19078x5.f70313d, new C19072r(this));
                return;
            }
        }
        C19078x.m77979a(this.f70306b, this.f70305a);
    }
}
