package com.beizi.fusion;

import android.content.Context;
import com.beizi.fusion.InterfaceC6544ra;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.AdItemModel;

/* JADX INFO: renamed from: com.beizi.fusion.j9 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6304j9 {

    /* JADX INFO: renamed from: com.beizi.fusion.j9$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class b {

        /* JADX INFO: renamed from: a */
        private static final C6304j9 f24780a = new C6304j9();
    }

    /* JADX INFO: renamed from: a */
    public static C6304j9 m22406a() {
        return b.f24780a;
    }

    /* JADX INFO: renamed from: b */
    public InterfaceC6544ra m22408b(Context context, AdItemModel adItemModel, InterfaceC6544ra.a aVar) {
        if (adItemModel != null) {
            return m22407a(context, adItemModel, aVar);
        }
        return null;
    }

    private C6304j9() {
    }

    /* JADX INFO: renamed from: a */
    private InterfaceC6544ra m22407a(Context context, AdItemModel adItemModel, InterfaceC6544ra.a aVar) {
        return new C6824zl(context, adItemModel, aVar);
    }
}
