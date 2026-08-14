package com.beizi.fusion;

import com.byazt.p428i.C8209z;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.beizi.fusion.ze */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC6817ze {

    /* JADX INFO: renamed from: com.beizi.fusion.ze$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static InterfaceC6817ze m26305a() {
            return new C6474on();
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.ze$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class b {

        /* JADX INFO: renamed from: a */
        public float f28001a;

        /* JADX INFO: renamed from: b */
        public float f28002b;

        /* JADX INFO: renamed from: c */
        public float f28003c;

        /* JADX INFO: renamed from: d */
        private final float f28004d;

        public b(float f, float f2, float f3, float f4) {
            this.f28001a = f;
            this.f28002b = f2;
            this.f28003c = f3;
            this.f28004d = f4;
        }

        /* JADX INFO: renamed from: a */
        public float m26306a(String str) {
            if ("x".equalsIgnoreCase(str)) {
                return this.f28001a;
            }
            if ("y".equalsIgnoreCase(str)) {
                return this.f28002b;
            }
            if (C8209z.f35854vf.equalsIgnoreCase(str)) {
                return this.f28003c;
            }
            if ("xyz".equalsIgnoreCase(str)) {
                return this.f28004d;
            }
            return -1.0f;
        }
    }

    /* JADX INFO: renamed from: a */
    c mo23542a();

    /* JADX INFO: renamed from: a */
    void mo23543a(int i, float f, float f2, float f3, float f4, long j);

    /* JADX INFO: renamed from: b */
    long mo23544b();

    /* JADX INFO: renamed from: com.beizi.fusion.ze$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class c {

        /* JADX INFO: renamed from: a */
        private final Map f28005a = new HashMap();

        /* JADX INFO: renamed from: b */
        private long f28006b = 0;

        /* JADX INFO: renamed from: a */
        public void m26309a(int i, b bVar, long j) {
            this.f28005a.put(Integer.valueOf(i), bVar);
            this.f28006b = j;
        }

        /* JADX INFO: renamed from: a */
        public b m26308a(int i) {
            return (b) this.f28005a.get(Integer.valueOf(i));
        }

        /* JADX INFO: renamed from: a */
        public long m26307a() {
            return this.f28006b;
        }
    }
}
