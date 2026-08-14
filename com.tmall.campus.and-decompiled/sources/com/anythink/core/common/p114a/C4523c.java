package com.anythink.core.common.p114a;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.api.ATAdRequest;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.common.C4520a;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.C4605ad;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.common.p121h.C4653by;
import com.anythink.core.common.p121h.C4655c;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p121h.C4674p;
import com.anythink.core.common.p202v.C5177ah;
import com.anythink.core.common.p202v.C5178ai;
import com.anythink.core.common.p202v.C5206t;
import com.anythink.core.p109c.C4517f;
import com.anythink.core.p109c.p113d.C4515c;
import com.anythink.core.p215e.C5263b;
import com.anythink.core.p215e.C5265d;
import com.anythink.core.p215e.C5273l;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.anythink.core.common.a.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4523c {

    /* JADX INFO: renamed from: b */
    private static volatile C4523c f11006b;

    /* JADX INFO: renamed from: a */
    private final String f11007a = getClass().getSimpleName();

    /* JADX INFO: renamed from: c */
    private Map<String, a> f11008c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public static C4523c m7818a() {
        if (f11006b == null) {
            synchronized (C4523c.class) {
                try {
                    if (f11006b == null) {
                        f11006b = new C4523c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f11006b;
    }

    private C4523c() {
    }

    /* JADX INFO: renamed from: a */
    public final a m7819a(Context context, String str, String str2, C4652bx c4652bx, C5273l c5273l, Map<String, Object> map, ATAdRequest aTAdRequest) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        C5263b c5263bM15374b = C5265d.m15352a(C4569s.m8182b().m8317g()).m15374b(C4569s.m8182b().m8334p());
        if ((c5263bM15374b != null && !c5263bM15374b.m15183J() && c5263bM15374b.m15274m() != 1) || c4652bx == null) {
            return null;
        }
        C4653by c4653byM7792a = C4520a.m7776a().m7792a(str, c4652bx);
        if (c4653byM7792a != null && c4653byM7792a.m9836a((C4605ad) null).m10038b() != null) {
            return null;
        }
        a aVar = this.f11008c.get(str);
        if (aVar != null && aVar.f11011c != null) {
            return aVar;
        }
        C4605ad c4605adM7762a = C4517f.m7755a().m7762a(str, c4652bx);
        if (c4605adM7762a != null && !c4605adM7762a.m8858a()) {
            c4652bx.m9626a(c4605adM7762a, 0, 2, 1);
            C4674p c4674pM14715a = C5206t.m14715a(c4652bx);
            ATBaseAdAdapter aTBaseAdAdapter = c4674pM14715a != null ? c4674pM14715a.f13479a : null;
            if (aTBaseAdAdapter != null && aTBaseAdAdapter.internalInitNetworkObjectByPlacementId(context, c5273l.m15627a(str, str2, c4652bx, aTAdRequest), map)) {
                a aVar2 = new a();
                aVar2.f11011c = aTBaseAdAdapter;
                aVar2.f11010b = c4652bx;
                this.f11008c.put(str, aVar2);
                return aVar2;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized C4655c m7820a(String str) {
        a aVar;
        C4655c c4655cM7832e;
        if (!TextUtils.isEmpty(str) && (aVar = this.f11008c.get(str)) != null && aVar.f11011c != null && (c4655cM7832e = aVar.m7832e()) != null) {
            if (c4655cM7832e.m9865k()) {
                return c4655cM7832e;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m7821a(String str, String str2) {
        a aVar;
        if (!TextUtils.isEmpty(str) && (aVar = this.f11008c.get(str)) != null && aVar.f11010b != null && aVar.f11010b.m9576G().equals(str2)) {
            aVar.m7830c();
            this.f11008c.remove(str);
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.a.c$a */
    public class a {

        /* JADX INFO: renamed from: b */
        private C4652bx f11010b;

        /* JADX INFO: renamed from: c */
        private ATBaseAdAdapter f11011c;

        /* JADX INFO: renamed from: d */
        private BaseAd f11012d;

        /* JADX INFO: renamed from: e */
        private C4655c f11013e;

        /* JADX INFO: renamed from: f */
        private String f11014f;

        /* JADX INFO: renamed from: g */
        private C4672n f11015g;

        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final synchronized void m7828a(String str, C4672n c4672n) {
            this.f11014f = str;
            this.f11015g = c4672n;
        }

        /* JADX WARN: Removed duplicated region for block: B:32:0x006b A[Catch: all -> 0x001e, TryCatch #0 {, blocks: (B:3:0x0001, B:8:0x0008, B:12:0x000e, B:14:0x0012, B:18:0x001a, B:23:0x0021, B:25:0x002f, B:30:0x004a, B:32:0x006b, B:33:0x0078, B:35:0x00ca, B:36:0x00cf, B:28:0x0042), top: B:41:0x0001 }] */
        /* JADX WARN: Removed duplicated region for block: B:35:0x00ca A[Catch: all -> 0x001e, TryCatch #0 {, blocks: (B:3:0x0001, B:8:0x0008, B:12:0x000e, B:14:0x0012, B:18:0x001a, B:23:0x0021, B:25:0x002f, B:30:0x004a, B:32:0x006b, B:33:0x0078, B:35:0x00ca, B:36:0x00cf, B:28:0x0042), top: B:41:0x0001 }] */
        /* JADX INFO: renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final synchronized C4655c m7827a() {
            BaseAd baseAd;
            BaseAd baseAd2;
            if (this.f11011c == null) {
                return null;
            }
            C4672n c4672n = this.f11015g;
            if (c4672n == null) {
                return null;
            }
            C4655c c4655c = this.f11013e;
            if (c4655c != null) {
                if (!c4655c.m9865k()) {
                    return null;
                }
                return this.f11013e;
            }
            this.f11012d = null;
            if (TextUtils.equals(c4672n.m9534aQ(), "0")) {
                BaseAd baseAdObject = this.f11011c.getBaseAdObject(C4569s.m8182b().m8317g());
                this.f11012d = baseAdObject;
                if (baseAdObject != null) {
                    this.f11015g.m10149L(12);
                    this.f11015g.m10306m(C5178ai.m14347a(this.f11010b, this.f11011c));
                    C5177ah.m14330a(this.f11011c, this.f11015g, this.f11010b);
                    baseAd = this.f11012d;
                    if (baseAd != null) {
                        baseAd.setTrackingInfo(this.f11011c.getTrackingInfo().m10210ag());
                    }
                    this.f11010b.m9612Y().m8860b(this.f11014f);
                    C4515c.m7689a(this.f11011c, this.f11010b, this.f11015g, this.f11012d);
                    C4655c c4655c2 = new C4655c();
                    this.f11013e = c4655c2;
                    c4655c2.m9851a(this.f11011c);
                    this.f11013e.m9857c(System.currentTimeMillis());
                    this.f11013e.m9855b(C5178ai.m14352c(this.f11010b));
                    this.f11013e.m9849a(this.f11010b.m9590N());
                    this.f11013e.m9852a("3");
                    baseAd2 = this.f11012d;
                    if (baseAd2 != null) {
                        this.f11013e.m9850a(baseAd2);
                    }
                }
            } else if (this.f11011c.internalIsAdReady()) {
                this.f11015g.m10149L(12);
                this.f11015g.m10306m(C5178ai.m14347a(this.f11010b, this.f11011c));
                C5177ah.m14330a(this.f11011c, this.f11015g, this.f11010b);
                baseAd = this.f11012d;
                if (baseAd != null) {
                }
                this.f11010b.m9612Y().m8860b(this.f11014f);
                C4515c.m7689a(this.f11011c, this.f11010b, this.f11015g, this.f11012d);
                C4655c c4655c22 = new C4655c();
                this.f11013e = c4655c22;
                c4655c22.m9851a(this.f11011c);
                this.f11013e.m9857c(System.currentTimeMillis());
                this.f11013e.m9855b(C5178ai.m14352c(this.f11010b));
                this.f11013e.m9849a(this.f11010b.m9590N());
                this.f11013e.m9852a("3");
                baseAd2 = this.f11012d;
                if (baseAd2 != null) {
                }
            }
            return this.f11013e;
        }

        /* JADX INFO: renamed from: b */
        public final synchronized boolean m7829b() {
            return m7827a() != null;
        }

        /* JADX INFO: renamed from: c */
        public final synchronized void m7830c() {
            this.f11011c = null;
            this.f11012d = null;
            this.f11013e = null;
        }

        /* JADX INFO: renamed from: f */
        private C4672n m7826f() {
            return this.f11015g;
        }

        /* JADX INFO: renamed from: d */
        public final C4652bx m7831d() {
            return this.f11010b;
        }

        /* JADX INFO: renamed from: e */
        public final synchronized C4655c m7832e() {
            return this.f11013e;
        }
    }
}
