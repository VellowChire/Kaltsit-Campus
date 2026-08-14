package com.beizi.fusion;

import android.content.Context;

/* JADX INFO: renamed from: com.beizi.fusion.p */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6478p extends AbstractC6756x9 {

    /* JADX INFO: renamed from: com.beizi.fusion.p$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class b {

        /* JADX INFO: renamed from: a */
        private static C6478p f25613a = new C6478p();
    }

    @Override // com.beizi.fusion.AbstractC6756x9
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC6571s9 mo19472a(Context context) {
        return new C6506q(context);
    }

    private C6478p() {
        if (b.f25613a != null) {
            throw new RuntimeException("Singleton ...");
        }
    }

    /* JADX INFO: renamed from: a */
    public static C6478p m23550a() {
        return b.f25613a;
    }
}
