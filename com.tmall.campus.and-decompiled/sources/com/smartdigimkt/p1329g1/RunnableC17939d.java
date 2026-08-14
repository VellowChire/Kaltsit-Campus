package com.smartdigimkt.p1329g1;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.anythink.core.common.p119f.C4591p;
import com.smartdigimkt.p1297b3.C17539f;
import com.smartdigimkt.p1323f1.C17850d;
import com.smartdigimkt.p1323f1.C17853g;
import com.smartdigimkt.p1331g3.C17980d;
import com.smartdigimkt.p1331g3.C17993q;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18079h;
import com.smartdigimkt.p1343i3.C18073b;
import com.smartdigimkt.p1347j1.AbstractC18103a;
import com.smartdigimkt.p1384p2.C18459f;
import com.smartdigimkt.p1384p2.C18462i;
import com.smartdigimkt.p1384p2.C18464k;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.smartdigimkt.g1.d */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17939d implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC18079h f66428a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C18016a f66429b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C17853g f66430c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC17943h f66431d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C17944i f66432e;

    public RunnableC17939d(C17944i c17944i, C18073b c18073b, C18016a c18016a, C17853g c17853g, C17850d c17850d) {
        this.f66432e = c17944i;
        this.f66428a = c18073b;
        this.f66429b = c18016a;
        this.f66430c = c17853g;
        this.f66431d = c17850d;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00b5 A[Catch: all -> 0x00ad, PHI: r2
  0x00b5: PHI (r2v5 android.database.Cursor) = (r2v4 android.database.Cursor), (r2v11 android.database.Cursor) binds: [B:42:0x00b3, B:39:0x00af] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #4 {, blocks: (B:34:0x00a8, B:43:0x00b5), top: B:79:0x0078 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        JSONArray jSONArray;
        int i;
        Cursor cursorQuery;
        String string;
        AbstractC18079h abstractC18079h = this.f66428a;
        if (abstractC18079h == null || !(abstractC18079h instanceof C18073b)) {
            return;
        }
        if (!TextUtils.isEmpty(((C18073b) abstractC18079h).f66736u0)) {
            if (AbstractC18103a.m77193a()) {
                AbstractC18103a.f67135a.initExpressSDK((C18073b) this.f66428a);
                C17944i c17944i = this.f66432e;
                C18073b c18073b = (C18073b) this.f66428a;
                C18016a c18016a = this.f66429b;
                C17853g c17853g = this.f66430c;
                InterfaceC17943h interfaceC17943h = this.f66431d;
                c17944i.getClass();
                if (interfaceC17943h != null) {
                    interfaceC17943h.mo76828b(c18073b);
                }
                if (AbstractC18103a.m77193a() && AbstractC18103a.f67135a.isLocalResourceReady(c18073b, c18016a)) {
                    c17944i.m76928a(c18073b, c18016a, c17853g, interfaceC17943h);
                    return;
                }
                return;
            }
            return;
        }
        AbstractC18079h abstractC18079h2 = this.f66428a;
        if (abstractC18079h2.f66794z != 2 || abstractC18079h2.f66756R) {
            return;
        }
        C17539f c17539fM76507a = C17539f.m76507a();
        Context context = this.f66432e.f66442a;
        String str = this.f66429b.f66596i;
        if (c17539fM76507a.f65115a == null) {
            c17539fM76507a.f65115a = C17993q.m76996a(C17980d.m76955a(context.getApplicationContext()));
        }
        C17993q c17993q = c17539fM76507a.f65115a;
        synchronized (c17993q) {
            jSONArray = null;
            try {
                cursorQuery = c17993q.m76953a().query(C4591p.a.f12159a, new String[]{C4591p.a.f12167i}, "bid_id=?", new String[]{str}, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.getCount() > 0) {
                            cursorQuery.moveToNext();
                            string = cursorQuery.getString(0);
                            cursorQuery.close();
                            string.getClass();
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
            string = null;
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        C18464k c18464k = new C18464k(this.f66432e.f66442a, (C18073b) this.f66428a, this.f66429b);
        C17938c c17938c = new C17938c(this);
        if (TextUtils.isEmpty(string)) {
            return;
        }
        try {
            jSONArray = new JSONArray(string);
        } catch (Throwable unused3) {
        }
        if (jSONArray == null) {
            return;
        }
        c18464k.f68255e = c17938c;
        c18464k.f68259i = false;
        C18016a c18016a2 = c18464k.f68253c;
        C18462i c18462i = new C18462i(c18464k);
        C18459f c18459f = new C18459f(c18016a2, true, c18462i);
        c18464k.f68256f = c18459f;
        if (jSONArray.length() <= 0) {
            c18462i.mo77429a(-3, "VAST extractByLocalData error with empty data.");
            return;
        }
        jSONArray.length();
        for (i = 0; i < jSONArray.length(); i++) {
            try {
                c18459f.m77431a(jSONArray.getString(i));
            } catch (Throwable unused4) {
                c18459f.f68239b.mo77429a(-3, "VAST extractByLocalData error with error.");
                return;
            }
        }
    }
}
