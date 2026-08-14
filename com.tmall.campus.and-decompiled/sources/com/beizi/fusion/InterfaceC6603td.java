package com.beizi.fusion;

import android.content.Context;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.AdItemModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.trace.AdTraceModel;

/* JADX INFO: renamed from: com.beizi.fusion.td */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC6603td {

    /* JADX INFO: renamed from: com.beizi.fusion.td$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static InterfaceC6603td m24636a(Context context, AdItemModel adItemModel, AbstractC6138da abstractC6138da, AdTraceModel adTraceModel) {
            return new C6525qi(context, adItemModel, abstractC6138da, adTraceModel);
        }
    }

    /* JADX INFO: renamed from: a */
    AdTraceModel mo24012a();

    /* JADX INFO: renamed from: b */
    AbstractC6138da mo24013b();

    /* JADX INFO: renamed from: c */
    AdItemModel mo24014c();

    Context getContext();
}
