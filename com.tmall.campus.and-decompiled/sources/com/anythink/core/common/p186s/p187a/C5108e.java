package com.anythink.core.common.p186s.p187a;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.anythink.core.common.s.a.e */
/* JADX INFO: loaded from: classes2.dex */
final class C5108e {

    /* JADX INFO: renamed from: a */
    private final Map<String, b> f17092a = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: com.anythink.core.common.s.a.e$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo13686a(AtomicBoolean atomicBoolean);
    }

    /* JADX INFO: renamed from: com.anythink.core.common.s.a.e$1, reason: invalid class name */
    public class AnonymousClass1 extends b {
        public AnonymousClass1(String str, a aVar) {
            super(str, aVar);
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.f17095c.mo13686a(this.f17096d);
            } finally {
                C5108e.this.f17092a.remove(this.f17094b);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private b m13703b(String str, a aVar) {
        return new AnonymousClass1(str, aVar);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m13705a() {
        return !this.f17092a.isEmpty();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m13706a(String str) {
        b bVar = this.f17092a.get(str);
        if (bVar == null) {
            return false;
        }
        bVar.f17096d.set(true);
        return true;
    }

    /* JADX INFO: renamed from: com.anythink.core.common.s.a.e$b */
    public static abstract class b implements Runnable {

        /* JADX INFO: renamed from: b */
        final String f17094b;

        /* JADX INFO: renamed from: c */
        final a f17095c;

        /* JADX INFO: renamed from: d */
        AtomicBoolean f17096d = new AtomicBoolean();

        public b(String str, a aVar) {
            this.f17094b = str;
            this.f17095c = aVar;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m13704a(String str, a aVar) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(str, aVar);
        this.f17092a.put(str, anonymousClass1);
        C5111h.m13763a().execute(anonymousClass1);
    }
}
