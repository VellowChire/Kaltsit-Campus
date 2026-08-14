package com.byazt.p788yf;

import com.byazt.p271az.C7084if;
import com.byazt.p271az.C7088k;
import com.byazt.p397gs.C8055dt;
import com.byazt.p404hb.C8105mj;
import com.byazt.p587pl.InterfaceC9492t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10182i;

/* JADX INFO: renamed from: com.byazt.yf.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1709, 16})
public class C10904vf {
    /* JADX INFO: renamed from: vf */
    public static void m53211vf(C7088k c7088k, final InterfaceC9492t interfaceC9492t) {
        final C8055dt c8055dtM28053g;
        if (c7088k == null || C7084if.m28069y(c7088k) || (c8055dtM28053g = C7084if.m28053g(c7088k)) == null) {
            return;
        }
        C10182i.m49728vf(new AbstractRunnableC10183mj("saveTemplate") { // from class: com.byazt.yf.vf.1
            @Override // java.lang.Runnable
            public void run() {
                C8105mj.m36419vf().m36427vf(c8055dtM28053g, new C8105mj.vf() { // from class: com.byazt.yf.vf.1.1
                    @Override // com.byazt.p404hb.C8105mj.vf
                    /* JADX INFO: renamed from: vf */
                    public void mo36433vf() {
                        InterfaceC9492t interfaceC9492t2 = interfaceC9492t;
                        if (interfaceC9492t2 != null) {
                            interfaceC9492t2.mo30652vf(null);
                        }
                    }

                    @Override // com.byazt.p404hb.C8105mj.vf
                    /* JADX INFO: renamed from: a */
                    public void mo36432a() {
                        InterfaceC9492t interfaceC9492t2 = interfaceC9492t;
                        if (interfaceC9492t2 != null) {
                            interfaceC9492t2.mo30651vf();
                        }
                    }
                });
            }
        }, 10);
    }
}
