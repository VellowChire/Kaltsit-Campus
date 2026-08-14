package com.anythink.core.common.p114a;

import android.text.TextUtils;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p119f.C4577b;
import com.anythink.core.common.p119f.C4580e;
import com.anythink.core.common.p121h.AbstractC4681w;
import com.anythink.core.common.p121h.C4676r;
import java.util.Calendar;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.a.f */
/* JADX INFO: loaded from: classes2.dex */
public class C4526f {

    /* JADX INFO: renamed from: d */
    private static volatile C4526f f11027d;

    /* JADX INFO: renamed from: b */
    long f11029b;

    /* JADX INFO: renamed from: e */
    private C4577b f11031e;

    /* JADX INFO: renamed from: f */
    private Map<String, C4528h> f11032f;

    /* JADX INFO: renamed from: a */
    final String f11028a = C4526f.class.getName();

    /* JADX INFO: renamed from: c */
    Object f11030c = new Object();

    /* JADX INFO: renamed from: c */
    private static void m7852c() {
    }

    private C4526f() {
        this.f11029b = 0L;
        if (C4569s.m8182b().m8317g() != null) {
            this.f11031e = C4577b.m8492a(C4580e.m8507a(C4569s.m8182b().m8317g()));
            this.f11032f = new ConcurrentHashMap();
            this.f11029b = m7856f();
            C4569s.m8182b();
            C4569s.m8195c(new AnonymousClass1());
        }
    }

    /* JADX INFO: renamed from: a */
    public static C4526f m7844a() {
        if (f11027d == null) {
            synchronized (C4526f.class) {
                try {
                    if (f11027d == null) {
                        f11027d = new C4526f();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f11027d;
    }

    /* JADX INFO: renamed from: com.anythink.core.common.a.f$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            synchronized (C4526f.this.f11030c) {
                try {
                    C4526f.this.m7857b();
                    List<C4527g> listM8496a = C4526f.this.f11031e.m8496a();
                    if (listM8496a != null) {
                        for (int i = 0; i < listM8496a.size(); i++) {
                            C4527g c4527g = listM8496a.get(i);
                            String strM7858a = c4527g.m7858a();
                            if (!TextUtils.isEmpty(strM7858a)) {
                                C4528h c4528h = (C4528h) C4526f.this.f11032f.get(strM7858a);
                                if (c4528h == null) {
                                    c4528h = new C4528h();
                                    C4526f.this.f11032f.put(strM7858a, c4528h);
                                }
                                c4528h.m7869a(c4527g);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private void m7854d() {
        this.f11029b = m7856f();
        C4569s.m8182b();
        C4569s.m8195c(new AnonymousClass1());
    }

    /* JADX INFO: renamed from: a */
    private void m7848a(final String str, final AbstractC4681w abstractC4681w) {
        C4569s.m8182b();
        C4569s.m8195c(new Runnable() { // from class: com.anythink.core.common.a.f.2
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (C4526f.this.f11030c) {
                    try {
                        C4526f.this.m7855e();
                        C4528h c4528h = (C4528h) C4526f.this.f11032f.get(str);
                        if (c4528h == null) {
                            c4528h = new C4528h();
                            C4526f.this.f11032f.put(str, c4528h);
                        }
                        c4528h.m7870a(((C4676r) abstractC4681w).m9272Q());
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                C4526f.m7847a(C4526f.this, 4, str, abstractC4681w);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    private void m7851b(final String str, final AbstractC4681w abstractC4681w) {
        C4569s.m8182b();
        C4569s.m8195c(new Runnable() { // from class: com.anythink.core.common.a.f.3
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (C4526f.this.f11030c) {
                    try {
                        C4526f.this.m7855e();
                        C4528h c4528h = (C4528h) C4526f.this.f11032f.get(str);
                        if (c4528h == null) {
                            c4528h = new C4528h();
                            C4526f.this.f11032f.put(str, c4528h);
                        }
                        AbstractC4681w abstractC4681w2 = abstractC4681w;
                        if (abstractC4681w2 instanceof C4676r) {
                            c4528h.m7872b(((C4676r) abstractC4681w2).m9272Q());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                C4526f.m7847a(C4526f.this, 6, str, abstractC4681w);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private void m7849a(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str) || jSONObject == null) {
            return;
        }
        synchronized (this.f11030c) {
            try {
                m7855e();
                C4528h c4528h = this.f11032f.get(str);
                if (c4528h != null) {
                    c4528h.m7871a(jSONObject);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m7846a(int i, String str, AbstractC4681w abstractC4681w) {
        if (TextUtils.isEmpty(str) || !(abstractC4681w instanceof C4676r)) {
            return;
        }
        C4527g c4527g = new C4527g();
        c4527g.m7860a(str);
        c4527g.m7862b(((C4676r) abstractC4681w).m9272Q());
        c4527g.m7864c(abstractC4681w.m10495i());
        c4527g.m7859a(i);
        c4527g.m7866d("");
        this.f11031e.m8495a(c4527g);
    }

    /* JADX INFO: renamed from: b */
    public final void m7857b() {
        this.f11031e.m8497b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m7855e() {
        long jM7856f = m7856f();
        if (this.f11029b != jM7856f) {
            this.f11032f.clear();
            this.f11029b = jM7856f;
        }
    }

    /* JADX INFO: renamed from: f */
    private static long m7856f() {
        try {
            Calendar calendar = Calendar.getInstance();
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            return calendar.getTimeInMillis();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m7847a(C4526f c4526f, int i, String str, AbstractC4681w abstractC4681w) {
        if (TextUtils.isEmpty(str) || !(abstractC4681w instanceof C4676r)) {
            return;
        }
        C4527g c4527g = new C4527g();
        c4527g.m7860a(str);
        c4527g.m7862b(((C4676r) abstractC4681w).m9272Q());
        c4527g.m7864c(abstractC4681w.m10495i());
        c4527g.m7859a(i);
        c4527g.m7866d("");
        c4526f.f11031e.m8495a(c4527g);
    }
}
