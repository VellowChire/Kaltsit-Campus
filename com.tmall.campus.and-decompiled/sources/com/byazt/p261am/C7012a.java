package com.byazt.p261am;

import android.os.SystemClock;
import com.byazt.aka.C7006w;
import com.byazt.p261am.InterfaceC7017vf;
import com.byazt.p291bw.C7303vf;
import com.byazt.p622rc.C9711fo;
import com.byazt.p647sb.C9885a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p680tm.C10127a;
import com.byazt.p791yk.C10923w;

/* JADX INFO: renamed from: com.byazt.am.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 669, 63})
public class C7012a implements InterfaceC7017vf {
    @Override // com.byazt.p261am.InterfaceC7017vf
    /* JADX INFO: renamed from: vf */
    public void mo26957vf(InterfaceC7017vf.vf vfVar) {
        C9885a c9885aMo26960vf = vfVar.mo26960vf();
        C10127a c10127aMo26959a = vfVar.mo26959a();
        C9711fo c9711foM47790y = c9885aMo26960vf.m47790y();
        if (c9711foM47790y == null) {
            C7303vf c7303vf = new C7303vf(840040, C7303vf.m30599vf(840040));
            c7303vf.m30601vf("is_dex_adapter", Integer.valueOf(c9885aMo26960vf.m47750ab() ? 1 : 0));
            C10923w.m53303vf(c9711foM47790y, c10127aMo26959a.m49378p(), "", c9885aMo26960vf.m47761i(), 2, c9885aMo26960vf.m47776t(), c9885aMo26960vf.m47767mj(), c9885aMo26960vf.m47787w(), c7303vf, -1L, c10127aMo26959a.m49352ab().f43694i, false, SystemClock.elapsedRealtime() - c10127aMo26959a.m49409xj());
            C7006w.m26946vf(c10127aMo26959a.m49386t(), c10127aMo26959a.m49391vf(c9711foM47790y), c10127aMo26959a.m49409xj());
            C10923w.m53299vf(c7303vf, c10127aMo26959a.m49378p(), c9711foM47790y, c9885aMo26960vf.m47776t(), c9885aMo26960vf.m47767mj(), c9885aMo26960vf.m47787w(), "", 0L, (String) null, (String) null, (String) null, 0L);
            C7006w.m26946vf(c10127aMo26959a.m49386t(), c10127aMo26959a.m49384t(c9711foM47790y), c10127aMo26959a.m49409xj());
            c9885aMo26960vf.m47782vf(c7303vf, c9711foM47790y);
            return;
        }
        vfVar.mo26961vf(this);
    }
}
