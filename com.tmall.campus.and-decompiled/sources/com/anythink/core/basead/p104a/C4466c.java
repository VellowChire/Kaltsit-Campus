package com.anythink.core.basead.p104a;

/* JADX INFO: renamed from: com.anythink.core.basead.a.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C4466c {

    /* JADX INFO: renamed from: a */
    private final String f10414a;

    /* JADX INFO: renamed from: b */
    private final boolean f10415b;

    /* JADX INFO: renamed from: c */
    private final String f10416c;

    public /* synthetic */ C4466c(a aVar, byte b) {
        this(aVar);
    }

    private C4466c(a aVar) {
        this.f10414a = aVar.f10417a;
        this.f10415b = aVar.f10418b;
        this.f10416c = aVar.f10419c;
    }

    /* JADX INFO: renamed from: a */
    public final String m7408a() {
        return this.f10414a;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m7409b() {
        return this.f10415b;
    }

    /* JADX INFO: renamed from: c */
    public final String m7410c() {
        return this.f10416c;
    }

    /* JADX INFO: renamed from: com.anythink.core.basead.a.c$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private String f10417a;

        /* JADX INFO: renamed from: b */
        private boolean f10418b;

        /* JADX INFO: renamed from: c */
        private String f10419c;

        /* JADX INFO: renamed from: a */
        public final a m7414a(String str) {
            this.f10417a = str;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m7415a(boolean z) {
            this.f10418b = z;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public final a m7417b(String str) {
            this.f10419c = str;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final C4466c m7416a() {
            return new C4466c(this, (byte) 0);
        }
    }
}
