package com.beizi.fusion;

import android.view.View;
import com.beizi.fusion.AbstractC6318jn;
import com.beizi.fusion.InterfaceC6197fd;
import com.beizi.fusion.InterfaceC6280ic;
import com.beizi.fusion.InterfaceC6627u9;
import com.beizi.fusion.InterfaceC6812z9;
import com.beizi.fusion.InterfaceC6817ze;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.report.ReportModel3;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.report.rule.ClkModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.report.rule.ShowModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.trace.AdTraceModel;

/* JADX INFO: renamed from: com.beizi.fusion.f0 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
class C6184f0 implements InterfaceC6627u9 {

    /* JADX INFO: renamed from: a */
    private ReportModel3 f23946a;

    @Override // com.beizi.fusion.InterfaceC6627u9
    /* JADX INFO: renamed from: a */
    public void mo21130a(ReportModel3 reportModel3) {
        this.f23946a = reportModel3;
    }

    @Override // com.beizi.fusion.InterfaceC6627u9
    /* JADX INFO: renamed from: a */
    public void mo21131a(InterfaceC6813za interfaceC6813za, View view, AdTraceModel adTraceModel, InterfaceC6627u9.a aVar) {
        ShowModel show;
        ClkModel clk;
        InterfaceC6817ze.b bVarM26308a;
        InterfaceC6817ze.b bVarM26308a2;
        if (interfaceC6813za == InterfaceC6812z9.a.AD_CLICK && (clk = this.f23946a.getClk()) != null) {
            boolean zM22450a = AbstractC6318jn.a.m22450a(view, clk.getAv());
            boolean z = clk.getNcb() == 1;
            if (!zM22450a || z) {
                return;
            }
            if (clk.getAcb() == 1) {
                int interactiveType = adTraceModel.getInteractiveType();
                if (interactiveType == InterfaceC6197fd.a.EULER_INTERACTIVE_TRIGGER.getEventCode()) {
                    int agl = clk.getAgl();
                    InterfaceC6817ze.c sensorRecord = adTraceModel.getSensorRecord();
                    if (sensorRecord != null && (bVarM26308a2 = sensorRecord.m26308a(4)) != null) {
                        float f = agl;
                        if (bVarM26308a2.f28001a < f && bVarM26308a2.f28002b < f && bVarM26308a2.f28003c < f) {
                            return;
                        }
                    }
                }
                if (interactiveType == InterfaceC6197fd.a.SHAKE_INTERACTIVE_TRIGGER.getEventCode()) {
                    int at = clk.getAt();
                    InterfaceC6817ze.c sensorRecord2 = adTraceModel.getSensorRecord();
                    if (sensorRecord2 != null && (bVarM26308a = sensorRecord2.m26308a(1)) != null && bVarM26308a.m26306a("XYZ") < at) {
                        return;
                    }
                }
            }
        }
        if (interfaceC6813za != InterfaceC6280ic.a.AD_EXPOSURE || (show = this.f23946a.getShow()) == null || m21129a(show, adTraceModel)) {
            aVar.mo24728b();
            aVar.mo24727a();
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m21129a(ShowModel showModel, AdTraceModel adTraceModel) {
        return System.currentTimeMillis() - adTraceModel.getExposureTimestamp() >= ((long) showModel.getRt());
    }
}
