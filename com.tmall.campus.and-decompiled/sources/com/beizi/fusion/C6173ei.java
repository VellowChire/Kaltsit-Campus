package com.beizi.fusion;

import android.content.Context;
import android.text.TextUtils;
import com.beizi.fusion.InterfaceC6280ic;
import com.beizi.fusion.InterfaceC6812z9;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.AdItemModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.event.EventModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.report.ReportModel3;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.report.rule.ClkModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.report.rule.ShowModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.trace.AdTraceModel;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.beizi.fusion.ei */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
final class C6173ei {

    /* JADX INFO: renamed from: a */
    private final Context f23840a;

    /* JADX INFO: renamed from: b */
    private ReportModel3 f23841b;

    /* JADX INFO: renamed from: c */
    private List f23842c;

    /* JADX INFO: renamed from: d */
    private boolean f23843d = false;

    /* JADX INFO: renamed from: com.beizi.fusion.ei$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements InterfaceC6545rb {
        public a() {
        }

        @Override // com.beizi.fusion.InterfaceC6545rb
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean fetch(EventModel eventModel, InterfaceC6813za interfaceC6813za) {
            return (eventModel == null || interfaceC6813za == null || eventModel.getType() != interfaceC6813za.getEventCode()) ? false : true;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.ei$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class b {

        /* JADX INFO: renamed from: a */
        private final AdTraceModel f23845a;

        public /* synthetic */ b(AdTraceModel adTraceModel, a aVar) {
            this(adTraceModel);
        }

        private b(AdTraceModel adTraceModel) {
            this.f23845a = adTraceModel;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m21073a() {
            AdTraceModel adTraceModel = this.f23845a;
            if (adTraceModel != null) {
                adTraceModel.setClickDelay(-1);
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.ei$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class c implements Runnable {

        /* JADX INFO: renamed from: a */
        private final C6146di f23846a;

        /* JADX INFO: renamed from: b */
        private final String f23847b;

        /* JADX INFO: renamed from: c */
        private final InterfaceC6683w9 f23848c;

        /* JADX INFO: renamed from: d */
        private final EnumC6206fm f23849d;

        /* JADX INFO: renamed from: e */
        private b f23850e;

        public /* synthetic */ c(Context context, String str, int i, InterfaceC6813za interfaceC6813za, AdTraceModel adTraceModel, a aVar) {
            this(context, str, i, interfaceC6813za, adTraceModel);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!TextUtils.isEmpty(this.f23847b)) {
                String strM24778a = AbstractC6639ul.m24778a(this.f23847b, this.f23846a.getMacrosReplaceMap());
                if (EnumC6206fm.POST == this.f23849d) {
                    this.f23848c.mo23153a(strM24778a.substring(0, strM24778a.indexOf("?")), strM24778a.substring(strM24778a.indexOf("?") + 1), null);
                } else {
                    this.f23848c.mo23152a(strM24778a, null);
                }
            }
            b bVar = this.f23850e;
            if (bVar != null) {
                bVar.m21073a();
            }
        }

        private c(Context context, String str, int i, InterfaceC6813za interfaceC6813za, AdTraceModel adTraceModel) {
            this.f23846a = AbstractC6240h0.m21592a(context, interfaceC6813za, adTraceModel);
            this.f23847b = str;
            this.f23849d = i == 0 ? EnumC6206fm.GET : EnumC6206fm.POST;
            this.f23848c = (InterfaceC6683w9) C6451o0.m23453a().m25701b(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m21075a(b bVar) {
            this.f23850e = bVar;
        }
    }

    public C6173ei(Context context) {
        this.f23840a = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: b */
    private List m21068b(InterfaceC6813za interfaceC6813za) {
        synchronized (this) {
            try {
                List list = this.f23842c;
                if (list == null || list.isEmpty()) {
                    return null;
                }
                return AbstractC6356l5.m22697b(this.f23842c, interfaceC6813za, new a());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m21069a(AdItemModel adItemModel) {
        if (adItemModel != null) {
            this.f23841b = adItemModel.getReport();
            this.f23842c = adItemModel.getEventModels();
            this.f23843d = true;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m21071a() {
        return this.f23843d;
    }

    /* JADX INFO: renamed from: a */
    public void m21070a(InterfaceC6813za interfaceC6813za, AdTraceModel adTraceModel) {
        int clickMonitorDelay;
        List<EventModel> listM21068b = m21068b(interfaceC6813za);
        if (listM21068b == null || listM21068b.isEmpty()) {
            return;
        }
        InterfaceC6251hb interfaceC6251hb = (InterfaceC6251hb) C6207fn.m21236a().m25701b(this.f23840a);
        int iM21066a = m21066a(interfaceC6813za);
        InterfaceC6812z9.a aVar = InterfaceC6812z9.a.AD_CLICK;
        if (interfaceC6813za == aVar) {
            m21067a(adTraceModel, iM21066a);
        }
        if (interfaceC6813za.getEventCode() > aVar.getEventCode() && (clickMonitorDelay = adTraceModel.getClickMonitorDelay()) > 0 && iM21066a < clickMonitorDelay) {
            iM21066a = clickMonitorDelay;
        }
        for (EventModel eventModel : listM21068b) {
            c cVar = new c(this.f23840a, eventModel.getUrl(), eventModel.getMethod(), interfaceC6813za, adTraceModel.m86978deepCopy(), null);
            if (interfaceC6813za == InterfaceC6812z9.a.AD_CLICK) {
                cVar.m21075a(new b(adTraceModel, null));
            }
            interfaceC6251hb.mo21091a(cVar, iM21066a, TimeUnit.MILLISECONDS);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m21067a(AdTraceModel adTraceModel, int i) {
        if (adTraceModel != null) {
            adTraceModel.setClickDelay(i);
        }
    }

    /* JADX INFO: renamed from: a */
    private int m21066a(InterfaceC6813za interfaceC6813za) {
        ShowModel show;
        ClkModel clk;
        return (interfaceC6813za != InterfaceC6280ic.a.ADN_RECOGNIZE || (show = this.f23841b.getShow()) == null) ? (interfaceC6813za != InterfaceC6812z9.a.AD_CLICK || (clk = this.f23841b.getClk()) == null) ? 0 : clk.getRt() : show.getRt();
    }
}
