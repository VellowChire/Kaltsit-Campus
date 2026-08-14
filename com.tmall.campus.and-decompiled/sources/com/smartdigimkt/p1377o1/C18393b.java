package com.smartdigimkt.p1377o1;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.common.inner.p124b.C4691b;
import com.smartdigimkt.p1308d0.C17630c;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1361l3.C18190a;
import com.smartdigimkt.p1361l3.C18191b;
import com.smartdigimkt.p1371n1.C18303b;
import com.smartdigimkt.p1419v.C19050b0;
import com.smartdigimkt.p1424v4.C19120m;
import com.smartdigimkt.p1430w4.C19185e;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1443z.AbstractC19283s;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.smartdigimkt.o1.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C18393b {

    /* JADX INFO: renamed from: b */
    public static C18393b f68081b;

    /* JADX INFO: renamed from: a */
    public final Context f68082a;

    public C18393b(Context context) {
        this.f68082a = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public static C18393b m77388a(Context context) {
        if (f68081b == null) {
            f68081b = new C18393b(context);
        }
        return f68081b;
    }

    /* JADX INFO: renamed from: a */
    public static C18190a m77387a(String str, String str2) {
        List<C18190a> list;
        C18191b c18191b;
        C19185e c19185eM78071a = C19120m.m78070a().m78071a(str);
        if (c19185eM78071a == null || (list = c19185eM78071a.f70701D) == null) {
            return null;
        }
        for (C18190a c18190a : list) {
            if (c18190a.f66791w == null) {
                c18190a.f66791w = c19185eM78071a.f70702E;
            }
            if (TextUtils.equals(str2, c18190a.f66765a) && (c18191b = c19185eM78071a.f70702E) != null && System.currentTimeMillis() - c18190a.f67601q0 <= c18191b.f66919q) {
                return c18190a;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m77389a(String str, C18190a c18190a, C18016a c18016a, C18303b c18303b) {
        List list = C19229g.m78213f().f70884s.f65166a;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (TextUtils.equals(c18190a.f66781m, (String) it.next())) {
                    c18303b.mo76923a(new C17633f(C4691b.f13853h, C4691b.f13825M));
                    return;
                }
            }
        }
        C17630c c17630cM77392a = C18395d.m77391a(this.f68082a).m77392a(c18190a);
        int i = c18190a.f67599o0;
        if (i != -1 && c17630cM77392a.f65386d >= i) {
            c18303b.mo76923a(new C17633f(C4691b.f13850e, C4691b.f13818F));
            return;
        }
        C18395d c18395dM77391a = C18395d.m77391a(this.f68082a);
        c18395dM77391a.getClass();
        if (System.currentTimeMillis() - c18395dM77391a.m77392a(c18190a).f65387e <= c18190a.f67600p0) {
            c18303b.mo76923a(new C17633f(C4691b.f13851f, C4691b.f13819G));
        } else {
            C19050b0.m77962a().getClass();
            C19050b0.m77964a(str, false, c18190a, c18016a, c18303b);
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m77390a(C18190a c18190a, C18016a c18016a, boolean z) {
        if (this.f68082a == null || c18190a == null) {
            return false;
        }
        List list = C19229g.m78213f().f70884s.f65166a;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (TextUtils.equals(c18190a.f66781m, (String) it.next())) {
                    return false;
                }
            }
        }
        if (z) {
            C19050b0.m77962a().getClass();
            return AbstractC19283s.m78386a(c18190a, c18016a);
        }
        C17630c c17630cM77392a = C18395d.m77391a(this.f68082a).m77392a(c18190a);
        int i = c18190a.f67599o0;
        if (i != -1 && c17630cM77392a.f65386d >= i) {
            return false;
        }
        C18395d c18395dM77391a = C18395d.m77391a(this.f68082a);
        c18395dM77391a.getClass();
        if (System.currentTimeMillis() - c18395dM77391a.m77392a(c18190a).f65387e <= c18190a.f67600p0) {
            return false;
        }
        C19050b0.m77962a().getClass();
        return AbstractC19283s.m78386a(c18190a, c18016a);
    }
}
