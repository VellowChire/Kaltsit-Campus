package com.anythink.core.common.p114a;

import android.text.TextUtils;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p119f.C4580e;
import com.anythink.core.common.p119f.C4594s;
import com.anythink.core.common.p202v.p204b.C5185d;
import com.anythink.core.common.res.p185b.C5092c;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.anythink.core.common.a.o */
/* JADX INFO: loaded from: classes2.dex */
public class C4535o {

    /* JADX INFO: renamed from: b */
    private static volatile C4535o f11075b;

    /* JADX INFO: renamed from: f */
    private long f11080f;

    /* JADX INFO: renamed from: a */
    final String f11076a = C4535o.class.getSimpleName();

    /* JADX INFO: renamed from: e */
    private volatile boolean f11079e = false;

    /* JADX INFO: renamed from: g */
    private long f11081g = 0;

    /* JADX INFO: renamed from: c */
    private C4594s f11077c = C4594s.m8610a(C4580e.m8507a(C4569s.m8182b().m8317g()));

    /* JADX INFO: renamed from: d */
    private Map<String, Integer> f11078d = new HashMap();

    private C4535o() {
        this.f11080f = 209715200L;
        this.f11080f = C4569s.m8182b().m8312e(4);
    }

    /* JADX INFO: renamed from: a */
    public static C4535o m7915a() {
        if (f11075b == null) {
            synchronized (C4535o.class) {
                try {
                    if (f11075b == null) {
                        f11075b = new C4535o();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f11075b;
    }

    /* JADX INFO: renamed from: b */
    public final void m7928b() {
        if (this.f11079e) {
            return;
        }
        C5185d.m14395a().m14405a(new Runnable() { // from class: com.anythink.core.common.a.o.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C4535o.this.f11079e = true;
                    new ArrayList();
                    C4535o c4535o = C4535o.this;
                    c4535o.f11081g = c4535o.f11077c.m8613a();
                    if (C4535o.this.f11081g > C4535o.this.f11080f) {
                        for (C4534n c4534n : C4535o.this.f11077c.m8616b()) {
                            try {
                                File file = new File(c4534n.m7907b());
                                if (file.exists()) {
                                    file.delete();
                                }
                            } catch (Throwable unused) {
                            }
                            try {
                                if (!TextUtils.isEmpty(c4534n.m7903a())) {
                                    String strM7903a = c4534n.m7903a();
                                    C4535o.this.f11078d.remove(strM7903a);
                                    C5092c.m13546a().m13550a(strM7903a);
                                }
                            } catch (Throwable unused2) {
                            }
                        }
                    }
                } catch (Throwable unused3) {
                }
                C4535o.this.f11079e = false;
            }
        }, 13);
    }

    /* JADX INFO: renamed from: com.anythink.core.common.a.o$2, reason: invalid class name */
    public class AnonymousClass2 implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C4534n f11083a;

        public AnonymousClass2(C4534n c4534n) {
            this.f11083a = c4534n;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                File file = new File(this.f11083a.m7907b());
                if (file.exists()) {
                    file.delete();
                }
            } catch (Throwable unused) {
            }
            C4535o.this.f11077c.m8618c(this.f11083a.m7903a());
        }
    }

    /* JADX INFO: renamed from: a */
    private void m7917a(C4534n c4534n) {
        if (c4534n == null) {
            return;
        }
        C5185d.m14395a().m14405a((Runnable) new AnonymousClass2(c4534n), 2);
    }

    /* JADX INFO: renamed from: a */
    public final void m7927a(String str, String str2, long j, long j2, int i, boolean z) {
        this.f11078d.put(str, Integer.valueOf(i));
        if (z) {
            m7926a(str, str2, j, j2, i);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m7926a(final String str, final String str2, final long j, final long j2, final int i) {
        C5185d.m14395a().m14405a(new Runnable() { // from class: com.anythink.core.common.a.o.3
            @Override // java.lang.Runnable
            public final void run() {
                C4535o.this.f11077c.m8615a(str, str2, j, j2, i);
            }
        }, 13);
    }

    /* JADX INFO: renamed from: a */
    private C4534n m7914a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.f11077c.m8614a(str);
    }

    /* JADX INFO: renamed from: a */
    private synchronized boolean m7919a(String str, int i) {
        return m7920b(str) >= i;
    }

    /* JADX INFO: renamed from: b */
    private synchronized int m7920b(String str) {
        if (this.f11078d.containsKey(str) && this.f11078d.get(str) != null) {
            return this.f11078d.get(str).intValue();
        }
        C4534n c4534nM8614a = this.f11077c.m8614a(str);
        if (c4534nM8614a == null || c4534nM8614a.m7910c() <= 0) {
            return 0;
        }
        File file = new File(c4534nM8614a.m7907b());
        if (file.exists() && file.length() >= c4534nM8614a.m7912d()) {
            this.f11078d.put(str, Integer.valueOf(c4534nM8614a.m7910c()));
            this.f11077c.m8617b(str);
            return c4534nM8614a.m7910c();
        }
        C5185d.m14395a().m14405a((Runnable) new AnonymousClass2(c4534nM8614a), 2);
        return 0;
    }

    /* JADX INFO: renamed from: d */
    private long m7923d() {
        return this.f11080f;
    }

    /* JADX INFO: renamed from: e */
    private long m7925e() {
        return this.f11081g;
    }

    /* JADX INFO: renamed from: c */
    public final void m7929c() {
        this.f11080f = C4569s.m8182b().m8312e(4);
    }
}
