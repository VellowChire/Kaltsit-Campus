package com.beizi.fusion;

import android.content.Context;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.AdItemModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.report.ReportModel3;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.trace.AdTraceModel;

/* JADX INFO: renamed from: com.beizi.fusion.qi */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
class C6525qi implements InterfaceC6603td {

    /* JADX INFO: renamed from: a */
    private final Context f25948a;

    /* JADX INFO: renamed from: b */
    private final AdItemModel f25949b;

    /* JADX INFO: renamed from: c */
    private final AbstractC6138da f25950c;

    /* JADX INFO: renamed from: d */
    private final AdTraceModel f25951d;

    public C6525qi(Context context, AdItemModel adItemModel, AbstractC6138da abstractC6138da, AdTraceModel adTraceModel) {
        this.f25948a = context;
        this.f25949b = adItemModel;
        this.f25950c = abstractC6138da;
        this.f25951d = adTraceModel;
        ReportModel3 report = adItemModel.getReport();
        if (report != null) {
            adTraceModel.setCSensorModel(report.getCSensor());
            adTraceModel.setTSensorModel(report.getTSensor());
        }
    }

    @Override // com.beizi.fusion.InterfaceC6603td
    /* JADX INFO: renamed from: a */
    public AdTraceModel mo24012a() {
        return this.f25951d;
    }

    @Override // com.beizi.fusion.InterfaceC6603td
    /* JADX INFO: renamed from: b */
    public AbstractC6138da mo24013b() {
        return this.f25950c;
    }

    @Override // com.beizi.fusion.InterfaceC6603td
    /* JADX INFO: renamed from: c */
    public AdItemModel mo24014c() {
        return this.f25949b;
    }

    @Override // com.beizi.fusion.InterfaceC6603td
    public Context getContext() {
        return this.f25948a;
    }
}
