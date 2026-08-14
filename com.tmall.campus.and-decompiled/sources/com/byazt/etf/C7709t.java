package com.byazt.etf;

import com.byazt.gpz.C8037a;
import com.byazt.gpz.C8041t;
import com.byazt.nrl.C9214t;
import com.byazt.p358ex.C7718a;
import com.byazt.p358ex.C7719dt;
import com.byazt.p358ex.C7720t;
import com.byazt.p505ln.C8826qa;
import com.byazt.p544nj.InterfaceC9143a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.rfk.AbstractC9741dt;
import com.byazt.rfk.C9742i;
import com.byazt.rfk.C9747y;
import com.byazt.rfk.InterfaceC9740a;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.byazt.etf.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 476, 15})
public class C7709t implements InterfaceC9143a {

    /* JADX INFO: renamed from: vf */
    public List<C7718a> f32873vf = new CopyOnWriteArrayList();

    @Override // com.byazt.p544nj.InterfaceC9143a
    /* JADX INFO: renamed from: vf */
    public void mo33625vf(C8037a c8037a, C9747y c9747y) {
        C8826qa.m41136vf("Tme_node_line", "TTAdLoadNodeLineObserver onStarted " + c8037a.m46979vf() + " rit:" + c8037a.f43825y + "  adType:" + c8037a.f43823mj + " source:" + C7719dt.m33701vf(c9747y));
        C7718a c7718a = new C7718a("ad_load", "started", c9747y != null ? c9747y.m46980vf() : System.currentTimeMillis());
        this.f32873vf.add(c7718a);
        C7720t.m33713vf(c7718a, c8037a.f43822g, c8037a);
    }

    @Override // com.byazt.p544nj.InterfaceC9143a
    /* JADX INFO: renamed from: a */
    public void mo33622a(C8037a c8037a, C9747y c9747y) {
        C8826qa.m41136vf("Tme_node_line", "TTAdLoadNodeLineObserver onReqed " + c8037a.m46979vf() + " rit:" + c8037a.f43825y + "  adType:" + c8037a.f43823mj + " source:" + C7719dt.m33701vf(c9747y));
        C7718a c7718a = new C7718a("ad_load", "reqed", c9747y != null ? c9747y.m46980vf() : System.currentTimeMillis());
        this.f32873vf.add(c7718a);
        C7720t.m33713vf(c7718a, c8037a.f43822g, c8037a);
    }

    @Override // com.byazt.p544nj.InterfaceC9143a
    /* JADX INFO: renamed from: t */
    public void mo33624t(C8037a c8037a, C9747y c9747y) {
        StringBuilder sb = new StringBuilder("TTAdLoadNodeLineObserver onReceived ");
        sb.append(c8037a.m46979vf());
        sb.append(" rit:");
        sb.append(c8037a.f43825y);
        sb.append("  adType:");
        sb.append(c8037a.f43823mj);
        sb.append(" source:");
        sb.append(c8037a.f34740a ? 1 : 2);
        C8826qa.m41136vf("Tme_node_line", sb.toString());
        C7718a c7718a = new C7718a("ad_load", "received", c9747y != null ? c9747y.m46980vf() : System.currentTimeMillis(), c8037a.f34740a ? 1 : 2);
        this.f32873vf.add(c7718a);
        C7720t.m33713vf(c7718a, c8037a.f43822g, c8037a);
    }

    @Override // com.byazt.p544nj.InterfaceC9143a
    /* JADX INFO: renamed from: dt */
    public void mo33623dt(C8037a c8037a, C9747y c9747y) {
        StringBuilder sb = new StringBuilder("TTAdLoadNodeLineObserver onLoaded ");
        sb.append(c8037a.m46979vf());
        sb.append(" rit:");
        sb.append(c8037a.f43825y);
        sb.append("  adType:");
        sb.append(c8037a.f43823mj);
        sb.append(" source:");
        sb.append(c8037a.f34743t ? 1 : 2);
        C8826qa.m41136vf("Tme_node_line", sb.toString());
        C7718a c7718a = new C7718a("ad_load", "loaded", c9747y != null ? c9747y.m46980vf() : System.currentTimeMillis(), c8037a.f34743t ? 1 : 2);
        this.f32873vf.add(c7718a);
        C7720t.m33713vf(c7718a, c8037a.f43822g, c8037a);
        Iterator<String> it = c8037a.f34742i.iterator();
        while (it.hasNext()) {
            ((C9214t) C9742i.m46974vf(1)).m46970vf(it.next(), new AbstractC9741dt.vf() { // from class: com.byazt.etf.t.1
                @Override // com.byazt.rfk.AbstractC9741dt.vf
                /* JADX INFO: renamed from: vf */
                public void mo26597vf(InterfaceC9740a interfaceC9740a) {
                    if (interfaceC9740a instanceof C8041t) {
                        ((C8041t) interfaceC9740a).f34764w.addAll(0, C7709t.this.f32873vf);
                    }
                }
            });
        }
    }
}
