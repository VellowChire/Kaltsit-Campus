package com.beizi.fusion;

import android.content.Context;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.p240db.StrategyEventDBModel;
import com.beizi.fusion.asnp.common.analyse2.p245db.AnalyseEventDBModel;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.beizi.fusion.l2 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
class RunnableC6353l2 implements Runnable {

    /* JADX INFO: renamed from: a */
    private final InterfaceC6361la f24902a;

    /* JADX INFO: renamed from: b */
    private final C6509q2 f24903b;

    /* JADX INFO: renamed from: c */
    private final Context f24904c;

    public RunnableC6353l2(Context context, InterfaceC6361la interfaceC6361la, C6509q2 c6509q2) {
        this.f24904c = context.getApplicationContext();
        this.f24903b = c6509q2;
        this.f24902a = interfaceC6361la;
    }

    /* JADX INFO: renamed from: a */
    private void m22633a() {
        if (this.f24902a != null) {
            long jM23284a = AbstractC6429n6.m23284a(3);
            AbstractC6556rm.m24192a("AnalyseDBHistoryTask", "删除过期的日志... 共计: " + this.f24902a.mo22718a(AnalyseEventDBModel.class, StrategyEventDBModel.COLUMN_EVENT_TIME, jM23284a + ""));
        }
    }

    /* JADX INFO: renamed from: b */
    private List m22634b() {
        InterfaceC6361la interfaceC6361la = this.f24902a;
        if (interfaceC6361la == null) {
            return null;
        }
        List listMo22721a = interfaceC6361la.mo22721a(AnalyseEventDBModel.class, interfaceC6361la.mo22720a(StrategyEventDBModel.COLUMN_EVENT_TIME));
        StringBuilder sb = new StringBuilder();
        sb.append("从数据库查询数据...");
        sb.append(listMo22721a != null ? Integer.valueOf(listMo22721a.size()) : " 历史数据为空...");
        AbstractC6556rm.m24192a("AnalyseDBHistoryTask", sb.toString());
        return listMo22721a;
    }

    @Override // java.lang.Runnable
    public void run() {
        m22633a();
        List listM22634b = m22634b();
        if (listM22634b == null || listM22634b.isEmpty()) {
            return;
        }
        Iterator it = listM22634b.iterator();
        while (it.hasNext()) {
            ((AnalyseEventDBModel) it.next()).m20050a(true);
        }
        RunnableC6536r2 runnableC6536r2 = new RunnableC6536r2(this.f24904c, this.f24902a, this.f24903b);
        runnableC6536r2.m24068c(listM22634b);
        runnableC6536r2.run();
    }
}
