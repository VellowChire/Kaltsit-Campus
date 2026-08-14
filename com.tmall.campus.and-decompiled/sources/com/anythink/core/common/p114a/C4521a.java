package com.anythink.core.common.p114a;

import android.content.Context;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p117d.C4570t;
import com.anythink.core.common.p119f.C4580e;
import com.anythink.core.common.p119f.C4591p;
import com.anythink.core.common.p121h.C4605ad;
import com.anythink.core.common.p121h.C4607af;
import com.anythink.core.common.p121h.C4636bh;
import com.anythink.core.common.p202v.C5173ad;
import com.anythink.core.common.p202v.p204b.C5185d;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.anythink.core.common.a.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4521a {

    /* JADX INFO: renamed from: b */
    private static volatile C4521a f10957b;

    /* JADX INFO: renamed from: a */
    ConcurrentHashMap<String, C4607af> f10958a;

    /* JADX INFO: renamed from: c */
    private C4591p f10959c;

    private C4521a() {
        if (C4569s.m8182b().m8317g() != null) {
            this.f10959c = C4591p.m8587a(C4580e.m8507a(C4569s.m8182b().m8317g()));
        }
        this.f10958a = new ConcurrentHashMap<>(3);
    }

    /* JADX INFO: renamed from: a */
    public static C4521a m7805a() {
        if (f10957b == null) {
            synchronized (C4521a.class) {
                try {
                    if (f10957b == null) {
                        f10957b = new C4521a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f10957b;
    }

    /* JADX INFO: renamed from: a */
    public final C4605ad m7814a(String str, String str2) {
        C4607af c4607afM8595b = this.f10958a.get(str);
        if (c4607afM8595b == null) {
            c4607afM8595b = this.f10959c.m8595b(str);
            this.f10958a.put(str, c4607afM8595b);
        }
        return c4607afM8595b.m8896a(str2);
    }

    /* JADX INFO: renamed from: a */
    public final void m7817a(final String str, final C4605ad c4605ad) {
        C5185d.m14395a().m14405a(new Runnable() { // from class: com.anythink.core.common.a.a.1
            @Override // java.lang.Runnable
            public final void run() {
                if (C4521a.this.f10959c == null) {
                    C4521a.this.f10959c = C4591p.m8587a(C4580e.m8507a(C4569s.m8182b().m8317g()));
                }
                C4521a.this.f10959c.m8591a(str, c4605ad);
            }
        }, 2);
    }

    /* JADX INFO: renamed from: a */
    public final void m7816a(final C4605ad c4605ad) {
        C5185d.m14395a().m14405a(new Runnable() { // from class: com.anythink.core.common.a.a.2
            @Override // java.lang.Runnable
            public final void run() {
                if (C4521a.this.f10959c == null) {
                    C4521a.this.f10959c = C4591p.m8587a(C4580e.m8507a(C4569s.m8182b().m8317g()));
                }
                C4521a.this.f10959c.m8590a(c4605ad);
            }
        }, 2);
    }

    /* JADX INFO: renamed from: a */
    private void m7808a(Context context, String str, String str2) {
        if (this.f10959c == null) {
            this.f10959c = C4591p.m8587a(C4580e.m8507a(context.getApplicationContext()));
        }
        this.f10959c.m8592a(str, str2);
    }

    /* JADX INFO: renamed from: b */
    private C4636bh m7809b(Context context, String str) {
        if (this.f10959c == null) {
            this.f10959c = C4591p.m8587a(C4580e.m8507a(context.getApplicationContext()));
        }
        return this.f10959c.m8596c(str);
    }

    /* JADX INFO: renamed from: a */
    public final void m7815a(final Context context, final String str) {
        C5185d.m14395a().m14405a(new Runnable() { // from class: com.anythink.core.common.a.a.3
            @Override // java.lang.Runnable
            public final void run() {
                if (C4521a.this.f10959c == null) {
                    C4521a.this.f10959c = C4591p.m8587a(C4580e.m8507a(context.getApplicationContext()));
                }
                C4521a.this.f10959c.m8593a(str);
            }
        }, 2);
        C5173ad.m14306a(context, C4570t.b.f11863i, str + C4570t.a.f11816D);
    }

    /* JADX INFO: renamed from: c */
    private static void m7811c(Context context, String str) {
        C5173ad.m14307a(context, C4570t.b.f11863i, str + C4570t.a.f11816D, 1);
    }

    /* JADX INFO: renamed from: d */
    private static boolean m7812d(Context context, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(C4570t.a.f11816D);
        return C5173ad.m14311b(context, C4570t.b.f11863i, sb.toString(), 0) == 1;
    }

    /* JADX INFO: renamed from: b */
    private void m7810b(Context context, String str, String str2) {
        if (this.f10959c == null) {
            this.f10959c = C4591p.m8587a(C4580e.m8507a(context.getApplicationContext()));
        }
        this.f10959c.m8594b(str, str2);
    }

    /* JADX INFO: renamed from: e */
    private String m7813e(Context context, String str) {
        if (this.f10959c == null) {
            this.f10959c = C4591p.m8587a(C4580e.m8507a(context.getApplicationContext()));
        }
        return this.f10959c.m8597d(str);
    }
}
