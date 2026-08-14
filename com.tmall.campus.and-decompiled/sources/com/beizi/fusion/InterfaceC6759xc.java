package com.beizi.fusion;

import android.content.Context;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.AdItemModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.trace.AdTraceModel;

/* JADX INFO: renamed from: com.beizi.fusion.xc */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC6759xc extends InterfaceC6334kb {

    /* JADX INFO: renamed from: com.beizi.fusion.xc$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static InterfaceC6759xc m25707a(Context context, AdItemModel adItemModel, AbstractC6138da abstractC6138da, AdTraceModel adTraceModel) {
            return (abstractC6138da == null || EnumC6127d.VIDEO != abstractC6138da.m20682b()) ? new C6762xf(context, adItemModel, abstractC6138da, adTraceModel) : new C6689wf(context, adItemModel, abstractC6138da, adTraceModel);
        }
    }

    /* JADX INFO: renamed from: a */
    void mo25705a(InterfaceC6198fe interfaceC6198fe);

    /* JADX INFO: renamed from: k */
    void mo25706k();
}
