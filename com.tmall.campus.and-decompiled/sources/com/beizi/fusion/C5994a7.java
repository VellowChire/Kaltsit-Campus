package com.beizi.fusion;

import android.content.Context;

/* JADX INFO: renamed from: com.beizi.fusion.a7 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C5994a7 extends AbstractC6756x9 {

    /* JADX INFO: renamed from: com.beizi.fusion.a7$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class b {

        /* JADX INFO: renamed from: a */
        private static C5994a7 f22769a = new C5994a7();
    }

    @Override // com.beizi.fusion.AbstractC6756x9
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC5999ac mo19472a(Context context) {
        return new C6809z6(context);
    }

    private C5994a7() {
        if (b.f22769a != null) {
            throw new RuntimeException("Singleton ...");
        }
    }

    /* JADX INFO: renamed from: a */
    public static C5994a7 m19471a() {
        return b.f22769a;
    }
}
