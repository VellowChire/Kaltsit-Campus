package com.smartdigimkt.p1425w;

import android.text.TextUtils;
import com.smartdigimkt.p1290a3.C17487a;
import com.smartdigimkt.p1308d0.C17629b;
import com.smartdigimkt.p1308d0.C17632e;
import com.smartdigimkt.p1308d0.C17639l;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1407t.C18932l;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1419v.AbstractC19070p;
import com.smartdigimkt.p1419v.AbstractC19080z;
import com.smartdigimkt.p1419v.C19064j;
import com.smartdigimkt.p1429w3.C19175c;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1437y.AbstractC19210e;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.smartdigimkt.w.k */
/* JADX INFO: loaded from: classes6.dex */
public final class C19137k extends AbstractC19128b {

    /* JADX INFO: renamed from: h */
    public C19175c f70482h;

    /* JADX INFO: renamed from: i */
    public long f70483i;

    /* JADX INFO: renamed from: j */
    public WeakReference f70484j;

    /* JADX INFO: renamed from: k */
    public C19133g f70485k;

    public C19137k(C19127a c19127a) {
        super(c19127a);
        this.f70483i = 0L;
    }

    /* JADX INFO: renamed from: b */
    public final C19145s m78082b() {
        C19144r c19144r;
        C19145s c19145sM78076a;
        C19144r c19144r2 = this.f70458e;
        if (c19144r2 == null) {
            return new C19145s(false);
        }
        C17639l c17639l = c19144r2.f70495b;
        if (c17639l == null) {
            return new C19145s(false);
        }
        c17639l.f65420i = new C17629b();
        C17632e c17632eM78075a = m78075a();
        c17639l.f65420i.f65380a = c17632eM78075a != null ? c17632eM78075a.f65397b : "";
        AbstractC19070p.m77974a(23, this.f70456c, c17639l);
        if (!TextUtils.isEmpty(this.f70456c.f66781m) && this.f70456c.f66783o == 1 && (c19145sM78076a = m78076a(c17639l)) != null) {
            return c19145sM78076a;
        }
        if (!TextUtils.isEmpty(this.f70456c.f66779k)) {
            String str = this.f70456c.f66779k;
            String str2 = this.f70457d.f66593f;
            String strReplaceAll = str.replaceAll("\\{req_id\\}", str2 != null ? str2 : "");
            C17487a.m76478a().getClass();
            C19064j c19064jM78176a = AbstractC19210e.m78176a(this.f70455b, this.f70457d, this.f70456c, strReplaceAll);
            int i = c19064jM78176a.f70286a;
            if (i == 0) {
                c17639l.f65420i.f65381b = 1;
            } else if (i != 1) {
                c17639l.f65420i.f65381b = 3;
            } else {
                c17639l.f65420i.f65381b = 2;
            }
            if (i == 0) {
                AbstractC18074c abstractC18074c = this.f70456c;
                if (abstractC18074c.f66783o == 1) {
                    AbstractC19070p.m77975a(this.f70455b, abstractC18074c);
                }
                AbstractC18075d abstractC18075d = this.f70456c.f66791w;
                boolean z = abstractC18075d == null || abstractC18075d.f66824J1 != 1;
                C19144r c19144r3 = this.f70458e;
                if (c19144r3 != null) {
                    c19144r3.m78084a();
                }
                C19202e.m78157a().m78163a(new RunnableC19138l(new C19139m(this.f70456c, this.f70457d, strReplaceAll, c17639l, this.f70458e)), 1000L, 2);
                AbstractC19029h.m77917a(this.f70457d, this.f70456c, strReplaceAll, "1", 0, 0, c19064jM78176a.f70287b);
                C19131e c19131e = this.f70459f;
                if (c19131e != null) {
                    c19131e.mo77038b();
                    this.f70459f.mo77035a();
                    this.f70459f.mo77036a(true);
                    this.f70459f.mo77039c();
                }
                C18932l.m77862a().f69945j = new C19134h(this);
                if (z && (c19144r = this.f70458e) != null) {
                    c19144r.m78085b();
                }
                if (AbstractC19080z.m77996f(this.f70456c, this.f70457d) != 1) {
                    AbstractC18074c abstractC18074c2 = this.f70456c;
                    String str3 = abstractC18074c2.f66780l;
                    int i2 = abstractC18074c2.f66783o;
                    this.f70483i = System.currentTimeMillis();
                    C18932l c18932lM77862a = C18932l.m77862a();
                    c18932lM77862a.f69946k = new C19136j(this, str3, strReplaceAll, i2);
                    c18932lM77862a.f69947l = false;
                }
                return new C19145s(true);
            }
            C17487a.m76478a().getClass();
            if (c19064jM78176a.f70286a == 1) {
                AbstractC19070p.m77974a(29, this.f70456c, c17639l);
            } else {
                AbstractC19070p.m77974a(28, this.f70456c, c17639l);
            }
            AbstractC19029h.m77917a(this.f70457d, this.f70456c, strReplaceAll, "0", 0, c19064jM78176a.f70286a, c19064jM78176a.f70287b);
        }
        return new C19145s(false);
    }
}
