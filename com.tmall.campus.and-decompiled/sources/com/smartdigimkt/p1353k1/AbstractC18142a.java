package com.smartdigimkt.p1353k1;

import android.text.TextUtils;
import com.smartdigimkt.p1323f1.C17853g;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1337h3.C18019d;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1343i3.AbstractC18079h;
import com.smartdigimkt.p1343i3.C18073b;
import com.smartdigimkt.p1407t.C18923c;
import com.smartdigimkt.p1419v.AbstractC19080z;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19244h;
import com.smartdigimkt.p1442y4.AbstractC19247k;

/* JADX INFO: renamed from: com.smartdigimkt.k1.a */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC18142a {
    /* JADX WARN: Removed duplicated region for block: B:71:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x010a  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m77235a(C18016a c18016a, AbstractC18079h abstractC18079h, C17853g c17853g) {
        boolean zIsEmpty;
        if (c18016a == null || abstractC18079h == null) {
            return;
        }
        AbstractC18075d abstractC18075d = abstractC18079h.f66791w;
        int i = c18016a.f66597j;
        if (abstractC18075d != null && c17853g != null) {
            abstractC18075d.f66886f = c17853g.f66039a;
            if (i != 66) {
                abstractC18075d.f66889g = c17853g.f66040b;
            }
            abstractC18075d.f66910n = c17853g.f66042d;
            abstractC18075d.f66913o = c17853g.f66041c;
            abstractC18075d.f66907m = c17853g.f66043e;
            abstractC18075d.f66904l = c17853g.f66044f;
            abstractC18075d.f66901k = c17853g.f66045g;
            abstractC18075d.f66819I = c17853g.f66046h;
            abstractC18075d.f66822J = c17853g.f66047i;
            abstractC18075d.f66937w = c17853g.f66048j;
            abstractC18075d.f66803C1 = c17853g.f66050l;
        }
        if (i == 67 && c17853g != null) {
            if (c17853g.f66049k) {
                abstractC18079h.f66782n = 1;
            } else {
                abstractC18079h.f66782n = 2;
            }
        }
        abstractC18075d.f66871a = c18016a.f66589b;
        c18016a.f66605r = abstractC18075d;
        if (!abstractC18079h.m77082g() && c18016a.f66589b == 1) {
            AbstractC18075d abstractC18075d2 = c18016a.f66605r;
            abstractC18075d2.f66940x = abstractC18075d2.f66902k0;
            abstractC18075d2.f66888f1 = 1;
        }
        boolean z = !(abstractC18079h instanceof C18073b) || TextUtils.isEmpty(((C18073b) abstractC18079h).f66736u0);
        if (!AbstractC19080z.m77995e(abstractC18079h, c18016a)) {
            c18016a.f66605r.f66846R = 2;
        }
        if (z && c18016a.f66605r != null && TextUtils.isEmpty(abstractC18079h.f66780l) && TextUtils.isEmpty(abstractC18079h.f66779k)) {
            int i2 = abstractC18079h.f66783o;
            if (i2 == 1 || i2 == 4) {
                zIsEmpty = TextUtils.isEmpty(abstractC18079h.f66763Y);
            } else if (i2 != 6) {
                if (i2 == 7) {
                    zIsEmpty = TextUtils.isEmpty(abstractC18079h.f66764Z);
                }
                AbstractC18075d abstractC18075d3 = c18016a.f66605r;
                abstractC18075d3.f66874b = 0;
                abstractC18075d3.f66880d = 0;
                abstractC18075d3.f66825K = 2;
                abstractC18075d3.f66846R = 2;
                abstractC18075d3.f66877c = -2;
                abstractC18075d3.f66881d0 = false;
                abstractC18075d3.f66884e0 = false;
                abstractC18075d3.f66887f0 = false;
                abstractC18075d3.f66920q0 = 2;
                if (abstractC18079h.m77085j()) {
                    c18016a.f66605r.f66883e = 1;
                }
                AbstractC18075d abstractC18075d4 = c18016a.f66605r;
                abstractC18075d4.f66814G0 = 0L;
                abstractC18075d4.f66808E0 = 0L;
                abstractC18075d4.f66835N0 = 1;
                abstractC18075d4.f66897i1 = 1;
            } else if (!TextUtils.isEmpty(abstractC18079h.f66741C) && !TextUtils.isEmpty(AbstractC19244h.m78253A())) {
                C18019d c18019dM78312z = AbstractC19244h.m78312z();
                boolean z2 = (c18019dM78312z.f66618b == 1) && (c18019dM78312z.f66617a == 1);
                zIsEmpty = !z2;
            }
            if (zIsEmpty) {
                AbstractC18075d abstractC18075d32 = c18016a.f66605r;
                abstractC18075d32.f66874b = 0;
                abstractC18075d32.f66880d = 0;
                abstractC18075d32.f66825K = 2;
                abstractC18075d32.f66846R = 2;
                abstractC18075d32.f66877c = -2;
                abstractC18075d32.f66881d0 = false;
                abstractC18075d32.f66884e0 = false;
                abstractC18075d32.f66887f0 = false;
                abstractC18075d32.f66920q0 = 2;
                if (abstractC18079h.m77085j()) {
                }
                AbstractC18075d abstractC18075d42 = c18016a.f66605r;
                abstractC18075d42.f66814G0 = 0L;
                abstractC18075d42.f66808E0 = 0L;
                abstractC18075d42.f66835N0 = 1;
                abstractC18075d42.f66897i1 = 1;
            }
        }
        if (c18016a.f66589b != 3 || AbstractC19080z.m77995e(abstractC18079h, c18016a) || abstractC18079h.m77085j()) {
            c18016a.f66605r.f66917p0 = 0;
        }
        if (TextUtils.isEmpty(abstractC18079h.f66780l)) {
            c18016a.f66605r.f66914o0 = 1;
        }
        if (abstractC18079h.m77083h()) {
            C18923c.m77861a().updateOfferInfoWithDataInfo(abstractC18079h);
        }
        if (abstractC18079h.m77085j()) {
            c18016a.f66605r.f66808E0 = 0L;
        }
        AbstractC18075d abstractC18075d5 = c18016a.f66605r;
        if (abstractC18075d5.f66808E0 > 0) {
            abstractC18075d5.f66817H0 = 2;
        }
        if (abstractC18075d5.f66888f1 == 2) {
            abstractC18075d5.f66877c = 0;
            abstractC18075d5.f66880d = -1;
            if (TextUtils.isEmpty(abstractC18079h.f66769c)) {
                int i3 = c18016a.f66589b;
                if (i3 == 1 || i3 == 3) {
                    abstractC18079h.f66769c = C19229g.m78213f().m78225d().getString(AbstractC19247k.m78322a(C19229g.m78213f().m78225d(), "myoffer_sub_close_default_title", "string"));
                }
            }
        }
    }
}
