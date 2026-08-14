package com.anythink.core.common.inner.p127e;

import com.anythink.core.common.inner.p124b.C4690a;
import com.anythink.core.common.p114a.C4522b;
import com.anythink.core.common.p191u.C5155c;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.anythink.core.common.inner.e.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4702b {

    /* JADX INFO: renamed from: a */
    public static final String f13929a = "b";

    /* JADX INFO: renamed from: b */
    private Map<String, b> f13930b;

    public /* synthetic */ C4702b(byte b2) {
        this();
    }

    private C4702b() {
        this.f13930b = new HashMap(2);
    }

    /* JADX INFO: renamed from: a */
    public static C4702b m10890a() {
        return a.f13931a;
    }

    /* JADX INFO: renamed from: com.anythink.core.common.inner.e.b$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static final C4702b f13931a = new C4702b(0);

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m10892a(String str, b bVar) {
        this.f13930b.put(str, bVar);
    }

    /* JADX INFO: renamed from: a */
    public final b m10891a(String str) {
        return this.f13930b.get(str);
    }

    /* JADX INFO: renamed from: b */
    public final void m10893b(String str) {
        this.f13930b.remove(str);
    }

    /* JADX INFO: renamed from: com.anythink.core.common.inner.e.b$b */
    public static abstract class b implements Serializable {

        /* JADX INFO: renamed from: a */
        private Map<String, Object> f13932a;

        /* JADX INFO: renamed from: b */
        private int f13933b;

        /* JADX INFO: renamed from: c */
        private volatile boolean f13934c = false;

        /* JADX INFO: renamed from: a */
        public abstract void mo10896a();

        /* JADX INFO: renamed from: a */
        public abstract void mo10898a(C4690a c4690a);

        /* JADX INFO: renamed from: a */
        public abstract void mo10899a(C4705e c4705e);

        /* JADX INFO: renamed from: a */
        public abstract void mo10900a(boolean z);

        /* JADX INFO: renamed from: b */
        public abstract void mo10901b();

        /* JADX INFO: renamed from: b */
        public abstract void mo10902b(C4705e c4705e);

        /* JADX INFO: renamed from: c */
        public abstract void mo10903c();

        public b() {
        }

        private b(Map<String, Object> map, final String str) {
            this.f13932a = map;
            C5155c.m14022a().m14024a(str, new C5155c.a() { // from class: com.anythink.core.common.inner.e.b.b.1
                @Override // com.anythink.core.common.p191u.C5155c.a
                /* JADX INFO: renamed from: a */
                public final void mo10906a(String str2) {
                    if (!str.equals(str2) || b.this.f13934c) {
                        return;
                    }
                    b.this.m10897a(3);
                    b.this.mo10904d();
                }
            });
        }

        /* JADX INFO: renamed from: d */
        public void mo10904d() {
            if (this.f13934c) {
                return;
            }
            this.f13934c = true;
            Map<String, Object> map = this.f13932a;
            if (map != null) {
                map.put(C4522b.b.f10979a, Integer.valueOf(this.f13933b));
            }
        }

        /* JADX INFO: renamed from: e */
        public final int m10905e() {
            return this.f13933b;
        }

        /* JADX INFO: renamed from: a */
        public final void m10897a(int i) {
            this.f13933b = i;
        }
    }
}
