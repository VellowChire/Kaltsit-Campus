package com.byazt.p738we;

import com.byazt.p264aq.C7036t;
import com.byazt.p291bw.C7303vf;
import com.byazt.p622rc.C9709a;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p680tm.C10127a;
import com.byazt.p738we.InterfaceC10428vf;
import com.byazt.p791yk.C10923w;
import com.byazt.p822zs.C11182dt;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.we.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 692, 15})
public class C10427t implements InterfaceC10428vf {
    @Override // com.byazt.p738we.InterfaceC10428vf
    /* JADX INFO: renamed from: vf */
    public void mo50914vf(InterfaceC10428vf.vf vfVar) {
        C10127a c10127aMo50934vf = vfVar.mo50934vf();
        C10105a c10105aM49378p = c10127aMo50934vf.m49378p();
        C9709a c9709aM49381qa = c10127aMo50934vf.m49381qa();
        C9709a c9709aM27070vf = C7036t.m27070vf(c10105aM49378p, c9709aM49381qa);
        if (c9709aM27070vf != null) {
            if (c10105aM49378p.mo49217t() == 2 || c10105aM49378p.mo49217t() == 4 || c10105aM49378p.mo49217t() == 5) {
                C11182dt.m54866vf().m54892vf(c10105aM49378p.mo49178c(), c10105aM49378p);
            }
            c9709aM49381qa = c9709aM27070vf;
        }
        if (c9709aM49381qa.m46663yq() == null || c9709aM49381qa.m46663yq().size() == 0) {
            C10923w.m53313vf(c10105aM49378p, c10127aMo50934vf.m49381qa() != null ? c10127aMo50934vf.m49381qa().m46592em() : null, !c10127aMo50934vf.m49408ww(), c10127aMo50934vf.m49352ab().f43696vf, 810085, (Map<String, Object>) null);
            c10127aMo50934vf.m49398vf(new C7303vf(810085, C7303vf.m30599vf(810085)));
        } else {
            c10127aMo50934vf.m49399vf(c9709aM49381qa);
            vfVar.mo50935vf(vfVar.mo50934vf());
        }
    }

    @Override // com.byazt.p738we.InterfaceC10428vf
    /* JADX INFO: renamed from: a */
    public void mo50904a(InterfaceC10428vf.vf vfVar) {
        vfVar.mo50936vf((String) null);
    }
}
