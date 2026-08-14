package com.smartdigimkt.p1425w;

import android.text.TextUtils;
import com.smartdigimkt.p1308d0.C17639l;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1419v.AbstractC19070p;
import com.smartdigimkt.p1419v.C19064j;
import com.smartdigimkt.p1437y.AbstractC19210e;

/* JADX INFO: renamed from: com.smartdigimkt.w.p */
/* JADX INFO: loaded from: classes6.dex */
public final class C19142p extends AbstractC19128b {
    public C19142p(C19127a c19127a) {
        super(c19127a);
    }

    /* JADX INFO: renamed from: b */
    public final C19145s m78083b() {
        C19145s c19145sM78076a;
        AbstractC18074c abstractC18074c = this.f70456c;
        String str = abstractC18074c != null ? abstractC18074c.f66763Y : "";
        if (TextUtils.isEmpty(str)) {
            return new C19145s(false);
        }
        C17639l c17639l = this.f70458e.f70495b;
        if (c17639l == null) {
            return new C19145s(false);
        }
        C19131e c19131e = this.f70459f;
        if (c19131e != null) {
            c19131e.mo77038b();
            this.f70459f.mo77035a();
        }
        if (!TextUtils.isEmpty(this.f70456c.f66781m) && (c19145sM78076a = m78076a(c17639l)) != null) {
            return c19145sM78076a;
        }
        C19064j c19064jM78176a = AbstractC19210e.m78176a(this.f70455b, this.f70457d, this.f70456c, str);
        if (c19064jM78176a.f70286a != 0) {
            AbstractC19029h.m77917a(this.f70457d, this.f70456c, str, "0", 2, 0, c19064jM78176a.f70287b);
            return new C19145s(false);
        }
        AbstractC19070p.m77975a(this.f70455b, this.f70456c);
        C19144r c19144r = this.f70458e;
        if (c19144r != null) {
            c19144r.m78084a();
        }
        C19131e c19131e2 = this.f70459f;
        if (c19131e2 != null) {
            c19131e2.mo77039c();
        }
        AbstractC19029h.m77917a(this.f70457d, this.f70456c, str, "1", 2, 0, c19064jM78176a.f70287b);
        return new C19145s(true);
    }
}
