package com.beizi.fusion;

/* JADX INFO: renamed from: com.beizi.fusion.jc */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC6307jc {

    /* JADX INFO: renamed from: com.beizi.fusion.jc$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class a implements b {

        /* JADX INFO: renamed from: f */
        public static final a f24784f = new a(0, 100, false, false);

        /* JADX INFO: renamed from: g */
        public static final a f24785g = new a(0, 100, false, true);

        /* JADX INFO: renamed from: a */
        private final boolean f24786a;

        /* JADX INFO: renamed from: b */
        private int f24787b;

        /* JADX INFO: renamed from: c */
        private final int f24788c;

        /* JADX INFO: renamed from: d */
        private final boolean f24789d;

        /* JADX INFO: renamed from: e */
        private int f24790e;

        public a(int i, int i2, boolean z, boolean z2) {
            this.f24787b = i;
            this.f24788c = i2;
            this.f24789d = z;
            this.f24786a = z2;
        }

        /* JADX INFO: renamed from: a */
        public int m22412a() {
            return this.f24788c;
        }

        /* JADX INFO: renamed from: b */
        public int m22414b() {
            return this.f24787b;
        }

        /* JADX INFO: renamed from: c */
        public boolean m22415c() {
            return this.f24789d;
        }

        /* JADX INFO: renamed from: d */
        public boolean m22416d() {
            return this.f24786a;
        }

        /* JADX INFO: renamed from: e */
        public void m22417e() {
            this.f24787b = 0;
        }

        @Override // com.beizi.fusion.InterfaceC6307jc.b
        /* JADX INFO: renamed from: a */
        public void mo22413a(int i) {
            this.f24790e = i;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.jc$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo22413a(int i);
    }

    /* JADX INFO: renamed from: a */
    void mo22411a(a aVar);
}
