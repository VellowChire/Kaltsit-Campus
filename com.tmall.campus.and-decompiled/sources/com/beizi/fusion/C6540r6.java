package com.beizi.fusion;

/* JADX INFO: renamed from: com.beizi.fusion.r6 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6540r6 {

    /* JADX INFO: renamed from: a */
    private String f26012a;

    /* JADX INFO: renamed from: b */
    private boolean f26013b;

    /* JADX INFO: renamed from: com.beizi.fusion.r6$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class b {

        /* JADX INFO: renamed from: a */
        private static C6540r6 f26014a = new C6540r6();
    }

    /* JADX INFO: renamed from: a */
    public static C6540r6 m24091a() {
        return b.f26014a;
    }

    private C6540r6() {
        this.f26013b = true;
        if (b.f26014a != null) {
            throw new RuntimeException("Singleton ...");
        }
    }

    /* JADX INFO: renamed from: a */
    public void m24092a(String str, boolean z) {
        this.f26012a = str;
        this.f26013b = z;
    }
}
