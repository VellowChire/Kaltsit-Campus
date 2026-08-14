package com.smartdigimkt.p1424v4;

import android.content.Context;
import com.anythink.core.common.p117d.C4559i;
import com.smartdigimkt.p1297b3.C17534a0;
import com.smartdigimkt.p1311d3.C17722m;
import com.smartdigimkt.p1331g3.C17980d;
import com.smartdigimkt.p1331g3.C17981e;
import com.smartdigimkt.p1337h3.C18018c;
import com.smartdigimkt.p1338h4.InterfaceC18021b;
import com.smartdigimkt.p1368m4.C18247e;
import com.smartdigimkt.p1374n4.C18348c;
import com.smartdigimkt.p1385p3.C18479n;
import com.smartdigimkt.p1392q3.C18499d;
import com.smartdigimkt.p1392q3.RunnableC18498c;
import com.smartdigimkt.p1430w4.C19181a;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1440y2.C19229g;
import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.v4.d */
/* JADX INFO: loaded from: classes6.dex */
public final class C19111d {

    /* JADX INFO: renamed from: d */
    public static volatile C19111d f70395d;

    /* JADX INFO: renamed from: a */
    public final Object f70396a = new Object();

    /* JADX INFO: renamed from: b */
    public volatile C19181a f70397b;

    /* JADX INFO: renamed from: c */
    public volatile boolean f70398c;

    /* JADX INFO: renamed from: b */
    public static C19181a m78054b() {
        C18018c c18018c;
        try {
            ArrayList arrayListM76962b = C17981e.m76959a(C17980d.m76955a(C19229g.m78213f().m78225d())).m76962b(C19229g.m78213f().m78214a());
            if (arrayListM76962b != null && !arrayListM76962b.isEmpty() && (c18018c = (C18018c) arrayListM76962b.get(0)) != null) {
                C19181a c19181aM78112c = C19181a.m78112c(new JSONObject(c18018c.f66615a));
                if (c19181aM78112c != null) {
                    c19181aM78112c.f70666h = Long.parseLong(c18018c.f66616b);
                }
                return c19181aM78112c;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static C19111d m78055c() {
        if (f70395d == null) {
            synchronized (C19111d.class) {
                try {
                    if (f70395d == null) {
                        f70395d = new C19111d();
                    }
                } finally {
                }
            }
        }
        return f70395d;
    }

    /* JADX INFO: renamed from: d */
    public static C19181a m78056d() {
        C19181a c19181a = new C19181a();
        c19181a.f70662f = true;
        c19181a.f70664g = C4559i.l.f11439a;
        c19181a.f70666h = 0L;
        c19181a.f70673m = 1;
        c19181a.f70674n = 0L;
        c19181a.f70672l = "";
        c19181a.f70676p = 1;
        c19181a.f70677q = 0L;
        c19181a.f70675o = "";
        c19181a.f70678r = 30000L;
        c19181a.f70679s = 51200L;
        c19181a.f70630A = "[\"com.smartdigimkt\"]";
        c19181a.f70686z = 1;
        return c19181a;
    }

    /* JADX INFO: renamed from: f */
    public static void m78057f() {
        C17534a0 c17534a0M76505a = C17534a0.m76505a();
        c17534a0M76505a.getClass();
        C18479n.m77464a().getClass();
        c17534a0M76505a.f65102e = C18479n.m77463a(4);
        C17722m.m76626b().getClass();
        C19181a c19181aM78058a = m78055c().m78058a();
        if (!c19181aM78058a.f70662f) {
            C17722m c17722mM76626b = C17722m.m76626b();
            long j = c19181aM78058a.f70652W * 1000;
            if (j > 0) {
                c17722mM76626b.f65604j = j;
            } else {
                c17722mM76626b.getClass();
            }
            C17722m.m76626b().m76629a(c19181aM78058a.f70640K, c19181aM78058a.f70641L, c19181aM78058a.f70642M, c19181aM78058a.f70667h0, false);
        }
        C18499d c18499dM77493a = C18499d.m77493a();
        Context contextM78225d = C19229g.m78213f().m78225d();
        c18499dM77493a.getClass();
        C19202e.m78157a().m78164b(new RunnableC18498c(c18499dM77493a, contextM78225d));
    }

    /* JADX INFO: renamed from: a */
    public final C19181a m78058a() {
        if (this.f70397b == null) {
            synchronized (this) {
                try {
                    if (this.f70397b == null) {
                        this.f70397b = m78054b();
                    }
                    if (this.f70397b == null) {
                        this.f70397b = m78056d();
                    }
                } finally {
                }
            }
        }
        return this.f70397b;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x002e A[Catch: all -> 0x000e, TryCatch #0 {all -> 0x000e, blocks: (B:7:0x0008, B:9:0x000c, B:13:0x0010, B:15:0x0014, B:17:0x0021, B:19:0x0032, B:18:0x002e), top: B:23:0x0008 }] */
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m78060e() {
        if (this.f70398c) {
            return;
        }
        synchronized (this.f70396a) {
            try {
                if (this.f70398c) {
                    return;
                }
                if (this.f70397b == null) {
                    C19202e.m78157a().getClass();
                    if (C19202e.m78158b()) {
                        C19202e.m78157a().m78165c(new RunnableC19108a(this));
                    } else {
                        m78059a(false);
                    }
                }
            } finally {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m78059a(boolean z) {
        C19181a c19181aM78058a;
        if (!z && (c19181aM78058a = m78058a()) != null && !c19181aM78058a.f70662f) {
            if (c19181aM78058a.f70666h + c19181aM78058a.f70664g > System.currentTimeMillis()) {
                return;
            }
        }
        this.f70398c = true;
        C18348c c18348c = new C18348c();
        if (this.f70397b != null) {
            c18348c.f68007a = this.f70397b.m78140a();
        }
        new C18247e(c18348c).mo76528a(0, (InterfaceC18021b) new C19109b(this));
    }
}
