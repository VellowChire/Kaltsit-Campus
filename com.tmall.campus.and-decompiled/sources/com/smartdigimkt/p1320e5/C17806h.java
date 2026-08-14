package com.smartdigimkt.p1320e5;

import com.smartdigimkt.p1306c5.AbstractC17622c;
import com.smartdigimkt.p1306c5.C17620a;
import com.smartdigimkt.p1313d5.C17724a;
import com.smartdigimkt.p1332g4.AbstractC17996b;
import com.smartdigimkt.p1332g4.C17995a;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1407t.C18932l;
import com.smartdigimkt.p1407t.RunnableC18924d;
import com.smartdigimkt.p1411t3.C18969g;
import com.smartdigimkt.p1430w4.C19185e;
import com.smartdigimkt.p1430w4.C19186f;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1442y4.AbstractC19246j;
import com.smartdigimkt.p1442y4.AbstractC19259w;
import com.smartdigimkt.p1442y4.RunnableC19255s;
import com.smartdigimkt.p1447z3.C19304b;
import com.smartdigimkt.p1447z3.C19305c;
import com.smartdigimkt.sdk.api.SDMSDK;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.smartdigimkt.e5.h */
/* JADX INFO: loaded from: classes6.dex */
public final class C17806h extends AbstractC17622c {

    /* JADX INFO: renamed from: c */
    public final String f65921c = C17806h.class.getSimpleName();

    /* JADX INFO: renamed from: d */
    public final AtomicBoolean f65922d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e */
    public C17805g f65923e;

    /* JADX INFO: renamed from: a */
    public static void m76789a(String str, C17620a c17620a) {
        ThreadPoolExecutor threadPoolExecutor;
        C17995a c17995a;
        C19186f c19186f = c17620a.f65332m;
        if (c19186f != null && (c17995a = c17620a.f65336q) != null) {
            c19186f.f70739i = c17995a.getErrorInfo();
        }
        String str2 = c17620a.f65324e;
        String strM78318a = AbstractC19246j.m78318a(String.valueOf(c17620a.f65322c));
        C19186f c19186f2 = c17620a.f65332m;
        ThreadPoolExecutor threadPoolExecutor2 = AbstractC19259w.f71040a;
        if (!SDMSDK.getInstance().isNetworkLogDebug() || (threadPoolExecutor = AbstractC19259w.f71040a) == null) {
            return;
        }
        threadPoolExecutor.execute(new RunnableC19255s(str, str2, strM78318a, c19186f2));
    }

    @Override // com.smartdigimkt.p1306c5.AbstractC17622c
    /* JADX INFO: renamed from: b */
    public final boolean mo76590b(C17620a c17620a) {
        m76789a("start", c17620a);
        if (c17620a.f65330k) {
            m76789a("success", c17620a);
            return true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C17724a c17724a = c17620a.f65328i;
        if (c17724a != null) {
            c17724a.f65613d = jCurrentTimeMillis;
        }
        String str = c17620a.f65326g;
        C19185e c19185e = c17620a.f65331l;
        if (c19185e == null) {
            c17620a.m76588a(AbstractC17996b.m77003a("10008", "The placeStrategy is null."));
            return false;
        }
        C19186f c19186f = c17620a.f65332m;
        if (c19186f == null) {
            c17620a.m76588a(AbstractC17996b.m77003a("10008", "The placeStrategy does not has ADX ad source"));
            return false;
        }
        long j = c19185e.f70717p;
        if (j < 0) {
            j = 10000;
        }
        this.f65923e = new C17805g(new RunnableC17801c(this, c17620a));
        C18969g c18969gM77886a = C18969g.m77886a();
        c18969gM77886a.f70062a.mo77882a(this.f65923e, j);
        ArrayList arrayList = new ArrayList();
        C18016a c18016aM77024a = C18016a.m77024a(str, c19185e, c19186f);
        C19305c c19305cM78407a = C19305c.m78407a();
        Map map = c19186f.f70735e;
        C17803e c17803e = new C17803e(this, c17620a, arrayList, str, c19185e, c19186f);
        c19305cM78407a.getClass();
        C18932l c18932lM77862a = C18932l.m77862a();
        C19304b c19304b = new C19304b(c19305cM78407a, c17803e, map, c18016aM77024a);
        c18932lM77862a.getClass();
        C19202e.m78157a().getClass();
        if (C19202e.m78158b()) {
            C19202e.m78157a().m78165c(new RunnableC18924d(c18932lM77862a, c19304b));
        } else {
            c18932lM77862a.m77866a(c19304b);
        }
        return false;
    }
}
