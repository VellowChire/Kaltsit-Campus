package com.byazt.p261am;

import android.os.SystemClock;
import com.byazt.aka.C7006w;
import com.byazt.p261am.InterfaceC7017vf;
import com.byazt.p291bw.C7303vf;
import com.byazt.p457je.C8510i;
import com.byazt.p622rc.C9711fo;
import com.byazt.p647sb.C9885a;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p680tm.C10127a;
import com.byazt.p791yk.C10923w;
import com.byazt.p795yr.C10954vf;

/* JADX INFO: renamed from: com.byazt.am.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 669, 120})
public class C7015mj implements InterfaceC7017vf {
    @Override // com.byazt.p261am.InterfaceC7017vf
    /* JADX INFO: renamed from: vf */
    public void mo26957vf(InterfaceC7017vf.vf vfVar) {
        C8510i.vf vfVarM38995vf;
        C10127a c10127aMo26959a = vfVar.mo26959a();
        C9885a c9885aMo26960vf = vfVar.mo26960vf();
        if (c10127aMo26959a != null && c9885aMo26960vf != null) {
            C10105a c10105aM49378p = c10127aMo26959a.m49378p();
            C9711fo c9711foM47790y = c9885aMo26960vf.m47790y();
            if (c10105aM49378p != null && c9711foM47790y != null && (vfVarM38995vf = C8510i.m38995vf(c10105aM49378p, c9711foM47790y)) != null) {
                C7303vf c7303vf = new C7303vf(81018, vfVarM38995vf.f37495vf);
                c7303vf.m30601vf("is_dex_adapter", Integer.valueOf(c9885aMo26960vf.m47750ab() ? 1 : 0));
                C10923w.m53303vf(c9711foM47790y, c10105aM49378p, C10954vf.m53508vf().m53525vf(c9711foM47790y.m46698jq()), c9885aMo26960vf.m47761i(), 2, c9885aMo26960vf.m47776t(), c9885aMo26960vf.m47767mj(), c9885aMo26960vf.m47787w(), c7303vf, -1L, false, false, SystemClock.elapsedRealtime() - c10127aMo26959a.m49409xj());
                C7006w.m26946vf(c10127aMo26959a.m49386t(), c10127aMo26959a.m49391vf(c9711foM47790y), c10127aMo26959a.m49409xj());
                C10923w.m53299vf(c7303vf, c10105aM49378p, c9711foM47790y, c9885aMo26960vf.m47776t(), c9885aMo26960vf.m47767mj(), c9885aMo26960vf.m47787w(), C10954vf.m53508vf().m53525vf(c9711foM47790y.m46698jq()), 0L, (String) null, (String) null, (String) null, 0L);
                C7006w.m26946vf(c10127aMo26959a.m49386t(), c10127aMo26959a.m49384t(c9711foM47790y), c10127aMo26959a.m49409xj());
                c9885aMo26960vf.m47782vf(c7303vf, c9711foM47790y);
                return;
            }
        }
        vfVar.mo26961vf(this);
    }
}
