package com.smartdigimkt.p1425w;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.p1308d0.C17628a;
import com.smartdigimkt.p1308d0.C17629b;
import com.smartdigimkt.p1308d0.C17632e;
import com.smartdigimkt.p1308d0.C17639l;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1419v.AbstractC19070p;
import com.smartdigimkt.p1419v.C19079y;
import com.smartdigimkt.p1437y.AbstractC19210e;
import com.smartdigimkt.sdk.api.IOfferClickHandler;

/* JADX INFO: renamed from: com.smartdigimkt.w.b */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC19128b {

    /* JADX INFO: renamed from: a */
    public final String f70454a = C19137k.class.getSimpleName();

    /* JADX INFO: renamed from: b */
    public final Context f70455b;

    /* JADX INFO: renamed from: c */
    public final AbstractC18074c f70456c;

    /* JADX INFO: renamed from: d */
    public final C18016a f70457d;

    /* JADX INFO: renamed from: e */
    public final C19144r f70458e;

    /* JADX INFO: renamed from: f */
    public final C19131e f70459f;

    /* JADX INFO: renamed from: g */
    public final IOfferClickHandler f70460g;

    public AbstractC19128b(C19127a c19127a) {
        this.f70455b = c19127a.f70448a;
        this.f70456c = c19127a.f70449b;
        this.f70457d = c19127a.f70450c;
        this.f70458e = c19127a.f70451d;
        this.f70459f = c19127a.f70452e;
        this.f70460g = c19127a.f70453f;
    }

    /* JADX INFO: renamed from: a */
    public final C17632e m78075a() {
        if (this.f70456c == null) {
            return null;
        }
        C19079y c19079yM77982a = C19079y.m77982a();
        int iMo76847e = this.f70456c.mo76847e();
        String str = this.f70456c.f66765a;
        return (C17632e) c19079yM77982a.f70325a.get(iMo76847e + str);
    }

    /* JADX INFO: renamed from: a */
    public final C19145s m78076a(C17639l c17639l) {
        AbstractC18074c abstractC18074c = this.f70456c;
        if (abstractC18074c != null && !TextUtils.isEmpty(abstractC18074c.f66781m)) {
            boolean zM78182a = AbstractC19210e.m78182a(this.f70455b, this.f70456c.f66781m);
            if (c17639l != null) {
                c17639l.f65420i = new C17629b();
                C17632e c17632eM78075a = m78075a();
                c17639l.f65420i.f65380a = c17632eM78075a != null ? c17632eM78075a.f65397b : "";
                C17628a c17628a = c17639l.f65418g;
                if (c17628a != null) {
                    c17628a.f65369j = zM78182a ? 5 : c17628a.f65369j;
                }
            }
            if (zM78182a) {
                C19144r c19144r = this.f70458e;
                if (c19144r != null) {
                    c19144r.m78084a();
                }
                AbstractC19070p.m77974a(25, this.f70456c, c17639l);
                C19131e c19131e = this.f70459f;
                if (c19131e != null) {
                    c19131e.mo77039c();
                }
                return new C19145s(true);
            }
            AbstractC19070p.m77974a(26, this.f70456c, c17639l);
        }
        return null;
    }
}
