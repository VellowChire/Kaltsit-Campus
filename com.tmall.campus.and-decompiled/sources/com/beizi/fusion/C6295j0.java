package com.beizi.fusion;

import android.content.Context;

/* JADX INFO: renamed from: com.beizi.fusion.j0 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6295j0 extends AbstractC6756x9 {

    /* JADX INFO: renamed from: com.beizi.fusion.j0$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class b {

        /* JADX INFO: renamed from: a */
        private static C6295j0 f24640a = new C6295j0();
    }

    @Override // com.beizi.fusion.AbstractC6756x9
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC6655v9 mo19472a(Context context) {
        return new C6268i0(context);
    }

    private C6295j0() {
        if (b.f24640a != null) {
            throw new RuntimeException("Singleton ...");
        }
    }

    /* JADX INFO: renamed from: a */
    public static C6295j0 m22190a() {
        return b.f24640a;
    }
}
