package com.anythink.core.common.p191u.p192a.p194b;

import com.anythink.core.common.p121h.C4673o;
import com.anythink.core.common.p121h.C4679u;
import com.anythink.core.common.p191u.p192a.p194b.p195a.AbstractC5142b;
import com.anythink.core.common.p191u.p192a.p194b.p195a.C5138a;
import com.anythink.core.common.p191u.p192a.p194b.p195a.C5146c;
import com.anythink.core.common.p191u.p192a.p194b.p195a.p197b.C5144b;
import com.anythink.core.common.p191u.p192a.p194b.p195a.p197b.C5145c;
import com.anythink.core.common.p191u.p192a.p194b.p195a.p198c.C5147a;

/* JADX INFO: renamed from: com.anythink.core.common.u.a.b.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5137a {

    /* JADX INFO: renamed from: a */
    private static final int f17288a = 5;

    /* JADX INFO: renamed from: d */
    private static C5137a f17289d;

    /* JADX INFO: renamed from: b */
    private final C5147a<C5138a> f17290b = new C5147a<>(new C5147a.a<C5138a>() { // from class: com.anythink.core.common.u.a.b.a.1
        /* JADX INFO: renamed from: b */
        private static C5138a m13966b() {
            return new C5138a();
        }

        @Override // com.anythink.core.common.p191u.p192a.p194b.p195a.p198c.C5147a.a
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC5142b mo13967a() {
            return new C5138a();
        }
    });

    /* JADX INFO: renamed from: c */
    private final C5147a<C5146c> f17291c = new C5147a<>(new C5147a.a<C5146c>() { // from class: com.anythink.core.common.u.a.b.a.2
        /* JADX INFO: renamed from: b */
        private static C5146c m13968b() {
            return new C5146c();
        }

        @Override // com.anythink.core.common.p191u.p192a.p194b.p195a.p198c.C5147a.a
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC5142b mo13967a() {
            return new C5146c();
        }
    });

    /* JADX INFO: renamed from: a */
    public static C5137a m13961a() {
        if (f17289d == null) {
            synchronized (C5137a.class) {
                try {
                    if (f17289d == null) {
                        f17289d = new C5137a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f17289d;
    }

    /* JADX INFO: renamed from: a */
    public final void m13965a(C4679u c4679u) throws Throwable {
        C5138a c5138a = null;
        try {
            C5138a c5138a2 = (C5138a) this.f17290b.m13990a();
            try {
                c5138a2.mo13975d(c4679u);
                this.f17290b.m13991a(c5138a2);
            } catch (Throwable th) {
                th = th;
                c5138a = c5138a2;
                if (c5138a != null) {
                    this.f17290b.m13991a(c5138a);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m13964a(C4673o c4673o) throws Throwable {
        C5146c c5146c = null;
        try {
            C5146c c5146c2 = (C5146c) this.f17291c.m13990a();
            try {
                c5146c2.mo13975d(c4673o);
                this.f17291c.m13991a(c5146c2);
            } catch (Throwable th) {
                th = th;
                c5146c = c5146c2;
                if (c5146c != null) {
                    this.f17291c.m13991a(c5146c);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m13962a(boolean z) {
        new C5145c().m13988a(z);
    }

    /* JADX INFO: renamed from: b */
    public static void m13963b(boolean z) {
        new C5144b().m13986a(z);
    }
}
