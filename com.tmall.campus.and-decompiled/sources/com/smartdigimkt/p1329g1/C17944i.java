package com.smartdigimkt.p1329g1;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.anythink.core.common.inner.p124b.C4691b;
import com.anythink.core.common.p119f.C4591p;
import com.smartdigimkt.p1294b0.AbstractC17522d;
import com.smartdigimkt.p1294b0.C17523e;
import com.smartdigimkt.p1297b3.AbstractC17545l;
import com.smartdigimkt.p1297b3.C17539f;
import com.smartdigimkt.p1297b3.C17555v;
import com.smartdigimkt.p1304c3.C17612b;
import com.smartdigimkt.p1304c3.C17613c;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1318e3.C17795b;
import com.smartdigimkt.p1323f1.C17851e;
import com.smartdigimkt.p1323f1.C17853g;
import com.smartdigimkt.p1331g3.C17980d;
import com.smartdigimkt.p1331g3.C17993q;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.C18073b;
import com.smartdigimkt.p1347j1.AbstractC18103a;
import com.smartdigimkt.p1353k1.AbstractC18142a;
import com.smartdigimkt.p1355k3.C18147b;
import com.smartdigimkt.p1383p1.C18448h;
import com.smartdigimkt.p1384p2.C18459f;
import com.smartdigimkt.p1384p2.C18461h;
import com.smartdigimkt.p1384p2.C18464k;
import com.smartdigimkt.p1419v.C19050b0;
import com.smartdigimkt.p1432x0.AbstractC19189b;
import com.smartdigimkt.p1435x3.C19199b;
import com.smartdigimkt.p1435x3.C19201d;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1440y2.C19229g;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.g1.i */
/* JADX INFO: loaded from: classes6.dex */
public final class C17944i {

    /* JADX INFO: renamed from: c */
    public static volatile C17944i f66441c;

    /* JADX INFO: renamed from: a */
    public final Context f66442a;

    /* JADX INFO: renamed from: b */
    public final ConcurrentHashMap f66443b = new ConcurrentHashMap(3);

    public C17944i(Context context) {
        this.f66442a = context.getApplicationContext();
        new ConcurrentHashMap(2);
    }

    /* JADX INFO: renamed from: a */
    public final void m76929a(C18073b c18073b, C18016a c18016a, InterfaceC17943h interfaceC17943h) {
        if (TextUtils.isEmpty(c18073b.f66736u0)) {
            C19050b0 c19050b0M77962a = C19050b0.m77962a();
            String str = c18016a.f66588a;
            C17942g c17942g = new C17942g(this, c18016a, interfaceC17943h, c18073b);
            c19050b0M77962a.getClass();
            C19050b0.m77964a(str, false, c18073b, c18016a, c17942g);
            return;
        }
        if (AbstractC18103a.m77193a()) {
            AbstractC18103a.f67135a.handleExpressAdResourceRequest(c18073b, c18016a, new C17941f());
        } else if (interfaceC17943h != null) {
            interfaceC17943h.mo76827a(c18073b, new C17633f(C4691b.f13863r, C4691b.f13835W));
        }
    }

    /* JADX INFO: renamed from: a */
    public static C17944i m76924a(Context context) {
        if (f66441c == null) {
            synchronized (C17944i.class) {
                try {
                    if (f66441c == null) {
                        f66441c = new C17944i(context);
                    }
                } finally {
                }
            }
        }
        return f66441c;
    }

    /* JADX INFO: renamed from: a */
    public final void m76926a(C18016a c18016a, C18147b c18147b, C17853g c17853g, C17851e c17851e) {
        if (this.f66443b.contains(c18016a.f66588a + c18016a.f66596i)) {
            if (((Boolean) this.f66443b.get(c18016a.f66588a + c18016a.f66596i)).booleanValue()) {
                c17851e.mo76827a(null, new C17633f(C4691b.f13852g, C4691b.f13868w));
                return;
            }
        }
        this.f66443b.put(c18016a.f66588a + c18016a.f66596i, Boolean.TRUE);
        C19202e c19202eM78157a = C19202e.m78157a();
        RunnableC17936a runnableC17936a = new RunnableC17936a(this, c18016a, c18147b, c17853g, c17851e);
        c19202eM78157a.getClass();
        String name = Thread.currentThread().getName();
        c19202eM78157a.f70787a.getClass();
        if (TextUtils.equals(name, C19199b.m78150a(6))) {
            runnableC17936a.run();
            return;
        }
        C19201d c19201d = new C19201d(runnableC17936a);
        Long.valueOf(System.currentTimeMillis() / 1000).intValue();
        c19202eM78157a.m78161a(c19201d, 6);
    }

    /* JADX INFO: renamed from: a */
    public final void m76928a(C18073b c18073b, C18016a c18016a, C17853g c17853g, InterfaceC17943h interfaceC17943h) {
        AbstractC18142a.m77235a(c18016a, c18073b, c17853g);
        if (TextUtils.isEmpty(c18073b.f66736u0) && c18073b.f66794z == 2) {
            C18464k c18464k = new C18464k(this.f66442a, c18073b, c18016a);
            C17940e c17940e = new C17940e(this, c18016a, interfaceC17943h, c18073b);
            String str = c18073b.f66755Q;
            c18464k.f68255e = c17940e;
            c18464k.f68257g = System.currentTimeMillis();
            c18464k.f68259i = true;
            C18459f c18459f = new C18459f(c18016a, false, new C18461h(c18464k));
            c18464k.f68256f = c18459f;
            c18459f.m77431a(str);
            return;
        }
        m76929a(c18073b, c18016a, interfaceC17943h);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0069 A[Catch: all -> 0x0061, PHI: r2
  0x0069: PHI (r2v3 android.database.Cursor) = (r2v2 android.database.Cursor), (r2v5 android.database.Cursor) binds: [B:21:0x0067, B:18:0x0063] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #1 {, blocks: (B:13:0x005c, B:22:0x0069), top: B:40:0x001f }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C18073b m76925a(C18016a c18016a) {
        C18073b c18073bM76511a;
        Cursor cursorQuery;
        C17555v c17555v;
        C17539f c17539fM76507a = C17539f.m76507a();
        Context context = this.f66442a;
        String str = c18016a.f66596i;
        if (c17539fM76507a.f65115a == null) {
            c17539fM76507a.f65115a = C17993q.m76996a(C17980d.m76955a(context.getApplicationContext()));
        }
        C17993q c17993q = c17539fM76507a.f65115a;
        synchronized (c17993q) {
            c18073bM76511a = null;
            try {
                cursorQuery = c17993q.m76953a().query(C4591p.a.f12159a, new String[]{C4591p.a.f12165g, C4591p.a.f12166h}, "bid_id=?", new String[]{str}, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.getCount() > 0) {
                            cursorQuery.moveToNext();
                            c17555v = new C17555v(cursorQuery.getString(0), cursorQuery.getLong(1));
                            cursorQuery.close();
                            cursorQuery.close();
                        }
                    } catch (Throwable unused) {
                        if (cursorQuery != null) {
                        }
                    }
                }
            } catch (Throwable unused2) {
                cursorQuery = null;
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            c17555v = null;
        }
        if (c17555v != null && !TextUtils.isEmpty(c17555v.f65150a)) {
            try {
                c18073bM76511a = AbstractC17545l.m76511a(c18016a.f66596i, new JSONObject(c17555v.f65150a), c17555v.f65150a, c18016a.f66597j, false);
                c18073bM76511a.f67014s0 = c17555v.f65151b;
            } catch (Throwable unused3) {
            }
            if (c18073bM76511a != null) {
                m76927a(c18073bM76511a, c18016a);
            }
        }
        return c18073bM76511a;
    }

    /* JADX INFO: renamed from: a */
    public final void m76927a(C18073b c18073b, C18016a c18016a) {
        if (c18016a != null) {
            c18073b.f66792x = c18016a.f66593f;
            c18073b.f66761W = c18016a.f66595h;
            c18073b.f66762X = c18016a.f66594g;
            C17795b c17795bM78226e = C19229g.m78213f().m78226e();
            if (c17795bM78226e != null && c17795bM78226e.m76780a()) {
                c17795bM78226e.fillDataFetchStatus(this.f66442a, c18073b, c18016a);
            } else {
                c18073b.f66746H = 0;
            }
            String str = c18073b.f66742D;
            if (!TextUtils.isEmpty(str)) {
                c18073b.f66742D = AbstractC19189b.m78148a(str);
            }
            if (c18016a.f66597j == 67) {
                C17613c.m76582a(this.f66442a).m76579a(c18073b.f66765a, c18073b.f67014s0);
                C17612b.m76581a(this.f66442a).m76579a(c18073b.f66767b, c18073b.f67014s0);
            }
            C18448h.m77417a().getClass();
            String str2 = C17523e.f65079g;
            AbstractC17522d.f65078a.getClass();
        }
    }
}
