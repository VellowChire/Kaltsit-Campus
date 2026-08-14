package com.byazt.p261am;

import android.os.SystemClock;
import com.byazt.aka.C7006w;
import com.byazt.p261am.InterfaceC7017vf;
import com.byazt.p457je.C8514w;
import com.byazt.p483kk.C8651a;
import com.byazt.p622rc.C9711fo;
import com.byazt.p647sb.C9885a;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p680tm.C10127a;
import com.byazt.p791yk.C10923w;
import com.byazt.p795yr.C10954vf;
import com.byazt.p822zs.C11184mj;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.am.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 669, 80})
public class C7018w implements InterfaceC7017vf {
    @Override // com.byazt.p261am.InterfaceC7017vf
    /* JADX INFO: renamed from: vf */
    public void mo26957vf(InterfaceC7017vf.vf vfVar) {
        List<C11184mj> listM53526vf;
        C9711fo c9711foM47790y = vfVar.mo26960vf().m47790y();
        C10105a c10105aM49378p = vfVar.mo26959a().m49378p();
        if (c9711foM47790y != null) {
            String strM46698jq = c9711foM47790y.m46698jq();
            if (c9711foM47790y.m46678c() && C10954vf.m53508vf().m53518dt(c10105aM49378p.mo49178c(), strM46698jq, c10105aM49378p.mo49192i())) {
                C8651a.m40000a(MediationConstant.TAG, "--==-- 广告复用，模式：" + C10954vf.m53508vf().m53519i(c10105aM49378p.mo49178c(), strM46698jq, c10105aM49378p.mo49192i()));
                int iM53524vf = C10954vf.m53508vf().m53524vf(strM46698jq, c10105aM49378p, true);
                vfVar.mo26960vf().m47777t(iM53524vf);
                if (iM53524vf == 3) {
                    vfVar.mo26960vf().m47780vf(2);
                    if (m26977vf(vfVar.mo26959a(), vfVar.mo26960vf(), c10105aM49378p, strM46698jq, c9711foM47790y, 2)) {
                        return;
                    }
                } else if (iM53524vf == 2 && (listM53526vf = C10954vf.m53508vf().m53526vf(strM46698jq, c10105aM49378p, c10105aM49378p.mo49192i())) != null && listM53526vf.size() > 0) {
                    vfVar.mo26960vf().m47747a(listM53526vf.get(0).f51292vf.getMediationRitReqType(c10105aM49378p.mo49223vf()));
                }
            }
        }
        vfVar.mo26961vf(this);
    }

    /* JADX INFO: renamed from: vf */
    private boolean m26977vf(C10127a c10127a, C9885a c9885a, C10105a c10105a, String str, C9711fo c9711fo, int i) {
        C10954vf.m53508vf().m53528vf(c10105a.mo49178c(), str, c9711fo, i);
        List<C11184mj> listM53526vf = C10954vf.m53508vf().m53526vf(str, c10105a, c10105a.mo49192i());
        if (listM53526vf == null || listM53526vf.size() <= 0) {
            return false;
        }
        int mediationRitReqType = listM53526vf.get(0).f51292vf.getMediationRitReqType(c10105a.mo49223vf());
        C9711fo c9711fo2 = c9711fo;
        C10923w.m53303vf(c9711fo, c10105a, C10954vf.m53508vf().m53525vf(str), !c10127a.m49408ww(), 1, i, 3, mediationRitReqType, null, -1L, false, false, SystemClock.elapsedRealtime() - c10127a.m49409xj());
        C7006w.m26946vf(c10127a.m49386t(), c10127a.m49391vf(c9711fo2), c10127a.m49409xj());
        ArrayList arrayList = new ArrayList();
        for (C11184mj c11184mj : listM53526vf) {
            c11184mj.f51292vf.setMediationRitReqType(3);
            c11184mj.f51292vf.setMediationRitReqTypeSrc(mediationRitReqType);
            c11184mj.f51292vf.setTimeoutFill(false);
            c11184mj.f51292vf.setIsCallback(false);
            C8514w.m39018vf(c11184mj.f51292vf, c10105a.mo49178c(), str);
            arrayList.add(c11184mj.f51292vf);
            c9711fo2 = c9711fo2;
        }
        C9711fo c9711fo3 = c9711fo2;
        C10923w.m53315vf(listM53526vf.get(0).f51292vf, 0, "adn cache命中", 0L, c10105a, i, arrayList.size(), 2, null, 0L, -1L);
        C7006w.m26946vf(c10127a.m49386t(), c10127a.m49346a(c9711fo3), c10127a.m49409xj());
        c9885a.m47784vf(arrayList, c9711fo3);
        return true;
    }
}
