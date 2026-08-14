package com.byazt.p261am;

import android.os.SystemClock;
import android.util.Pair;
import com.byazt.aka.C7006w;
import com.byazt.p261am.InterfaceC7017vf;
import com.byazt.p291bw.C7303vf;
import com.byazt.p300cg.C7341a;
import com.byazt.p300cg.C7342t;
import com.byazt.p483kk.C8651a;
import com.byazt.p538nc.C9111g;
import com.byazt.p538nc.C9112h;
import com.byazt.p538nc.C9115l;
import com.byazt.p538nc.C9117t;
import com.byazt.p538nc.C9121z;
import com.byazt.p622rc.C9711fo;
import com.byazt.p647sb.C9885a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p680tm.C10127a;
import com.byazt.p791yk.C10923w;
import com.byazt.p795yr.C10954vf;

/* JADX INFO: renamed from: com.byazt.am.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 669, 71})
public class C7013dt implements InterfaceC7017vf {
    @Override // com.byazt.p261am.InterfaceC7017vf
    /* JADX INFO: renamed from: vf */
    public void mo26957vf(InterfaceC7017vf.vf vfVar) {
        C7303vf c7303vf;
        C7303vf c7303vf2;
        C9885a c9885aMo26960vf = vfVar.mo26960vf();
        C10127a c10127aMo26959a = vfVar.mo26959a();
        C9711fo c9711foM47790y = c9885aMo26960vf.m47790y();
        String strMo49178c = c10127aMo26959a.m49378p().mo49178c();
        if (c9711foM47790y != null) {
            if (c9711foM47790y.m46683dt() && !C9121z.m42840vf().m42846t(strMo49178c, c9711foM47790y.m46698jq())) {
                C8651a.m40000a("TMe", "adn 请求触发次数拦截............");
                Pair<String, String> pairM42847vf = C9121z.m42840vf().m42847vf(strMo49178c, c9711foM47790y.m46698jq());
                if (pairM42847vf != null) {
                    c7303vf2 = new C7341a(41041, C7303vf.m30599vf(41041), (String) pairM42847vf.second, (String) pairM42847vf.first);
                } else {
                    c7303vf2 = new C7303vf(41041, C7303vf.m30599vf(41041));
                }
                C7303vf c7303vf3 = c7303vf2;
                C10923w.m53303vf(c9711foM47790y, c10127aMo26959a.m49378p(), C10954vf.m53508vf().m53525vf(c9711foM47790y.m46698jq()), c9885aMo26960vf.m47761i(), 2, c9885aMo26960vf.m47776t(), c9885aMo26960vf.m47767mj(), c9885aMo26960vf.m47787w(), c7303vf3, -1L, c10127aMo26959a.m49352ab().f43694i, false, SystemClock.elapsedRealtime() - c10127aMo26959a.m49409xj());
                C7006w.m26946vf(c10127aMo26959a.m49386t(), c10127aMo26959a.m49391vf(c9711foM47790y), c10127aMo26959a.m49409xj());
                C10923w.m53299vf(c7303vf3, c10127aMo26959a.m49378p(), c9711foM47790y, c9885aMo26960vf.m47776t(), c9885aMo26960vf.m47767mj(), c9885aMo26960vf.m47787w(), C10954vf.m53508vf().m53525vf(c9711foM47790y.m46698jq()), 0L, (String) null, (String) null, (String) null, 0L);
                C7006w.m26946vf(c10127aMo26959a.m49386t(), c10127aMo26959a.m49384t(c9711foM47790y), c10127aMo26959a.m49409xj());
                c9885aMo26960vf.m47782vf(c7303vf3, c9711foM47790y);
                return;
            }
            if (c9711foM47790y.m46683dt() && !C9115l.m42801vf().m42807t(strMo49178c, c9711foM47790y.m46698jq())) {
                C8651a.m40000a("TMe", "adn 请求触发时间间隔拦截............");
                C9111g c9111gM42806dt = C9115l.m42801vf().m42806dt(strMo49178c, c9711foM47790y.m46698jq());
                if (c9111gM42806dt != null) {
                    String strM30599vf = C7303vf.m30599vf(41042);
                    StringBuilder sb = new StringBuilder();
                    sb.append(C9115l.m42801vf().m42808vf(strMo49178c, c9711foM47790y.m46698jq()));
                    c7303vf = new C7342t(41042, strM30599vf, sb.toString(), c9111gM42806dt.m42758fo());
                } else {
                    c7303vf = new C7303vf(41042, C7303vf.m30599vf(41042));
                }
                C7303vf c7303vf4 = c7303vf;
                C10923w.m53303vf(c9711foM47790y, c10127aMo26959a.m49378p(), C10954vf.m53508vf().m53525vf(c9711foM47790y.m46698jq()), c9885aMo26960vf.m47761i(), 2, c9885aMo26960vf.m47776t(), c9885aMo26960vf.m47767mj(), c9885aMo26960vf.m47787w(), c7303vf4, -1L, c10127aMo26959a.m49352ab().f43694i, false, SystemClock.elapsedRealtime() - c10127aMo26959a.m49409xj());
                C7006w.m26946vf(c10127aMo26959a.m49386t(), c10127aMo26959a.m49391vf(c9711foM47790y), c10127aMo26959a.m49409xj());
                C10923w.m53299vf(c7303vf4, c10127aMo26959a.m49378p(), c9711foM47790y, c9885aMo26960vf.m47776t(), c9885aMo26960vf.m47767mj(), c9885aMo26960vf.m47787w(), C10954vf.m53508vf().m53525vf(c9711foM47790y.m46698jq()), 0L, (String) null, (String) null, (String) null, 0L);
                C7006w.m26946vf(c10127aMo26959a.m49386t(), c10127aMo26959a.m49384t(c9711foM47790y), c10127aMo26959a.m49409xj());
                c9885aMo26960vf.m47782vf(c7303vf4, c9711foM47790y);
                return;
            }
            if (C9112h.m42763vf().m42767vf(strMo49178c, c9711foM47790y.m46680cz())) {
                C7303vf c7303vfM42764vf = C9112h.m42763vf().m42764vf(strMo49178c, c9711foM47790y.m46702lg(), c9711foM47790y.m46698jq());
                if (c7303vfM42764vf != null) {
                    C8651a.m40000a("TMe", "adn 请求触发了rit级别的错误码拦截............");
                    C10923w.m53303vf(c9711foM47790y, c10127aMo26959a.m49378p(), C10954vf.m53508vf().m53525vf(c9711foM47790y.m46698jq()), c9885aMo26960vf.m47761i(), 2, c9885aMo26960vf.m47776t(), c9885aMo26960vf.m47767mj(), c9885aMo26960vf.m47787w(), c7303vfM42764vf, -1L, c10127aMo26959a.m49352ab().f43694i, false, SystemClock.elapsedRealtime() - c10127aMo26959a.m49409xj());
                    C7006w.m26946vf(c10127aMo26959a.m49386t(), c10127aMo26959a.m49391vf(c9711foM47790y), c10127aMo26959a.m49409xj());
                    C10923w.m53299vf(c7303vfM42764vf, c10127aMo26959a.m49378p(), c9711foM47790y, c9885aMo26960vf.m47776t(), c9885aMo26960vf.m47767mj(), c9885aMo26960vf.m47787w(), C10954vf.m53508vf().m53525vf(c9711foM47790y.m46698jq()), 0L, (String) null, (String) null, (String) null, 0L);
                    C7006w.m26946vf(c10127aMo26959a.m49386t(), c10127aMo26959a.m49384t(c9711foM47790y), c10127aMo26959a.m49409xj());
                    c9885aMo26960vf.m47782vf(c7303vfM42764vf, c9711foM47790y);
                    return;
                }
            } else {
                C7303vf c7303vfM42818vf = C9117t.m42817vf().m42818vf(c9711foM47790y.m46702lg(), c9711foM47790y.m46698jq());
                if (c7303vfM42818vf != null) {
                    C8651a.m40000a("TMe", "adn 请求触发了错误码拦截............");
                    C10923w.m53303vf(c9711foM47790y, c10127aMo26959a.m49378p(), C10954vf.m53508vf().m53525vf(c9711foM47790y.m46698jq()), c9885aMo26960vf.m47761i(), 2, c9885aMo26960vf.m47776t(), c9885aMo26960vf.m47767mj(), c9885aMo26960vf.m47787w(), c7303vfM42818vf, -1L, c10127aMo26959a.m49352ab().f43694i, false, SystemClock.elapsedRealtime() - c10127aMo26959a.m49409xj());
                    C7006w.m26946vf(c10127aMo26959a.m49386t(), c10127aMo26959a.m49391vf(c9711foM47790y), c10127aMo26959a.m49409xj());
                    C10923w.m53299vf(c7303vfM42818vf, c10127aMo26959a.m49378p(), c9711foM47790y, c9885aMo26960vf.m47776t(), c9885aMo26960vf.m47767mj(), c9885aMo26960vf.m47787w(), C10954vf.m53508vf().m53525vf(c9711foM47790y.m46698jq()), 0L, (String) null, (String) null, (String) null, 0L);
                    C7006w.m26946vf(c10127aMo26959a.m49386t(), c10127aMo26959a.m49384t(c9711foM47790y), c10127aMo26959a.m49409xj());
                    c9885aMo26960vf.m47782vf(c7303vfM42818vf, c9711foM47790y);
                    return;
                }
            }
        }
        vfVar.mo26961vf(this);
    }
}
