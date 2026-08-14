package com.beizi.fusion;

import android.content.Context;
import android.view.View;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.AdItemModel;

/* JADX INFO: renamed from: com.beizi.fusion.ee */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC6169ee {

    /* JADX INFO: renamed from: com.beizi.fusion.ee$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static InterfaceC6169ee m21050a(Context context, AbstractC6138da abstractC6138da) {
            return abstractC6138da.m20682b() == EnumC6127d.UNIFIED ? new C6235gn(context, abstractC6138da) : new C6123cn(context, abstractC6138da);
        }
    }

    /* JADX INFO: renamed from: a */
    View mo20492a();

    /* JADX INFO: renamed from: a */
    boolean mo20493a(AdItemModel adItemModel);

    /* JADX INFO: renamed from: b */
    void mo20494b();

    /* JADX INFO: renamed from: c */
    void mo20495c();
}
