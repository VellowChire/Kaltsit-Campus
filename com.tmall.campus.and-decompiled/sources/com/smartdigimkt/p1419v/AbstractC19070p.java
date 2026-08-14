package com.smartdigimkt.p1419v;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.p1308d0.C17632e;
import com.smartdigimkt.p1308d0.C17639l;
import com.smartdigimkt.p1318e3.C17795b;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1343i3.AbstractC18079h;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1437y.AbstractC19210e;
import com.smartdigimkt.p1440y2.C19229g;

/* JADX INFO: renamed from: com.smartdigimkt.v.p */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC19070p {
    /* JADX INFO: renamed from: a */
    public static boolean m77976a(Context context, C18016a c18016a, AbstractC18074c abstractC18074c, C17632e c17632e, String str, C19060g0 c19060g0) {
        try {
            C17795b c17795bM78226e = C19229g.m78213f().m78226e();
            String str2 = (c17632e == null || TextUtils.isEmpty(c17632e.f65397b)) ? "" : c17632e.f65397b;
            if (c17795bM78226e != null && c17795bM78226e.m76780a()) {
                Context applicationContext = context.getApplicationContext();
                c17795bM78226e.handleOfferClick(applicationContext, c18016a, abstractC18074c, str, str2, new RunnableC19068n(applicationContext, abstractC18074c), c19060g0);
                return true;
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m77978b(Context context, AbstractC18074c abstractC18074c) {
        if (abstractC18074c != null && !TextUtils.isEmpty(abstractC18074c.f66779k)) {
            String str = abstractC18074c.f66779k;
            String str2 = abstractC18074c.f66772d0;
            int i = abstractC18074c.f66783o;
            if (AbstractC19210e.m78177a(context, str, str2, (i == 2 || i == 3) ? !TextUtils.isEmpty(abstractC18074c.f66781m) ? abstractC18074c.f66781m : abstractC18074c.f66753O : "", abstractC18074c.m77084i()).f70286a == 0) {
                return true;
            }
        }
        if (abstractC18074c == null || TextUtils.isEmpty(abstractC18074c.f66781m)) {
            return false;
        }
        return AbstractC19210e.m78182a(context, abstractC18074c.f66781m);
    }

    /* JADX INFO: renamed from: a */
    public static void m77974a(int i, AbstractC18074c abstractC18074c, C17639l c17639l) {
        abstractC18074c.getClass();
        C19202e.m78157a().m78163a(new RunnableC19069o(i, abstractC18074c, c17639l), 0L, 2);
    }

    /* JADX INFO: renamed from: a */
    public static void m77975a(Context context, AbstractC18074c abstractC18074c) {
        C17795b c17795bM78226e;
        if (context == null || abstractC18074c == null) {
            return;
        }
        try {
            if (TextUtils.isEmpty(abstractC18074c.f66781m) || (c17795bM78226e = C19229g.m78213f().m78226e()) == null || !c17795bM78226e.m76780a()) {
                return;
            }
            Context applicationContext = context.getApplicationContext();
            if (abstractC18074c instanceof AbstractC18079h) {
                C19054d0.m77966a(applicationContext).m77968a();
                C19054d0.m77966a(applicationContext).f70256b.put(abstractC18074c.f66765a, abstractC18074c);
            }
            c17795bM78226e.registerMarketReceiver(abstractC18074c);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m77977a(AbstractC18075d abstractC18075d, int i) {
        if (i != 9 && i != 14) {
            if (abstractC18075d.f66807E == 1) {
                return true;
            }
        } else if (abstractC18075d.f66810F == 1) {
            return true;
        }
        return false;
    }
}
